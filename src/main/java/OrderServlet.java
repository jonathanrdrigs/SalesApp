/*
 * Aluno: Jonathan Rodrigues Feitosa
 * Prontuário: CB3030822
 * Matéria: CBTSWE1 – ADS 571
 */
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {
    private OrderDAO dao;
    private CustomerDAO customerDAO;
    private SalesmanDAO salesmanDAO;

    public void init() {
        String url  = getServletContext().getInitParameter("jdbcURL");
        String user = getServletContext().getInitParameter("jdbcUsername");
        String pass = getServletContext().getInitParameter("jdbcPassword");
        dao = new OrderDAO(url, user, pass);
        customerDAO = new CustomerDAO(url, user, pass);
        salesmanDAO = new SalesmanDAO(url, user, pass);
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";
        try {
            switch (action) {
                case "new":
                    req.setAttribute("listCustomer", customerDAO.listAll());
                    req.setAttribute("listSalesman", salesmanDAO.listAll());
                    req.getRequestDispatcher("OrderForm.jsp").forward(req, resp);
                    break;
                case "edit":
                    int id = Integer.parseInt(req.getParameter("id"));
                    req.setAttribute("order", dao.getById(id));
                    req.setAttribute("listCustomer", customerDAO.listAll());
                    req.setAttribute("listSalesman", salesmanDAO.listAll());
                    req.getRequestDispatcher("OrderForm.jsp").forward(req, resp);
                    break;
                case "delete":
                    dao.delete(Integer.parseInt(req.getParameter("id")));
                    resp.sendRedirect("order");
                    break;
                default:
                    req.setAttribute("listOrder", dao.listAll());
                    req.getRequestDispatcher("OrderList.jsp").forward(req, resp);
            }
        } catch (SQLException e) { throw new ServletException(e); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            Order o = new Order();
            o.setPurchAmt(Double.parseDouble(req.getParameter("purchAmt")));
            o.setOrdDate(req.getParameter("ordDate"));
            o.setCustomerId(Integer.parseInt(req.getParameter("customerId")));
            o.setSalesmanId(Integer.parseInt(req.getParameter("salesmanId")));

            if ("insert".equals(action)) {
                dao.insert(o);
            } else if ("update".equals(action)) {
                o.setOrdNo(Integer.parseInt(req.getParameter("id")));
                dao.update(o);
            }
            resp.sendRedirect("order");
        } catch (SQLException e) { throw new ServletException(e); }
    }
}