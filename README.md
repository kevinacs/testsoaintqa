#  Proyecto de Automatización Backend - `qa-SOAINT`

Automatización de pruebas para la API de usuarios de [ServeRest](https://serverest.dev/),  
utilizando el patrón **Screenplay** con Serenity BDD, RestAssured y JUnit 4.

---

## ⚙ Tecnologías utilizadas

- **Java 21**
- **Gradle 8.13**
- **Serenity BDD** `3.6.12`
    - Core
    - Screenplay
    - Screenplay REST
    - JUnit
- **RestAssured**
- **JSON Schema Validator**
- **JavaFaker** (para generación de datos)
- **JUnit 4**

---

##  Requisitos

- Tener **Java 21 instalado**
  >  Alternativamente puedes usar Java 17 para evitar errores de reflexión con módulos.

- Tener **Gradle instalado**, o usar el `wrapper` incluido (`./gradlew`).

- **IntelliJ IDEA** (recomendado) u otro IDE compatible con Gradle.



---

##  Cómo ejecutar las pruebas?

Desde la raíz del proyecto, ejecuta:

```bash
gradlew clean test
```

---

## Tags disponibles
```bash
gradlew clean test -Dtags=@smoke
gradlew clean test -Dtags=@regression
