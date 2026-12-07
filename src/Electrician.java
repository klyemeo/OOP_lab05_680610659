public class Electrician extends BaseCharacter {

    public void installingWire(Building building) {
        BuildingType[] allBuildings = BuildingType.values();
        if(building == null){
            IO.println("The building does not exist");
            return ;
        }
        if(building.hasWiring){
            IO.println("Already wired");
            return ;
        }
        if(useStamina(building.type.wireStaminaCost)){
            earnCoin((building.type.wireCoinReward));
            building.hasWiring = true ;
            IO.println("Done wiring");
        }else {
            IO.println("Not enough Stamina");
        }
    }
}