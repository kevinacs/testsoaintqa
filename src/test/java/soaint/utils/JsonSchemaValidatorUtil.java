package soaint.utils;

import io.restassured.module.jsv.JsonSchemaValidator;
import net.serenitybdd.rest.SerenityRest;

import java.io.File;

public class JsonSchemaValidatorUtil {

    private static final String SCHEMA_PATH = "src/test/resources/schemas/";

    public static void validateSchema(String schemaFileName) {
        File schema = new File(SCHEMA_PATH + schemaFileName);
        SerenityRest.lastResponse().then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchema(schema));
    }
}
