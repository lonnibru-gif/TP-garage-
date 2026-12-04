package garages;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Stationnement {

	private final Voiture voiture;
	private final Garage garage;
	private final Date entree = new Date();;
	private Date sortie = null;

	public Stationnement(Voiture voiture, Garage garage) {
    	this.voiture = voiture;
		this.garage=garage;
	}

	public Voiture getVoiture() {
		return this.voiture;
	}

	public Garage getGarage() {
		return this.garage;
	}

	public Date getEntree() {
		return this.entree;
	}

	public Date getSortie() {
		return this.sortie;
	}


	public boolean estEnCours() {
		return sortie == null;
		}

	public void terminer() {
		sortie = new Date();
	}

	@Override
	public String toString() {
		SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
		if (estEnCours()){
			return "Stationnement{ entree=" + format.format(entree) + ", en cours }";
		}
		return "Stationnement{ entree=" + format.format(entree) + ", sortie=" + format.format(sortie)+" }";

	}
}

