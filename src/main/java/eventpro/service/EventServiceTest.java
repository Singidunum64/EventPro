package eventpro.service;

import eventpro.model.Event;
import eventpro.storage.AppStorage;
import org.junit.Test;

import java.time.LocalDate;

import static junit.framework.TestCase.assertEquals;

public class EventServiceTest {

    @Test
    public void shouldAddEvent() {

        AppStorage storage = new AppStorage();
        EventService service = new EventService(storage);

        int before = service.getAllEvents().size();

        service.addEvent(new Event(
                null,
                "Test Event",
                "Description",
                "Belgrade",
                LocalDate.now(),
                20
        ));

        int after = service.getAllEvents().size();

        assertEquals(before + 1, after);
    }
}