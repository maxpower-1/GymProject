import java.util.Objects;
public final class Coach {
    private final String surname;
    private final String name;
    private final String middleName;
    public Coach(String surname, String name, String middleName) {
        this.surname = Objects.requireNonNull(surname);
        this.name = Objects.requireNonNull(name);
        this.middleName = middleName == null ? "" : middleName;
    }
    public String getSurname() { return surname; }
    @Override public String toString() { return surname + " " + name + (middleName.isEmpty() ? "" : " " + middleName); }
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Coach)) return false;
        Coach c = (Coach) o;
        return surname.equals(c.surname) && name.equals(c.name) && middleName.equals(c.middleName);
    }
    @Override public int hashCode() { return Objects.hash(surname, name, middleName); }
}