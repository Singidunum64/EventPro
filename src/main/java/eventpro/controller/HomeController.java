package eventpro.controller;

import eventpro.model.User;
import eventpro.service.EventService;
import eventpro.service.RegistrationService;
import eventpro.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final UserService userService;
    private final EventService eventService;
    private final RegistrationService registrationService;

    public HomeController(UserService userService,
                          EventService eventService,
                          RegistrationService registrationService) {

        this.userService = userService;
        this.eventService = eventService;
        this.registrationService = registrationService;
    }

    @GetMapping("/")
    public String home(Model model, HttpSession session) {

        model.addAttribute("users",
                userService.getAllUsers().size());

        model.addAttribute("events",
                eventService.getAllEvents().size());

        model.addAttribute("registrations",
                registrationService.getAllRegistrations().size());

        User loggedUser = (User) session.getAttribute("loggedUser");
        model.addAttribute("loggedUser", loggedUser);

        return "index";
    }

}