package soaint.runner;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        soaint.stepdefinitions.users.CreateUserTest.class,
        soaint.stepdefinitions.users.GetUserTest.class,
        soaint.stepdefinitions.users.UpdateUserTest.class,
        soaint.stepdefinitions.users.DeleteUserTest.class,
        soaint.stepdefinitions.users.ListUsersTest.class
})
public class RunnerTest {
}
