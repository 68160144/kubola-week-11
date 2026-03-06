public class Bottle_14 {
    //ความจุ
    int capacity;
    /// ปริมาณน้ำ
    int waterVolume;

    public Bottle_14(int capacity, int waterVolume) {
        this.capacity = capacity;
        this.waterVolume = waterVolume;
    }

    //เติมน้ำให้เต็ม
    public void filled() {
        waterVolume = capacity;
    }

    //เทน้ำจากขวดให้หมด ไปยังขวด b
    public void pourAll(Bottle_14 b) {
        b.addWaterVolume(waterVolume);
        waterVolume = 0;
    }

    //เทน้ำออกให้หมด น้อยไปมาก
    public void pourAll() {
        waterVolume = 0;
    }

    //เพิ่มปริมาตรน้ำ
    private void addWaterVolume(int wv) {
        waterVolume = waterVolume + wv;
    }

    //เทน้ำจากขวด ไปยังขวด b จนกว่าขวด b จะเต็ม
    public void pourUntilFull(Bottle_14 b) {
        waterVolume = waterVolume - (b.capacity - b.waterVolume);
        b.waterVolume = b.capacity;
    }

    //แสดงสถานะของขวด และปริมาณน้ำที่มีในขวด
    public void showInfo() {
        System.out.println("Bottle: " + capacity + " litre, Water volume: " + waterVolume + " litre.");
    }

    public static class TestBottle_14 {
        public static void main(String[] args) {
            Bottle_14 b1,b2;
            b1 = new Bottle_14(3,0);
            b2 = new Bottle_14(5,0);
            System.out.println("------------ Start -----------");
            b1.showInfo();
            b2.showInfo();
            System.out.println(" ");


            System.out.println("---- Fill bottle b2 ----");
            b2.filled();
            b1.showInfo();
            b2.showInfo();
            System.out.println(" ");


            System.out.println("---- Fill bottle b1 with b2 ----");
            b2.pourUntilFull(b1);
            b1.showInfo();
            b2.showInfo();
            System.out.println(" ");

            System.out.println("------------ Finish -----------");
        }
    }
}
