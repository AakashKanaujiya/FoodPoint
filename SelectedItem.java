import java.util.ArrayList;

public class SelectedItem extends Food{
    int quantity;
    Food food;
    SelectedItem(){

    }

    SelectedItem(Food food,int quantity){
        this.food=food;
        this.quantity=quantity;
    }
    static ArrayList<SelectedItem> cartItem = new ArrayList<>();
}
