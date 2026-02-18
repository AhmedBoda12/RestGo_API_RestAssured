package com.restgo.restassured.base;

import static io.restassured.RestAssured.given;

import com.restgo.restassured.data.Routes;

import io.restassured.specification.RequestSpecification;

public class Spec {
    public static final String TOKEN = "25275b83d16b5168f1e864da3f327138a120eb76ae3dd0d87c2ec3b80f8689d5";

    public static String getEnv() {
        String env = System.getProperty("env", "PRODUCTION");
        String baseURL;
        switch (env) {
            case "PRODUCTION":
                baseURL = Routes.BASE_URL;
                break;
            case "LOCAL":
                baseURL = "http://localhost:8080/";
                break;
            default:
                throw new RuntimeException("Environment is not supported");
        }
        return baseURL;
    }

    public static RequestSpecification getRequestSpecification() {

        return   given()
                .baseUri(getEnv())
                .auth().oauth2(TOKEN)
                .contentType("application/json")
                .log().all();

    }

}
