package Pamula;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/Page_2")
public class Page_2 extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		String eno= request.getParameter("eno");
		String ename= request.getParameter("ename");
		String Salary= request.getParameter("Salary");
		
		out.print("<!DOCTYPE html>");
		out.print("<html>");
		out.println("<head>");
		out.println("<center>");
		out.println("<table border>");
		out.println("<tr><th>Employee number</th><td>"+eno+"</td></tr>");
		out.println("<tr><th>Employee name</th><td>"+ename+"</td></tr>");
		out.println("<tr><th>Employee Salary</th><td>"+Salary+"</td></tr>");
		out.println("</table> ");
		out.println("</center>");
		out.println("</head>");
		out.println("<body>");
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
