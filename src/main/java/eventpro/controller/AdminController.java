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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final RegistrationService registrationService;
    private final EventService eventService;
    private final UserService userService;

    public AdminController(RegistrationService registrationService,
                           EventService eventService,
                           UserService userService) {

        this.registrationService = registrationService;
        this.eventService = eventService;
        this.userService = userService;
    }

    private boolean isAdmin(HttpSession session) {

        User loggedUser = (User) session.getAttribute("loggedUser");

        return loggedUser != null
                && "admin@eventpro.com".equalsIgnoreCase(loggedUser.getEmail());
    }

    @GetMapping
    public String dashboard(HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        return "admin";
    }

    @GetMapping("/registrations")
    public String registrations(Model model,
                                HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        List<RegistrationView> views = new ArrayList<>();

        for (Registration registration : registrationService.getAllRegistrations()) {

            User user = userService.getUserById(registration.getUserId());
            Event event = eventService.getEventById(registration.getEventId());

            views.add(new RegistrationView(
                    registration.getId(),
                    user != null ? user.getName() : "Unknown User",
                    event != null ? event.getTitle() : "Unknown Event"
            ));
        }

        model.addAttribute("registrations", views);

        return "admin-registrations";
    }

    @GetMapping("/events")
    public String events(@RequestParam(required = false) String keyword,
                         Model model,
                         HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute("events", eventService.search(keyword));
        model.addAttribute("keyword", keyword);

        return "admin-events";
    }

}