package com.spring.simspring.config;

import com.spring.simspring.beans.Car;
import com.spring.simspring.beans.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public User user(){
        return new User("ABC","abc");
    }

    @Bean
    public Car car(){
        return new Car("BMW","Sports","black");
    }
}
