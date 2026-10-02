package com.example;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
public class LoginServlet extends HttpServlet{
    protected void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException,ServletException{
        response.setContentType("text/html");
        PrintWriter out=response.getWriter();
        String username=request.getParameter("username");
        String password=request.getParameter("passsword");
        if("admin".equals(username)&&"123".equals(password)){
            out.println("<h2>LOGIN SUCCESSFULL</h2>");
            out.println("<p>Welcome "+username +" !</p>");
        }
        else{
            out.println("<h3 style='colour:red;'>INVALID USERNAME OR PASSWORD</h3>");
            out.println("<a href='index.html'>Try Again</a>");
        }
        out.close();
    }
}