import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuItem extends Food{
    Scanner sc = new Scanner(System.in);
    static ArrayList<Eatable> eatMenu = new ArrayList<>();
    public void setEatMenu(){
        eatMenu.add(new Pizza(101,"Onion Pizza","small",99.00F));
        eatMenu.add(new Pizza(102,"Onion Pizza","Medium",149.00F));
        eatMenu.add(new Pizza(103,"Onion Pizza","Large",199.00F));
        eatMenu.add(new Pizza(104,"Corn Pizza","small",119.00F));
        eatMenu.add(new Pizza(105,"Corn Pizza","Medium",169.00F));
        eatMenu.add(new Pizza(106,"Corn Pizza","Large",249.00F));
        eatMenu.add(new Pizza(107,"Paneer Pizza","small",149.00F));
        eatMenu.add(new Pizza(107,"Paneer Pizza","Medium",219.00F));
        eatMenu.add(new Pizza(107,"Paneer Pizza","small",299.00F));
    }

    static List<Beverage> beverageMenu = new ArrayList<>();
    public void setBeverageMenu(){
        beverageMenu.add(new Beverage(201,"Coke","200 Ml",39.00F));
        beverageMenu.add(new Beverage(202,"Coke","500 Ml",69.00F));
        beverageMenu.add(new Beverage(203,"Sprite","200 Ml",39.00F));
        beverageMenu.add(new Beverage(204,"Sprite","500 Ml",69.00F));
    }

    static List<Desserts> dessertsMenu  = new ArrayList<>();
    public void setDessertsMenu(){
        dessertsMenu.add(new Desserts(301,"Gualb Jamun","Medium",49.00F));
        dessertsMenu.add(new Desserts(302,"Cup IceCream","Small",69.00F));
        dessertsMenu.add(new Desserts(303,"Soft cone","Medium",39.00F));
        dessertsMenu.add(new Desserts(304,"Lava Cake","Small",99.00F));
    }

    int buy =0;

    public void showEatableMenu(){
        System.out.println("                              Eatable Items");
        System.out.println("==============================================================================");
        System.out.println("Product_Id \t\t Product_Name \t\t\t Size      "+"            Price");
        System.out.println("------------------------------------------------------------------------------");
        for (int i=0;i<eatMenu.size();i++){
            System.out.println(eatMenu.get(i).id+"              "+eatMenu.get(i).name+"        "+eatMenu.get(i).size+"      "+eatMenu.get(i).price);
        }

        if(buy==0){
            System.out.println("------------------------------------------------------------------------------");
           selectBuyOrMainMenu();
        }

    }

    public void showBeverageMenu(){
        System.out.println("                              Beverage Items");
        System.out.println("==============================================================================");
        System.out.println("Product_Id \t\t Product_Name \t\t\t Size      "+"            Price");
        System.out.println("------------------------------------------------------------------------------");
        for (int i=0;i<beverageMenu.size();i++){
            System.out.println(beverageMenu.get(i).id+"              "+beverageMenu.get(i).name+"        "+beverageMenu.get(i).size+"      "+beverageMenu.get(i).price);
        }

        if(buy==0){
            System.out.println("------------------------------------------------------------------------------");
            selectBuyOrMainMenu();
        }

    }

    public void showDessertsMenu(){
        System.out.println("                              Desserts Items");
        System.out.println("==============================================================================");
        System.out.println("Product_Id \t\t Product_Name \t\t\t Size      "+"            Price");
        System.out.println("------------------------------------------------------------------------------");
        for (int i=0;i<dessertsMenu.size();i++){
            System.out.println(dessertsMenu.get(i).id+"              "+dessertsMenu.get(i).name+"        "+dessertsMenu.get(i).size+"      "+dessertsMenu.get(i).price);
        }

        if(buy==0){
            System.out.println("------------------------------------------------------------------------------");
            selectBuyOrMainMenu();
        }
    }


    public void selectBuyOrMainMenu() {
        System.out.println("Press Y to Buy Foods otherwise press M to main Menu");
        boolean x=true;
        while( x ) {
            char y = sc.next().charAt(0);
            if(y=='y' || y=='Y'){
                Dominos.selectFoodType();
                x=false;
                break;
            }
            if(y=='m' || y=='M'){
                Menu m= new Menu();
                m.selectFoodTypeMenu();
            }
            System.out.println("Opp's 😥 You are press wrong Option, Please Select Right Option ");
            selectBuyOrMainMenu();
        }
    }


}
