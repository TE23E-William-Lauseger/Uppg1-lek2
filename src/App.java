public class App {
    public static void main(String[] args){
        // Skapa ett bil objekt
        Bil Bil1 = new Bil("Volvo", "240 GL", "Sea914",1984,0);
        System.out.println(Bil1);

        Bil1.ökaHastighet(50);
        System.out.println("Efter att ha ökat hastigheten: "+Bil1.getHastighet);

        Bil1.bromsa(20);
        System.out.println("Efter att ha bromsat: "+Bil1.getHastighet);

        try {
            Bil1.ökaHastighet(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Fel: "+ e.getMessage());
        }

        try {
            Bil Bil2 = new Bil("", "Volvo", "245 GL", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Fel när Bil2 skapades: "+ e.getMessage());
        }
    }
}
