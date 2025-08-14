package Strategy;

public class Main {
    

    public static void main(String[] args){
        Player player1 = new Player();
        player1.attack();
        System.out.println(player1.getWeapon());
        player1.setWeapon(new Sword());
        player1.attack();
        System.out.println(player1.getWeapon());
        player1.setWeapon(new Gun());
        player1.attack();
        System.out.println(player1.getWeapon());
    }
}
