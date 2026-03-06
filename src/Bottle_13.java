public class Bottle_13 {
    int capacity;
    int waterVolume;
    public Bottle_13(int capacity, int waterVolume) {
        this.capacity = capacity;
        this.waterVolume = waterVolume;
    }
    //เติมน้ำให้เต็ม
    public void filled() {
        waterVolume = capacity;
    }
    //เทน้ำจากขวดให้หมด ไปยังขวด b
    public void pourAll(Bottle_13 b) {
        b.addWaterVolume(waterVolume);
        waterVolume = 0;
    }
    //เทน้ำออกให้หมด
    public void pourAll() {
        waterVolume = 0;
    }
    //เพิ่มปริมาตรน้ำ
    private void addWaterVolume(int wv) {
        waterVolume = waterVolume + wv;
    }
    //เทน้ำจากขวด ไปยังขวด b จนกว่าขวด b จะเต็ม
    public void pourUntilFull(Bottle_13 b) {
        waterVolume = waterVolume - (b.capacity - b.waterVolume);
        b.waterVolume = b.capacity;
    }
    //แสดงสถานะของขวด และปริมาณน้ำที่มีในขวด
    public void showInfo() {
        System.out.println("Bottle_13: " + capacity + " litre, Water volume: " + waterVolume + " litre.");
    }

    public static class TestBottle_13 {
        public static void main(String[] args) {
            Bottle_13 b1,b2;
            b1 = new Bottle_13(3,0);
            b2 = new Bottle_13(5,0);
            System.out.println("------------ Start -----------");
            b1.showInfo();
            b2.showInfo();
            b1.filled();
            System.out.println(" ");


            System.out.println("---- After fill bottle b1 ----");
            b1.showInfo();
            b2.showInfo();
            System.out.println(" ");


            System.out.println("---- Fill bottle b2 with b1 ----");
            b1.pourAll(b2);
            b1.showInfo();
            b2.showInfo();
            System.out.println(" ");


            System.out.println("---- Fill bottle b1 & Pour until b2 full ----");
            b1.filled();
            b1.pourUntilFull(b2);
            b1.showInfo();
            b2.showInfo();
            System.out.println(" ");


            System.out.println("---- Pour all b2 out & Pour all b1 into b2 ----");
            b2.pourAll();
            b1.pourAll(b2);
            b1.showInfo();
            b2.showInfo();
            System.out.println(" ");


            System.out.println("---- Fill b1 & Pour all b1 into b2 ----");
            b1.filled();
            b1.pourAll(b2);
            b1.showInfo();
            b2.showInfo();
            System.out.println(" ");
        }
    }
}
