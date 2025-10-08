package com.myProject.SBWebProject;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
	
	@ModelAttribute("course")
	public String courseName() {
		return "Java";
	}

	@RequestMapping("/")
	public String home() {
		System.out.println("Home method called....");
		return "index";
	}
	
	@RequestMapping("add")
	
	//Using ModelAndView Together
	public ModelAndView add(@RequestParam("num1") int num1,@RequestParam("num2") int num2, ModelAndView mv){
		int result = num1 + num2 + 1  ;
		mv.addObject("result", result);
		mv.setViewName("result");
		return mv;
	}
		
		@RequestMapping("addStudent")
		//Using ModelAttribute
		
		public String addStudent(@ModelAttribute("std") Student student){ //If we have diiferent name for student in jsp file then use @ModelAttribute,
			System.out.println(student);
			return "result";
		}
		
		
		//Using ModelAndView Together
//		public ModelAndView addStudent(@RequestParam("aid") int aid,@RequestParam("aname") String aname, ModelAndView mv){
//			Student s = new Student();
//			s.setId(aid);
//			s.setName(aname);
//			
//			mv.addObject("student", s);
//			mv.setViewName("result");
//			return mv;
//		}
	
	
	
	//Using Model and View Separately, use prefix and suffix in the application.properties file for view.
//public String add(@RequestParam("num1") int num1,@RequestParam("num2") int num2, Model model){
//		int result = num1 + num2 + 1  ;
//		model.addAttribute("result", result);
//		return "result";
		
	
		//Using https'
//	public String add(HttpServletRequest req, HttpSession session){
//		
//		int num1 = Integer.parseInt(req.getParameter("num1"));
//		int num2 = Integer.parseInt(req.getParameter("num2"));
//		int result = num1 + num2 ;
//		session.setAttribute("result", result);
//		return "result.jsp";
}
