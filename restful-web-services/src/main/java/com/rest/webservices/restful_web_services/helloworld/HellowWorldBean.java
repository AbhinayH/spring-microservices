package com.rest.webservices.restful_web_services.helloworld;

public class HellowWorldBean {
     private String message;

    public HellowWorldBean(String helloMessage) {
        this.message=helloMessage;
    }


    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "HellowWorldBean{" +
                "message='" + message + '\'' +
                '}';
    }
}
