package shape;

import java.awt.Point;

/**
 * Interface représentant un cercle.
 * @desc Interface pour la manipulation des cercles.
 */
public interface Circle extends Shape {
	
	/**
	 * @return Le centre du cercle.
	 */
	Point getCenter();
	
	/**
	 * Modifie le centre du cercle.
	 * @param cent Le nouveau centre.
	 * @precond cent != null && cent.x >= 0 && cent.y >= 0
	 */
	void setCenter(Point cent);
	
	/**
	 * @return Le rayon du cercle.
	 */
	int getRadius();
	
	/**
	 * Modifie le rayon du cercle.
	 * @param r Le nouveau rayon.
	 * @precond r >= 0
	 */
	void setRadius(int r);
	
	/**
	 * @return La couleur du cercle.
	 */
	EColor getColor();

	/**
	 * Modifie la couleur du cercle.
	 * @param c La nouvelle couleur.
	 * @precond c != null
	 */
	void setColor(EColor c);
}
