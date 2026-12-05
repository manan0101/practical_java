<%@ page import="java.sql.*,com.jm.DB" %>
<%!
String safe(String s) {
    return s == null ? "" : s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
}
%>
<h2>Student Records</h2>
<table border="1">
<tr><th>ID</th><th>Name</th><th>City</th><th>Phone</th><th>Salary</th><th>Date</th><th>Gender</th><th>Hobby</th></tr>
<%
String id = request.getParameter("id");
String sql = id == null ? "SELECT * FROM student" : "SELECT * FROM student WHERE id=?";
try (Connection con = DB.connect(); PreparedStatement ps = con.prepareStatement(sql)) {
    if (id != null) ps.setInt(1, Integer.parseInt(id));
    try (ResultSet rs = ps.executeQuery()) {
        boolean found = false;
        String[] cols = {"id","name","city","phonenumber","salary","date","gender","hobby"};
        while (rs.next()) {
            found = true;
            out.print("<tr>");
            for (String col : cols) out.print("<td>" + safe(rs.getString(col)) + "</td>");
            out.print("</tr>");
        }
        if (!found) out.print("<tr><td colspan='8'>Student not found!</td></tr>");
    }
} catch (Exception e) {
    e.printStackTrace();
    out.print("<tr><td colspan='8'>Something went wrong!</td></tr>");
}
%>
</table>
<a href="index.html">Back</a>
