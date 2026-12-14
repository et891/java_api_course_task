package utils;

import java.util.Map;

public final class TestDataGenerator {
    private TestDataGenerator() {
    }

    public static Map<String, Object> booking() {
        return Map.of(
                "firstname", "Jonh",
                "lastname", "Smith",
                "totalprice", 111,
                "depositpaid", true,
                "bookingdates", Map.of(
                        "checkin", "2023-01-01",
                        "checkout", "2023-01-05"
                ),
                "additionalneeds", "Breakfast"
        );
    }

    public static Map<String, Object> patch() {
        return Map.of("firstname", "John", "lastname", "Doe");
    }
}
