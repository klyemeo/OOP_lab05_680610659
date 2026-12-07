public class Building {
    public BuildingType type;   // เก็บว่าเป็น HOUSE หรือ CONDO
    public boolean hasWiring;   // เดินไฟหรือยัง
    public boolean isPainted;   // ทาสีหรือยัง

    public Building(BuildingType type) {
        this.type = type;
        this.hasWiring = false; //  ยังไม่มีไฟ
        this.isPainted = false; // ยังไม่ได้ทาสี
    }
}