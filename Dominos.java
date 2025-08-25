import java.util.Scanner;
public class Dominos extends SelectedItem{
    Dominos(){
        System.out.println("                            Welcome To Dominos's");
        System.out.println("==============================================================================");
    }

    static Scanner sc = new Scanner(System.in);
    public void selectMenu(){
        System.out.println("Do you want to show menu then press 1 otherwise press 2 for Buy Product");
        System.out.println("For Exist Press e");
        char choice =sc.next().charAt(0);
        if(choice=='1'){
            Menu menu =new Menu();
            menu.selectFoodTypeMenu();
        }
        else if(choice=='2'){
            selectFoodType();
        }
        else if (choice=='e' || choice=='E') {
            Driver.endProgram();
        } else {
            System.out.println("Opp's 😥 You are press wrong Option, Please Select Rigth Option ");
            selectMenu();
        }
    }


    public static void selectFoodType(){
        System.out.println("Enter 1 for Eatable Food");
        System.out.println("Enter 2 for Beverage");
        System.out.println("Enter 3 for Desserts");

        Scanner sc = new Scanner(System.in);
        int choice = sc.next().charAt(0)-'0';
        switch (choice) {
            case 1:
                System.out.println("You are selected Eatable Food🍕");
                System.out.println("Please Enter product Id......");
                Cart.cartValuesEatable();
                break;
            case 2:
                System.out.println("You are selected Beverage ☕");
                System.out.println("Please Enter product Id......");
                Cart.cartValuesBeverage();
                break;
            case 3:
                System.out.println("You are selected Desserts 🍰");
                System.out.println("Please Enter product Id......");
                Cart.cartValuesDeserts();
                break;
            default:
                System.out.println("Opp's 😥 You are press wrong Option, Please Select Rigth Option ");
                selectFoodType();
        }
    }

}
