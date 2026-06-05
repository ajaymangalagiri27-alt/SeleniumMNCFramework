package utilities;

import org.testng.annotations.DataProvider;

public class DataProviderUtility {

    @DataProvider(name="loginData")
    public Object[][] getData() throws Exception {

        return ExcelUtility.getExcelData();
    }
    
}
