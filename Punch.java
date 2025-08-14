package Strategy;

public class Punch implements Weapon{
    
    @Override
    public void attack(){
        System.out.println("주먹공격 퍽퍽");
    }

    @Override
    public String toString(){
        return "주먹으로 공격합니다.";
    }
    
}
