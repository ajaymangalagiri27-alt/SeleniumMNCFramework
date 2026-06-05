package api;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class APITestBase {

    @BeforeClass
    public void setupAPI() {

        RestAssured.baseURI =
                "https://jsonplaceholder.typicode.com";
    }
}