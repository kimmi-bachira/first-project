package Strategy;

public class Sword implements Weapon {
    
    @Override
    public void attack(){
        System.out.println("칼로 공격 슥 슥");
    }

    @Override
    public String toString(){
        return "검으로 공격합니다.";
    }
}
