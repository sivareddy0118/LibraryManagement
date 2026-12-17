package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/add")
public class AddBookServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        Books b = new Books();

        b.setBname(req.getParameter("bname"));
        b.setAuthor(req.getParameter("author"));
        b.setBtype(req.getParameter("btype"));
        b.setPrice(Float.parseFloat(req.getParameter("price")));
        Session ss = HIbernateUtil.getSessionFactory().openSession();
        Transaction trn = ss.beginTransaction();
        ss.persist(b);
        trn.commit();
        ss.close();

        out.println("<h2>Book Added Successfully</h2>");
        out.println("<br>");
        out.println("<a href='index.html' " + "style='background:blue;" + "color:white;" + "padding:10px 20px;" + "border-radius:5px;" + "text-decoration:none;'>" + "Go To Home" + "</a>");
    }
}
