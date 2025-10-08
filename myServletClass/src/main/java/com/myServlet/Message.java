package com.myServlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;



@WebServlet("/Message")
public class Message extends HttpServlet{
	
	public void service(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException{
//		int n1 = Integer.parseInt(req.getParameter("number"));
//		int n2 = Integer.parseInt(req.getParameter("number2"));
		
		// RequestDispatcher 
//		req.setAttribute("k", n1);
//		req.setAttribute("i", n2);
//		RequestDispatcher rd = req.getRequestDispatcher("Add");
//		rd.include(req, res);
		
//		Redirect URL Rewriting
//		res.sendRedirect("Add?k="+n1+"&i="+n2);
		
		
		// Cookies Concept 
		
	/*	String n = req.getParameter("name"); // Get and store the value from user/view
		PrintWriter out = res.getWriter(); // TO show output to the user
		boolean userVisit = false; // to check whether it is first or second or more time, if first then false or else it will become true 
		
		Cookie[] cookies = req.getCookies(); // if cookies is coming with req then it will store in array of cookies
		if(cookies != null) { // if cookies are coming with response i.e., it is old user then it execute block of code
			for(int i = 0; i < cookies.length; i++) {
				Cookie c = cookies[i];
				String name = c.getName();
				String val = c.getValue();
				if(name.equals("k") && val.equals("123")){
					out.print("Welcome Back "+ n);
					userVisit = true;
					break;
				}
			}
		}
		
		if(userVisit == false) {  // new user
			Cookie c1 = new Cookie("k", "123");
			res.addCookie(c1);
			out.print("Welcome "+ n);
		}
		
		*/
		
		
		//HttpSession
		
		int n = Integer.parseInt(req.getParameter("number"));
		PrintWriter out = res.getWriter();
		HttpSession session = req.getSession();
		session.setAttribute("k", n);
		res.sendRedirect("Add");
		
		
		}
		
	}


