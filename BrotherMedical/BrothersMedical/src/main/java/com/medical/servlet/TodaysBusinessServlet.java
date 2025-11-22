package com.medical.servlet;

import com.medical.dao.BusinessDAO;
import java.util.*;
import com.medical.model.DailyBusiness;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;

@WebServlet("/todaysBusiness")
public class TodaysBusinessServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private BusinessDAO businessDAO;

    @Override
    public void init() throws ServletException {
        businessDAO = new BusinessDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("user") == null){
            response.sendRedirect("login.jsp");
            return;
        }

        String monthParam = request.getParameter("month");
        if(monthParam != null && !monthParam.isEmpty()) {
            try {
                String[] parts = monthParam.split("-"); // format: YYYY-MM
                int year = Integer.parseInt(parts[0]);
                int month = Integer.parseInt(parts[1]);

                List<DailyBusiness> monthData = businessDAO.getBusinessRecordsByMonth(year, month);
                request.setAttribute("monthData", monthData);
                request.setAttribute("selectedMonth", monthParam);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        request.getRequestDispatcher("todaysBusiness.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("user") == null){
            response.sendRedirect("login.jsp");
            return;
        }

        String dateStr = request.getParameter("biz_date");
        String amountStr = request.getParameter("amount");

        if(amountStr == null || amountStr.isEmpty()){
            request.setAttribute("error", "Amount is required.");
            request.getRequestDispatcher("todaysBusiness.jsp").forward(request, response);
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            Date bizDate;

            if(dateStr == null || dateStr.isEmpty()){
                // Default to today
                java.util.Date today = Calendar.getInstance().getTime();
                bizDate = new Date(today.getTime());
            } else {
                bizDate = Date.valueOf(dateStr);
            }

            // Insert or update daily business
            DailyBusiness db = new DailyBusiness();
            db.setBizDate(bizDate);
            db.setAmount(amount);
            businessDAO.addOrUpdateDailyBusiness(db);

            request.setAttribute("success", "Business recorded successfully.");
            request.getRequestDispatcher("todaysBusiness.jsp").forward(request, response);

        } catch (NumberFormatException e){
            request.setAttribute("error", "Invalid amount format.");
            request.getRequestDispatcher("todaysBusiness.jsp").forward(request, response);
        } catch (Exception e){
            e.printStackTrace();
            request.setAttribute("error", "Error saving business: " + e.getMessage());
            request.getRequestDispatcher("todaysBusiness.jsp").forward(request, response);
        }
    }
}
