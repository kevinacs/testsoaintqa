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

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

@RunWith(SerenityRunner.class)
public class GetUserTest {

    private Actor admin;
    private String userId;

    @Before
    public void setUp() {
        admin = Actor.named("Administrador")
                .whoCan(CallAnApi.at("https://serverest.dev"));
    }

    @Test
    public void shouldGetUserById() {
        User user = User.randomUser();

        admin.attemptsTo(CreateUser.withData(user));

        userId = SerenityRest.lastResponse().jsonPath().getString("_id");

        admin.attemptsTo(
                net.serenitybdd.screenplay.rest.interactions.Get.resource("/usuarios/" + userId)
        );

        admin.should(
                seeThat("El código de respuesta es", ResponseStatusCode.was(), is(200))
        );
    }
}