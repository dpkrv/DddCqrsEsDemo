package ru.synergy.academy.domain.user;

public final class User {
    private final UserId id;
    private final String email;

    public User(UserId id, String email) {
        this.id = id;
        this.email = email;
    }

    public UserId id() { return id; }
    public String email() { return email; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return id.equals(user.id) && email.equals(user.email);
    }

    @Override
    public int hashCode() {
        return 31 * id.hashCode() + email.hashCode();
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", email='" + email + "'}";
    }
}