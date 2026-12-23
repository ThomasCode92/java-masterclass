import java.util.Random;

public class Main {

    public static void main(String[] args) {

        DayOfTheWeek day = DayOfTheWeek.TUES;
        System.out.println(day);

        for (int i = 0; i < 10; i++) {
            var weekDay = getRandomDay();

            System.out.printf("Name is %s, Ordinal Value = %d%n",
                    weekDay.name(), weekDay.ordinal());

            if (weekDay == DayOfTheWeek.FRI) {
                System.out.println("Found a Friday!!!");
            }
        }
    }

    public static DayOfTheWeek getRandomDay() {
        int randomInteger = new Random().nextInt(7);
        var allDays = DayOfTheWeek.values();

        return allDays[randomInteger];
    }

}
