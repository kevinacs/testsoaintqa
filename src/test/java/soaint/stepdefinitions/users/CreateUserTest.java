package soaint.stepdefinitions.users;

import net.serenitybdd.junit.runners.SerenityRunner;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import soaint.models.User;
import soaint.questions.ResponseStatusCode;
import soaint.tasks.CreateUser;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

@RunWith(SerenityRunner.class)
public class CreateUserTest {

    private Actor admin;

    @Before
    public void setUp() {
        admin = Actor.named("Administrador")
                .whoCan(CallAnApi.at("https://serverest.dev"));
    }

    @Test
    public void shouldCreateUserSuccessfully() {
        User user = User.randomUser();

        admin.attemptsTo(
                CreateUser.withData(user)
        );

        admin.should(
                seeThat("El código de respuesta es", ResponseStatusCode.was(), is(201))
        );
    }
}
