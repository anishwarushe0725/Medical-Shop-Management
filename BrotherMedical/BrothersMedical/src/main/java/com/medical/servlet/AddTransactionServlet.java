package com.medical.servlet;

import com.medical.dao.TransactionDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Date;
import java.util.Calendar;

@WebServlet("/addTransaction")
public class AddTransactionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private TransactionDAO txnDAO;

    @Override
    public void init() throws ServletException {
        txnDAO = new TransactionDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Show addTransaction.jsp
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String distributorId = request.getParameter("distributorId");
        request.setAttribute("distributorId", distributorId);
        request.getRequestDispatcher("addTransaction.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            int distributorId = Integer.parseInt(request.getParameter("distributorId"));
            String creditStr = request.getParameter("credit");
            String debitStr = request.getParameter("debit");

            double credit = creditStr == null || creditStr.isEmpty() ? 0 : Double.parseDouble(creditStr);
            double debit = debitStr == null || debitStr.isEmpty() ? 0 : Double.parseDouble(debitStr);

            // Default date = today
            Date txnDate = new Date(Calendar.getInstance().getTimeInMillis());

            // Save transaction
            txnDAO.addTransaction(distributorId, credit, debit, txnDate);

            request.setAttribute("success", "Transaction added successfully.");
            response.sendRedirect("showDistributor.jsp"); // back to distributor list

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error adding transaction: " + e.getMessage());
            request.getRequestDispatcher("addTransaction.jsp").forward(request, response);
        }
    }
}
