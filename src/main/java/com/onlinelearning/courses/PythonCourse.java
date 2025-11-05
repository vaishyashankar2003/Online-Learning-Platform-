package com.onlinelearning.courses;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.onlinelearning.Delivery.DeliveryMode;

@Component("python")
public class PythonCourse implements Course {

    @Autowired
    @Qualifier("recordedDelivery")
  private DeliveryMode deliveryMode;

    @Override
    public String getCourseName() {
        return "Python for Beginners";
    }
    public DeliveryMode getDeliveryMode() {
		return deliveryMode;
	}
   
}
