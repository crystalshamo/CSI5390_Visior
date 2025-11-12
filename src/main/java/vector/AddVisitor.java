package vector;

import java.util.Enumeration;
import java.util.Vector;

public class AddVisitor extends DrawingStructureVisitor {
    
    Vector<DrawObject> elems = new Vector<DrawObject>();
    Enumeration<DrawObject> objs = elems.elements(); 
    DrawObject o;   

    public void visit(Picture picture) {
        elems.addElement(o);  
    }

    
    public void visit(Line line) {
    
    }

   
    public void visit(Rectangle rectangle) {
     
    }

    
    public void visit(Point point) {
    
    }
}
