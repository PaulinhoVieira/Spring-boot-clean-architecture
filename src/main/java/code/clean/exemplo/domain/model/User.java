package code.clean.exemplo.domain.model;

public class User {
    private Long id;
    private String name;
    private boolean active;

    public User(Long id, String name, boolean active) {
        this.id = id;
        this.name = name;
        this.active = active;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

}
