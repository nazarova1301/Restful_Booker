package clients;

import enums.Status;
import io.restassured.response.Response;
import models.AuthRequest;
import specs.Specifications;

import static io.restassured.RestAssured.given;

public class AuthClient {

    public Response createToken(AuthRequest authRequest) {

        return given()
                .spec(Specifications.requestSpec())
                .body(authRequest)
                .when()
                .post("/auth");
    }

    public String getToken(AuthRequest authRequest) {

        return createToken(authRequest)
                .then()
                .statusCode(Status.OK.getCode())
                .extract()
                .path("token");
    }
}
