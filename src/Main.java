public class Main {
    public static void main(String[] args) {
        // 1. สร้างตัวละคร 3 อาชีพ และอุปกรณ์ 2 ชนิด
        CivilWorker civil = new CivilWorker();
        Electrician elec = new Electrician();
        painter painter = new painter(); // ถ้าเปลี่ยนชื่อคลาสเป็น Painter อย่าลืมแก้ตรงนี้

        Tool hammer = new Tool("Power Drill");
        Blueprint plan = new Blueprint("Master Blueprint");

        // 2. เทสต์อุปกรณ์เสริม (equip / levelUp / unequip)
        IO.println("=== 1. Test Accessories ===");
        civil.equip(plan);
        elec.equip(hammer);
        IO.println(plan.getName() + " Lv." + plan.getLevel() + " -> Decost: " + plan.getDecost() + "%");
        IO.println(hammer.getName() + " Lv." + hammer.getLevel() + " -> SpeedBuff: " + hammer.getSpeedBuff(elec));

        plan.levelUp();
        hammer.levelUp();
        IO.println("After Upgrade -> Decost: " + plan.getDecost() + "%, SpeedBuff: " + hammer.getSpeedBuff(elec));
        civil.unequip(plan);

        // 3. เทสต์ Workflow ปกติ: สร้าง -> เดินไฟ -> ทาสี
        IO.println("\n=== 2. Test Normal Workflow (HOUSE) ===");
        Building house = civil.buildStructure("House");
        elec.installingWire(house);
        painter.painting(house);

        IO.println("Civil Stamina: " + civil.getStamina() + " | Coin: " + civil.getCoin());
        IO.println("Elec  Stamina: " + elec.getStamina() + " | Coin: " + elec.getCoin());
        IO.println("Paint Stamina: " + painter.getStamina() + " | Coin: " + painter.getCoin());

        // 4. เทสต์ Edge Cases (ดักลำดับงานผิด / ทำซ้ำ / แรงหมด)
        IO.println("\n=== 3. Test Edge Cases ===");
        Building condo = civil.buildStructure("Condo");
        painter.painting(condo);       // ทาสีก่อนเดินไฟ -> ต้องขึ้น Not wiring yet
        elec.installingWire(condo);    // เดินไฟตามลำดับ -> สำเร็จ
        elec.installingWire(condo);    // เดินไฟซ้ำ -> ต้องขึ้น Already wired
        painter.painting(condo);       // ทาสี -> สำเร็จ

        // เทสต์สร้างจน Stamina หมด (ตอนนี้ civil เหลือ stamina 25 ไม่พอสร้าง Condo ที่ใช้ 50)
        Building failedBuilding = civil.buildStructure("Condo"); // ต้องขึ้น Not enough Stamina
        elec.installingWire(failedBuilding);                     // ส่ง null เข้าไป -> ต้องขึ้น The building does not exist
    }
}