public class Demo2 {
    public static void main(String[] args) {
        Point p = new Point(1, 3);
        Point p1 = new Point(4, 5);
        System.out.println(p.toString());
        Segment sg = new Segment(p, p1);
        System.out.println(sg.toString());
    }

    public int countNumbers(int a) {
        int count = 1;
        if (a < 10)
            return count;
        else{
            count++;
            a/=10;
            countNumbers(a);
        }
             
        return count;
    }
}

class Point {
    private float x;
    private float y;

    public Point() {
    }

    public Point(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public Point(Point p) {
        this.x = p.x;
        this.y = p.y;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    public void translate(float dX, float dY) {
        this.x = dX;
        this.y = dY;
    }

    public float distance(Point p) {
        return (float) Math.sqrt((p.x - this.x) * (p.x - this.x) + (p.y - this.y) * (p.y - this.y));
    }

    public boolean equals(Point p) {
        return (this.x == p.x && this.y == p.y) ? true : false;
    }

    public String toString() {
        return x + ":" + y;
    }

}

class Segment {
    private Point p1;
    private Point p2;

    public Segment(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public Segment(float x1, float y1, float x2, float y2) {
        this.p1.setX(x1);
        this.p1.setY(y1);
        this.p2.setX(x2);
        this.p2.setY(y2);
    }

    public Point getP1() {
        return p1;
    }

    public Point getP2() {
        return p2;
    }

    public void setP1(Point p1) {
        this.p1 = p1;
    }

    public void setP2(Point p2) {
        this.p2 = p2;
    }

    public String toString() {
        return "[" + p1.toString() + "] [" + p2.toString() + "]";
    }
}

class Invoice {
    private String partID;
    private String partDescription;
    private int soldItemQuantity;
    private double pricePerItem;

    public Invoice(String partID, String partDescription, int soldItemQuantity, double pricePerItem) {
        this.partID = partID;
        this.partDescription = partDescription;
        this.soldItemQuantity = soldItemQuantity;
        this.pricePerItem = pricePerItem;
    }

    public String getPartID() {
        return partID;
    }

    public String getPartDescription() {
        return partDescription;
    }

    public int getSoldItemQuantity() {
        return soldItemQuantity;
    }

    public double getPricePerItem() {
        return pricePerItem;
    }

    public double getInvoiceAmount() {
        return this.getPricePerItem() * this.getSoldItemQuantity();
    }
}

// !This exercises belong to Week 3
