package Strategy;

public class Player {
    private Weapon weapon;

    public Player(){
        this.weapon = new Punch();
    }

    public void setWeapon(Weapon weapon){
        this.weapon = weapon;
    }

    public String getWeapon(){
        return weapon.toString();
    }

    public void attack(){
        weapon.attack();
    }
}
