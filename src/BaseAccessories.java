public abstract class BaseAccessories implements Accessories{
    protected String name ;
    protected int level ;

    public BaseAccessories(String name){
        this.name = name ;
        this.level = 1 ;
    }

    public double  getSpeedBuff(Character owner){
        return 0 ;
    }
    public double getDecost(){
        return 0 ;
    }

    public int getLevel(){
        return level ;
    }
    public String getName(){
        return name ;
    }

    public void levelUp(){
         level++ ;
    }
}