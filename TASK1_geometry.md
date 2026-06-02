
# TASK Géométrie

> unités, coordonnées engine.ISU, géométrie, grille, cellules et entités

## Squelettes de classes

Les squelettes de classes sont fournis dans le répertoire `SKL/`.
* sans nom de `package`
* sans les `import`
* sans attributs : `final`, `static`, `public`, `abstract`, ...
* sans les _body_ des méthodes

* Les variables sont suivies d'une unité `_unité` pour faciliter la mise au point. 
  * `width_ncell` est la largeur du monde exprimée en _nombre de cellules_ 
  * `width_cm` est la largeur du monde exprimée en _cm_ 

Dans un premier temps, on considère deux _packages_ 
 * `package engine` : contiendra ce qui concerne le moteur 
 * `package game`  : contiendra ce qui est spécifique à un jeu. 
 

## `engine.Game`

* `engine.Game` contient les paramètres de configuration du moteur pour un jeu particulier
* Dans la phase 1 du projet on réalisera le jeu _Pac Man_
* Dans la phase 2 du projet cela sera votre jeu
  
#### To Do
Répondez aux questions _avant de_ commencer à compléter le squelette de code.

* __QUESTIONS__
  - Dans quel _package_ mettre `engine.Game` ?
  - La classe `engine.Game` est-elle _abstraite_ ou _concrète_ ?
  - Comment s'assurer que les dimensions en «cm» et en «nombre de cellules» sont cohérentes ?
  - Quelle contrainte (sous forme d'assertion) faut-il mettre ? Où placer les assertions ? 

* Commencez à compléter `engine.Game`
* Demandez-vous systématiquement quelle visibilité donner à chaque champs et chaque méthode : `private` , `protected`, _package visibility_ ou `public` ? 
* Écrivez des vérifications à l'aide d'assertions
  - `assert( width_ncell * cmPerCell == width_cm );`
* Testez.
* Validez avec un enseignant.

##### GAME
```Java
 class engine.Game {
  // CONSTANT
   boolean torusOnXaxis = true; // vrai si l'axe X est une boucle fermée
   boolean torusOnYaxis = true; // vrai si l'axe Y est une boucle fermée
   double cmPerCell = 3.7; // échelle qui relie l'unité ncell à cm
   int pixelPerCm = 2; // échelle qui relie l'unité pixel à cm
  // FIELDS
   int width_ncell; // largeur du monde en nombre de cellules
   int height_ncell; // hauteur du monde en nombre de celluls
   double width_cm; // largeur du monde en cm
   double height_cm; // hauteur du monde en cm
   engine.Grid grid; // permet la création de coordonnées en unités ncell
   engine.ISU isu; // permet la création de coordonnées en unités cm
   Picture pict; // permet la création de coordonnées en unités pixel
  // CONSTRUCTORS
   engine.Game(int w_ncell, int h_ncell) {}
   engine.Game(double w_cm, double h_cm) {}
  // GETTER
   engine.Game game;
   engine.Game game() { return null; }
  // SHOW
   void show(PrintStream ps) {}
}
```

## `engine.Main`

* contient la fonction `main` qui lance le jeu _Pac Man_.

#### To Do

* Répondez aux questions puis commencez à compléter le squelette de code.

* __QUESTIONS__
  * Dans quel _package_ mettre `engine.Main` ?
  * La classe `engine.Main` est-elle _abstraite_ ou _concrète_ ?
* Commencez à compléter `engine.Main` pour qu'elle crée un jeu, instance de la classe `engine.Game`.

##### MAIN
```Java
 class engine.Main {
   void main(String args[]) {}
}
```


## `engine.Axis` définit la géométrie du monde du jeu

* De nombreux jeux, tels que _PacMan_, se déroule sur un Tore, _i.e.,_ une feuille de papier dont on recolle les bords opposés 
  * L'axe des _y_ est replié : le bord du haut coincide avec celui du bas
  * L'axe des _x_ est replié : le bord droit coincide avec le bord gauche. 

* Les longueurs et la position sur un axe dépendent de la géométrie.

> Sur un tore de perimètre 5, la position _x=7_ est identique à la position _x=2_ : on a fait un tour.

* Les distances sont impactées par la géométrie du Tore

> En effet, sur un Tore (ou une sphère) la distance la plus courte est calculée en choississant la meilleure des directions possibles (cf. cours)

* La géometrie est capturée par les fonctions `normalize` et `distance`.

#### To Do
* __QUESTIONS__
  * Dans quel _package_ mettre `engine.Axis` ?
  * Pour créer un object qui représent un Tore 2D, combien faut-il définir d'instances d'`engine.Axis` ?
  * Doit-on créer des instances de `engine.Axis` _ou bien_ `engine.Axis` est-elle une collection de fonctions ?
  * Quelle contrainte (sous forme d'assertion) faut-il imposer sur `perimeter` ? 
    * où placer cette assertion ? 
* Commencez à compléter `engine.Axis`.
* Demandez-vous systématiquement quelle visibilité donner à chaque champs et chaque méthode : `private` , `protected`, _package visibility_ ou `public` ? 

* Écrivez des vérifications à l'aide d'assertions.
  * `assert( i == normalize(i + k * perimeter) );`
* Écrivez des tests. Testez.
* Validez avec un enseignant.

#### AXIS
```Java
 class engine.Axis {
	// FIELDS
	 boolean onTorus;
	 double perimeter;
	 double halfPerimeter;
	// CONSTRUCTOR
	 engine.Axis(boolean onTorus, double perimeter) {}
	// NORMALIZE INTEGER LENGTH
	 int normalize(int length) { return 0; }
	 int modp(int length, int perimeter) { return 0; }
	// NORMALIZE REAL LENGTH
	 double normalize(double length) { return 0.0;   }
	 double modp(double length, double perimeter) { return 0.0;   }
	// DISTANCE
	 double distance(double position1, double position2) { return 0.0;   }
}
```


## `engine.Grid` 

* Une grille contient un tableau 2D de cellules.
* La classe `engine.Grid` définit 4 _inner classes_ : `Cell`, `Dimension`, `Vector`, `Position`


#### À quoi sert la grille ? _à identifier ses voisins_

* Pour connnaître les voisins d'une entité on consulte
  * la cellule dans laquelle se trouve le centre de l'entité
  * les cellules voisines 

_Selon le jeu_

* une cellule peut contenir 0, 1 ou plusieurs entités.

* Une entité peut occuper toute la cellule : `engine.Entity.size` == `Cell.size`
* Plusieurs entités peuvent se partager une cellule sans se toucher si : `Entitty.size` <<  `Cell.size` 
* Une entité `engine.Boss` peut occuper plusieurs cellules : `engine.Boss.size` >> `Cell.size`

Dans tous les cas, l'entité doit pouvoir indiquer :
  * quelles sont les cellules qu'elle occupe,
  * dans quelle cellule se trouve son centre de masse,
  * quelles sont les cellules voisines, _i.e._ les cellules qui entourent les cellules occupées. 


#### L'unité `_ncell` = «nombre de cellules»

* l'unité utilisée dans la grille `engine.Grid` est le «nombre de cellules», notée explicitement `_ncell` dans le code.
* une `engine.Grid.Dimension` possède une composante `x_ncell` et un composante `y_ncell`, en unités `engine.Grid`
* une `engine.Grid.Position` (x,y) est un point de la grille, en unités `engine.Grid`.
* un `engine.Grid.Vecteur` (x,y) est un vecteur, en unités `engine.Grid`.

* une cellule de la grille, `engine.Grid.Cell`, a une `engine.Grid.Position`
  * toutes les cellules ont la même dimension, nécessairement __1 &times; 1__`_ncell`.

#### Différences entre _dimension, point et vecteur_

* Les dimensions sont impactées par la géométrie (cf. `normalize` décrite au paragraphe suivant). 

* Les dimensions n'ont pas d'autres opérateurs que `normalize`. On peut jsute les construire et lire leur composante 
_x_ et leur composante _y_.

* Les vecteurs peuvent être additionnés (`add`). 
* On ne peut pas additionner deux points. 
  Par contre, un point peut être translaté par un vecteur (`translate`).


#### To Do
* __QUESTIONS__
  * Les inner classes _point, dimension, et vecteur_ sont-elles `static` ou non ?
  * Quelles sont les relations d'extensions entre _point, dimension, vecteur_ ?
  * Quelles méthodes devraient avoir l'annotation `@Override` ?
* Commencez à compléter `engine.Grid`.
* Demandez-vous systématiquement quelle visibilité donner à chaque champs et chaque méthode : `private` , `protected`, _package visibility_ ou `public` ? 
* Écrivez des vérifications à l'aide d'assertions.
  * `assert( cellAt(p).position().equiv(p) );`
* Écrivez des tests. Testez.
* Validez avec un enseignant.

#### GRID

```Java


class engine.

Grid {
    // FIELDS
    engine.ISU isu;
    engine.Axis xAxis, yAxis;
    int width_ncell, height_ncell;
    Cell[][] grid;

    // CONSTRUCTOR
    engine.Grid(Game game) {
    }

    // INIT
    void init () {
    }

    // GETTER
    int width () {
        return 0;
    }

    int height () {
        return 0;
    }

    engine.Grid.Cell cellAt (engine.Grid.Position p){
        return null;
    }

    // SHOW
    void show (PrintStream ps){
    }
```
##### DIMENSION (nb cell)
```Java
   class Dimension {
     int x_ncell, y_ncell;
    // CONSTRUCTOR
     Dimension(int x_ncell, int y_ncell) {}
    // GETTER
     int x() { return 0; }
     int y() { return 0; }
    // GEOMETRY
     void normalize() {}
    // EQUALS / EQUIV
     boolean equals(Object o) { return false; }
     boolean equiv(Dimension d) { return false; }
    // CONVERSION
     engine.ISU.Dimension toISUDimension() { return null; }
    // SHOW
    void show(PrintStream ps) {}
  }
```
##### VECTOR
```Java
   class Vector  {
    // CONSTRUCTOR
     Vector(int x_ncell, int y_ncell) {}
    // OPERATION
     void add(Vector v) {}
    // SHOW
    void show(PrintStream ps) {}
  }
```
##### POINT
```Java
   class Position  {
    // CONSTRUCTOR
     Position(int x_ncell, int y_ncell) {}
    // COPY ? if needed
     engine.Grid.Position copy() { return null; }
    // EQUALS
     boolean equals(Object o) { return false; }
    // TRANSLATION
     void translate(Vector v) {}
     void moveNorth(int n_ncell) {}
    // ROTATION ? if needed
     void rotateAround(engine.Grid.Position position, int angle_degree) {}
    // DISTANCE
     double distanceTo(Position p) { return 0.0;   }
    // CONVERSION
     engine.ISU.Coord toISUCoord() { return null; }
     engine.ISU.Coord toISUCoordCentered() { return null; }
     Picture.Pixel toPicturePixel() { return null; }
    // SHOW
    void show(PrintStream ps) {}
  }
```
###### CELL
```Java
   class Cell {
     engine.Grid.Dimension size;
    engine.Grid.Position position;
     List<engine.Entity> entities;
    // CONSTRUCTOR
    Cell(Position p) {}
    // ADD
     void add(engine.Entity e) {}
    // REMOVE
     void remove(engine.Entity e) {}
    // PREDICATE
     boolean contains(engine.Entity e) { return false; }
    // SHOW
    void show(PrintStream ps) {}
  }
}
```

## Conversion entre « ncell » et « cm » 

Nous aurons besoin d'une correspondance entre les coordonnées (en cm) dans la carte et les positions (en « nombre de cellules ») dans la grille.

* On considère des cellules carrées avec _hauteur = largeur = 1 ncell_ 
* Une cellule connaît sa position dans la grille

* À partir de la position de la cellule, on peut obtenir
  * la coordonnée (en cm) du coin en haut à gauche de la cellule
  * la coordonnée (en cm) du centre de la cellule
  * le facteur d'échelle  `engine.Game.cmPerCell` est la dimension d'une cellule en cm.

* Le facteur d'échelle `engine.Game.cmPerCell` permet de définir des convertions 
  * entre `engine.Grid.Position` et `engine.ISU.Coord`
  * entre `engine.Grid.Dimension` et `engine.ISU.Dimension`


## `engine.ISU` = International System of Units

#### À quoi servent les coordonnées engine.ISU ? _à connaître la position précise du centre d'une entité_

_Selon le jeu,_ 

* savoir dans quelle cellule se trouve l'entité, ne suffit pas à déterminer avec précision la distance entre deux entités.
* pour savoir si deux entités sont en collision, il faut connaître la taille de l'entité et les coordonnées précises de son centre.


#### Les _inner classes_ de `engine.ISU`

* l'unité `engine.ISU` est le «cm», notée explicitment `_cm` dans le code.
* c'est l'unité du monde simulé
* une `engine.ISU.Dimension` possède deux composantes en unités `engine.ISU`
* une `engine.ISU.Coord` (x,y) est un point en unités `engine.ISU`
* une `engine.ISU.Vector` (x,y) est un vecteur en unités `engine.ISU`

Afin de coller avec les conventions du graphique et de la grille, on décide que

* L'axe des _x_ est orienté vers la droite
* L'axe des _y_ est orienté vers le bas
* L'origine _(x_cm=0,y_cm=0)_ du repère engine.ISU correspond au centre de la cellule de coordonnées _(x_ncell=0,y_ncell=0)_.

#### To Do
* __QUESTIONS__
  * Comment garantir qu'un couple _(x_cm,y_cm)_ sera toujours normalisé ?
  * Comment éviter qu'on puisse modifier `x_cm` en oubliant de le normaliser ?
* Commencez à compléter `engine.ISU` et continuez à compléter `Geometry`.
* Demandez-vous systématiquement quelle visibilité donner à chaque champs et chaque méthode : `private` , `protected`, _package visibility_ ou `public` ? 
* Définissez les conversions dans `engine.Grid` et `engine.ISU`.
* Écrivez des vérifications `check` à l'aide d'assertions.
* Testez.
* Validez avec un enseignant.

#### engine.ISU

```Java


class engine.

ISU {
    // FIELDS
    engine.Axis xAxis, yAxis;
    engine.ISU isu;
    engine.Grid grid;

    // CONSTRUCTOR
    engine.ISU(Game game) {
    }

    // SETTER
    void set (engine.Grid grid){
    }
```
##### DIMENSION (cm)
```Java
	 class Dimension {
		 double x_cm, y_cm;
		// CONSTRUCTOR
		 Dimension(double x_cm, double y_cm) {}
		// GEOMETRY
		 void normalize() {}
		// SETTER
		 void setxy(double x_cm, double y_cm) {}
		// GETTER
		 engine.ISU isu() { return null; }
		// EQUALS / EQUIV
		 boolean equals(Object o) { return false; }
		 boolean equiv(Dimension d) { return false; }
		// GETTER
		 double x() { return 0.0;   }
		 double y() { return 0.0;   }
		// FACTORY
		 engine.ISU.Vector mkScaledVector(double factor) { return null; }
		 engine.ISU.Vector mkScaledVector(double xFactor, double yFactor) { return null; }
		 engine.ISU.Vector mkVector() { return null; }
		// SHOW
		void show(PrintStream ps) {}
	}
```
##### POINT
```Java
	 class Coord  {
		// CONSTRUCTOR
		 Coord(double x_cm, double y_cm) {}
		// SHOW
		void show(PrintStream ps) {}
		// EQUALS
		 boolean equals(Object o) { return false; }
		// FACTORY
		 engine.ISU.Vector mkVectorToward(Coord target) { return null; }
		// CONVERSION
		 engine.Grid.Position toGridPosition() { return null; }
		// TRANSLATION
		 void translate(engine.ISU.Vector v) {}
		 engine.ISU.Coord mkTranslated(engine.ISU.Vector v) { return null; }
		// COPY
		 engine.ISU.Coord mkCopy() { return null; }
		// ROTATION
		 void rotation(int angle_degree) {}
		 void rotateAround(Coord center, int angle_degree) {}
		// DISTANCE
		 double distanceTo(Coord pt) { return 0.0;   }
	}
```
##### VECTOR
```Java
	 class Vector  {
		// CONSTRUCTOR
		 Vector(double targetX_cm, double targetY_cm) {}
		// OPERATOR
		 void add(Vector v) {}
		 void scale(double factor) {}
		 void scale(double xFactor, double yFactor) {}
		 double dot(engine.ISU.Vector v) { return 0.0;   }
		 double norm() { return 0.0;   }
		 void unity() {}
		// TURN
		 void turn(int angle_degree) {}
	}
}
```


## `engine.Entity`

* Une entité du jeu possède (au moins)
  * une dimension ;
  * une orientation (en degré) par rapport à l'axe des _x_ ;
  * une position dans la grille, de type `engine.Grid.Position` ;
  * les coordonnées de son centre, de type `engine.ISU.Coord` ;
  * position et coordonnées _doivent toujours rester cohérentes et synchronisées._
  * les dimensions d'un pas de déplacement 

* Une entité peut se déplacer 
  * sur la grille avec `translate(engine.Grid.Vector)`
  * sur la carte avec `translate(engine.ISU.Vector)`

#### To Do
* Commencez à compléter `engine.Entity`.
* Demandez-vous systématiquement quelle visibilité donner à chaque champs et chaque méthode : `private` , `protected`, _package visibility_ ou `public` ? 
* Écrivez des vérifications à l'aide d'assertions.
* Écrivez des tests qui effectue des déplacements automatiques d'entités
  * un tour complet de tore dans chacun des directions et s'assure qu'on est revenu à la même position.  
* Écrivez des tests. Testez.
* Validez avec un enseignant.

##### ENTITY
```Java
 class engine.Entity {
	// FIELDS
	 engine.Grid grid;
	 engine.ISU isu;
	 String name;
	// FIELDS
	 engine.ISU.Dimension size; // dimension de l'entité
	 engine.ISU.Dimension step; // dimension d'un pas de déplacement
	 engine.Grid.Position position; // position en ncell dans la grille
	 engine.ISU.Coord center; // coordonnées en cm du centre de l'entité
	// FIELDS
	 int orientation_degree; // orientation par rapport à l'axe des x
	// CONSTRUCTOR
	 engine.Entity(String name) {}
	// SETTER
	 void setPosition(engine.Grid.Position position) {}
	 void setCoord(engine.ISU.Coord center) {}
	 void setSize(engine.Grid.Dimension dimension) {}
	 void setSize(engine.ISU.Dimension dimension) {}
	// GETTER
	 engine.ISU.Coord center() { return null; }
	 engine.Grid.Position position() { return null; }
	 int orientation() { return 0; }
	// TRANSLATION
	 void translate(engine.Grid.Vector v) {}
	 void translate(engine.ISU.Vector v) {}
	// TURN
	 void turn(int angle_degree) {}
	// SHOW
	void show(PrintStream ps) {}
```
###### MOVE
```Java
	 void moveNorth(int nStep) {}
	 void moveSouth(int nStep) {}
	 void moveEast(double length_cm) {}
	 void moveWest(double length_cm) {}
}
```
