package local.epul4a.fotosharing.web.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Politique de mot de passe de l'équipe (à documenter dans le README) :
 * 10 à 72 octets, au moins une minuscule, une majuscule, un chiffre et un caractère spécial.
 * 72 = limite de BCrypt (au-delà, les octets sont ignorés).
 */
@Documented
@Constraint(validatedBy = StrongPasswordValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface StrongPassword {

    String message() default "Mot de passe trop faible";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
