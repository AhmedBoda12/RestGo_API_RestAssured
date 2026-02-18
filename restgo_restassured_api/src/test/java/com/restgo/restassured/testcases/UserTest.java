package com.restgo.restassured.testcases;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.restgo.restassured.api.UserAPI;
import com.restgo.restassured.data.ErrorMessage;
import com.restgo.restassured.datagenerator.UserFaker;
import com.restgo.restassured.models.ErrorMessagePojo;
import com.restgo.restassured.models.UserPojo;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;

import io.restassured.response.Response;

public class UserTest {

    // create user happy path
    @Test(description = "Create user with valid data")
    public void createUserHappyPath_TC01() {
        UserPojo user = UserFaker.generateUser();

        Response response = UserAPI.createUser(user);
        UserPojo createdUser = response.as(UserPojo.class);

        assertThat(response.statusCode(), equalTo(201));
        assertThat(createdUser.getId(), not(equalTo(null)));
        assertThat(createdUser.getName(), equalTo(user.getName()));
        assertThat(createdUser.getEmail(), equalTo(user.getEmail()));
        assertThat(createdUser.getGender(), equalTo(user.getGender()));
        assertThat(createdUser.getStatus(), equalTo(user.getStatus()));

    }

    // create user blank name
    @Test(description = "Create user with blank name")
    public void createUserBlankName_TC02() {
        UserPojo user = UserFaker.generateUser();
        user.setName("");

        Response response = UserAPI.createUser(user);
        ObjectMapper objectMapper = new ObjectMapper();

        ErrorMessagePojo errorMessagePojo = objectMapper.convertValue(response.path("[0]"), ErrorMessagePojo.class);

        assertThat(response.statusCode(), equalTo(422));
        assertThat(errorMessagePojo.getField(), equalTo(ErrorMessage.NAME));
        assertThat(errorMessagePojo.getMessage(), equalTo(ErrorMessage.NAME_CANNOT_BE_BLANK));

    }

    // create user with null name
    @Test(description = "Create user with null name")
    public void createUserNullName_TC03() {
        UserPojo user = UserFaker.generateUser();
        user.setName(null);

        Response response = UserAPI.createUser(user);
        ObjectMapper objectMapper = new ObjectMapper();

        ErrorMessagePojo errorMessagePojo = objectMapper.convertValue(response.path("[0]"), ErrorMessagePojo.class);

        assertThat(response.statusCode(), equalTo(422));
        assertThat(errorMessagePojo.getField(), equalTo(ErrorMessage.NAME));
        assertThat(errorMessagePojo.getMessage(), equalTo(ErrorMessage.NAME_CANNOT_BE_BLANK));

    }

    // create user number name
    @Test(description = "Create user with number name")
    public void createUserNumberName_TC04() {
        UserPojo user = UserFaker.generateUser();
        user.setName("123456");

        Response response = UserAPI.createUser(user);
        ObjectMapper objectMapper = new ObjectMapper();

        ErrorMessagePojo errorMessagePojo = objectMapper.convertValue(response.path("[0]"), ErrorMessagePojo.class);

        assertThat(response.statusCode(), equalTo(422));
        assertThat(errorMessagePojo.getField(), equalTo(ErrorMessage.NAME));
        assertThat(errorMessagePojo.getMessage(), equalTo(ErrorMessage.NAME_CANNOT_BE_NUMBER));

    }

    // create user special character name
    @Test(description = "Create user with special character name")
    public void createUserSpecialCharacterName_TC05() {
        UserPojo user = UserFaker.generateUser();
        user.setName("!@#$%^&*()");

        Response response = UserAPI.createUser(user);
        ObjectMapper objectMapper = new ObjectMapper();

        ErrorMessagePojo errorMessagePojo = objectMapper.convertValue(response.path("[0]"), ErrorMessagePojo.class);

        assertThat(response.statusCode(), equalTo(422));
        assertThat(errorMessagePojo.getField(), equalTo(ErrorMessage.NAME));
        assertThat(errorMessagePojo.getMessage(), equalTo(ErrorMessage.NAME_CANNOT_BE_SPECIAL_CHARACTERS));

    }

    // create user blank email
    @Test(description = "Create user with blank email")
    public void createUserBlankEmail_TC06() {
        UserPojo user = UserFaker.generateUser();
        user.setEmail("");

        Response response = UserAPI.createUser(user);
        ObjectMapper objectMapper = new ObjectMapper();

        ErrorMessagePojo errorMessagePojo = objectMapper.convertValue(response.path("[0]"), ErrorMessagePojo.class);

        assertThat(response.statusCode(), equalTo(422));
        assertThat(errorMessagePojo.getField(), equalTo(ErrorMessage.EMAIL));
        assertThat(errorMessagePojo.getMessage(), equalTo(ErrorMessage.EMAIL_CANNOT_BE_BLANK));

    }

    // create user invalid email without @
    @Test(description = "Create user with invalid email without @")
    public void createUserInvalidEmailWithoutAt_TC07() {
        UserPojo user = UserFaker.generateUser();
        user.setEmail("invalidemail.com");

        Response response = UserAPI.createUser(user);
        ObjectMapper objectMapper = new ObjectMapper();

        ErrorMessagePojo errorMessagePojo = objectMapper.convertValue(response.path("[0]"), ErrorMessagePojo.class);

        assertThat(response.statusCode(), equalTo(422));
        assertThat(errorMessagePojo.getField(), equalTo(ErrorMessage.EMAIL));
        assertThat(errorMessagePojo.getMessage(), equalTo(ErrorMessage.EMAIL_INVALID));

    }

    // create user invalid email without domain
    @Test(description = "Create user with invalid email without domain")
    public void createUserInvalidEmailWithoutDomain_TC08() {
        UserPojo user = UserFaker.generateUser();
        user.setEmail("invalidemail@");

        Response response = UserAPI.createUser(user);
        ObjectMapper objectMapper = new ObjectMapper();

        ErrorMessagePojo errorMessagePojo = objectMapper.convertValue(response.path("[0]"), ErrorMessagePojo.class);

        assertThat(response.statusCode(), equalTo(422));
        assertThat(errorMessagePojo.getField(), equalTo(ErrorMessage.EMAIL));
        assertThat(errorMessagePojo.getMessage(), equalTo(ErrorMessage.EMAIL_INVALID));

    }

    // create user invalid email start with numbers
    @Test(description = "Create user with invalid email start with numbers")
    public void createUserInvalidEmailStartWithNumbers_TC09() {
        UserPojo user = UserFaker.generateUser();
        user.setEmail("123" + user.getEmail());

        Response response = UserAPI.createUser(user);
        ObjectMapper objectMapper = new ObjectMapper();

        ErrorMessagePojo errorMessagePojo = objectMapper.convertValue(response.path("[0]"), ErrorMessagePojo.class);

        assertThat(response.statusCode(), equalTo(422));
        assertThat(errorMessagePojo.getField(), equalTo(ErrorMessage.EMAIL));
        assertThat(errorMessagePojo.getMessage(), equalTo(ErrorMessage.EMAIL_INVALID));

    }

    // create user invalid email start with special character
    @Test(description = "Create user with invalid email start with special character")
    public void createUserInvalidEmailStartWithSpecialCharacter_TC10() {
        UserPojo user = UserFaker.generateUser();
        user.setEmail("!$%" + user.getEmail());

        Response response = UserAPI.createUser(user);
        ObjectMapper objectMapper = new ObjectMapper();

        ErrorMessagePojo errorMessagePojo = objectMapper.convertValue(response.path("[0]"), ErrorMessagePojo.class);

        assertThat(response.statusCode(), equalTo(422));
        assertThat(errorMessagePojo.getField(), equalTo(ErrorMessage.EMAIL));
        assertThat(errorMessagePojo.getMessage(), equalTo(ErrorMessage.EMAIL_INVALID));

    }

    // create user with email already exists
    @Test(description = "Create user with email already exists")
    public void createUserEmailAlreadyExists_TC11() {
        UserPojo user = UserFaker.generateUser();

        Response response1 = UserAPI.createUser(user);
        assertThat(response1.statusCode(), equalTo(201));

        // Create user second time with same email
        Response response2 = UserAPI.createUser(user);
        ObjectMapper objectMapper = new ObjectMapper();

        ErrorMessagePojo errorMessagePojo = objectMapper.convertValue(response2.path("[0]"), ErrorMessagePojo.class);

        assertThat(response2.statusCode(), equalTo(422));
        assertThat(errorMessagePojo.getField(), equalTo(ErrorMessage.EMAIL));
        assertThat(errorMessagePojo.getMessage(), equalTo(ErrorMessage.EMAIL_ALREADY_EXISTS));

    }

    // create user blank geneder
    @Test(description = "Create user with blank gender")
    public void createUserBlankGender_TC12() {
        UserPojo user = UserFaker.generateUser();
        user.setGender("");

        Response response = UserAPI.createUser(user);
        ObjectMapper objectMapper = new ObjectMapper();

        ErrorMessagePojo errorMessagePojo = objectMapper.convertValue(response.path("[0]"), ErrorMessagePojo.class);

        assertThat(response.statusCode(), equalTo(422));
        assertThat(errorMessagePojo.getField(), equalTo(ErrorMessage.GENDER));
        assertThat(errorMessagePojo.getMessage(), equalTo(ErrorMessage.GENDER_ERROR));

    }

    // create user invalid geneder
    @Test(description = "Create user with invalid geneder")
    public void createUserInvalidGender_TC13() {
        UserPojo user = UserFaker.generateUser();
        user.setGender("invalidgender");

        Response response = UserAPI.createUser(user);
        ObjectMapper objectMapper = new ObjectMapper();

        ErrorMessagePojo errorMessagePojo = objectMapper.convertValue(response.path("[0]"), ErrorMessagePojo.class);

        assertThat(response.statusCode(), equalTo(422));
        assertThat(errorMessagePojo.getField(), equalTo(ErrorMessage.GENDER));
        assertThat(errorMessagePojo.getMessage(), equalTo(ErrorMessage.GENDER_ERROR));

    }

    // create user blank status
    @Test(description = "Create user with blank status")
    public void createUserBlankStatus_TC14() {
        UserPojo user = UserFaker.generateUser();
        user.setStatus("");

        Response response = UserAPI.createUser(user);
        ObjectMapper objectMapper = new ObjectMapper();

        ErrorMessagePojo errorMessagePojo = objectMapper.convertValue(response.path("[0]"), ErrorMessagePojo.class);

        assertThat(response.statusCode(), equalTo(422));
        assertThat(errorMessagePojo.getField(), equalTo(ErrorMessage.STATUS));
        assertThat(errorMessagePojo.getMessage(), equalTo(ErrorMessage.STATUS_CANNOT_BE_BLANK));

    }

    // create user invalid status
    @Test(description = "Create user with invalid status")
    public void createUserInvalidStatus_TC15() {
        UserPojo user = UserFaker.generateUser();
        user.setStatus("invalidstatus");

        Response response = UserAPI.createUser(user);
        ObjectMapper objectMapper = new ObjectMapper();

        ErrorMessagePojo errorMessagePojo = objectMapper.convertValue(response.path("[0]"), ErrorMessagePojo.class);

        assertThat(response.statusCode(), equalTo(422));
        assertThat(errorMessagePojo.getField(), equalTo(ErrorMessage.STATUS));
        assertThat(errorMessagePojo.getMessage(), equalTo(ErrorMessage.STATUS_CANNOT_BE_BLANK));
    }

    // delete user happy path
    @Test(description = "Delete user with valid id")
    public void deleteUserHappyPath_TC16() {
        UserPojo user = UserFaker.generateUser();

        // Create user
        Response createResponse = UserAPI.createUser(user);
        assertThat(createResponse.statusCode(), equalTo(201));
        int userId = createResponse.as(UserPojo.class).getId();

        // Delete user
        Response deleteResponse = UserAPI.deleteUser(userId);
        assertThat(deleteResponse.statusCode(), equalTo(204));

        // Verify user is deleted
        Response getResponse = UserAPI.getUserById(userId);
        assertThat(getResponse.statusCode(), equalTo(404));

    }

    // delete user invalid id
    @Test(description = "Delete user with invalid id")
    public void deleteUserInvalidId_TC17() {
        int userId = "invalid".hashCode(); 

        // Delete user
        Response deleteResponse = UserAPI.deleteUser(userId);
        assertThat(deleteResponse.statusCode(), equalTo(404));
        assertThat(deleteResponse.path(ErrorMessage.MESSAGE), equalTo(ErrorMessage.NOT_FOUND));

    }
   
    // edit user happy path
    @Test(description = "Edit user with valid id")
    public void editUserHappyPath_TC18() {
        UserPojo user = UserFaker.generateUser();

        // Create user
        Response createResponse = UserAPI.createUser(user);
        assertThat(createResponse.statusCode(), equalTo(201));
        int userId = createResponse.as(UserPojo.class).getId();

        // Edit user
        UserPojo updatedUser = UserFaker.generateUser();
        updatedUser.setId(userId);

        Response editResponse = UserAPI.editUser(updatedUser, userId);
        UserPojo updatedRes = editResponse.as(UserPojo.class);

        assertThat(editResponse.statusCode(), equalTo(200));
        assertThat(updatedRes.getId(), equalTo(updatedUser.getId()));
        assertThat(updatedRes.getName(), equalTo(updatedUser.getName()));
        assertThat(updatedRes.getEmail(), equalTo(updatedUser.getEmail()));
        assertThat(updatedRes.getGender(), equalTo(updatedUser.getGender()));
        assertThat(updatedRes.getStatus(), equalTo(updatedUser.getStatus()));


    }

    // edit user invalid id
    @Test(description = "Edit user with invalid id")
    public void editUserInvalidId_TC19() {
        UserPojo updatedUser = UserFaker.generateUser();
        int userId = "invalid".hashCode(); // Generate an invalid user ID

        Response editResponse = UserAPI.editUser(updatedUser, userId);
        assertThat(editResponse.statusCode(), equalTo(404));
        assertThat(editResponse.path(ErrorMessage.MESSAGE), equalTo(ErrorMessage.NOT_FOUND));
    }

    // get user by id happy path
    @Test(description = "Get user by valid id")
    public void getUserByIdHappyPath_TC20() {
        UserPojo user = UserFaker.generateUser();

        // Create user
        Response createResponse = UserAPI.createUser(user);
        assertThat(createResponse.statusCode(), equalTo(201));
        int userId = createResponse.as(UserPojo.class).getId();

        // Get user by id
        Response getResponse = UserAPI.getUserById(userId);
        UserPojo retrievedUser = getResponse.as(UserPojo.class);

        assertThat(getResponse.statusCode(), equalTo(200));
        assertThat(retrievedUser.getId(), equalTo(userId));
        assertThat(retrievedUser.getName(), equalTo(user.getName()));
        assertThat(retrievedUser.getEmail(), equalTo(user.getEmail()));
        assertThat(retrievedUser.getGender(), equalTo(user.getGender()));
        assertThat(retrievedUser.getStatus(), equalTo(user.getStatus()));
    }

    // get user by id invalid id
    @Test(description = "Get user by invalid id")
    public void getUserByIdInvalidId_TC21() {
        int userId = "invalid".hashCode(); // Generate an invalid user ID

        Response getResponse = UserAPI.getUserById(userId);
        assertThat(getResponse.statusCode(), equalTo(404));
        assertThat(getResponse.path(ErrorMessage.MESSAGE), equalTo(ErrorMessage.NOT_FOUND));
    }

}
