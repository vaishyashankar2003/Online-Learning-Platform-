package com.onlinelearning.courses;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.onlinelearning.Delivery.DeliveryMode;

@Component("java")
public class JavaCourse implements Course {

    @Autowired
    @Qualifier("onlineDelivery")
    private DeliveryMode deliveryMode;

    @Override
    public String getCourseName() {
        return "Java Programming";
    }
   public DeliveryMode getDeliveryMode() {
	return deliveryMode;
 }
}

