package specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class Specifications {
    private static final String BASE_URL = "https://restful-booker.herokuapp.com";

    public static RequestSpecification requestSpec() {

        return new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .setContentType(ContentType.JSON)
                .setAccept("*/*")
                .build();
    }
}
