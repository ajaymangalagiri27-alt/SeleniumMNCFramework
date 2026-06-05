package tests;

import org.testng.annotations.Test;

import utilities.ConfigReader;

public class ConfigReaderTest {

    @Test
    public void readConfig() {

        System.out.println(
                ConfigReader.getProperty("browser"));

        System.out.println(
                ConfigReader.getProperty("url"));

        System.out.println(
                ConfigReader.getProperty("timeout"));
    }
}