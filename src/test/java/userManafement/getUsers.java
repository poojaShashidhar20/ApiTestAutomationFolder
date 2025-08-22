package userManafement;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.jsoup.Connection;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class getUsers
{
    @Test
    public void getUsersdata()
    {
                given().
                baseUri("https://jsonplaceholder.typicode.com").
                when().
                get("/posts/1").
                then().
                assertThat().
                statusCode(200);

    }

    @Test
    public void validateGetResponseBody() {
        // Set base URI for the API
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // Send a GET request and validate the response body using 'then'
        given()
                .when()
                .get("/todos/1")
                .then()
                .assertThat()
                .statusCode(200)
                .body(not(isEmptyString()))
                .body("title", equalTo("delectus aut autem"))
                .body("userId", equalTo(1));

    }


    @Test
    public void testcase()
    {

        Response resp= given()
                .queryParam("page","2")
                .pathParam("usergroup","3")
                .header("authorisation","bearer"+token)
                .when()
                .get("/users")
                .then()
                .extract().response();

        resp.then().body("name", equalTo("Akash"));



    }

    @Test
    public void testcase1()
    {

        Response resp= given()
                .when().get("/user")
                .then().extract().response();

        assertthat(resp.jsonPath().getList(),hasSize(500));


}


