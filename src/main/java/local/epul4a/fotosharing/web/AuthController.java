package local.epul4a.fotosharing.web;

import jakarta.validation.Valid;
import local.epul4a.fotosharing.service.EmailAlreadyUsedException;
import local.epul4a.fotosharing.service.UserService;
import local.epul4a.fotosharing.service.UsernameAlreadyUsedException;
import local.epul4a.fotosharing.web.dto.UserRegistrationDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("registration", new UserRegistrationDTO());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("registration") UserRegistrationDTO registration,
                           BindingResult result) {
        if (result.hasErrors()) {
            return "register";
        }
        try {
            userService.register(registration);
        } catch (UsernameAlreadyUsedException e) {
            result.rejectValue("username", "duplicate", "Ce nom d'utilisateur est déjà pris");
            return "register";
        } catch (EmailAlreadyUsedException e) {
            result.rejectValue("email", "duplicate", "Cette adresse e-mail est déjà utilisée");
            return "register";
        }
        return "redirect:/login?registered";
    }
}
