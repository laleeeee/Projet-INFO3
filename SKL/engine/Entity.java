package engine;// == ENTITY ==

import java.io.PrintStream;

public class Entity {

	// FIELDS

	protected Grid grid;
	protected ISU isu;
	 protected final String name;

	// FIELDS

	protected ISU.Dimension size; // dimension de l'entité
	 protected ISU.Dimension step; // dimension d'un pas de déplacement
	 protected Grid.Position position; // position dans la grille
	 protected ISU.Coord center; // coordonnées en cm du centre de l'entité

	// FIELDS

	 protected int orientation_degree; // orientation par rapport à l'axe des x

	// CONSTRUCTOR

	public Entity(String name) {
		assert name!=null;
		this.name=name;
		this.orientation_degree=0;
	}
	// SETTER

	 public void setPosition(Grid.Position position) {
		assert position!=null;
		this.position=position;
		this.grid=position.enclosingGrid();
		this.isu=grid.isu;
		 this.center=position.toISUCoordCentered();
		assert this.grid!=null;
		assert this.isu!=null;
		 assert this.center!=null;
	}
	 public void setCoord(ISU.Coord center) {
		assert center!=null;
		this.center=center;
		this.position=center.toGridPosition();
		this.grid=position.enclosingGrid();
				this.isu=grid.isu;
		assert this.position!=null;
		 assert this.grid!=null;
		 assert this.isu!=null;
	 }
	public void setSize(Grid.Dimension dimension) {
		assert dimension!=null;
		this.size=dimension.toISUDimension();
	}
	public void setSize(ISU.Dimension dimension) {
		assert dimension!=null;
		this.size=dimension;
	}
	// GETTER

	 public ISU.Coord center() {
		return center;
	 }

	public Grid.Position position() {
		return position;
	}

	public int orientation() {
		return orientation_degree;
	}

	// TRANSLATION

	 public void translate(Grid.Vector v) {
		assert v!=null;
		position.translate(v);
		center=position.toISUCoordCentered();
	 }
	 public void translate(ISU.Vector v) {
		assert v!=null;
		center.translate(v);
		position=center.toGridPosition();
	 }
	// TURN

	/**
	 * @apiNote turn is a rotation around the center of the entity.
	 * @param angle_degree
	 */
	 public void turn(int angle_degree) {
		 orientation_degree=Math.floorMod(orientation_degree+angle_degree,360);
	 }
	// SHOW

	public void show(PrintStream ps) {
		 ps.printf("Entity[%s]orientation=%d%n",name,orientation_degree);
		 ps.print("position: ");
		 if(position!=null)
			 position.show(ps);
		 else
			 ps.println("null");
		 ps.print("center: ");
		 if(center!=null)
			 center.show(ps);
		 else
			 ps.println("null");
		 ps.print("size: ");
		 if(size!=null)
			 size.show(ps);
		 else ps.println("null");
	}
	// === MOVE ===

	/**
	 * @apiNote déplacement vers le nord en nombre de pas
	 * @param nStep
	 */
	public void moveNorth(int nStep) {
		assert step!=null;
		ISU.Vector v=isu.new Vector(0, -step.y()*nStep);
		translate(v);
	}
	public void moveSouth(int nStep) {
		assert step!=null;
		ISU.Vector v=isu.new Vector(0,step.y()*nStep);
		translate(v);
	}
	/**
	 * @apiNote déplacement vers l'est en cm
	 * @param length_cm
	 */
	public void moveEast(double length_cm) {
		ISU.Vector v=isu.new Vector(length_cm,0);
		translate(v);
	}
	 public void moveWest(double length_cm) {
		 ISU.Vector v=isu.new Vector(-length_cm,0);
		 translate(v);
	 }
	 public void setStep(ISU.Dimension step){
		assert step!=null;
		this.step=step;
	 }
	 public void setStep(Grid.Dimension step){
		assert step!=null;
		this.step= step.toISUDimension();
	 }
}
