package com.restgo.restassured.api;

import static io.restassured.RestAssured.given;

import com.restgo.restassured.base.Spec;
import com.restgo.restassured.data.Routes;
import com.restgo.restassured.models.UserPojo;

import io.restassured.response.Response;

public class UserAPI {

    public static Response createUser(UserPojo user) {

        return given()
                .spec(Spec.getRequestSpecification())
                .body(user)
                .when().post(Routes.USERS)
                .then().log().all().extract().response();
    }

    public static Response getUserById(int userId) {

        return given()
                .spec(Spec.getRequestSpecification())
                .when().get(Routes.USERS + "/" + userId)
                .then().log().all().extract().response();
    }

    public static Response editUser(UserPojo user, int userId) {

        return given()
                .spec(Spec.getRequestSpecification())
                .body(user)
                .when().put(Routes.USERS + "/" + userId)
                .then().log().all().extract().response();
    }

    public static Response deleteUser(int userId) {

        return given()
                .spec(Spec.getRequestSpecification())
                .when().delete(Routes.USERS + "/" + userId)
                .then().log().all().extract().response();
    }
}
