package local.epul4a.fotosharing.web.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.nio.charset.StandardCharsets;

public class StrongPasswordValidator implements ConstraintValidator<StrongPassword, String> {

    public static final int MIN_LENGTH = 10;
    public static final int MAX_BYTES = 72;

    @Override
    public boolean isValid(String password, ConstraintValidatorContext context) {
        if (password == null) {
            return true; // @NotBlank s'en charge
        }
        context.disableDefaultConstraintViolation();

        if (password.length() < MIN_LENGTH) {
            return fail(context, "Le mot de passe doit contenir au moins " + MIN_LENGTH + " caractères");
        }
        if (password.getBytes(StandardCharsets.UTF_8).length > MAX_BYTES) {
            return fail(context, "Le mot de passe est trop long (" + MAX_BYTES + " octets maximum)");
        }
        boolean lower = false, upper = false, digit = false, special = false;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isLowerCase(c)) lower = true;
            else if (Character.isUpperCase(c)) upper = true;
            else if (Character.isDigit(c)) digit = true;
            else if (!Character.isWhitespace(c)) special = true;
        }
        if (!(lower && upper && digit && special)) {
            return fail(context, "Le mot de passe doit contenir une minuscule, une majuscule, un chiffre et un caractère spécial");
        }
        return true;
    }

    private boolean fail(ConstraintValidatorContext context, String message) {
        context.buildConstraintViolationWithTemplate(message).addConstraintViolation();
        return false;
    }
}
