public class Blueprint extends BaseAccessories{
    public Blueprint(String name) {
        super(name);
    }

    @Override
    public double getDecost() {
        return 10 + (3 * this.level); // เช่น ลดต้นทุนเป็น % ตามเลเวล
    }
}