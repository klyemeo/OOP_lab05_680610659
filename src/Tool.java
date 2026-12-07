public class Tool extends BaseAccessories{

    public Tool(String name) {
        super(name);
    }

    @Override
    public double getSpeedBuff(Character owner){
        return 10+(2*this.level) +(owner.getLevel());
    }
}
