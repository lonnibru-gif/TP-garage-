package garages;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Représente une voiture qui peut être stationnée dans des garages.
 */
public class Voiture {

	private final String immatriculation;
	public final List<Stationnement> stationnements = new ArrayList<>() ;

	public Voiture(String immatriculation) {
		if (immatriculation == null) {
			throw new NullPointerException("immatriculation is marked non-null but is null");
		}
		this.immatriculation = immatriculation;
	}

	public String getImmatriculation() {
		return immatriculation;
	}

	@Override
	public String toString() {
		return "Voiture(immatriculation=" + immatriculation + ")";
	}

	/**
	 * Fait rentrer la voiture au garage
	 * Précondition : la voiture ne doit pas être déjà dans un garage
	 *
	 * @param g le garage où la voiture va stationner
	 * @throws IllegalStateException Si déjà dans un garage
	 */
	public void entreAuGarage(Garage g) throws IllegalStateException {
		if (estDansUnGarage()) {
			// Et si la voiture est déjà dans un garage ?
			throw new IllegalStateException("La voiture est déjà dans un garage");
		}
			stationnements.add(new Stationnement(this,g));
		}

	/**
	 * Fait sortir la voiture du garage
	 * Précondition : la voiture doit être dans un garage
	 *
	 * @throws IllegalStateException si la voiture n'est pas dans un garage
	 */
	public void sortDuGarage() throws IllegalStateException {
		if (!estDansUnGarage()) {
			throw new IllegalStateException("La voiture n'est pas dans un garage");
		}
		// Trouver le dernier stationnement de la voiture
		// Terminer ce stationnement
		Stationnement dernier = stationnements.get(stationnements.size()-1);
		dernier.terminer();
	}

	/**
	 * Calcule l'ensemble des garages visités par cette voiture
	 *
	 * @return l'ensemble des garages visités par cette voiture
	 */
	public Set<Garage> garagesVisites() {
		Set<Garage> resultat = new HashSet<>();
		for (Stationnement s : stationnements){
			resultat.add(s.getGarage());
		}
		return resultat;
	}

	/**
	 * Détermine si la voiture est actuellement dans un garage
	 *
	 * @return vrai si la voiture est dans un garage, faux sinon
	 */
	public boolean estDansUnGarage() {
		if (stationnements.isEmpty()) {
			return false;
		}
		// Vrai si il y a des stationnements et le dernier stationnement est en cours
		Stationnement dernier = stationnements.get(stationnements.size()-1);
		return dernier.estEnCours();
	}

	/**
	 * Pour chaque garage visité, imprime le nom de ce garage suivi de la liste des
	 * stationnements dans ce garage
	 * <br>
	 * Exemple :
	 *
	 * <pre>
	 * Garage(name=Universite Champollion Albi):
	 * 		Stationnement{ entree=13/11/2024, sortie=13/11/2024 }
	 * Garage(name=ISIS Castres):
	 * 		Stationnement{ entree=13/11/2024, sortie=13/11/2024 }
	 * 		Stationnement{ entree=13/11/2024, en cours }
	 * </pre>
	 *
	 * @param out l'endroit où imprimer (ex: System.out pour imprimer dans la
	 *            console)
	 */

	public void imprimeStationnements(PrintStream out) {
		// Utiliser les méthodes toString() de Garage et Stationnement
		for (Garage garage : garagesVisites()){
			out.println(garage + ":");
			for (Stationnement s : stationnements){
				if(s.getGarage()==garage){
					out.println("\n\n" + s);
				}
			}
		}
	}

}
