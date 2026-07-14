package eventpro.service;

import eventpro.model.Event;
import eventpro.storage.AppStorage;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    private final AppStorage storage;

    public EventService(AppStorage storage) {
        this.storage = storage;
    }

    public List<Event> getAllEvents() {
        return storage.getEvents();
    }

    public void addEvent(Event event) {

        Long nextId = storage.getEvents()
                .stream()
                .mapToLong(Event::getId)
                .max()
                .orElse(0);

        event.setId(nextId + 1);

        storage.getEvents().add(event);
    }

    public Event getEventById(Long id) {

        for (Event event : storage.getEvents()) {

            if (event.getId().equals(id)) {
                return event;
            }
        }

        return null;
    }

    public void deleteEvent(Long id) {

        storage.getEvents().removeIf(event -> event.getId().equals(id));

    }

    public void updateEvent(Event updatedEvent) {

        for (Event event : storage.getEvents()) {

            if (event.getId().equals(updatedEvent.getId())) {

                event.setTitle(updatedEvent.getTitle());
                event.setDescription(updatedEvent.getDescription());
                event.setLocation(updatedEvent.getLocation());
                event.setDate(updatedEvent.getDate());
                event.setCapacity(updatedEvent.getCapacity());

                return;
            }
        }

    }

    public List<Event> search(String keyword) {

        if (keyword == null || keyword.isBlank()) {

            return storage.getEvents();

        }

        return storage.getEvents()
                .stream()
                .filter(event ->
                        event.getTitle()
                                .toLowerCase()
                                .contains(keyword.toLowerCase()))
                .toList();

    }
}
