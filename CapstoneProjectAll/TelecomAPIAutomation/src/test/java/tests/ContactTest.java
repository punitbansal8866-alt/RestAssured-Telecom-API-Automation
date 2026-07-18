package tests;

import static io.restassured.RestAssured.given;
import tests.UserTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payload.ContactPayload;
import utils.ContactManager;
import utils.TokenManager;

public class ContactTest extends BaseTest {
	@Test
	public void addContact(){      
		
		ContactPayload contact = new ContactPayload();

        contact.setFirstName("Rahul");
        contact.setLastName("Sharma");
        contact.setBirthdate("1998-01-15");
        contact.setEmail("rahul123@gmail.com");
        contact.setPhone("9876543210");
        contact.setStreet1("Sector 62");
        contact.setStreet2("Near Metro");
        contact.setCity("Noida");
        contact.setStateProvince("Uttar Pradesh");
        contact.setPostalCode("201301");
        contact.setCountry("India");

        Response response = given()

                .header("Authorization", "Bearer " + TokenManager.token)
                .contentType(ContentType.JSON)
                .body(contact)

                .when()

                .post("/contacts")

                .then()

                .extract().response();

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 201);

        ContactManager.contactId = response.jsonPath().getString("_id");

        System.out.println("Contact ID = " + ContactManager.contactId);

    }
	@Test(dependsOnMethods = "addContact")
	public void getContactList() {

	    Response response = given()

	            .header("Authorization", "Bearer " + TokenManager.token)

	            .when()

	            .get("/contacts")

	            .then()

	            .extract().response();

	    System.out.println(response.asPrettyString());

	    Assert.assertEquals(response.getStatusCode(), 200);

	}
	@Test(dependsOnMethods = "getContactList")
	public void getContact() {

	    Response response = given()

	            .header("Authorization", "Bearer " + TokenManager.token)

	            .pathParam("id", ContactManager.contactId)

	            .when()

	            .get("/contacts/{id}")

	            .then()

	            .extract().response();

	    System.out.println(response.asPrettyString());

	    Assert.assertEquals(response.getStatusCode(), 200);

	}
	@Test(dependsOnMethods = "getContact")
	public void updateContact() {

	    ContactPayload contact = new ContactPayload();

	    contact.setFirstName("Rahul Updated");
	    contact.setLastName("Sharma");
	    contact.setBirthdate("1998-01-15");
	    contact.setEmail("rahulupdated@gmail.com");
	    contact.setPhone("9999999999");
	    contact.setStreet1("Sector 18");
	    contact.setStreet2("Near Metro Station");
	    contact.setCity("Noida");
	    contact.setStateProvince("Uttar Pradesh");
	    contact.setPostalCode("201301");
	    contact.setCountry("India");

	    Response response = given()

	            .header("Authorization", "Bearer " + TokenManager.token)
	            .contentType(ContentType.JSON)
	            .pathParam("id", ContactManager.contactId)
	            .body(contact)

	            .when()

	            .put("/contacts/{id}")

	            .then()

	            .extract().response();

	    System.out.println(response.asPrettyString());

	    Assert.assertEquals(response.getStatusCode(), 200);

	}@Test(dependsOnMethods = "updateContact")
	public void partialUpdateContact() {

	    String requestBody = "{\n" +
	            "  \"city\": \"Ghaziabad\",\n" +
	            "  \"phone\": \"8888888888\"\n" +
	            "}";

	    Response response = given()

	            .header("Authorization", "Bearer " + TokenManager.token)
	            .contentType(ContentType.JSON)
	            .pathParam("id", ContactManager.contactId)
	            .body(requestBody)

	            .when()

	            .patch("/contacts/{id}")

	            .then()

	            .extract().response();

	    System.out.println(response.asPrettyString());

	    Assert.assertEquals(response.getStatusCode(), 200);

	}
	@Test(dependsOnMethods = "partialUpdateContact")
	public void logoutUser() {

	    Response response = given()

	            .header("Authorization", "Bearer " + TokenManager.token)

	            .when()

	            .post("/users/logout")

	            .then()

	            .extract().response();

	    System.out.println(response.asPrettyString());

	    Assert.assertEquals(response.getStatusCode(), 200);
	}
	

}