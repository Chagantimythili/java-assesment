INTERFACES
interface RemoteControl {
    void powerOn();
    void powerOff();
    void increaseVolume();
    void decreaseVolume();
}
class TV implements RemoteControl {
   public void powerOn() {
        System.out.println("TV is ON.");
    }

    public void powerOff() {
        System.out.println("TV is OFF.");
    }

    public void increaseVolume() {
        System.out.println("TV Volume Up.");
    }

    public void decreaseVolume() {
        System.out.println("TV Volume Down.");
    }
}
class AC implements RemoteControl {
     public void powerOn() {
        System.out.println("AC is ON.");
    }

    public void powerOff() {
        System.out.println("AC is OFF.");
    }
    public void increaseVolume() {
        System.out.println("AC Cooling Increased.");
    }

    public void decreaseVolume() {
        System.out.println("AC Cooling Decreased.");
    }
}
class Speaker implements RemoteControl {

    public void powerOn() {
        System.out.println("Speaker is ON.");
    }

    public void powerOff() {
        System.out.println("Speaker is OFF.");
    }

    public void increaseVolume() {
        System.out.println("Speaker Volume Up.");
    }

    public void decreaseVolume() {
        System.out.println("Speaker Volume Down.");
    }
}

public class SmartDeviceDemo2 {

    public static void testDevice(RemoteControl device, String deviceName) {
        System.out.println("=== " + deviceName + " Control ===");
        device.powerOn();
        device.increaseVolume();
        device.decreaseVolume();
        device.powerOff();
        System.out.println();
    }

    public static void main(String[] args) {
	RemoteControl device;
	device = new TV();
        testDevice(device, "TV");
	device = new AC();
        testDevice(device, "AC");
	device = new Speaker();
        testDevice(device, "Speaker");
    }
}

2)ABSTRACT
import java.util.Scanner;
abstract class Media {
    String title;
    String creator;
    int duration;
    Scanner sc = new Scanner(System.in);
    abstract void acceptDetails();  
    abstract void printDetails();   
class Book extends Media {
    int pages;
    @Override
    void acceptDetails() {
        System.out.println("Entering Book Details...");
        System.out.print("Enter Book Title: ");
        title = sc.nextLine();
        System.out.print("Enter Author Name: ");
        creator = sc.nextLine();
        System.out.print("Enter Number of Pages: ");
        pages = sc.nextInt();
        sc.nextLine();  
    }
    @Override
    void printDetails() {
        System.out.println("Book - Title: " + title +
                           ", Author: " + creator +
                           ", Pages: " + pages);
    }
}
class Movie extends Media {
    @Override
    void acceptDetails() {
        System.out.println("Entering Movie Details...");
        System.out.print("Enter Movie Title: ");
        title = sc.nextLine();
        System.out.print("Enter Director Name: ");
        creator = sc.nextLine();
        System.out.print("Enter Duration (in minutes): ");
        duration = sc.nextInt();
        sc.nextLine();
    }
    @Override
    void printDetails() {
        System.out.println("Movie - Title: " + title +
                           ", Director: " + creator +
                           ", Duration: " + duration + " mins");
    }
}
class Song extends Media {
    @Override
    void acceptDetails() {
        System.out.println("Entering Song Details...");
        System.out.print("Enter Song Title: ");
        title = sc.nextLine();
        System.out.print("Enter Singer Name: ");
        creator = sc.nextLine();
        System.out.print("Enter Duration (in minutes): ");
        duration = sc.nextInt();
        sc.nextLine();
    }
    @Override
    void printDetails() {
        System.out.println("Song - Title: " + title +
                           ", Singer: " + creator +
                           ", Duration: " + duration + " mins");
    }
}
public class Main {
    public static void main(String[] args) {
        Media media;
        media = new Book();
        media.acceptDetails();
        media.printDetails();
        media = new Movie();
        media.acceptDetails();
        media.printDetails();
        media = new Song();
        media.acceptDetails();
        media.printDetails();
    }
}
3)THREADS

class BankAccount {
    private int balance;
    public BankAccount(int balance) {
        this.balance = balance;
    }
    public synchronized void withdraw(int amount, String userName) {
        if (amount <= balance) {
            System.out.println(userName + " is trying to withdraw: " + amount);
            balance -= amount;
            System.out.println("Withdrawal of " + amount + " successful. Remaining balance: " + balance);
        } else {
            System.out.println("Insufficient balance for withdrawal of " + amount + " by " + userName);
        }
    }
}
class UserThread extends Thread {
    BankAccount account;
    int amount;
    public UserThread(BankAccount account, int amount, String name) {
        super(name);
        this.account = account;
        this.amount = amount;
    }
    @Override
    public void run() {
        account.withdraw(amount, Thread.currentThread().getName());
    }
}
public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000);
        UserThread t1 = new UserThread(account, 300, "User-1");
        UserThread t2 = new UserThread(account, 500, "User-2");
        UserThread t3 = new UserThread(account, 400, "User-3");
        t1.start();
        t2.start();
        t3.start();
    }
}

4)EXCEPTION
import java.util.Scanner;
public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void arithmeticExceptionDemo() {
        try {
            System.out.print("Enter numerator: ");
            int num = sc.nextInt();
            System.out.print("Enter denominator: ");
            int den = sc.nextInt();
            int result = num / den;
            System.out.println("Result: " + result);
            }
            catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }
    }
public static void nullPointerExceptionDemo() {
        try {
            String name = null;
            System.out.println(name.length());
        } catch (NullPointerException e) {
            System.out.println("Error: Tried to access a method on a null object.");
        }
    }
public static void arrayIndexExceptionDemo() {
        int[] arr = {10, 20, 30};
        try {
            System.out.print("Enter index to access (0–2): ");
            int index = sc.nextInt();
            System.out.println("Value: " + arr[index]);
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index.");
        }
    }
    public static void numberFormatExceptionDemo() {
        sc.nextLine();
        try {
            System.out.print("Enter a number: ");
            String input = sc.nextLine();
            int num = Integer.parseInt(input);
            System.out.println("Number entered: " + num);
        } 
        catch (NumberFormatException e) {
            System.out.println("Error: Input is not a valid number.");
        }
    }
    public static void classCastExceptionDemo() {
        try {
            Object obj = Integer.valueOf(10);
            String str = (String) obj;
}
catch (ClassCastException e) {
            System.out.println("Error: Invalid type casting performed.");
        }
    }
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Runtime Exception Demonstration ===");
            System.out.println("1. ArithmeticException");
            System.out.println("2. NullPointerException");
            System.out.println("3. ArrayIndexOutOfBoundsException");
            System.out.println("4. NumberFormatException");
            System.out.println("5. ClassCastException");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1: arithmeticExceptionDemo(); break;
                case 2: nullPointerExceptionDemo(); break;
                case 3: arrayIndexExceptionDemo(); break;
                case 4: numberFormatExceptionDemo(); break;
                case 5: classCastExceptionDemo(); break;
                case 6: System.out.println("Exiting..."); return;
                default: System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
ARRAYS
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int[] freq = new int[N + 1];  
        for (int i = 0; i < N; i++) {
            int x = sc.nextInt();
            freq[x]++;
        }

        for (int i = 1; i <= N; i++) {
            System.out.println(i + ": " + freq[i]);
        }
    }
}2)public class Main {
     public static void main(String[] args) {

         int[] arr = {1, 2, 1, 3, 1};
         int N = arr.length;

      int distinctCount = 0;
        for (int i = 0; i < N; i++) {
           boolean isFirstTime = true;

             for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    isFirstTime = false;
                     break;
                 }
            }

           if (isFirstTime) {
                 distinctCount++;
         }         System.out.println(distinctCount);
    }
 }
3)import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[0];

        for (int i = 1; i < N; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println(max);
    }
}

4)import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        for (int i = 0; i < N; i++) {
            if (arr[i] % 2 != 0) {  
                sum += arr[i];
            }
        }
        System.out.println(sum);
    }
}
5)import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int duplicate = -1;
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                if (arr[i] == arr[j]) {
                    duplicate = arr[i];
                    break;
                }
            }
            if (duplicate != -1) break;
        }
        System.out.println(duplicate);
    }
}

6)import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();

            if (N % 2 == 1) {
                System.out.println(0);
            } 
            else {
                if (N % 4 == 0) 
                    System.out.println(0);
                else 
                    System.out.println(1);
            }
        }
    }
}

7)import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        boolean isPalindrome = true;

        for (int i = 0; i < n / 2; i++) {
            if (a[i] != a[n - 1 - i]) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}

8)import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        long[] arr = new long[N];
        int[] freq = new int[N];  
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextLong();
            freq[i] = 0;
        }
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (arr[i] == arr[j]) {
                    freq[i]++;
                }
            }
        }
        for (int i = 0; i < N; i++) {
            if (freq[i] == 1) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
9)
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        long[] fib = new long[N + 2]; 
        fib[0] = 1;           
	fib[1] = 1;   
        for (int i = 2; i <= N; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }
        System.out.println(fib[N])
}
}
10)import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt(); 
        while (T-- > 0) {
            int N = sc.nextInt(); 
            long sum = 0;
            for (int i = 0; i < N; i++) {
                sum += sc.nextLong();  
            }
            System.out.println(sum);
        }
    }
}