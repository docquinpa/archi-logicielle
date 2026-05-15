package parser;

import shape.EColor;

/**
 * Interface du monteur (Builder) de formes.
 * @desc Abstraction pour la construction progressive des formes (utilisée par le parseur XML).
 */
public interface ShapeBuilder {
	/**
	 * Démarre la construction d'un rectangle.
	 */
	void startRectangle();
	
	/**
	 * Démarre la construction d'un cercle.
	 */
	void startCircle();

	/**
	 * Démarre la construction d'une ligne.
	 */
	void startLine();

	/**
	 * Démarre la construction d'une ellipse.
	 */
	void startEllipse();

	/**
	 * Démarre la construction d'un groupe de formes.
	 */
	void startShapeGroup();
	
	/**
	 * Finalise la construction de la forme courante.
	 */
	void stop();
	
	/**
	 * Ajoute un point à la forme en cours de construction.
	 * @param x Abscisse du point.
	 * @param y Ordonnée du point.
	 */
	void addPoint(int x, int y);
	
	/**
	 * Définit le rayon de la forme courante (cercle).
	 * @param r Rayon.
	 * @precond r >= 0
	 */
	void setRadius(int r);
	
	/**
	 * Définit les rayons de la forme courante (ellipse).
	 * @param hRad Rayon horizontal.
	 * @param vRad Rayon vertical.
	 * @precond hRad >= 0 && vRad >= 0
	 */
	void setRadii(int hRad, int vRad);
	
	/**
	 * Définit la couleur de la forme courante.
	 * @param col Couleur.
	 * @precond col != null
	 */
	void setColor(EColor col);
	
	/**
	 * Définit le label/nom de la forme courante (groupe).
	 * @param name Nom.
	 * @precond name != null
	 */
	void setLabel(String name);
	
}
