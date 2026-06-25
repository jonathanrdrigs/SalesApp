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

@WebServlet("/customer")
public class CustomerServlet extends HttpServlet {
    private CustomerDAO dao;
    private SalesmanDAO salesmanDAO;

    public void init() {
        String url  = getServletContext().getInitParameter("jdbcURL");
        String user = getServletContext().getInitParameter("jdbcUsername");
        String pass = getServletContext().getInitParameter("jdbcPassword");
        dao = new CustomerDAO(url, user, pass);
        salesmanDAO = new SalesmanDAO(url, user, pass);
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";
        try {
            switch (action) {
                case "new":
                    req.setAttribute("listSalesman", salesmanDAO.listAll());
                    req.getRequestDispatcher("CustomerForm.jsp").forward(req, resp);
                    break;
                case "edit":
                    int id = Integer.parseInt(req.getParameter("id"));
                    req.setAttribute("customer", dao.getById(id));
                    req.setAttribute("listSalesman", salesmanDAO.listAll());
                    req.getRequestDispatcher("CustomerForm.jsp").forward(req, resp);
                    break;
                case "delete":
                    dao.delete(Integer.parseInt(req.getParameter("id")));
                    resp.sendRedirect("customer");
                    break;
                default:
                    req.setAttribute("listCustomer", dao.listAll());
                    req.getRequestDispatcher("CustomerList.jsp").forward(req, resp);
            }
        } catch (SQLException e) { throw new ServletException(e); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            Customer c = new Customer();
            c.setCustName(req.getParameter("custName"));
            c.setCity(req.getParameter("city"));
            c.setGrade(Integer.parseInt(req.getParameter("grade")));
            c.setSalesmanId(Integer.parseInt(req.getParameter("salesmanId")));

            if ("insert".equals(action)) {
                dao.insert(c);
            } else if ("update".equals(action)) {
                c.setCustomerId(Integer.parseInt(req.getParameter("id")));
                dao.update(c);
            }
            resp.sendRedirect("customer");
        } catch (SQLException e) { throw new ServletException(e); }
    }
}