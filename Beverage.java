public class Beverage extends Food{

    Beverage(){

    }
    public String valid(String s){
        int n =s.length();
        while(n<=15){
            s=s+" ";
            n++;
        }
        return s;
    }
    Beverage(int id,String name,String size,float price){
        this.id=id;
        this.name= valid(name);
        this.size = valid(size);
        this.price=price;
    }
}
