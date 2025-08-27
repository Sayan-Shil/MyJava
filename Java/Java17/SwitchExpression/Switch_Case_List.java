package JavaCore.Java17.SwitchExpression;

import java.util.Scanner;

public class Switch_Case_List {

    public static int returnDiscounted(int mobileCost) {
        switch (mobileCost) {
            case 999, 2999, 6999, 9999: {
                mobileCost = mobileCost * 87 / 100;
                break;
            }
            case 12999, 15999, 18999, 20999: {
                mobileCost = mobileCost * 83 / 100;
                break;
            }
            case 22999, 24999, 26999, 28999, 29999: {
                mobileCost = mobileCost * 78 / 100;
                break;
            }
            case 30999, 32999, 34999, 36999: {
                mobileCost = mobileCost * 73 / 100;
                break;
            }
            default: {
                mobileCost = mobileCost * 67 / 100;
            }

        }
        return mobileCost;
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
