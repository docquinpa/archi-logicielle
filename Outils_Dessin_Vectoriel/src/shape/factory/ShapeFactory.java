package shape.factory;

import java.awt.Point;
import java.util.Collection;

import shape.Circle;
import shape.EColor;
import shape.Ellipse;
import shape.Line;
import shape.Rectangle;
import shape.Shape;
import shape.ShapeGroup;

/**
 * Interface de la fabrique pour la création des formes.
 * @desc Interface pour la création centralisée des formes garantissant l'encapsulation des implémentations.
 */
public interface ShapeFactory {
	/**
	 * Crée un cercle.
	 * @param c Centre du cercle.
	 * @param r Rayon du cercle.
	 * @param col Couleur du cercle.
	 * @return Un nouveau cercle.
	 * @precond c != null && r >= 0 && col != null
	 */
	Circle createCircle(Point c, int r, EColor col);

	/**
	 * Crée un rectangle.
	 * @param x1 Point supérieur gauche.
	 * @param x2 Point inférieur droit.
	 * @param col Couleur du rectangle.
	 * @return Un nouveau rectangle.
	 * @precond x1 != null && x2 != null && x1.x < x2.x && x1.y < x2.y && col != null
	 */
	Rectangle createRectangle(Point x1, Point x2, EColor col);

	/**
	 * Crée une ligne.
	 * @param x1 Point de départ.
	 * @param x2 Point d'arrivée.
	 * @param col Couleur de la ligne.
	 * @return Une nouvelle ligne.
	 * @precond x1 != null && x2 != null && col != null
	 */
	Line createLine(Point x1, Point x2, EColor col);

	/**
	 * Crée un groupe de formes.
	 * @param name Nom du groupe.
	 * @param l Collection de formes initiales.
	 * @return Un nouveau groupe.
	 * @precond name != null && name.length() < 20
	 */
	ShapeGroup createGroup(String name, Collection<Shape> l);

	/**
	 * Crée une ellipse.
	 * @param c Centre de l'ellipse.
	 * @param hRad Rayon horizontal.
	 * @param vRad Rayon vertical.
	 * @param col Couleur de l'ellipse.
	 * @return Une nouvelle ellipse.
	 * @precond c != null && hRad >= 0 && vRad >= 0 && col != null
	 */
	Ellipse createEllipse(Point c, int hRad, int vRad, EColor col);
}
