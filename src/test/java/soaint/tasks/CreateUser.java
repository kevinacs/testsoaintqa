package soaint.tasks;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.screenplay.Tasks;
import soaint.models.User;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class CreateUser implements Task {

    private final User user;

    public CreateUser(User user) {
        this.user = user;
    }

    public static CreateUser withData(User user) {
        return instrumented(CreateUser.class, user);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Post.to("/usuarios")
                        .with(request -> request
                                .header("Content-Type", "application/json")
                                .body(user)
                        )
        );

        // Para depuración, puedes imprimir la respuesta:
        SerenityRest.lastResponse().prettyPrint();
    }
}
