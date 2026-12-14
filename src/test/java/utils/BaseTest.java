package utils;

import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;

public class BaseTest {
    @BeforeMethod
    public void methodSetUp(Method method) {
        System.out.println("Starting test: " + method.getName());
    }
}
