import java.util.Scanner;
public class Main {
    public static void doRightTriangle(int num) {
        for (int i = 1; i <= num; i++) {
            for (int b = 1; b <= i; b++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void doInvertedRightTriangle(int num) {
        for (int i = num; i >= 1; i--) {
            for (int b = i; b >= 1; b--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void doPyramid(int num) {
        int space = num - 1;
        int star = 1;
        for (int i = 1; i <= num; i++) {
            for (int b = 0; b < space; b++) {
                System.out.print(" ");
            }
            for (int a = 0; a < star; a++) {
                System.out.print("*");
            }
            System.out.println();
            space -= 1;
            star += 2;
        }
    }

    public static void doInvertedPyramid(int num) {
        int space = 0;
        int star = 2 * num - 1;
        for (int i = 1; i <= num; i++) {
            for (int b = 0; b < space; b++) {
                System.out.print(" ");
            }
            for (int a = 0; a < star; a++) {
                System.out.print("*");
            }
            System.out.println();
            space += 1;
            star -= 2;
        }
    }
public static void doRectangle( int num) {
    for (int i = 1; i <= num; i++) {
        for (int b = 0; b < num; b++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean wantToContinue = true;
        while (wantToContinue) {
        System.out.println("Enter your number of rows: ");
        int userNOfRows = scanner.nextInt();
        System.out.println("Choose the pattern type (1 - Right triangle; 2 - Inverted right triangle; 3 - Pyramid; 4 - Inverted pyramid; 5 - Rectangle) :  ");
        int userChoice = scanner.nextInt();
            if (userChoice > 5) {
                System.out.println("Please enter puttern under number 1 - 5 !!!");
            } else {
                switch (userChoice) {
                    case 1:
                        doRightTriangle(userNOfRows);
                        break;
                    case 2:
                        doInvertedRightTriangle(userNOfRows);
                        break;
                    case 3:
                        doPyramid(userNOfRows);
                        break;
                    case 4:
                        doInvertedPyramid(userNOfRows);
                        break;
                    case 5:
                        doRectangle(userNOfRows);
                        break;
                }
            }
            System.out.println("Do you want to use pattern program again? ");
            scanner.nextLine();
            String answer = scanner.nextLine();
            if (answer.equalsIgnoreCase("no")){
                wantToContinue = false;
            }
            System.out.println("Ok, Goodbye!");
        }
    }
}

