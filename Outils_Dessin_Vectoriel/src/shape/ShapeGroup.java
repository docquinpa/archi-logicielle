package shape;

import java.util.List;

/**
 * Interface représentant un groupe de formes.
 * @desc Interface pour la gestion des groupes (Composite).
 */
public interface ShapeGroup extends Shape {
	
	/**
	 * Ajoute une forme au groupe.
	 * @param s La forme à ajouter.
	 * @precond s != null
	 */
	void add(Shape s);
	
	/**
	 * Retire une forme du groupe par son index.
	 * @param index L'index de la forme à retirer.
	 * @precond 0 <= index < getShapes().size()
	 */
	void remove(int index);
	
	/**
	 * Retire une forme spécifique du groupe.
	 * @param shape La forme à retirer.
	 * @precond shape != null
	 */
	void remove(Shape shape);
	
	/**
	 * @return La liste des formes contenues dans ce groupe.
	 */
	List<Shape> getShapes();
	
	/**
	 * @return Le nom du groupe.
	 */
	String getName();
	
	/**
	 * Modifie le nom du groupe.
	 * @param name Le nouveau nom.
	 * @precond name != null && name.length() < 20
	 */
	void setName(String name);
	
}
