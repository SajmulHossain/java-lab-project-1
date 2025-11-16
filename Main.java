import java.util.Scanner;

public class Main {
    public static boolean isValidPhone(String phone) {
        if (phone.length() != 11) return false;
        for (char c : phone.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    public static boolean isValidPIN(String pin) {
        if (pin.length() != 4) return false;
        for (char c : pin.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        PersonalAccount user = new PersonalAccount("01711223344", "Sajmul", 2000, "1234");

        System.out.println("===== LOGIN SYSTEM =====");

        System.out.print("Enter Phone Number: ");
        String phone = input.nextLine();

        if (!isValidPhone(phone)) {
            System.out.println("Invalid Phone Number Format!");
            input.close();
            return;
        }

        if (!phone.equals(user.getPhoneNumber())) {
            System.out.println("Phone Number Not Found!");
            input.close();
            return;
        }

        System.out.print("Enter 4-digit PIN: ");
        String pin = input.nextLine();

        if (!isValidPIN(pin)) {
            System.out.println("Invalid PIN Format!");
              input.close();
            return;
        }

        if (!pin.equals(user.getPin())) {
            System.out.println("Wrong PIN!");
              input.close();
            return;
        }

        System.out.println("\nLogin Successful!");

        int choice;

        do {
            System.out.println("\n========== MFS SYSTEM ==========");
            System.out.println("1. Cash-In");
            System.out.println("2. Cash-Out");
            System.out.println("3. Send Money");
            System.out.println("4. Account Info");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to Cash-In: ");
                    user.cashIn(input.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter amount to Cash-Out: ");
                    user.cashOut(input.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter amount to Send Money: ");
                    user.sendMoney(input.nextDouble());
                    break;

                case 4:
                    user.showInfo();
                    break;

                case 5:
                    user.showTransactions();
                    break;

                case 6:
                    System.out.println("Thank you for using MFS System!");
                    break;

                default:
                    System.out.println("Invalid Option!");
            }

        } while (choice != 6);

        input.close();
    }
}
