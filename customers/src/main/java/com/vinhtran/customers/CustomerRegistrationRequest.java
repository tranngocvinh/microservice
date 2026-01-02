package com.vinhtran.customers;

public record CustomerRegistrationRequest (
        String firstName,
        String lastName,
        String email
){
}
