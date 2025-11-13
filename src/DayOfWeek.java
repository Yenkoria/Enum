import java.util.Scanner;

public enum DayOfWeek implements Adviser {
     MONDAY
    ,TUESDAY
    ,WEDNESDAY
    ,THURSDAY
    ,FRIDAY
    ,SATURDAY
    ,SUNDAY;


    @Override
    public  void advice(DayOfWeek day) {
        switch (day) {
            case MONDAY, TUESDAY, WEDNESDAY, THURSDAY:
                System.out.println("Take short breaks to recharge your focus!");
                break;
            case FRIDAY:
                System.out.println("Happy Friday!");
                break;
            case SATURDAY, SUNDAY:
                Runnable entertainmentAdviser = new Runnable() {
                    @Override
                    public void run() {
                        String answer;
                        Scanner scanner = new Scanner(System.in);
                        System.out.println("Is the weather nice today?");
                        answer = scanner.nextLine();
                        if (answer.equalsIgnoreCase("yes")) {
                            System.out.println("Lets visit the central park.");
                        }
                        else if (answer.equalsIgnoreCase("no")) {
                            System.out.println("Lets visit the modern art museum.");
                        }


                    }
                };
                entertainmentAdviser.run();


        }
    }
}
