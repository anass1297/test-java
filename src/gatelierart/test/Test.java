package gatelierart.test;


import gatelierart.service.OeuvreService;
import gatelierart.service.VenteArtService;
import gatelierart.entities.Oeuvre;
import java.util.List;
import java.util.Scanner;

public class Test {

    public static void main(String[] args) {
        OeuvreService oeuvreService = new OeuvreService();
        VenteArtService venteService = new VenteArtService();
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("\n=== Menu ===");
            System.out.println("1 - Filtrer par artiste");
            System.out.println("2 - Filtrer par catégorie");
            System.out.println("3 - Suivi des ventes");
            System.out.println("4 - Top artistes");
            System.out.println("0 - Quitter");
            System.out.print("Choix : ");
            int choix = sc.nextInt();
            sc.nextLine();

            switch(choix) {
                case 1:
                    System.out.print("Nom de l'artiste : ");
                    String artiste = sc.nextLine();
                    List<Oeuvre> list1 = oeuvreService.findByArtiste(artiste);
                    list1.forEach(System.out::println);
                    break;
                case 2:
                    System.out.print("Catégorie : ");
                    String categorie = sc.nextLine();
                    List<Oeuvre> list2 = oeuvreService.findByCategorie(categorie);
                    list2.forEach(System.out::println);
                    break;
                case 3:
                    venteService.getAllVentes().forEach(System.out::println);
                    break;
                case 4:
                    oeuvreService.getTopArtistes().forEach(System.out::println);
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Choix invalide !");
            }
        }
    }
}