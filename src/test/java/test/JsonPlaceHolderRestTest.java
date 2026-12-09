package test;

import io.restassured.response.Response;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class JsonPlaceHolderRestTest {

    @Test
    public void getCall() {

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .pathParam("id", 1)
                .when()
                .get("/posts/{id}")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("userId", equalTo(1))
                .body("title", notNullValue())
                .log().all();
    }

    @Test
    public void postCall() {

        String reqBody= "{"
                + "\"title\":\"AssignmentTest\","
                + "\"body\":\"Test RestAPI\","
                + "\"userId\":8"
                + "}";

            given()
            .baseUri("https://jsonplaceholder.typicode.com")
                    .header("Content-Type", "application/json")
                    .body(reqBody)
                    .when()
                    .post("/posts")
                    .then()
                    .statusCode(201)
                    .body("title", equalTo("AssignmentTest"))
                    .body("userId", equalTo(8))
                    .body("id", notNullValue())
                    .log().all();


    }

}
