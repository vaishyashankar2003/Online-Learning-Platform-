package com.onlinelearning.Delivery;

import org.springframework.stereotype.Component;


@Component("onlineDelivery")
public class OnlineDelivery implements DeliveryMode {
    @Override
    public String deliver(String courseName) {
        return "Live Online";
    }
}

