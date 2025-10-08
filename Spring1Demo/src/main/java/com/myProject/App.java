package com.myProject;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	
    	ApplicationContext context = new ClassPathXmlApplicationContext("SpringFile.xml");
    	//Object will be created in the first line if it is mentioned in <beans>
//        Alien obj = (Alien)context.getBean("alien");
    	Alien obj = context.getBean("alien", Alien.class);
//        obj.setAge(21);
        System.out.println(obj.getAge());
         obj.code();
//        
//        Alien obj1 = (Alien)context.getBean("alien");
//        System.out.println(obj1.age);
         
//         Desktop desk = context.getBean(Desktop.class);
    }
}
