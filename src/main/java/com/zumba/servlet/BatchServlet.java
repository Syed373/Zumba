package com.zumba.servlet;

import com.zumba.dao.BatchDAO;
import com.zumba.model.Batch;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * BatchServlet - Controller for all /BatchController requests.
 *
 * HOW IT CONNECTS:
 *   HTML forms POST/GET to "/BatchController"
 *   → This servlet reads form params, calls BatchDAO, sets result as
 *     request attribute, then forwards to a JSP for rendering.
 *
 * URL Mapping: /BatchController
 */
@WebServlet("/BatchController")
public class BatchServlet extends HttpServlet {

    private final BatchDAO batchDAO = new BatchDAO();

    // ── Handle GET requests (view / delete) ──────────────────────────────────
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {

            case "list": {
                List<Batch> batches = batchDAO.getAllBatches();
                req.setAttribute("batches", batches);
                req.getRequestDispatcher("/WEB-INF/jsp/batch-list.jsp").forward(req, res);
                break;
            }

            case "delete": {
                int bid = Integer.parseInt(req.getParameter("bid"));
                boolean deleted = batchDAO.deleteBatch(bid);
                req.setAttribute("message", deleted ? "Batch deleted successfully." : "Delete failed.");
                req.setAttribute("batches", batchDAO.getAllBatches());
                req.getRequestDispatcher("/WEB-INF/jsp/batch-list.jsp").forward(req, res);
                break;
            }

            case "edit": {
                int bid = Integer.parseInt(req.getParameter("bid"));
                Batch batch = batchDAO.getBatchById(bid);
                req.setAttribute("batch", batch);
                req.getRequestDispatcher("/WEB-INF/jsp/batch-form.jsp").forward(req, res);
                break;
            }

            default:
                res.sendRedirect("index.html");
        }
    }

    // ── Handle POST requests (add / update) ──────────────────────────────────
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        if (action == null) action = "add";

        switch (action) {

            case "add": {
                Batch batch = new Batch();
                batch.setBatchName(req.getParameter("batchName"));
                batch.setTiming(req.getParameter("timing"));
                batch.setCapacity(Integer.parseInt(req.getParameter("capacity")));

                boolean added = batchDAO.addBatch(batch);
                req.setAttribute("message", added ? "Batch added successfully!" : "Failed to add batch.");
                req.setAttribute("batches", batchDAO.getAllBatches());
                req.getRequestDispatcher("/WEB-INF/jsp/batch-list.jsp").forward(req, res);
                break;
            }

            case "update": {
                Batch batch = new Batch();
                batch.setBid(Integer.parseInt(req.getParameter("bid")));
                batch.setBatchName(req.getParameter("batchName"));
                batch.setTiming(req.getParameter("timing"));
                batch.setCapacity(Integer.parseInt(req.getParameter("capacity")));

                boolean updated = batchDAO.updateBatch(batch);
                req.setAttribute("message", updated ? "Batch updated successfully!" : "Update failed.");
                req.setAttribute("batches", batchDAO.getAllBatches());
                req.getRequestDispatcher("/WEB-INF/jsp/batch-list.jsp").forward(req, res);
                break;
            }

            default:
                res.sendRedirect("index.html");
        }
    }
}