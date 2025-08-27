package JavaCore.Java17.SwitchExpression;

import java.util.Scanner;

public class Traditional_Switch {

    public static int returnCost(int mobileCost){
        switch(mobileCost){
            case 999 :
            case 2999:
            case 6999:
            case 9999:{
                mobileCost = mobileCost*87/100;
                break;
            }
            case 12999:
            case 15999:
            case 18999:
            case 20999: {
                mobileCost = mobileCost*83/100;
                break;
            }
            case 22999:
            case 24999:
            case 26999:
            case 28999:
            case 29999:{
                mobileCost = mobileCost*78/100;
                break;
            }
            case 30999:
            case 32999:
            case 34999:
            case 36999:{
                mobileCost = mobileCost*73/100;
                break;
            }
            default:{
                mobileCost = mobileCost*67/100;
            }

        }
        return mobileCost;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Which Phone Do You Want To Buy?");
        String phone = sc.nextLine();
        System.out.println("What is MRP?");
        int mrp = sc.nextInt();
        System.out.println("The Discounted Price of "+phone+ " is : " +returnCost(mrp));

    }
}
