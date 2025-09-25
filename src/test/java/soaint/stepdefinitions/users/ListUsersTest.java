package soaint.stepdefinitions.users;

import net.serenitybdd.junit.runners.SerenityRunner;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import soaint.questions.ResponseStatusCode;

import static net.serenitybdd.rest.SerenityRest.lastResponse;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

@RunWith(SerenityRunner.class)
public class ListUsersTest {

    private Actor admin;

    @Before
    public void setUp() {
        admin = Actor.named("Administrador")
                .whoCan(CallAnApi.at("https://serverest.dev"));
    }

    @Test
    public void shouldReturnListOfUsers() {
        admin.attemptsTo(
                net.serenitybdd.screenplay.rest.interactions.Get.resource("/usuarios")
        );

        admin.should(
                seeThat("El código de respuesta es", ResponseStatusCode.was(), is(200))
        );

        lastResponse().prettyPrint(); // Opcional: para ver los datos en consola
    }
}
