package eventpro.storage;

import eventpro.model.Event;
import eventpro.model.Registration;
import eventpro.model.User;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class AppStorage {

    private final List<User> users = new ArrayList<>();
    private final List<Event> events = new ArrayList<>();
    private final List<Registration> registrations = new ArrayList<>();

    public AppStorage() {

        users.add(new User(
                1L,
                "Administrator",
                "admin@eventpro.com",
                "admin"
        ));

        events.add(new Event(
                1L,
                "Java Workshop",
                "Osnove programiranja u Javi",
                "Beograd",
                LocalDate.now().plusDays(7),
                30
        ));

        events.add(new Event(
                2L,
                "Spring Boot Seminar",
                "Uvod u Spring Boot",
                "Novi Sad",
                LocalDate.now().plusDays(15),
                50
        ));
    }

    public List<User> getUsers() {
        return users;
    }

    public List<Event> getEvents() {
        return events;
    }

    public List<Registration> getRegistrations() {
        return registrations;
    }
}