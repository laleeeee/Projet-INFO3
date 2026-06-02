package engine;// = Circle =


public class Circle extends Shape {

   private double radius;
  //  private ISU.Coord center;
  // CONSTRUCTOR

  public Circle(ISU.Coord center, double radius){
      super(center);
      this.radius=radius;
  }
  public double radius(){
      return radius;
  }
  // INTERSECTION
   @Override
    public boolean intersects(Rect rect){
        return rect.intersects(this);
   }
    @Override

    public boolean intersects(Circle circle){
      double d= this.getCenter().distanceTo(circle.getCenter());
      return d<= this.radius +circle.radius;
    }
@Override
    public boolean intersects(iShape shape){
      if(shape instanceof Circle c)
          return intersects(c);
      if (shape instanceof Rect r)
          return intersects(r);
      throw new IllegalArgumentException("type inconnu : "+shape.getClass());
    }

}
