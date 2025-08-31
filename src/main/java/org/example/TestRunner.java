package org.example;

import org.testng.TestNG;
import java.io.File;
import java.util.Collections;

public class TestRunner {
    public static void main(String[] args) {
        try {
            TestNG testNG = new TestNG();
            testNG.setUseDefaultListeners(false);

            File xmlFile = new File("src/test/resources/testng.xml");
            if (!xmlFile.exists()) {
                System.err.println("testng.xml не найден!");
                System.exit(1);
            }

            testNG.setTestSuites(Collections.singletonList(xmlFile.getAbsolutePath()));
            testNG.run();
            System.exit(testNG.hasFailure() ? 1 : 0);
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            System.exit(1);
        }
    }
}