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

@WebServlet("/salesman")
public class SalesmanServlet extends HttpServlet {
    private SalesmanDAO dao;

    public void init() {
        String url  = getServletContext().getInitParameter("jdbcURL");
        String user = getServletContext().getInitParameter("jdbcUsername");
        String pass = getServletContext().getInitParameter("jdbcPassword");
        dao = new SalesmanDAO(url, user, pass);
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";
        try {
            switch (action) {
                case "new":
                    req.getRequestDispatcher("SalesmanForm.jsp").forward(req, resp);
                    break;
                case "edit":
                    int id = Integer.parseInt(req.getParameter("id"));
                    req.setAttribute("salesman", dao.getById(id));
                    req.getRequestDispatcher("SalesmanForm.jsp").forward(req, resp);
                    break;
                case "delete":
                    dao.delete(Integer.parseInt(req.getParameter("id")));
                    resp.sendRedirect("salesman");
                    break;
                default:
                    List<Salesman> list = dao.listAll();
                    req.setAttribute("listSalesman", list);
                    req.getRequestDispatcher("SalesmanList.jsp").forward(req, resp);
            }
        } catch (SQLException e) { throw new ServletException(e); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            Salesman s = new Salesman();
            s.setName(req.getParameter("name"));
            s.setCity(req.getParameter("city"));
            s.setCommission(Double.parseDouble(req.getParameter("commission")));

            if ("insert".equals(action)) {
                dao.insert(s);
            } else if ("update".equals(action)) {
                s.setSalesmanId(Integer.parseInt(req.getParameter("id")));
                dao.update(s);
            }
            resp.sendRedirect("salesman");
        } catch (SQLException e) { throw new ServletException(e); }
    }
}