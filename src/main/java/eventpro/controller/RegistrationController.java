package eventpro.controller;

import eventpro.model.Event;
import eventpro.model.Registration;
import eventpro.model.RegistrationView;
import eventpro.model.User;
import eventpro.service.EventService;
import eventpro.service.RegistrationService;
import eventpro.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class RegistrationController {

    private final RegistrationService registrationService;
    private final UserService userService;
    private final EventService eventService;

    public RegistrationController(RegistrationService registrationService,
                                  UserService userService,
                                  EventService eventService) {

        this.registrationService = registrationService;
        this.userService = userService;
        this.eventService = eventService;
    }

    @GetMapping("/my-registrations")
    public String myRegistrations(Model model,
                                  HttpSession session) {

        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login";
        }

        List<RegistrationView> views = new ArrayList<>();

        for (Registration registration :
                registrationService.getRegistrationsForUser(loggedUser.getId())) {

            Event event = eventService.getEventById(registration.getEventId());

            views.add(new RegistrationView(
                    registration.getId(),
                    loggedUser.getName(),
                    event != null ? event.getTitle() : "Unknown Event"
            ));
        }

        model.addAttribute("registrations", views);

        return "my-registrations";
    }

    @PostMapping("/register-event/{id}")
    public String register(@PathVariable Long id,
                           HttpSession session) {

        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login";
        }

        registrationService.register(loggedUser.getId(), id);

        return "redirect:/my-registrations";
    }

}