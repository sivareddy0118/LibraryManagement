package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.hibernate.Session;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/view")
public class ViewBookServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Session session =
                HIbernateUtil.getSessionFactory()
                        .openSession();

        List<Books> list =
                session.createQuery("from Books", Books.class)
                        .list();

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        out.println("<html><body>");

        out.println("<h2>Books List</h2>");

        out.println("<table border='1'>");

        out.println("<tr>");
        out.println("<th>Id</th>");
        out.println("<th>Book Name</th>");
        out.println("<th>Author</th>");
        out.println("<th>Type</th>");
        out.println("<th>Price</th>");
        out.println("</tr>");

        for(Books b : list){

            out.println("<tr>");

            out.println("<td>"+b.getId()+"</td>");
            out.println("<td>"+b.getBname()+"</td>");
            out.println("<td>"+b.getAuthor()+"</td>");
            out.println("<td>"+b.getBtype()+"</td>");
            out.println("<td>"+b.getPrice()+"</td>");
            out.println("</tr>");
        }

        out.println("</table>");
        out.println("<br>");
        out.println("<br>");
        out.println("<a href='index.html' " + "style='background:green;" + "color:white;" + "padding:10px 20px;" + "border-radius:5px;" + "text-decoration:none;'>" + "Go To Home" + "</a>");
        out.println("</body></html>");
        session.close();

    }
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        doGet(req, resp);
    }
}
