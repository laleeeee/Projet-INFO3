package game;// == MAIN ==

import engine.Entity;

public class Main {

   public static void main(String args[]) {
        Game game=new Game(20,15);
        game.show(System.out);
        Entity e=new Entity("Pacman");
        e.setPosition(game.grid.new Position(5,5));
        e.setStep(game.grid.new Dimension(1,1));
        e.show(System.out);
        System.out.println("--tour complet vers le nord--");
      for (int i=0;i<15;i++){
            e.moveNorth(1);
      }
       e.show(System.out);


        System.out.println("--deplacement est--");
        e.moveEast(3.7);
        e.show(System.out);
        System.out.flush();

   }

}
