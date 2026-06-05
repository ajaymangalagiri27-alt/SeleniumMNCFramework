package utilities;

import org.testng.annotations.DataProvider;

public class APIDataProvider {

    @DataProvider(name = "postData")
    public Object[][] getPostData() {

        return new Object[][] {

            {1},
            {2},
            {3},
            {4}

        };
    }
}