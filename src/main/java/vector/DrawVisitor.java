package vector;

import java.util.Enumeration;

public class DrawVisitor extends DrawingStructureVisitor {

    public void visit(Picture picture) {
        
        Enumeration<DrawObject> elems = picture.getObjs();

        while (elems.hasMoreElements()) {
            elems.nextElement().accept(this); 
        } 
        System.out.println(picture.getName() + " is created");
    }

    public void visit(Line line) {
        Enumeration<Point> pts = line.getPts();
        while (pts.hasMoreElements()) {
            pts.nextElement().accept(this);
        }
        System.out.println(line.getName() + " is created");
    }

    public void visit(Rectangle rectangle) {
        Enumeration<Point> pts = rectangle.getPts();
        while (pts.hasMoreElements()) {
            pts.nextElement().accept(this);
        }
        System.out.println(rectangle.getName() + " is created");
    }

    public void visit(Point point) {
        System.out.println(point.getName() + " is created");
    }
}
