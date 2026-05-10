<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.zumba.model.Participant, com.zumba.model.Batch, java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Participants</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 30px; background: #f0f4f8; }
        h2 { color: #e94560; }
        .msg { background: #d4edda; color: #155724; padding: 10px; border-radius: 6px; margin-bottom: 16px; }
        table { width: 100%; border-collapse: collapse; background: #fff; border-radius: 10px; overflow: hidden; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        th { background: #e94560; color: #fff; padding: 12px 16px; text-align: left; }
        td { padding: 12px 16px; border-bottom: 1px solid #e9ecef; }
        tr:last-child td { border-bottom: none; }
        a.edit   { background: #fff3cd; color: #856404; padding: 5px 12px; border-radius: 5px; text-decoration: none; margin-right: 6px; }
        a.delete { background: #f8d7da; color: #721c24; padding: 5px 12px; border-radius: 5px; text-decoration: none; }
        .top { display: flex; justify-content: space-between; margin-bottom: 20px; }
        a.btn { background: #0f3460; color: #fff; padding: 10px 18px; border-radius: 8px; text-decoration: none; }
    </style>
</head>
<body>
<div class="top">
    <h2>All Participants</h2>
    <a class="btn" href="index.html">Home</a>
</div>

<%
    String message = (String) request.getAttribute("message");
    if (message != null) {
%>
    <div class="msg"><%= message %></div>
<% } %>

<table>
    <thead>
        <tr>
            <th>PID</th><th>Name</th><th>Phone</th><th>Email</th><th>Batch ID</th><th>Actions</th>
        </tr>
    </thead>
    <tbody>
    <%
        List<Participant> participants = (List<Participant>) request.getAttribute("participants");
        if (participants != null && !participants.isEmpty()) {
            for (Participant p : participants) {
    %>
        <tr>
            <td><%= p.getPid() %></td>
            <td><%= p.getName() %></td>
            <td><%= p.getPhone() %></td>
            <td><%= p.getEmail() %></td>
            <td><%= p.getBid() %></td>
            <td>
                <a class="edit"   href="ParticipantController?action=edit&pid=<%= p.getPid() %>">Edit</a>
                <a class="delete" href="ParticipantController?action=delete&pid=<%= p.getPid() %>"
                   onclick="return confirm('Remove this participant?')">Remove</a>
            </td>
        </tr>
    <% } } else { %>
        <tr><td colspan="6" style="text-align:center;padding:20px;color:#999;">No participants found. <a href="add-participant.html">Enroll one!</a></td></tr>
    <% } %>
    </tbody>
</table>
<br>
<a href="add-participant.html" style="color:#e94560;font-weight:bold;">+ Enroll New Participant</a>
</body>
</html>