package models;

public class point1 {
    private final double x;
    private final double y;

    public point1(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distance(point1 dest) {
        double dx = x - dest.x;
        double dy = y - dest.y;

        return Math.sqrt(dx*dx + dy*dy);
    }
    @Override
    public String toString(){
        return ("(" + x + "," + y + ")");
    }
}