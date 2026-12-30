package fakeaccount.servlet;

import java.io.IOException;
import java.util.List;

import fakeaccount.dao.AccountDAO;
import fakeaccount.model.SocialMediaAccount;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/accountHistory")
public class AccountHistoryServlet extends HttpServlet {

    private AccountDAO dao;

    @Override
    public void init() throws ServletException {
        dao = new AccountDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<SocialMediaAccount> accounts = dao.getAllAccounts();

        request.setAttribute("accounts", accounts);

        request.getRequestDispatcher("history.jsp")
                .forward(request, response);
    }
}