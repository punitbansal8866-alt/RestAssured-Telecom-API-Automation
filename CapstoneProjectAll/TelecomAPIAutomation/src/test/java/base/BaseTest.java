package base;

import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;

public class BaseTest {

    @BeforeClass
    public void setup() {

        RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";

    }

}