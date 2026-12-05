package com.jm;
import java.io.*;
import java.sql.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/Student")
public class Student extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        String action = req.getParameter("action");
        String sql;
        if ("insert".equals(action))
            sql = "INSERT INTO student(name,city,phonenumber,salary,date,gender,hobby,id) VALUES(?,?,?,?,?,?,?,?)";
        else if ("update".equals(action))
            sql = "UPDATE student SET name=?,city=?,phonenumber=?,salary=?,date=?,gender=?,hobby=? WHERE id=?";
        else if ("delete".equals(action))
            sql = "DELETE FROM student WHERE id=?";
        else {
            res.sendError(400);
            return;
        }
        try (Connection con = DB.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            int id = Integer.parseInt(req.getParameter("id"));
            if ("delete".equals(action)) {
                ps.setInt(1, id);
            } else {
                String[] hobbies = req.getParameterValues("hobby");
                ps.setString(1, req.getParameter("name"));
                ps.setString(2, req.getParameter("city"));
                ps.setLong(3, Long.parseLong(req.getParameter("phonenumber")));
                ps.setBigDecimal(4, new java.math.BigDecimal(req.getParameter("salary")));
                ps.setDate(5, Date.valueOf(req.getParameter("date")));
                ps.setString(6, req.getParameter("gender"));
                ps.setString(7, hobbies == null ? "" : String.join(",", hobbies));
                ps.setInt(8, id);
            }
            out.println(ps.executeUpdate() > 0 ? "Operation successful!" : "Student not found!");
        } catch (Exception e) {
            e.printStackTrace();
            out.println("Something went wrong!");
        }
        out.println("<br><a href='index.html'>Back</a>");
    }
}
