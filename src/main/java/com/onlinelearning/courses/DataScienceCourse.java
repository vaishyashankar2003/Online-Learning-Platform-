package com.onlinelearning.courses;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.onlinelearning.Delivery.DeliveryMode;
@Component("dataScience")
public class DataScienceCourse implements Course {

    @Autowired
    @Qualifier("classroomDelivery")
  private DeliveryMode deliveryMode;

    @Override
    public String getCourseName() {
        return "Data Science with ML";
    }
    public DeliveryMode getDeliveryMode() {
		return deliveryMode;
	}
  
}
