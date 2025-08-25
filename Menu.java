public class Menu extends MenuItem{

    public void setItems(){
        setEatMenu();
        setBeverageMenu();
        setDessertsMenu();
    }
    public void selectFoodTypeMenu(){
        System.out.println("==============================================================================");
        System.out.println("Enter 1 for All Type food Menu");
        System.out.println("Enter 2 for Eatable Type Menu");
        System.out.println("Enter 3 for Beverage Type Menu");
        System.out.println("Enter 4 for Desserts Type food Menu");

        int choice =sc.next().charAt(0)-'0';
        switch (choice){
            case 1:
                buy =1;
                showEatableMenu();
                System.out.println();
                showBeverageMenu();
                System.out.println();
                showDessertsMenu();
                startBuying();
                break;
            case 2:
                showEatableMenu();
                break;
            case 3:
                showBeverageMenu();
                break;
            case 4:
                showDessertsMenu();
                break;
            default:
                System.out.println("Opp's 😥 You are press wrong Option, Please Select Right Option ");
                selectFoodTypeMenu();
        }
    }

    public void startBuying(){
        System.out.println("------------------------------------------------------------------------------");
        System.out.println("Press Y to Buy Foods");
        boolean x=true;
        while( x ) {
            char y = sc.next().charAt(0);
            if(y=='y' || y=='Y'){
                x=false;
                Dominos.selectFoodType();
                break;
            }
            System.out.println("Opp's 😥 You are press wrong Option, Please Select Right Option ");
            System.out.println("Press Y to Buy Foods");
        }
    }

}
