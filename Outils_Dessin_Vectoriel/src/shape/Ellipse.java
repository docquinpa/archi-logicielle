package shape;

import java.awt.Point;

/**
 * Interface représentant une ellipse.
 * @desc Interface pour la manipulation des ellipses.
 */
public interface Ellipse extends Shape {
	
	/**
	 * @return Le centre de l'ellipse.
	 */
	Point getCenter();
	
	/**
	 * Modifie le centre de l'ellipse.
	 * @param cent Le nouveau centre.
	 * @precond cent != null && cent.x >= 0 && cent.y >= 0
	 */
	void setCenter(Point cent);
	
	/**
	 * @return Le rayon horizontal de l'ellipse.
	 */
	int getHorizontalRadius();
	
	/**
	 * Modifie le rayon horizontal de l'ellipse.
	 * @param r Le nouveau rayon horizontal.
	 * @precond r >= 0
	 */
	void setHorizontalRadius(int r);
	
	/**
	 * @return Le rayon vertical de l'ellipse.
	 */
	int getVerticalRadius();
	
	/**
	 * Modifie le rayon vertical de l'ellipse.
	 * @param r Le nouveau rayon vertical.
	 * @precond r >= 0
	 */
	void setVerticalRadius(int r);
	
	/**
	 * @return La couleur de l'ellipse.
	 */
	EColor getColor();

	/**
	 * Modifie la couleur de l'ellipse.
	 * @param c La nouvelle couleur.
	 * @precond c != null
	 */
	void setColor(EColor c);
}
