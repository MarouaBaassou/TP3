public class TestParking {
    public static void main(String[] args) {
        Vehicule[] v = new Vehicule[4];
        v[0] = new Voiture("A1234", "Bmw", 4);
        v[1] = new Voiture("B5678", "Audi", 5);
        v[2] = new Moto("C1265", "touareg", true);
        v[3] = new Camion("D6548", "Volvo", 10.5);
        for (Vehicule veh : v) {
            veh.stationner();
            veh.afficher();
            System.out.println("------------");
        }
        System.out.println("=== Les voitures ===");
        for (Vehicule veh : v) {
            if (veh instanceof Voiture) {
                veh.afficher();
            }
        }
        System.out.println("=== Test Downcasting ===");
        Vehicule x = new Moto("11C22", "Yamaha", true);
        if (x instanceof Voiture) {
            Voiture v1 = (Voiture) x;
            System.out.println("Downcasting réussi !");
        } else {
            System.out.println("Erreur : ce n'est pas une voiture !");
        }
    }
}
