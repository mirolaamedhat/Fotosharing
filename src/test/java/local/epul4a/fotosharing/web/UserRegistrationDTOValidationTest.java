package local.epul4a.fotosharing.web;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import local.epul4a.fotosharing.web.dto.UserRegistrationDTO;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class UserRegistrationDTOValidationTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    private UserRegistrationDTO valid() {
        UserRegistrationDTO dto = new UserRegistrationDTO();
        dto.setUsername("alice_01");
        dto.setEmail("alice@example.com");
        dto.setPassword("Abcdef12!x");
        dto.setConfirmPassword("Abcdef12!x");
        return dto;
    }

    private boolean hasErrorOn(UserRegistrationDTO dto, String field) {
        return validator.validate(dto).stream()
                .anyMatch(v -> v.getPropertyPath().toString().equals(field));
    }

    @Test
    void validDtoHasNoViolation() {
        assertThat(validator.validate(valid())).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "ab", "bad name", "bob<script>", "é"})
    void invalidUsernameIsRejected(String username) {
        UserRegistrationDTO dto = valid();
        dto.setUsername(username);
        assertThat(hasErrorOn(dto, "username")).isTrue();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "not-an-email", "a@", "@b.fr"})
    void invalidEmailIsRejected(String email) {
        UserRegistrationDTO dto = valid();
        dto.setEmail(email);
        assertThat(hasErrorOn(dto, "email")).isTrue();
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "Ab1!",              // trop court
            "abcdefgh12!",       // pas de majuscule
            "ABCDEFGH12!",       // pas de minuscule
            "Abcdefghij!",       // pas de chiffre
            "Abcdefghi12"        // pas de caractère spécial
    })
    void weakPasswordIsRejected(String password) {
        UserRegistrationDTO dto = valid();
        dto.setPassword(password);
        dto.setConfirmPassword(password);
        assertThat(hasErrorOn(dto, "password")).isTrue();
    }

    @Test
    void passwordLongerThanBcryptLimitIsRejected() {
        String tooLong = "Aa1!" + "x".repeat(70);
        UserRegistrationDTO dto = valid();
        dto.setPassword(tooLong);
        dto.setConfirmPassword(tooLong);
        assertThat(hasErrorOn(dto, "password")).isTrue();
    }

    @Test
    void differentConfirmationIsRejectedOnConfirmField() {
        UserRegistrationDTO dto = valid();
        dto.setConfirmPassword("Autre12345!");
        assertThat(hasErrorOn(dto, "confirmPassword")).isTrue();
    }

    @Test
    void dtoHasNoRoleProperty() {
        // un utilisateur ne peut pas choisir son rôle à l'inscription
        assertThat(UserRegistrationDTO.class.getDeclaredFields())
                .extracting(java.lang.reflect.Field::getName)
                .doesNotContain("role", "enabled");
    }
}
