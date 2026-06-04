package intern.project.dto;

public class ProfileResponseDTO {
    private String status;
    private int id;
    private String name;
    private String username;
    private String email;
    private String sessionId;
    private String creationTime;
    private String expiryTime;
    private String expiresIn;

    public ProfileResponseDTO() {}

    public ProfileResponseDTO(String status, int id, String name, String username, String email, 
                              String sessionId, String creationTime, String expiryTime, String expiresIn) {
        this.status = status;
        this.id = id;
        this.name = name;
        this.username = username;
        this.email = email;
        this.sessionId = sessionId;
        this.creationTime = creationTime;
        this.expiryTime = expiryTime;
        this.expiresIn = expiresIn;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getCreationTime() {
        return creationTime;
    }

    public void setCreationTime(String creationTime) {
        this.creationTime = creationTime;
    }

    public String getExpiryTime() {
        return expiryTime;
    }

    public void setExpiryTime(String expiryTime) {
        this.expiryTime = expiryTime;
    }

    public String getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(String expiresIn) {
        this.expiresIn = expiresIn;
    }
}
