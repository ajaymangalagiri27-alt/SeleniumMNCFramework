package api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import utilities.ConfigReader;

public class BaseAPI {

    public static RequestSpecification requestSpec() {

        return new RequestSpecBuilder()

                .setBaseUri(
                ConfigReader.getProperty(
                "apiBaseUrl"))

                .addHeader(
                "Content-Type",
                "application/json")

                .build();
    }
}