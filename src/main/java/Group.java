import java.util.Objects;
public final class Group {
    private final String title;
    private final Age age;
    private final int duration;
    public Group(String title, Age age, int duration) {
        this.title = Objects.requireNonNull(title);
        this.age = Objects.requireNonNull(age);
        if (duration <= 0) throw new IllegalArgumentException();
        this.duration = duration;
    }
    public String getTitle() { return title; }
    public Age getAge() { return age; }
    public int getDuration() { return duration; }
}