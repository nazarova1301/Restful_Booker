package validators;

import enums.Status;
import io.restassured.response.Response;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertTrue;

public class AuthValidator {

    public void validateTokenSchema(Response response, Status status) {
        response
                .then()
                .statusCode(status.getCode())
                .body(matchesJsonSchemaInClasspath("schemas/token_schema.json"))
                .body("token", notNullValue());
    }

    public void validateHeaders(Response response) {
        response
                .then()
                .header("Content-Type", containsString("application/json; charset=utf-8"));
    }

    public void validateKeys(Response response) {
        response
                .then()
                .body("$", hasKey("token"));
    }

    public void validateRegex(String responseBody) {
        String regex = "\"token\"\\s*:\\s*\"[A-Za-z0-9]+\"";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(responseBody);
        assertTrue(matcher.find());
    }
}
