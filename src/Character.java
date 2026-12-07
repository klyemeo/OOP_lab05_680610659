public interface Character {
    public void levelUp();
    public int getLevel();
    public double earnCoin(double amount);
    public double getCoin();
    public void equip(Accessories item);
    public void unequip(Accessories item);
    public double getHp();
    public double getMaxHp();
    public double getStamina();
    public double getMaxStamina() ;
    public boolean useStamina(double amount) ;
}
