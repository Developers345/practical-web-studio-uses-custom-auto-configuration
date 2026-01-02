package com.web.studio.application;

import com.web.studio.application.beans.PhotoEditor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class WebStudioApplication {

    public static void main(String[] args) {
       ApplicationContext context =  SpringApplication.run(WebStudioApplication.class,args);
       try
       {
           PhotoEditor pe = context.getBean("photoEditor",PhotoEditor.class);
           pe.convertImage("d:/logo.png");

       }
       finally {
           System.exit(SpringApplication.exit(context));
       }
    }

}
