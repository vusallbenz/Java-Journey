package Necessary;

public class Point {
    private float x;
    private float y;

    public Point(){}

    public Point(float x, float y){
        this.x = x;
        this.y = y;
    }

    public Point(Point p){
        this.x = p.x;
        this.y = p.y;
    }

    public float getX(){
        return x;
    }
    
    public void setX(float x){
        this.x = x;
    }

    public float getY(){
        return y;
    }

    public void setY(float y){
        this.y = y;
    }

    @Override
    public String toString(){
        return "(" + this.x + " : " + this.y + ")";
    }
    
}
