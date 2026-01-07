package com.spring.simspring;

import com.spring.simspring.beans.Sim;
import com.spring.simspring.beans.User;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SimSpringApplication {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");


        Sim jio = context.getBean("jio", Sim.class);
        jio.calling();

        Sim airtel = context.getBean("airtel", Sim.class);
        airtel.calling();


        User u1 = new User("ABC","abc");
        u1.setSim(jio);
        System.out.println(u1);
    }
}
