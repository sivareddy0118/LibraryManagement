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


@WebServlet("/update")
public class UpdateBookServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        int id = Integer.parseInt(req.getParameter("id"));
        Session session = HIbernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Books book = session.get(Books.class, id);

        if(book != null) {
            book.setBname(req.getParameter("bname"));
            book.setAuthor(req.getParameter("author"));
            book.setBtype(req.getParameter("btype"));
            book.setPrice(Float.parseFloat(req.getParameter("price")));
            session.merge(book);
            tx.commit();

            out.println("<h2>Book Updated Successfully</h2>");
            out.println("<br>");
            out.println("<a href='index.html' " + "style='background:blue;" + "color:white;" + "padding:10px 20px;" + "border-radius:5px;" + "text-decoration:none;'>" + "Go To Home" + "</a>");
        }
        else {

            out.println("<h2>Book ID Not Available</h2>");
            out.println("<br>");
            out.println("<a href='index.html' " + "style='background:blue;" + "color:white;" + "padding:10px 20px;" + "border-radius:5px;" + "text-decoration:none;'>" + "Go To Home" + "</a>");
        }
        session.close();
    }
}
