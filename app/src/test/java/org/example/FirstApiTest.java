package org.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import io.restassured.http.ContentType;

public class FirstApiTest extends BaseTest {


    @Test
    public void testGetPost() {
        Response getResponse = RestAssured.get("/posts/1");
        //System.out.println("Response :" + getResponse.asString());
        System.out.println("Status Code :" + getResponse.getStatusCode());
        Assert.assertEquals(getResponse.getStatusCode(), 200, "Failed");
    }

    @Test
    public void testCreatePost() {

        String requestBody = """
        {
          "userId": 10,
          "title": "My first POST",
          "body": "Learning API automation"
        }
        """;

        Response response = RestAssured.given()
        .contentType(ContentType.JSON)   // tells server we're sending JSON
        .body(requestBody)                // the JSON payload
        .when()
        .post("/posts");

        System.out.println("Status Code :" + response.getStatusCode());
        Assert.assertEquals(response.statusCode(),201);
        //System.out.println(response.asString());
        Assert.assertEquals(response.jsonPath().getString("title"),"My first POST");
    }

    @Test
    public void testDeletePost() {
        Response response = RestAssured.given()
        .pathParam("id", 1)
        .when()
        .delete("/posts/{id}");

        System.out.println("Status Code :" + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(),200);
    }

}
