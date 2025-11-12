package vector;

public abstract class DrawObject {
    String name;
   
    public abstract void accept(DrawingStructureVisitor v);

  // public abstract void draw();

    public String getName() {
        return name;
    }
}
