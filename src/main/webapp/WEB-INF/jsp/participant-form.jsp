<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.zumba.model.Participant, com.zumba.model.Batch, java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Participant</title>
    <style>
        body { font-family: Arial, sans-serif; background: #e94560; display: flex; justify-content: center; align-items: center; min-height: 100vh; }
        .card { background: #fff; padding: 40px; border-radius: 16px; width: 420px; }
        h2 { color: #e94560; margin-bottom: 20px; }
        label { display: block; font-size: 0.85rem; color: #555; margin-bottom: 4px; font-weight: bold; }
        input, select { width: 100%; padding: 10px; border: 2px solid #ddd; border-radius: 8px; margin-bottom: 16px; font-size: 0.95rem; box-sizing: border-box; }
        button { width: 100%; padding: 12px; background: #e94560; color: #fff; border: none; border-radius: 8px; font-size: 1rem; cursor: pointer; }
        a { display: block; text-align: center; margin-top: 12px; color: #e94560; }
    </style>
</head>
<body>
<%
    Participant p = (Participant) request.getAttribute("participant");
    List<Batch> batches = (List<Batch>) request.getAttribute("batches");
%>
<div class="card">
    <h2>Edit Participant</h2>
    <form action="ParticipantController" method="post">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="pid" value="<%= p.getPid() %>">

        <label>Full Name</label>
        <input type="text" name="name" value="<%= p.getName() %>" required>

        <label>Phone</label>
        <input type="tel" name="phone" value="<%= p.getPhone() %>" required>

        <label>Email</label>
        <input type="email" name="email" value="<%= p.getEmail() %>" required>

        <label>Assign to Batch</label>
        <select name="bid" required>
            <% if (batches != null) { for (Batch b : batches) { %>
                <option value="<%= b.getBid() %>" <%= b.getBid() == p.getBid() ? "selected" : "" %>>
                    <%= b.getBatchName() %> - <%= b.getTiming() %>
                </option>
            <% } } %>
        </select>

        <button type="submit">Update Participant</button>
    </form>
    <a href="ParticipantController?action=list">Back to Participants</a>
</div>
</body>
</html>