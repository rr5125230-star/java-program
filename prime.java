import java.util.*;

class PrimeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt(), flag = 0;

        if (num <= 1) flag = 1;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                flag = 1;
                break;
            }
        }

        if (flag == 0)
            System.out.println(num + " is a Prime number");
        else
            System.out.println(num + " is not a Prime number");
    }
}
