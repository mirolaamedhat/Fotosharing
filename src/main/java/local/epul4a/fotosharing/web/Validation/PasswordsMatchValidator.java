package local.epul4a.fotosharing.web.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import local.epul4a.fotosharing.web.dto.UserRegistrationDTO;

public class PasswordsMatchValidator implements ConstraintValidator<PasswordsMatch, UserRegistrationDTO> {

    @Override
    public boolean isValid(UserRegistrationDTO dto, ConstraintValidatorContext context) {
        if (dto == null || dto.getPassword() == null || dto.getConfirmPassword() == null) {
            return true; // les champs vides sont signalés par @NotBlank
        }
        if (dto.getPassword().equals(dto.getConfirmPassword())) {
            return true;
        }
        // rattache l'erreur au champ confirmPassword pour l'afficher sous ce champ
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                .addPropertyNode("confirmPassword")
                .addConstraintViolation();
        return false;
    }
}
