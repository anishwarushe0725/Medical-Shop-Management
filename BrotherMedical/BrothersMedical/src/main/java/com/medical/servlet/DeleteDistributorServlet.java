package com.medical.servlet;

import java.io.IOException;

import com.medical.dao.DistributorDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteDistributor")
public class DeleteDistributorServlet extends HttpServlet {
    private DistributorDAO distributorDAO;

    @Override
    public void init() throws ServletException {
        distributorDAO = new DistributorDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idStr = request.getParameter("id");
        try {
            int id = Integer.parseInt(idStr);
            distributorDAO.deleteById(id);
            response.sendRedirect("showDistributor");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("showDistributor?error=Could not delete");
        }
    }
}

