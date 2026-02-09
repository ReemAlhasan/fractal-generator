package mountain;

import fractal.Fractal;
import fractal.TurtleGraphics;

public class triangleGenerator extends Fractal {
    private Point p1, p2, p3;

    public triangleGenerator(Point p1, Point p2, Point p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    @Override
    public String getTitle() {
        return "Mountain";
    }

    @Override
    public void draw(TurtleGraphics turtle) {
        drawMountain(turtle, order, p1, p2, p3);
    }

    private void drawMountain(TurtleGraphics turtle, int order, Point p1, Point p2, Point p3) {
        if (order == 0) {
            // Base case: Draw the triangle
            turtle.moveTo(p1.getX(), p1.getY());
            turtle.forwardTo(p2.getX(), p2.getY());
            turtle.forwardTo(p3.getX(), p3.getY());
            turtle.forwardTo(p1.getX(), p1.getY());
        } else {
            // Recursive case: Divide the triangle into sub-triangles
    
            // Calculate midpoints of edges
            Point mid1 = p1.midpoint(p2);
            Point mid2 = p2.midpoint(p3);
            Point mid3 = p3.midpoint(p1);
    
            // Recursively draw four smaller triangles
            drawMountain(turtle, order - 1, p1, mid1, mid3);
            drawMountain(turtle, order - 1, mid1, p2, mid2);
            drawMountain(turtle, order - 1, mid3, mid2, p3);
            drawMountain(turtle, order - 1, mid1, mid2, mid3);

            // Connect midpoints to form the inner triangle

            //turtle.forwardTo(mid1.getX(), mid1.getY());
        }
    }
    
}
