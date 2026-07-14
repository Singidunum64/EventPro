package eventpro.controller;

import eventpro.model.User;
import eventpro.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String registerForm(Model model) {

        model.addAttribute("user", new User());

        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute User user,
                           Model model) {

        if (userService.emailExists(user.getEmail())) {

            model.addAttribute("error",
                    "Email is already registered.");

            model.addAttribute("user", user);

            return "register";
        }

        userService.addUser(user);

        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginForm() {

        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        User user = userService.login(email, password);

        if (user == null) {

            model.addAttribute("error",
                    "Invalid email or password.");

            return "login";
        }

        session.setAttribute("loggedUser", user);

        return "redirect:/";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }

}