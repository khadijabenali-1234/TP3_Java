package tp3Java;

public class TestParking {
	@SuppressWarnings("unused")
	public static void main(String[] args) {
        Vehicule[] v = new Vehicule[4];
        v[0] = new Voiture("123-AEC", "Dacia", 5);
        v[1] = new Voiture("456-EOP", "Oudi", 3);
        v[2] = new Moto("789-URT", "Tmax", false);
        v[3] = new Camion("012-MNB", "Lman", 17.5);
        System.out.println("les véhicules :");
        for (Vehicule vehicule : v) {
            vehicule.stationner();
            vehicule.afficher();
        }
        System.out.println("Downcasting :");
        Vehicule x = new Moto("11C22", "Yamaha", true);
        if (x instanceof Voiture) {
			Voiture v1 = (Voiture) x;
            System.out.println("Downcasting réussi !");
        } else {
            System.out.println("Downcasting échoue ");
      }
   }
}
