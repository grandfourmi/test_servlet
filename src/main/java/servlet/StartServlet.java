package servlet;

import storage.MessageStorage;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalTime;

@WebServlet("/start")
public class StartServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null) {
            req.getRequestDispatcher("/login.jsp")
                    .forward(req, resp);
            return;
        }

        String userName = (String) session.getAttribute("name");


        if (userName == null) {
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }


        long countForCurrent = MessageStorage.findAll().stream().
               filter(message -> message.getAuthor().equals(userName)).count();

       req.setAttribute("countForCurrent",countForCurrent);
       req.setAttribute("messages",MessageStorage.findAll());

       req.getRequestDispatcher("/index.jsp").forward(req,resp);

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");

        if (name != null) {
            HttpSession httpSession = req.getSession(true);
            httpSession.setAttribute("name", name);
            httpSession.setAttribute("loginTime", LocalTime.now());
        }

        doGet(req, resp);
    }
}
