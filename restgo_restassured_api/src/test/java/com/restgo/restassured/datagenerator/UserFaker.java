package com.restgo.restassured.datagenerator;

import com.github.javafaker.Faker;
import com.restgo.restassured.models.UserPojo;

public class UserFaker {

    static Faker faker = new Faker();

    public static UserPojo generateUser() {

        return new UserPojo(
                faker.name().fullName(),
                faker.internet().emailAddress(),
                faker.demographic().sex().toLowerCase(),
                "active");

    }
}
