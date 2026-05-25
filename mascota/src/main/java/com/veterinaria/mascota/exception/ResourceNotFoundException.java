package com.veterinaria.mascota.exception;

public class ResourceNotFoundException extends  RuntimeException{
    public  ResourceNotFoundException(String message) {
        super(message);
    }
}
