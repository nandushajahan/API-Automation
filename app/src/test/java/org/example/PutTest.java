package org.example;

import org.example.models.Post;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import io.restassured.http.ContentType;

public class PutTest extends BaseTest{

@Test
public void putPOJOTest(){

Post updatedPost = new Post(1, "Updated Title", "Updated Body");

Response response = RestAssured.given()
.contentType(ContentType.JSON) //→ tells the server you are sending JSON
.pathParam("id", 1) //→ fills {id} with 1
.body(updatedPost) //→ passes your Java object (Jackson converts it to JSON!)
.log().body() //(optional, right before .when()) //→ prints the generated JSON in your console so you can see Jackson at work!
.when().put("/posts/{id}"); //→ sends the PUT request and returns a Response

Assert.assertEquals(response.getStatusCode(), 200);
Post responsePost = response.as(Post.class);
Assert.assertEquals(responsePost.getTitle(), "Updated Title");
Assert.assertEquals(responsePost.getBody(), "Updated Body");


}
}
