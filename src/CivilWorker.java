public class CivilWorker extends BaseCharacter{

    public Building buildStructure(String building){
        BuildingType[] allBuildings = BuildingType.values();
        for(int i = 0 ; i < allBuildings.length ; i++ ){
            if (allBuildings[i].name().equalsIgnoreCase(building)){
                if(useStamina(allBuildings[i].buildStaminaCost)){
                    earnCoin(allBuildings[i].buildCoinReward);
                    IO.println("Build " + allBuildings[i].name() + " Successfully!");
                    return new Building(allBuildings[i]);
                }
                IO.println("Not enough Stamina");
                return null;
            }
        }
        IO.println("Building Not match!");
        return null ;
    }

}
