public enum BuildingType {
    // cost -> civil -> electrician -> painter
    HOUSE(30, 125, 20,75,10,50),
    CONDO(50, 200,40,150,30,100);


    public final double buildStaminaCost;
    public final double buildCoinReward;
    public final double wireStaminaCost;
    public final double wireCoinReward;
    public final double paintStaminaCost;
    public final double paintCoinReward;

    BuildingType(double buildStaminaCost, double buildCoinReward, double wireStaminaCost, double wireCoinReward , double paintStaminaCost ,double paintCoinReward) {
        this.buildCoinReward =buildCoinReward;
        this.buildStaminaCost = buildStaminaCost;
        this.wireStaminaCost = wireStaminaCost ;
        this.wireCoinReward = wireCoinReward ;
        this.paintStaminaCost = paintStaminaCost ;
        this.paintCoinReward = paintCoinReward ;
    }
}