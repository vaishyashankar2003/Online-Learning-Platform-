package com.onlinelearning;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.onlinelearning.Config.AppConfig;
import com.onlinelearning.Controller.LearningController;

public class MainApp {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        LearningController controller = context.getBean(LearningController.class);

        System.out.println("Online Learning Platform ");
        controller.enrollJavaCourse();
        controller.enrollPythonCourse();
        controller.enrollDataScienceCourse();
    }
}
