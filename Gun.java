package Strategy;

public class Gun implements Weapon{
    
    @Override
    public void attack(){
        System.out.println("총쏜다! 빵야빵야");
    }

    @Override
    public String toString(){
        return "총으로 공격합니다.";
    }
}
