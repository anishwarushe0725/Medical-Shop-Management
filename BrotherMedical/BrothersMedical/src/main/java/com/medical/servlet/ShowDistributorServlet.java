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
import java.util.List;

@WebServlet("/showDistributor")
public class ShowDistributorServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private DistributorDAO distributorDAO;

    @Override
    public void init() throws ServletException {
        distributorDAO = new DistributorDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Check session
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Get distributor type filter from request
        String distType = request.getParameter("type"); // could be null (show all)
        try {
            List<Distributor> distributors;
            if (distType != null && !distType.isEmpty()) {
                distributors = distributorDAO.getByType(distType);
            } else {
                distributors = distributorDAO.getAllDistributors(); // method to fetch all
            }

            // Set attributes for JSP
            request.setAttribute("distributors", distributors);
            request.setAttribute("selectedType", distType);

            // Forward to JSP
            request.getRequestDispatcher("showDistributor.jsp").forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.getRequestDispatcher("showDistributor.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Optional: Handle POST actions (like delete) if using form POST
        String action = request.getParameter("action");
        String idStr = request.getParameter("id");
        if (action != null && action.equals("delete") && idStr != null) {
            try {
                int id = Integer.parseInt(idStr);
                distributorDAO.deleteById(id);
            } catch (SQLException | NumberFormatException e) {
                e.printStackTrace();
                request.setAttribute("error", "Error deleting distributor: " + e.getMessage());
            }
        }
        // Redirect back to GET with same type filter
        String type = request.getParameter("type");
        response.sendRedirect("showDistributor.jsp" + (type != null ? "?type=" + type : ""));
    }
}
