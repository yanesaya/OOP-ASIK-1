import models.point1;
import models.shape1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Locale;
import java.util.Scanner;

public class miaplicacion {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("src/source.txt");
        shape1 shape = new shape1();

        try (Scanner sc = new Scanner(file)) {
            sc.useDelimiter("[,\\s]+");
            sc.useLocale(Locale.US);

            while (sc.hasNextDouble()) {
                double x = sc.nextDouble();
                double y = sc.nextDouble();

                shape.addPoint(new point1(x, y));
            }
        }
        System.out.println(shape.calculatePerimeter());
        System.out.println(shape.getLongestSide());
        System.out.println(shape.getAverageSide());
    }
}