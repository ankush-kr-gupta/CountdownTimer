package CountdownTimer;

import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Timer timer = new Timer();
        System.out.print("Enter # of second to countdown from: ");

        TimerTask task = new TimerTask() {
            int count = scanner.nextInt();

            @Override
            public void run() {
                System.out.println(count);
                count--;
                if (count < 0)
                    timer.cancel();
            }
        };
        timer.scheduleAtFixedRate(task, 0, 1000);
    }

}
