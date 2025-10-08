package com.myProject;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.myProject.config.AppConfig;

public class AppJavaConfigEx {
	public static void main(String[] args) {
		ApplicationContext context = new  AnnotationConfigApplicationContext(AppConfig.class);
		
		
		Alien obj = context.getBean(Alien.class);
//      obj.setAge(21);
      System.out.println(obj.getAge());
       obj.code();
       
       
//		Desktop dt= context.getBean("desktop1", Desktop.class);
//		dt.compile();
//		Desktop dt1= context.getBean("desktop1", Desktop.class);
//		dt1.compile();
	}

}
