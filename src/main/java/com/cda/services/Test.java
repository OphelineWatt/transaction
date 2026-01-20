package com.cda.services;

import com.cda.entities.Roles;

public class Test {
    public static void main(String[] args) {
        Roles role = new Roles();
        role.setName("Ophéline");

        String toto = role.getName();
    }
}
