package com.onlinelearning.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.onlinelearning.courses.DataScienceCourse;
import com.onlinelearning.courses.JavaCourse;
import com.onlinelearning.courses.PythonCourse;

@Component("controller")
public class LearningController {

    @Autowired
    @Qualifier("java")
    private JavaCourse javaCourse;
    
    @Autowired
    @Qualifier("python")
    private PythonCourse pythonCourse;
    
    @Autowired 
    @Qualifier("dataScience")
    private DataScienceCourse dataScienceCourse;
    
    public void enrollJavaCourse() {
        System.out.println("Enrolled in: " + javaCourse.getCourseName());
        System.out.println("Delivered via: " + javaCourse.getDeliveryMode().deliver(javaCourse.getCourseName()));
        
    }
    public void enrollPythonCourse() {
        System.out.println("Enrolled in: " + pythonCourse.getCourseName());
        System.out.println("Delivered via: " + pythonCourse.getDeliveryMode().deliver(pythonCourse.getCourseName()));
        
    }

    public void enrollDataScienceCourse() {
        System.out.println("Enrolled in: " + dataScienceCourse.getCourseName());
        System.out.println("Delivered via: " + dataScienceCourse.getDeliveryMode().deliver(dataScienceCourse.getCourseName()));
       
    }
}