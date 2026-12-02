package org.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import io.restassured.http.ContentType;

public class FilterPostsTest extends BaseTest {
    @Test
    public void filterTest() {
        Response response = RestAssured.given()
        .queryParam("userId", 1)
        .when()
        .get("/posts");

        int firstUserId = response.jsonPath().getInt("[0].userId");
        String firstUserName = response.jsonPath().getString("[0].title");
        //System.out.println(firstUserName);
        Assert.assertEquals(firstUserId, 1);
    }
}
