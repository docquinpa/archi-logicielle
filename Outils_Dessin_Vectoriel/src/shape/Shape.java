package shape;

import shape.visitor.ShapeVisitor;

/**
 * Interface racine pour toutes les formes.
 * @desc Interface de base pour le patron de conception Visiteur.
 */
public interface Shape {
	/**
	 * Accepte un visiteur.
	 * @param visitor Le visiteur.
	 */
	void accept(ShapeVisitor visitor);
}
