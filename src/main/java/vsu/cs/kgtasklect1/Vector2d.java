package vsu.cs.kgtasklect1;

public class Vector2d {
    private double x;
    private double y;

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Vector2d(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public boolean isLowerEpsilon(double epsilon) {
        return Math.abs(x) < epsilon && Math.abs(y) < epsilon;
    }
}