package ru.kudryavtseva.lr8.LR_08.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;




@Configuration
public class MvcConfig {

public void addViewControllers(ViewControllerRegistry registry){

    registry.addViewController("/").setViewName("index");
}



}
