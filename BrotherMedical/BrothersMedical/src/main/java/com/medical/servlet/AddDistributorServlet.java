package com.medical.servlet;

import com.medical.dao.DistributorDAO;
import com.medical.model.Distributor;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/addDistributor")
public class AddDistributorServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private DistributorDAO distributorDAO;

    @Override
    public void init() throws ServletException {
        distributorDAO = new DistributorDAO(); // initialize DAO
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Redirect GET requests to addDistributor.jsp
        response.sendRedirect("addDistributor.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Check if user is logged in
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Get form parameters
        String name = request.getParameter("name");
        String distType = request.getParameter("dist_type");
        String contact = request.getParameter("contact");
        String address = request.getParameter("address");

        // Basic validation
        if (name == null || name.isEmpty() || distType == null || distType.isEmpty()) {
            request.setAttribute("error", "Distributor name and type are required.");
            request.getRequestDispatcher("addDistributor.jsp").forward(request, response);
            return;
        }

        // Create Distributor object
        Distributor distributor = new Distributor();
        distributor.setName(name);
        distributor.setDistType(distType);
        distributor.setContact(contact);
        distributor.setAddress(address);

        try {
            // Insert into DB using DAO
            distributorDAO.addDistributor(distributor);

            // Redirect to show distributors page (default to the type just added)
            response.sendRedirect("showDistributor.jsp?type=" + distType);

        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error adding distributor: " + e.getMessage());
            request.getRequestDispatcher("addDistributor.jsp").forward(request, response);
        }
    }
}
