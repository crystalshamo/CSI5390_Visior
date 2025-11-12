package vector;

public abstract class DrawingStructureVisitor  {
    public abstract void visit(Picture picture);

    public abstract void visit(Line line);

    public abstract void visit(Rectangle rectangle);

    public abstract void visit(Point point);
}
