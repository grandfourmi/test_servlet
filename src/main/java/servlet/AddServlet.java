package servlet;

import storage.MessageStorage;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/add")
public class AddServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession httpSession = req.getSession(false);

        if (httpSession == null) {
            resp.sendRedirect(req.getContextPath() + "/start");
            return;
        }
        String userName = (String) httpSession.getAttribute("name");

        String text = req.getParameter("text");

        MessageStorage.save(userName, text);

        resp.sendRedirect(req.getContextPath() + "/start");
    }
}
