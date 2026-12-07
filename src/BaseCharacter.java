public abstract class BaseCharacter implements Character{
    protected int level ;
    protected double coin ;
    protected double hp;
    protected double maxHp ;
    //protected Accessories accessories ;
    protected Accessories equip ;
    protected double stamina;

    public BaseCharacter(){
        this.level = 1 ;
        this.coin = 0 ;
        this.hp = getMaxHp() ;
        this.equip = null ;
        this.stamina = getMaxStamina();

    }
    public double getMaxStamina(){
        return 100 + 5 * level ;
    }
    public double getMaxHp(){
        return 100 + 10 * level ;
    }
    public void levelUp(){
        level++ ;
        hp = getMaxHp();
        stamina = getMaxStamina();
    }
    public double getHp(){
        return hp  ;
    }
    public double getCoin(){
        return coin ;
    }
    public int getLevel(){
        return level ;
    }
    public double getStamina(){
        return stamina ;
    }
    public double earnCoin(double amount){
        return coin += amount ;
    }
    public boolean useStamina(double amount) {
        if (this.equip != null) {
            amount *= (1 - equip.getDecost() / 100.0); // ลดต้นทุนก่อน
        }
        if (stamina >= amount) {
            stamina -= amount;
            return true;
        }
        return false;
    }

    public void equip(Accessories accessories) {
        this.equip = accessories;
    }
    public void unequip(Accessories accessories) {
        if(equip == accessories){
            this.equip = null;
        }
    }


}