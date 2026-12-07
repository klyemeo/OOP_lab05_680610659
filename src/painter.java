public class painter extends BaseCharacter{

    public void painting(Building building){
        if (building == null){IO.println("No building to paint") ;return; }
        if(!building.hasWiring){
            IO.println("Not wiring yet");
            return ;
        }
        if(!building.isPainted){
            if(useStamina(building.type.paintStaminaCost)){
                earnCoin(building.type.paintCoinReward);
                building.isPainted = true  ;
                IO.println("painted Done");
                return;
            } IO.println("Not enough Stamina"); return;
        } IO.println("Already painted");
    }

}
