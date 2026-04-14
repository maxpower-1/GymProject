import org.testng.annotations.Test;
import java.util.List;
import static org.junit.Assert.*;

public class TimetableCoachCountTest {

    @Test
    public void testSingleCoach() {
        Timetable t = new Timetable();

        Coach c = new Coach("Иванов","И","И");
        Group g = new Group("G", Age.CHILD, 60);

        t.addNewTrainingSession(new TrainingSession(g,c,DayOfWeek.MONDAY,new TimeOfDay(10,0)));

        List<CounterOfTrainings> result = t.getCountByCoaches();

        assertEquals(1, result.size());
        assertEquals(1, result.get(0).getCount());
    }

    @Test
    public void testSorting() {
        Timetable t = new Timetable();

        Coach c1 = new Coach("А","A","A");
        Coach c2 = new Coach("Б","B","B");
        Group g = new Group("G", Age.CHILD, 60);

        t.addNewTrainingSession(new TrainingSession(g,c1,DayOfWeek.MONDAY,new TimeOfDay(10,0)));
        t.addNewTrainingSession(new TrainingSession(g,c1,DayOfWeek.TUESDAY,new TimeOfDay(10,0)));
        t.addNewTrainingSession(new TrainingSession(g,c2,DayOfWeek.WEDNESDAY,new TimeOfDay(10,0)));

        List<CounterOfTrainings> result = t.getCountByCoaches();

        assertEquals(c1, result.get(0).getCoach());
        assertEquals(2, result.get(0).getCount());
    }

    @Test
    public void testEmptyTimetable() {
        Timetable t = new Timetable();

        List<CounterOfTrainings> result = t.getCountByCoaches();

        assertTrue(result.isEmpty());
    }

    @Test
    public void testMultipleSameCount() {
        Timetable t = new Timetable();

        Coach c1 = new Coach("А","A","A");
        Coach c2 = new Coach("Б","B","B");
        Group g = new Group("G", Age.CHILD, 60);

        t.addNewTrainingSession(new TrainingSession(g,c1,DayOfWeek.MONDAY,new TimeOfDay(10,0)));
        t.addNewTrainingSession(new TrainingSession(g,c2,DayOfWeek.TUESDAY,new TimeOfDay(10,0)));

        List<CounterOfTrainings> result = t.getCountByCoaches();

        assertEquals(2, result.size());
    }
}