package eventpro.controller;

import eventpro.model.Event;
import eventpro.model.User;
import eventpro.service.EventService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    private boolean isAdmin(HttpSession session) {

        User loggedUser = (User) session.getAttribute("loggedUser");

        return loggedUser != null
                && "admin@eventpro.com".equalsIgnoreCase(loggedUser.getEmail());
    }

    @GetMapping("/events")
    public String events(Model model) {

        model.addAttribute("events", service.getAllEvents());

        return "events";
    }

    @GetMapping("/admin/events/new")
    public String createForm(Model model,
                             HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute("event", new Event());

        return "add-event";
    }

    @PostMapping("/admin/events")
    public String create(@ModelAttribute Event event,
                         HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        service.addEvent(event);

        return "redirect:/admin/events";
    }

    @PostMapping("/admin/events/delete/{id}")
    public String delete(@PathVariable Long id,
                         HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        service.deleteEvent(id);

        return "redirect:/admin/events";
    }

    @GetMapping("/admin/events/edit/{id}")
    public String editForm(@PathVariable Long id,
                           Model model,
                           HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute("event", service.getEventById(id));

        return "edit-event";
    }

    @PostMapping("/admin/events/update")
    public String update(@ModelAttribute Event event,
                         HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        service.updateEvent(event);

        return "redirect:/admin/events";
    }

}