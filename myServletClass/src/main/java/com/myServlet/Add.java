package com.myServlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/Add")
public class Add extends HttpServlet{
	
	public void doGet(HttpServletRequest req, HttpServletResponse res ) throws IOException {
		//RequestDispatcher Requestion and Response
//		int a =(int)req.getAttribute("k");
//		int b = (int)req.getAttribute("i");
//		PrintWriter out = res.getWriter();
//		out.print(a+ " + "+b+ " = "+ (a+b));
		
//		int a = Integer.parseInt(req.getParameter("k"));
//		int b = Integer.parseInt(req.getParameter("i"));
//		PrintWriter out = res.getWriter();
//		out.print(a+ " + "+b+ " = "+ (a+b));
		
		HttpSession session = req.getSession();
		int number = (int)session.getAttribute("k");
		int sq = number * number;
		PrintWriter out = res.getWriter();
		out.print("The square of "+number+ " = "+sq);
		
		
		
	}

}
