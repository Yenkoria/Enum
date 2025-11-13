 public class App  {
    public static void main(String[] args) {
        DayOfWeek day = DayOfWeek.MONDAY;
        DayOfWeek day1 = DayOfWeek.TUESDAY;
        DayOfWeek day2 = DayOfWeek.WEDNESDAY;
        DayOfWeek day3 = DayOfWeek.THURSDAY;
        DayOfWeek day4 = DayOfWeek.FRIDAY;
        DayOfWeek day5 = DayOfWeek.SATURDAY;
        DayOfWeek day6 = DayOfWeek.SUNDAY;

        day.advice(day);
        day1.advice(day1);
        day2.advice(day2);
        day3.advice(day3);
        day4.advice(day4);
        day5.advice(day5);
        day6.advice(day6);



    }
}
