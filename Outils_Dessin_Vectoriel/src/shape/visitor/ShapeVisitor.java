package shape.visitor;

import shape.Circle;
import shape.Ellipse;
import shape.Line;
import shape.Rectangle;
import shape.ShapeGroup;

/**
 * Interface pour le patron de conception Visiteur.
 * @desc Permet d'ajouter de nouvelles opérations sur les formes sans modifier leurs classes.
 */
public interface ShapeVisitor {
	/**
	 * Visite un rectangle.
	 * @param r Le rectangle à visiter.
	 * @precond r != null
	 */
	void visitRectangle(Rectangle r);

	/**
	 * Visite une ligne.
	 * @param l La ligne à visiter.
	 * @precond l != null
	 */
	void visitLine(Line l);

	/**
	 * Visite un cercle.
	 * @param c Le cercle à visiter.
	 * @precond c != null
	 */
	void visitCircle(Circle c);

	/**
	 * Visite une ellipse.
	 * @param e L'ellipse à visiter.
	 * @precond e != null
	 */
	void visitEllipse(Ellipse e);

	/**
	 * Visite un groupe de formes.
	 * @param g Le groupe à visiter.
	 * @precond g != null
	 */
	void visitShapeGroup(ShapeGroup g);
}
