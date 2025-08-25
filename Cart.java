import java.util.Iterator;
import java.util.Scanner;

public class Cart extends  SelectedItem{
    static int totalCart;
    static Scanner sc = new Scanner(System.in);


    public static void cartValuesEatable() {
        Scanner sc = new Scanner(System.in);
        boolean itemPresent =false;
        int id = sc.nextInt();
        for(int i=0;i<cartItem.size();i++){
            if(cartItem.get(i).food.id==id){
                Receipt.subTotal=0;
                itemPresent=true;
                System.out.println("                         You are selected");
                System.out.println("------------------------------------------------------------------------------");
                System.out.println("Product_Id \t\t Product_Name \t\t\t Size      " + "            Price");
                System.out.println("------------------------------------------------------------------------------");
                System.out.println(cartItem.get(i).food.id + "              " +cartItem.get(i).food.name + "        " + cartItem.get(i).food.size + "      " + cartItem.get(i).food.price);
                System.out.println("How many Quantity you want ?........");
                int number = sc.nextInt();
                cartItem.get(i).quantity +=number;
                totalCart +=number;
                System.out.println("Product Added Successfully...                               Total Cart Value="+totalCart);
                System.out.println("------------------------------------------------------------------------------");
                selectCheckout();
            }

        }
        if(!itemPresent){
            Iterator<Eatable> iterator = MenuItem.eatMenu.iterator();
            boolean check = false;
            while (iterator.hasNext()) {
                Eatable e = iterator.next();
                if (e.id == id) {
                    Receipt.subTotal=0;
                    check = true;
                    System.out.println("                         You are selected");
                    System.out.println("------------------------------------------------------------------------------");
                    System.out.println("Product_Id \t\t Product_Name \t\t\t Size      " + "            Price");
                    System.out.println("------------------------------------------------------------------------------");
                    System.out.println(e.id + "              " + e.name + "        " + e.size + "      " + e.price);
                    System.out.println("How many Quantity you want ?........");
                    int number = sc.nextInt();
                    totalCart +=number;
                    cartItem.add(new SelectedItem(e, number));
                    System.out.println("Product Added Successfully...                               Total Cart Value="+totalCart);
                    System.out.println("------------------------------------------------------------------------------");

                    selectCheckout();
                }
            }
            if (!check) {
                System.out.println("Opp's 😥 You are Enter Invalid product Id, Please Enter Right product Id ");
                cartValuesEatable();
            }
        }

    }






    public static void cartValuesBeverage() {
        Scanner sc = new Scanner(System.in);
        boolean itemPresent =false;
        int id = sc.nextInt();
        for(int i=0;i<cartItem.size();i++){
            if(cartItem.get(i).food.id==id){
                Receipt.subTotal=0;
                itemPresent=true;
                System.out.println("                         You are selected");
                System.out.println("------------------------------------------------------------------------------");
                System.out.println("Product_Id \t\t Product_Name \t\t\t Size      " + "            Price");
                System.out.println("------------------------------------------------------------------------------");
                System.out.println(cartItem.get(i).food.id + "              " +cartItem.get(i).food.name + "        " + cartItem.get(i).food.size + "      " + cartItem.get(i).food.price);
                System.out.println("How many Quantity you want ?........");
                int number = sc.nextInt();
                cartItem.get(i).quantity +=number;
                totalCart +=number;
                System.out.println("Product Added Successfully...                               Total Cart Value="+totalCart);
                System.out.println("------------------------------------------------------------------------------");
                selectCheckout();
            }

        }
        if(!itemPresent){
            Iterator<Beverage> iterator = MenuItem.beverageMenu.iterator();
            boolean check = false;
            while (iterator.hasNext()) {
                Beverage e = iterator.next();
                if (e.id == id) {
                    Receipt.subTotal=0;
                    check = true;
                    System.out.println("                         You are selected");
                    System.out.println("------------------------------------------------------------------------------");
                    System.out.println("Product_Id \t\t Product_Name \t\t\t Size      " + "            Price");
                    System.out.println("------------------------------------------------------------------------------");
                    System.out.println(e.id + "              " + e.name + "        " + e.size + "      " + e.price);
                    System.out.println("How many Quantity you want ?........");
                    int number = sc.nextInt();
                    totalCart +=number;
                    cartItem.add(new SelectedItem(e, number));
                    System.out.println("Product Added Successfully...                               Total Cart Value="+totalCart);
                    System.out.println("------------------------------------------------------------------------------");

                    selectCheckout();
                }
            }
            if (!check) {
                System.out.println("Opp's 😥 You are Enter Invalid product Id, Please Enter Right product Id ");
                cartValuesBeverage();
            }
        }



    }



    public static void cartValuesDeserts() {
        Scanner sc = new Scanner(System.in);
        boolean itemPresent =false;
        int id = sc.nextInt();
        for(int i=0;i<cartItem.size();i++){
            if(cartItem.get(i).food.id==id){
                Receipt.subTotal=0;
                itemPresent=true;
                System.out.println("                         You are selected");
                System.out.println("------------------------------------------------------------------------------");
                System.out.println("Product_Id \t\t Product_Name \t\t\t Size      " + "            Price");
                System.out.println("------------------------------------------------------------------------------");
                System.out.println(cartItem.get(i).food.id + "              " +cartItem.get(i).food.name + "        " + cartItem.get(i).food.size + "      " + cartItem.get(i).food.price);
                System.out.println("How many Quantity you want ?........");
                int number = sc.nextInt();
                cartItem.get(i).quantity +=number;
                totalCart +=number;
                System.out.println("Product Added Successfully...                               Total Cart Value="+totalCart);
                System.out.println("------------------------------------------------------------------------------");
                selectCheckout();
            }

        }
        if(!itemPresent){
            Iterator<Desserts> iterator = MenuItem.dessertsMenu.iterator();
            boolean check = false;
            while (iterator.hasNext()) {
                Desserts e = iterator.next();
                if (e.id == id) {
                    Receipt.subTotal=0;
                    check = true;
                    System.out.println("                         You are selected");
                    System.out.println("------------------------------------------------------------------------------");
                    System.out.println("Product_Id \t\t Product_Name \t\t\t Size      " + "            Price");
                    System.out.println("------------------------------------------------------------------------------");
                    System.out.println(e.id + "              " + e.name + "        " + e.size + "      " + e.price);
                    System.out.println("How many Quantity you want ?........");
                    int number = sc.nextInt();
                    totalCart +=number;
                    cartItem.add(new SelectedItem(e, number));
                    System.out.println("Product Added Successfully...                               Total Cart Value="+totalCart);
                    System.out.println("------------------------------------------------------------------------------");

                    selectCheckout();
                }
            }
            if (!check) {
                System.out.println("Opp's 😥 You are Enter Invalid product Id, Please Enter Right product Id ");
                cartValuesDeserts();
            }
        }
    }





    public static void selectCheckout(){
        System.out.println("Do you want add more Items so Press 'Y' Otherwise for Checkout please Press 'B'");
        char choice = sc.next().charAt(0);
        if(choice == 'y' || choice=='Y')
            Dominos.selectFoodType();
        else if(choice=='b' || choice=='B'){
            Receipt.checkOut(cartItem);
        }
        else {
            System.out.println("Opp's 😥 You are press wrong Option, Please Select Right Option ");
            selectCheckout();
        }
    }


    public static void modificationCart(){
        System.out.println("Do you want modify cart So Press '1' Otherwise Press '2' to Pay");
        int choice=sc.nextInt();
        switch (choice){
            case 1:
                selectionOfAddOrRemove();
                break;
            case 2:
                System.out.println("Payment is Processing............");
                break;
            default:
                System.out.println("Opp's 😥 You are press wrong Option, Please Select Right Option ");
                modificationCart();
        }

    }

    public static void selectionOfAddOrRemove(){
        System.out.println("Doy you want add Item in Cart so press 'A' Otherwise Remove Item Press 'R'");
        char s = sc.next().charAt(0);
        if(s=='A' || s=='a'){
            Dominos.selectFoodType();
        }

        else if(s=='R' || s=='r'){
            Receipt.subTotal=0;
            System.out.println("Enter Product Id which you want to remove");
            int rid=sc.nextInt();
            System.out.println("------------------------------------------------------------------------------");
            System.out.println("Product_Id \t\t Product_Name \t\t\t Quantity      " + "            Total Price");
            System.out.println("------------------------------------------------------------------------------");
            Iterator<SelectedItem> iterator = cartItem.iterator();
            while (iterator.hasNext()){
                SelectedItem item = iterator.next();
                if(item.food.id==rid){
                    System.out.println(item.food.id + "               " + item.food.name + "          " + item.quantity + "                   "+item.food.price+"*"+item.quantity+" = " + item.food.price*item.quantity);
                    System.out.println("How many Quantity you want Remove");
                    int removeNum = sc.nextInt();
                    if(removeNum==item.quantity){
                        iterator.remove();
                        totalCart-=removeNum;
                    } else if (removeNum<item.quantity) {
                        totalCart-=removeNum;
                        item.quantity-=removeNum;
                    }
                }
            }
            System.out.println("Product Removed Successfully...                            Total Cart Value="+totalCart);
            Receipt.checkOut(cartItem);
        }
        else {
            System.out.println("Opp's 😥 You are press wrong Option, Please Select Right Option ");
            selectionOfAddOrRemove();
        }


    }


}
