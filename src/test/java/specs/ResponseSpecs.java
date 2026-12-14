package specs;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public final class ResponseSpecs {
    private ResponseSpecs() {
    }

    public static ResponseSpecification tokenResponse() {
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .expectBody("token", notNullValue())
                .build();
    }

    public static ResponseSpecification bookingCreatedResponse() {
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .expectBody("bookingid", notNullValue())
                .build();
    }

    public static ResponseSpecification bookingPutResponse() {
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .expectBody("firstname", equalTo("Jonh"))
                .build();
    }

    public static ResponseSpecification bookingPatchedResponse() {
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .expectBody(matchesJsonSchemaInClasspath("schemas/booking-response.schema.json"))
                .expectBody("firstname", equalTo("John"))
                .expectBody("lastname", equalTo("Doe"))
                .expectBody("totalprice", equalTo(111))
                .expectBody("depositpaid", equalTo(true))
                .expectBody("bookingdates.checkin", equalTo("2023-01-01"))
                .expectBody("bookingdates.checkout", equalTo("2023-01-05"))
                .expectBody("additionalneeds", equalTo("Breakfast"))
                .build();
    }

    public static ResponseSpecification bookingAfterPatchResponse() {
        return bookingPatchedResponse();
    }
}
