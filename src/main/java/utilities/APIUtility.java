package utilities;

import io.restassured.response.Response;

public class APIUtility {

    public static void printResponse(
            Response response) {

        System.out.println(
                "STATUS = "
                + response.getStatusCode());

        System.out.println(
                response.asPrettyString());
    }
}