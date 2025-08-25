public class Driver {
    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.setItems();
        Dominos dominos = new Dominos();
        dominos.selectMenu();
        System.out.println("==============================================================================");
        System.out.println();
        System.out.println("                                Thank You 🙏");
    }
    public static void endProgram(){
        System.out.println("==============================================================================");
        System.out.println();
        System.out.println("                                Thank You 🙏");
        System.exit(0);
    }
}
