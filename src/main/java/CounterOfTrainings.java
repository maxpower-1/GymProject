public final class CounterOfTrainings implements Comparable<CounterOfTrainings> {
    private final Coach coach;
    private final int count;
    public CounterOfTrainings(Coach coach, int count) {
        this.coach = coach;
        this.count = count;
    }
    public Coach getCoach() { return coach; }
    public int getCount() { return count; }
    @Override public int compareTo(CounterOfTrainings o) {
        int cmp = Integer.compare(o.count, this.count);
        if (cmp != 0) return cmp;
        return this.coach.getSurname().compareTo(o.coach.getSurname());
    }
}