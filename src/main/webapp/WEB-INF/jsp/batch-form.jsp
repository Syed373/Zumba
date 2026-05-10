<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.zumba.model.Batch" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Batch</title>
    <style>
        body { font-family: Arial, sans-serif; background: #0f3460; display: flex; justify-content: center; align-items: center; min-height: 100vh; }
        .card { background: #fff; padding: 40px; border-radius: 16px; width: 400px; }
        h2 { color: #0f3460; margin-bottom: 20px; }
        label { display: block; font-size: 0.85rem; color: #555; margin-bottom: 4px; font-weight: bold; }
        input, select { width: 100%; padding: 10px; border: 2px solid #ddd; border-radius: 8px; margin-bottom: 16px; font-size: 0.95rem; box-sizing: border-box; }
        button { width: 100%; padding: 12px; background: #0f3460; color: #fff; border: none; border-radius: 8px; font-size: 1rem; cursor: pointer; }
        a { display: block; text-align: center; margin-top: 12px; color: #0f3460; }
    </style>
</head>
<body>
<%
    Batch batch = (Batch) request.getAttribute("batch");
%>
<div class="card">
    <h2>Edit Batch</h2>
    <form action="BatchController" method="post">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="bid" value="<%= batch.getBid() %>">

        <label>Batch Name</label>
        <input type="text" name="batchName" value="<%= batch.getBatchName() %>" required>

        <label>Timing</label>
        <select name="timing" required>
            <option value="Morning 6:00 AM" <%= batch.getTiming().equals("Morning 6:00 AM") ? "selected" : "" %>>Morning 6:00 AM</option>
            <option value="Morning 8:00 AM" <%= batch.getTiming().equals("Morning 8:00 AM") ? "selected" : "" %>>Morning 8:00 AM</option>
            <option value="Evening 5:00 PM" <%= batch.getTiming().equals("Evening 5:00 PM") ? "selected" : "" %>>Evening 5:00 PM</option>
            <option value="Evening 7:00 PM" <%= batch.getTiming().equals("Evening 7:00 PM") ? "selected" : "" %>>Evening 7:00 PM</option>
        </select>

        <label>Capacity</label>
        <input type="number" name="capacity" value="<%= batch.getCapacity() %>" min="1" required>

        <button type="submit">Update Batch</button>
    </form>
    <a href="BatchController?action=list">Back to Batches</a>
</div>
</body>
</html>