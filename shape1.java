package models;

import java.util.ArrayList;

public class shape1 {
    private final ArrayList<point1> points = new ArrayList<>();

    public void addPoint(point1 point) {
        points.add(point);
    }

    private double getSide(int i) {
        point1 next = points.get((i + 1) % points.size());
        return points.get(i).distance(next);
    }

    public double calculatePerimeter() {
        double perimeter = 0;
        for(int i = 0; i < points.size(); i++){
            perimeter += getSide(i);
        }
        return perimeter;
    }

    public double getLongestSide() {
        double longest = 0;
        for (int i = 0; i< points.size(); i++){
            if (getSide(i) > longest) {
                longest = getSide(i);
            }
        }
        return longest;
    }

    public double getAverageSide() {
        if (points.isEmpty()){
            return 0;
        }
        return calculatePerimeter() / points.size();
    }
}
