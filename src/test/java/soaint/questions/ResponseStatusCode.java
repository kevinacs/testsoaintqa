package soaint.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Question;

public class ResponseStatusCode {

    public static Question<Integer> was() {
        return actor -> SerenityRest.lastResponse().getStatusCode();
    }
}
