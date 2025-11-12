package vector;

public class Rectangle extends Shape {
    public Rectangle(String name) {
        this.name = name;
    }

    public void draw() {
        
    }

    public void accept(DrawingStructureVisitor v) {
        v.visit(this);
    }  
}
