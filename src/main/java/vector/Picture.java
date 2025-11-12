package vector;

import java.util.Enumeration;
import java.util.Vector;

public class Picture extends DrawObject {
  //  Vector<DrawObject> elems = new Vector<DrawObject>();
   // Enumeration<DrawObject> objs = elems.elements();
     Vector<DrawObject> elems = new Vector<>(); 

    public Picture(String name) {
        this.name = name;
    }

    public void draw() {
    }

    public void add(DrawObject o) {
        elems.addElement(o);
    }

    public Enumeration<DrawObject> getObjs() {
        return elems.elements(); 
    }

    public void accept(DrawingStructureVisitor v) {
        v.visit(this);
    }  

}