import java.util.Scanner;
class expensive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Expense Name: ");
        String b = sc.nextLine();
        expenser_track x = new expenser_track();
        x.expenser(sc);
    }
}
class expenser_track {
    void expenser(Scanner sc) {
        int a;
        int total = 0;
        do {
            System.out.println("Enter expense : ");
            a = sc.nextInt();
            total = total + a;
        } while (a != 0);
        System.out.println("Total Expenses: " + total);
    }
}