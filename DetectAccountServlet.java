
package fakeaccount.servlet;

import java.io.IOException;

import fakeaccount.model.SocialMediaAccount;
import fakeaccount.service.AccountDetectionService;
import fakeaccount.dao.AccountDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/detectAccount")
public class DetectAccountServlet extends HttpServlet {

    private AccountDetectionService service;
    private AccountDAO dao;

    @Override
    public void init() throws ServletException {
        service = new AccountDetectionService();
        dao = new AccountDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        System.out.println("Servlet is receiving account details!");

        String username = request.getParameter("username");
        int followers = Integer.parseInt(request.getParameter("followers"));
        int following = Integer.parseInt(request.getParameter("following"));
        int totalPosts = Integer.parseInt(request.getParameter("totalPosts"));
        int accountAge = Integer.parseInt(request.getParameter("accountAge"));

        boolean hasProfilePicture =
                Boolean.parseBoolean(request.getParameter("profilePicture"));

        SocialMediaAccount account = new SocialMediaAccount(
                username,
                followers,
                following,
                totalPosts,
                accountAge,
                hasProfilePicture
        );

        int score = service.calculateSuspiciousScore(account);

        String result = service.detectAccount(score);

        dao.saveAccount(account, score, result);

        request.setAttribute("username", username);
        request.setAttribute("score", score);
        request.setAttribute("result", result);

        request.getRequestDispatcher("result.jsp")
                .forward(request, response);
    }
}
