package shape;

import java.awt.Point;

/**
 * Interface représentant une ligne.
 * @desc Interface pour la manipulation des lignes.
 */
public interface Line extends Shape {
	
	/**
	 * @return Le premier point de la ligne.
	 */
	Point getCoordX1();

	/**
	 * Modifie le premier point de la ligne.
	 * @param x1 Le nouveau point.
	 * @precond x1 != null && x1.x >= 0 && x1.y >= 0
	 */
	void setCoordX1(Point x1);

	/**
	 * @return Le second point de la ligne.
	 */
	Point getCoordX2();

	/**
	 * Modifie le second point de la ligne.
	 * @param x2 Le nouveau point.
	 * @precond x2 != null && x2.x >= 0 && x2.y >= 0
	 */
	void setCoordX2(Point x2);

	/**
	 * @return La couleur de la ligne.
	 */
	EColor getColor();

	/**
	 * Modifie la couleur de la ligne.
	 * @param c La nouvelle couleur.
	 * @precond c != null
	 */
	void setColor(EColor c);

}
