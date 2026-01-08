package com.spring.simspring;

import com.spring.simspring.beans.*;
import com.spring.simspring.config.AnnotationConfig;
import com.spring.simspring.config.AppConfig;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SimSpringApplication {

    public static void main(String[] args) {
//        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

//        Sim jio = context.getBean("jio", Sim.class);
//        jio.calling();

//        Sim airtel = context.getBean("airtel", Sim.class);
//        airtel.calling();

//---------------------------------------------------------------------------------------
//        User u1 = new User("ABC","abc");
//        u1.setSim(jio);
//        System.out.println(u1);
//---------------------------------------------------------------------------------------
//        ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
//        User u1 = ctx.getBean(User.class);
//        u1.setSim(jio);
//        System.out.println(u1.toString());
//---------------------------------------------------------------------------------------
//        Car c1 = ctx.getBean(Car.class);
//        Engine e1 = context.getBean("engine", Engine.class);
//        System.out.println(e1.toString());
//        c1.setEngine(e1);
//        System.out.println(c1.toString());
//---------------------------------------------------------------------------------------
        ApplicationContext ct = new AnnotationConfigApplicationContext(AnnotationConfig.class);
        Truck t = ct.getBean(Truck.class);
        t.start();
    }
}
