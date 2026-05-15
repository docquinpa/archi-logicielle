package shape;

import java.awt.Point;

/**
 * Interface représentant un rectangle.
 * @desc Interface pour la manipulation des rectangles. L'invariant de cette classe est que p1 (coin supérieur gauche) doit toujours avoir des coordonnées strictement inférieures à p2 (coin inférieur droit).
 */
public interface Rectangle extends Shape {

	/**
	 * @return Le coin supérieur gauche du rectangle (p1).
	 */
	Point getCoordX1();

	/**
	 * Modifie le premier point du rectangle (coin supérieur gauche).
	 * @param x1 Le nouveau point.
	 * @precond x1 != null && x1.x >= 0 && x1.y >= 0 && x1.x < getCoordX2().x && x1.y < getCoordX2().y
	 */
	void setCoordX1(Point x1);

	/**
	 * @return Le coin inférieur droit du rectangle (p2).
	 */
	Point getCoordX2();

	/**
	 * Modifie le second point du rectangle (coin inférieur droit).
	 * @param x2 Le nouveau point.
	 * @precond x2 != null && x2.x >= 0 && x2.y >= 0 && x2.x > getCoordX1().x && x2.y > getCoordX1().y
	 */
	void setCoordX2(Point x2);

	/**
	 * @return La couleur du rectangle.
	 */
	EColor getColor();

	/**
	 * Modifie la couleur du rectangle.
	 * @param c La nouvelle couleur.
	 * @precond c != null
	 */
	void setColor(EColor c);

}
