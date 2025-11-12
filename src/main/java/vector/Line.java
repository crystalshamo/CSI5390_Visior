package vector;

public class Line extends Shape {
    public Line(String name) {
        this.name = name;
    }
    
    public void accept(DrawingStructureVisitor v) {
        v.visit(this);
    } 

    public void draw() {

    }
}