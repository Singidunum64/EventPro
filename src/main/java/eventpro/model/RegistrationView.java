package eventpro.model;

public class RegistrationView {

    private Long id;

    private String userName;

    private String eventTitle;

    public RegistrationView() {
    }

    public RegistrationView(Long id,
                            String userName,
                            String eventTitle) {

        this.id = id;
        this.userName = userName;
        this.eventTitle = eventTitle;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEventTitle() {
        return eventTitle;
    }

    public void setEventTitle(String eventTitle) {
        this.eventTitle = eventTitle;
    }

}