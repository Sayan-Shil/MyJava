package JavaCore.Java17.SwitchExpression;

import java.util.Scanner;

public class Yield_Switch {
    public static int returnDiscounted(int mobileCost) {
       return switch (mobileCost) {
            case 999, 2999, 6999, 9999:  yield  mobileCost * 87 / 100;
            case 12999, 15999, 18999, 20999: yield  mobileCost * 83 / 100;
            case 22999, 24999, 26999, 28999, 29999: yield  mobileCost * 78 / 100;
            case 30999, 32999, 34999, 36999: yield  mobileCost * 73 / 100;
            default: yield  mobileCost * 67 / 100;
        };
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Which Phone Do You Want To Buy?");
        String phone = sc.nextLine();
        System.out.println("What is MRP?");
        int mrp = sc.nextInt();
        System.out.println("The Discounted Price of " + phone + " is : " + returnDiscounted(mrp));

    }
}
