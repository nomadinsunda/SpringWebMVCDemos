package com.intheeast.webmvc.dispatcherservlet.contexthierarchy;

public class GreetingService {

    private final String message;

    public GreetingService(String message) {
        this.message = message;
    }

    public String greet() {
        return message;
    }
}
