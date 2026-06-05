package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.APITestBase;
import api.UserAPI;
import io.restassured.response.Response;
import utilities.APIDataProvider;

public class APITest extends APITestBase {

    @Test(
        dataProvider = "postData",
        dataProviderClass =
        APIDataProvider.class
    )
    public void getPost(int postId) {

        UserAPI userAPI =
                new UserAPI();

        Response response =
                userAPI.getPost(postId);

        Assert.assertEquals(
                response.getStatusCode(),
                200);

        System.out.println(
                "POST ID = "
                + postId);
        //git code
        // extra line
        // extra line 1
        // extra line
        
    }
}