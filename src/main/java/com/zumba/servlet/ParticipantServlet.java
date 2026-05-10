package com.zumba.servlet;

import com.zumba.dao.BatchDAO;
import com.zumba.dao.ParticipantDAO;
import com.zumba.model.Participant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * ParticipantServlet - Controller for all /ParticipantController requests.
 *
 * HOW IT CONNECTS:
 *   HTML forms POST/GET to "/ParticipantController"
 *   → Reads form params → calls ParticipantDAO → sets attributes → forwards to JSP.
 *
 * URL Mapping: /ParticipantController
 */
@WebServlet("/ParticipantController")
public class ParticipantServlet extends HttpServlet {

    private final ParticipantDAO participantDAO = new ParticipantDAO();
    private final BatchDAO       batchDAO       = new BatchDAO();

    // ── Handle GET ───────────────────────────────────────────────────────────
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {

            case "list": {
                List<Participant> participants = participantDAO.getAllParticipants();
                req.setAttribute("participants", participants);
                req.setAttribute("batches", batchDAO.getAllBatches());
                req.getRequestDispatcher("/WEB-INF/jsp/participant-list.jsp").forward(req, res);
                break;
            }

            case "delete": {
                int pid = Integer.parseInt(req.getParameter("pid"));
                boolean deleted = participantDAO.deleteParticipant(pid);
                req.setAttribute("message", deleted ? "Participant removed." : "Delete failed.");
                req.setAttribute("participants", participantDAO.getAllParticipants());
                req.setAttribute("batches", batchDAO.getAllBatches());
                req.getRequestDispatcher("/WEB-INF/jsp/participant-list.jsp").forward(req, res);
                break;
            }

            case "edit": {
                int pid = Integer.parseInt(req.getParameter("pid"));
                Participant p = participantDAO.getParticipantById(pid);
                req.setAttribute("participant", p);
                req.setAttribute("batches", batchDAO.getAllBatches());
                req.getRequestDispatcher("/WEB-INF/jsp/participant-form.jsp").forward(req, res);
                break;
            }

            case "byBatch": {
                int bid = Integer.parseInt(req.getParameter("bid"));
                List<Participant> list = participantDAO.getParticipantsByBatch(bid);
                req.setAttribute("participants", list);
                req.setAttribute("batches", batchDAO.getAllBatches());
                req.setAttribute("selectedBid", bid);
                req.getRequestDispatcher("/WEB-INF/jsp/participant-list.jsp").forward(req, res);
                break;
            }

            default:
                res.sendRedirect("index.html");
        }
    }

    // ── Handle POST ──────────────────────────────────────────────────────────
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        if (action == null) action = "add";

        switch (action) {

            case "add": {
                Participant p = new Participant();
                p.setName(req.getParameter("name"));
                p.setPhone(req.getParameter("phone"));
                p.setEmail(req.getParameter("email"));
                p.setBid(Integer.parseInt(req.getParameter("bid")));

                boolean added = participantDAO.addParticipant(p);
                req.setAttribute("message", added ? "Participant enrolled successfully!" : "Enrollment failed.");
                req.setAttribute("participants", participantDAO.getAllParticipants());
                req.setAttribute("batches", batchDAO.getAllBatches());
                req.getRequestDispatcher("/WEB-INF/jsp/participant-list.jsp").forward(req, res);
                break;
            }

            case "update": {
                Participant p = new Participant();
                p.setPid(Integer.parseInt(req.getParameter("pid")));
                p.setName(req.getParameter("name"));
                p.setPhone(req.getParameter("phone"));
                p.setEmail(req.getParameter("email"));
                p.setBid(Integer.parseInt(req.getParameter("bid")));

                boolean updated = participantDAO.updateParticipant(p);
                req.setAttribute("message", updated ? "Participant updated!" : "Update failed.");
                req.setAttribute("participants", participantDAO.getAllParticipants());
                req.setAttribute("batches", batchDAO.getAllBatches());
                req.getRequestDispatcher("/WEB-INF/jsp/participant-list.jsp").forward(req, res);
                break;
            }

            default:
                res.sendRedirect("index.html");
        }
    }
}