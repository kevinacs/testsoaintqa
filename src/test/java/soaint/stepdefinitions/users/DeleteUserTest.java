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

import static net.serenitybdd.screenplay.rest.interactions.Delete.*;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

@RunWith(SerenityRunner.class)
public class DeleteUserTest {

    private Actor admin;
    private String userId;

    @Before
    public void setUp() {
        admin = Actor.named("Administrador")
                .whoCan(CallAnApi.at("https://serverest.dev"));
    }

    @Test
    public void shouldDeleteUser() {
        User user = User.randomUser();
        admin.attemptsTo(CreateUser.withData(user));
        userId = SerenityRest.lastResponse().jsonPath().getString("_id");

        admin.attemptsTo(
                from("/usuarios/" + userId)
        );

        admin.should(
                seeThat("El código de respuesta es", ResponseStatusCode.was(), is(200))
        );
    }
}
