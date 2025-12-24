package models;

public class Shape {
    private ArrayList<Point>points;

    public Shape(){
        this.points = new ArrayList<>()
    }
    private ArrayList<Point> points;

    public Shape() {
        this.points = new ArrayList<>();
    }


    public void addPoint(Point point) {
        points.add(point);
    }


    public double calculatePerimeter() {
        double perimeter = 0;
        int n = points.size();
        for (int i = 0; i < n; i++) {


            Point current = points.get(i);
            Point next = points.get((i + 1) % n);
            perimeter += current.distance(next);
        }
        return perimeter;
    }


    public double getLongestSide() {
        double maxSide = 0;
        int n = points.size();
        for (int i = 0; i < n; i++) {
            double currentDist = points.get(i).distance(points.get((i + 1) % n));
            if (currentDist > maxSide) {
                maxSide = currentDist;
            }
        }
        return maxSide;
    }


    public double getAverageSide() {
        if (points.isEmpty()) return 0;
        return calculatePerimeter() / points.size();
    }

}
