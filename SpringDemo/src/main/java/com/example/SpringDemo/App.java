package com.example.SpringDemo;

import org.springframework.beans.factory.BeanFactory;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.FileSystemResource;

import com.example.SpringDemo.Alien;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
       ApplicationContext factory = new ClassPathXmlApplicationContext("spring.xml");
		Alien obj1 = (Alien) factory.getBean("alien");
		obj1.show();
		obj1.setAge(15);
		Alien obj2 = (Alien) factory.getBean("alien");
		System.out.println(obj1.getAge()+" "+obj2.getAge());
		//observe the change by removing scope in bean id from spring.xml you will get 15, 15 only
		
    }
}
