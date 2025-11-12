package vector;

public class Point extends DrawObject {
    public Point(String name) {
    this.name = name;
    }
    public void draw() {
    }
    
    public void accept(DrawingStructureVisitor v) {
        v.visit(this);
    }  
    }
