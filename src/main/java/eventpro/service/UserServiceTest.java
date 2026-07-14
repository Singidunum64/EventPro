package eventpro.service;

import eventpro.model.User;
import eventpro.storage.AppStorage;
import org.junit.Test;

import static junit.framework.TestCase.assertNotNull;

public class UserServiceTest {

    @Test
    public void shouldLoginSuccessfully() {

        AppStorage storage = new AppStorage();

        UserService service = new UserService(storage);

        User user = service.login(
                "admin@eventpro.com",
                "admin"
        );

        assertNotNull(user);
    }
}
