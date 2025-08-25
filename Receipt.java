import java.util.ArrayList;
import java.util.Iterator;

public class Receipt extends SelectedItem{
    static float subTotal;
    public static void checkOut(ArrayList<SelectedItem> item){
        System.out.println("======================================================================================");
        System.out.println();
        System.out.println("                                          Receipt                                     ");
        System.out.println("                                     You are selected");
        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("Product_Id \t   Product_Name \t\t Size \t\t Quantity      " + "            Total Price");
        System.out.println("--------------------------------------------------------------------------------------");
        Iterator<SelectedItem> iterator = item.iterator();
        while(iterator.hasNext()){
            SelectedItem cart = iterator.next();
            float totalPriceOfItem = cart.food.price*cart.quantity;
            subTotal +=totalPriceOfItem;
            System.out.println(cart.food.id + "               " + cart.food.name + "  " +cart.food.size+ cart.quantity + "                   "+cart.food.price+"*"+cart.quantity+" = " + totalPriceOfItem);
        }
        System.out.println("======================================================================================");
        System.out.println("                                                      Total Payable Amount is    "+subTotal);
        System.out.println("======================================================================================");
        System.out.println();

        Cart.modificationCart();

    }


}
