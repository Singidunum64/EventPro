package eventpro.service;

import eventpro.model.Registration;
import eventpro.storage.AppStorage;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RegistrationService {

    private final AppStorage storage;

    public RegistrationService(AppStorage storage) {
        this.storage = storage;
    }

    public void register(Long userId, Long eventId) {

        Registration registration = new Registration(
                (long) (storage.getRegistrations().size() + 1),
                userId,
                eventId
        );

        storage.getRegistrations().add(registration);
    }

    public List<Registration> getRegistrationsForUser(Long userId) {

        return storage.getRegistrations()
                .stream()
                .filter(r -> r.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    public List<Registration> getAllRegistrations() {
        return storage.getRegistrations();
    }
}