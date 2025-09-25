package soaint.stepdefinitions.users;

import net.serenitybdd.junit.runners.SerenityRunner;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import soaint.models.User;
import soaint.tasks.CreateUser;
import soaint.questions.ResponseStatusCode;

import static net.serenitybdd.screenplay.rest.interactions.Put.*;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

@RunWith(SerenityRunner.class)
public class UpdateUserTest {

    private Actor admin;
    private String userId;

    @Before
    public void setUp() {
        admin = Actor.named("Administrador")
                .whoCan(CallAnApi.at("https://serverest.dev"));
    }

    @Test
    public void shouldUpdateUser() {
        User originalUser = User.randomUser();
        admin.attemptsTo(CreateUser.withData(originalUser));
        userId = SerenityRest.lastResponse().jsonPath().getString("_id");

        User updatedUser = User.randomUser();

        admin.attemptsTo(
                to("/usuarios/" + userId)
                        .with(request -> request
                                .header("Content-Type", "application/json")
                                .body(updatedUser))
        );

        admin.should(
                seeThat("El código de respuesta es", ResponseStatusCode.was(), is(200))
        );
    }
}
