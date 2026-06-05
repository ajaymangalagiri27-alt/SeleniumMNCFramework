package api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class UserAPI {

    public Response getPost(int id) {

        return

            given()

            .spec(
            BaseAPI.requestSpec())

            .when()

            .get("/posts/" + id);
    }
}