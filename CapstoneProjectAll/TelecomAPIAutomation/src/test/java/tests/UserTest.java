package tests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payload.LoginPayload;
import payload.UserPayload;
import utils.TokenManager;
import utils.UserManager;

public class UserTest extends BaseTest {

    @Test
    public void addUser() {

    	UserPayload user = new UserPayload();

    	user.setFirstName("Punit");
    	user.setLastName("Bansal");
    	String email = "punit" + System.currentTimeMillis() + "@gmail.com";

    	user.setEmail(email);
    	user.setPassword("MyPassword123");

    	UserManager.email = email;
    	UserManager.password = "MyPassword123";

        Response response = given()

                .contentType(ContentType.JSON)

                .body(user)
                .when()

                .post("/users")

                .then()

                .extract().response();

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 201);

        TokenManager.token = response.jsonPath().getString("token");

        System.out.println("Token = " + TokenManager.token);

    }
    @Test(dependsOnMethods = "addUser")
    public void getUserProfile() {

        Response response = given()

                .header("Authorization", "Bearer " + TokenManager.token)

                .when()

                .get("/users/me")

                .then()

                .extract().response();

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);

    }
    @Test(dependsOnMethods = "getUserProfile")
    public void updateUser() {

        UserPayload user = new UserPayload();

        user.setFirstName("Punit");
        user.setLastName("Bansal");
        String updatedEmail = "punit" + System.currentTimeMillis() + "@gmail.com";

        user.setEmail(updatedEmail);
        user.setPassword("MyNewPassword123");

        UserManager.email = updatedEmail;
        UserManager.password = "MyNewPassword123";
        Response response = given()

                .header("Authorization", "Bearer " + TokenManager.token)
                .contentType(ContentType.JSON)
                .body(user)

                .when()

                .patch("/users/me")

                .then()

                .extract().response();

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);

    }
    @Test(dependsOnMethods = "updateUser")
    public void loginUser() {

        LoginPayload login = new LoginPayload();

        login.setEmail(UserManager.email);
        login.setPassword(UserManager.password);

        Response response = given()

                .contentType(ContentType.JSON)
                .body(login)

                .when()

                .post("/users/login")

                .then()

                .extract().response();

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);

        TokenManager.token = response.jsonPath().getString("token");

        System.out.println("New Token = " + TokenManager.token);
    }
   

    
}