package soaint.models;

import com.github.javafaker.Faker;

public class User {

    private String nome;
    private String email;
    private String password;
    private String administrador;

    public User(String nome, String email, String password, String administrador) {
        this.nome = nome;
        this.email = email;
        this.password = password;
        this.administrador = administrador;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getAdministrador() {
        return administrador;
    }

    public static User randomUser() {
        Faker faker = new Faker();
        return new User(
                faker.name().fullName(),
                faker.internet().emailAddress(),
                faker.internet().password(8, 12),
                "true"
        );
    }
}
