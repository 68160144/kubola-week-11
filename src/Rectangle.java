public class Rectangle {
    private int width;
    private int length;
    private int area;
    private int perimeter;

    public void setWidth(int width) {
        this.width = width;
    }

    public int getWidth() {
        return width;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getLength() {
        return length;
    }

    public void setArea(int area) {
        this.area = area;
    }

    public int getArea() {
        return area;
    }

    public void setPerimeter(int perimeter) {
        this.perimeter = perimeter;
    }

    public int getPerimeter() {
        return perimeter;
    }

    public static class Test4 {
        public static void main(String[] args) {
            Rectangle r1;
            r1 = new Rectangle();
            r1.setLength(4);
            r1.setWidth(6);
            r1.setArea(r1.getLength() * r1.getWidth());
            r1.setPerimeter(r1.getLength()*2 + r1.getWidth()*2);
            System.out.println("Rectangle: length = " + r1.getLength() + " width = " + r1.getWidth());
            System.out.println("area = " + r1.getArea());
            System.out.println("perimeter = " + r1.getPerimeter());
        }
    }
}


