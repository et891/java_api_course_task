package clients;

import io.restassured.response.ValidatableResponse;
import specs.RequestSpecs;
import specs.ResponseSpecs;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class BookerClient {
    public String createToken() {
        return given().spec(RequestSpecs.bookingSpec())
                .body(Map.of("username", "admin", "password", "password123"))
                .when().post("/auth")
                .then().statusCode(200).spec(ResponseSpecs.tokenResponse())
                .extract().path("token");
    }

    public int createBooking(Map<String, Object> booking) {
        return given().spec(RequestSpecs.bookingSpec())
                .body(booking)
                .when().post("/booking")
                .then().statusCode(200).spec(ResponseSpecs.bookingCreatedResponse())
                .extract().path("bookingid");
    }

    public ValidatableResponse updateBooking(int id, String token, Map<String, Object> booking) {
        return given().spec(RequestSpecs.authorizedBookingSpec(token))
                .body(booking)
                .when().put("/booking/{id}", id)
                .then().statusCode(200).spec(ResponseSpecs.bookingPutResponse());
    }

    public ValidatableResponse patchBooking(int id, String token, Map<String, Object> patch) {
        return given().spec(RequestSpecs.authorizedBookingSpec(token))
                .body(patch)
                .when().patch("/booking/{id}", id)
                .then().statusCode(200).spec(ResponseSpecs.bookingPatchedResponse());
    }

    public ValidatableResponse getAfterPatch(int id) {
        return given().spec(RequestSpecs.bookingSpec())
                .when().get("/booking/{id}", id)
                .then().statusCode(200).spec(ResponseSpecs.bookingAfterPatchResponse());
    }
}
