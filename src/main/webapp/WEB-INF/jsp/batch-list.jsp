<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.zumba.model.Batch, java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Batches</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 30px; background: #f0f4f8; }
        h2 { color: #0f3460; }
        .msg { background: #d4edda; color: #155724; padding: 10px; border-radius: 6px; margin-bottom: 16px; }
        table { width: 100%; border-collapse: collapse; background: #fff; border-radius: 10px; overflow: hidden; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        th { background: #0f3460; color: #fff; padding: 12px 16px; text-align: left; }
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
    <h2>All Batches</h2>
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
            <th>Batch ID</th><th>Batch Name</th><th>Timing</th><th>Capacity</th><th>Actions</th>
        </tr>
    </thead>
    <tbody>
    <%
        List<Batch> batches = (List<Batch>) request.getAttribute("batches");
        if (batches != null && !batches.isEmpty()) {
            for (Batch b : batches) {
    %>
        <tr>
            <td><%= b.getBid() %></td>
            <td><%= b.getBatchName() %></td>
            <td><%= b.getTiming() %></td>
            <td><%= b.getCapacity() %></td>
            <td>
                <a class="edit"   href="BatchController?action=edit&bid=<%= b.getBid() %>">Edit</a>
                <a class="delete" href="BatchController?action=delete&bid=<%= b.getBid() %>"
                   onclick="return confirm('Delete this batch?')">Delete</a>
            </td>
        </tr>
    <% } } else { %>
        <tr><td colspan="5" style="text-align:center;padding:20px;color:#999;">No batches found. <a href="add-batch.html">Add one!</a></td></tr>
    <% } %>
    </tbody>
</table>
<br>
<a href="add-batch.html" style="color:#0f3460;font-weight:bold;">+ Add New Batch</a>
</body>
</html>