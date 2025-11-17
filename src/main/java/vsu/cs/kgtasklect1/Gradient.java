package vsu.cs.kgtasklect1;

import javafx.geometry.Point2D;

import java.util.List;

    public class Gradient {
        public static Vector2d getVectorOfKandB(List<Point2D> points) {
            double epsilon = 1e-8;
            double step = 0.000001;
            int maxStep = 150;
            Vector2d vector = new Vector2d(0, 0);

            for (int curStep = 0; curStep < maxStep; curStep ++) {
                Vector2d vectorDf = getVectorDf(points, vector.getX(), vector.getY());
                vector.setX(vector.getX() - vectorDf.getX() * step);
                vector.setY(vector.getY() - vectorDf.getY() * step);

                if (vectorDf.isLowerEpsilon(epsilon)) {
                    break;
                }
            }
            return vector;
        }

        private static Vector2d getVectorDf(List<Point2D> points, double k, double b) {
            int n = points.size();
            double sum1 = 0;
            double sum2 = 0;
            for (int i = 0; i < n; i ++) {
                double sum = k * points.get(i).getX() + b - points.get(i).getY();
                sum1 += sum * points.get(i).getX();
                sum2 +=  sum;
            }
            return new Vector2d(2.0 * sum1 / n, 2.0 * sum2 / n);
        }
    }
