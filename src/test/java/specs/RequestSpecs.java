package specs;

import config.BookerConfig;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class RequestSpecs {
    private RequestSpecs() {
    }

    public static RequestSpecification bookingSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(BookerConfig.BASE_URI)
                .setContentType(ContentType.JSON)
                .setAccept("*/*")
                .build();
    }

    public static RequestSpecification authorizedBookingSpec(String token) {
        return new RequestSpecBuilder()
                .addRequestSpecification(bookingSpec())
                .addHeader("Cookie", "token=" + token)
                .build();
    }
}
