package commands;

import shape.ShapeGroup;

/**
 * Interface du moteur de commandes.
 * @desc Définit toutes les actions utilisateur possibles dans l'application.
 */
public interface Commands {

	/**
	 * Sauvegarde le dessin dans un fichier XML.
	 * @param path Chemin du fichier de sauvegarde.
	 * @precond path != null
	 */
	public void save(String path);

	/**
	 * Crée et ajoute un cercle au dessin.
	 * @param x Abscisse du centre.
	 * @param y Ordonnée du centre.
	 * @param r Rayon.
	 * @param color Nom de la couleur.
	 * @precond r >= 0 && color != null
	 */
	public void circle(int x, int y, int r, String color);

	/**
	 * Crée et ajoute un rectangle au dessin.
	 * @param x1 Abscisse p1.
	 * @param y1 Ordonnée p1.
	 * @param x2 Abscisse p2.
	 * @param y2 Ordonnée p2.
	 * @param color Nom de la couleur.
	 * @precond x1 < x2 && y1 < y2 && color != null
	 */
	public void rectangle(int x1, int y1, int x2, int y2, String color);

	/**
	 * Crée et ajoute une ellipse au dessin.
	 * @param x Abscisse centre.
	 * @param y Ordonnée centre.
	 * @param r1 Rayon horizontal.
	 * @param r2 Rayon vertical.
	 * @param color Nom de la couleur.
	 * @precond r1 >= 0 && r2 >= 0 && color != null
	 */
	public void ellipse(int x, int y, int r1, int r2, String color);

	/**
	 * Groupe les formes spécifiées par leurs rangs.
	 * @param label Nom du nouveau groupe.
	 * @param ranks Tableau des rangs des formes à grouper (1-based).
	 * @precond label != null && ranks != null && ranks.length > 0
	 */
	public void group(String label, int... ranks);

	/**
	 * Crée et ajoute une ligne au dessin.
	 * @param x1 Abscisse p1.
	 * @param y1 Ordonnée p1.
	 * @param x2 Abscisse p2.
	 * @param y2 Ordonnée p2.
	 * @param color Nom de la couleur.
	 * @precond color != null
	 */
	public void line(int x1, int y1, int x2, int y2, String color);

	/**
	 * Liste les formes du dessin.
	 * @return Une chaîne représentant la liste des formes.
	 */
	public String list();

	/**
	 * Dégroupe le groupe situé au rang r.
	 * @param r Rang du groupe à dégrouper (1-based).
	 * @precond r > 0
	 */
	public void unGroup(int r);

	/**
	 * Charge un dessin depuis un fichier XML.
	 * @param path Chemin du fichier XML.
	 * @precond path != null
	 */
	public void load(String path);

	/**
	 * Quitte l'application.
	 */
	public void quit();
	
	/**
	 * Réinitialise le dessin (crée un nouveau dessin vide).
	 */
	public void newDrawing();
	
	/**
	 * @return Le groupe racine contenant toutes les formes.
	 */
	public ShapeGroup getRoot();
}
