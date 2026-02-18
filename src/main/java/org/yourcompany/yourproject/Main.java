/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.yourcompany.yourproject;

/**
 *
 * @author alumne
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Crear l'ArrayList de preguntes
        ArrayList<Pregunta> preguntes = inicialitzarPreguntes();

        // 2. Crear el test passant l'ArrayList
        Test test = new Test(preguntes);

        boolean finalitzar = false;

        System.out.println("BENVINGUT AL TEST DE CULTURA GENERAL");
        System.out.println("------------------------------------");

        while (!finalitzar) {
            // Mostrar informació de la pregunta actual
            System.out.println("\nPregunta " + test.getNumeroPregunta() + ". " + test.getEnunciatPreguntaActual());
            
            String[] opcions = test.getRespostesPreguntaActual();
            for (int i = 0; i < opcions.length; i++) {
                System.out.print((i + 1) + "." + opcions[i] + "  ");
            }
            System.out.println(); // Salt de línia

            // Menú d'opcions
            System.out.println("\nTria una opció: (1) Endarrera - (2) Respondre - (3) Endavant - (4) Finalitzar");
            
            int opcioMenu = 0;
            try {
                opcioMenu = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Opció no vàlida.");
                continue;
            }

            switch (opcioMenu) {
                case 1: // Endarrera
                    if (!test.anarEndarrera()) {
                        System.out.println("⚠️ Ja estàs a la primera pregunta.");
                    }
                    break;

                case 2: // Respondre
                    System.out.print("La teva resposta és: ");
                    try {
                        int resposta = Integer.parseInt(scanner.nextLine());
                        // Validem que la resposta estigui dins el rang d'opcions
                        if (resposta >= 1 && resposta <= opcions.length) {
                            test.respondre(resposta);
                            // Després de respondre, intentem avançar automàticament
                            if (!test.anarEndavant()) {
                                System.out.println("Has respost l'última pregunta.");
                            }
                        } else {
                            System.out.println("⚠️ Número de resposta no vàlid.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("⚠️ Has d'introduir un número.");
                    }
                    break;

                case 3: // Endavant
                    if (!test.anarEndavant()) {
                        System.out.println("⚠️ Ja estàs a l'última pregunta.");
                    }
                    break;

                case 4: // Finalitzar
                    finalitzar = true;
                    break;

                default:
                    System.out.println("Opció incorrecta.");
            }
        }

        // 3. Quan finalitza el test es mostra la seva puntució
        double notaFinal = test.solucionarTest();
        System.out.println("\n------------------------------------");
        System.out.printf("Test Finalitzat. Has aconseguit un %.2f\n", notaFinal);
        System.out.println("------------------------------------");
        
        scanner.close();
    }

    public static ArrayList<Pregunta> inicialitzarPreguntes() {
        ArrayList<Pregunta> preguntes = new ArrayList<>();

        preguntes.add(new Pregunta("Qui va pintar el Guernica",
                new String[]{"Velàzquez", "Goya", "Picasso"}, 2));
        preguntes.add(new Pregunta("Qui va escriure Alicia al país de les meravelles",
                new String[]{"Grimm", "Stevenson", "Carrol"}, 2));
        preguntes.add(new Pregunta("Quina és la magnitud que relaciona espai i temps",
                new String[]{"velocitat", "temperatura", "pes"}, 0));
        preguntes.add(new Pregunta("Si el radi d'una circumferència és 4, el seu diàmetre és",
                new String[]{"4", "8", "12", "14"}, 1));
        preguntes.add(new Pregunta("Quants segons té 1 hora",
                new String[]{"420", "760", "3600"}, 2));
        preguntes.add(new Pregunta("Quin no és un llenguatge de programació",
                new String[]{"java", "php", "samsung"}, 2));
        preguntes.add(new Pregunta("Dins un termòmetre hi trobem",
                new String[]{"aigua", "aigua amb gas", "mercuri"}, 2));
        preguntes.add(new Pregunta("L'Acropolis es troba a",
                new String[]{"Atenes", "Roma", "París"}, 0));
        preguntes.add(new Pregunta("L'element químic amb símbol Fe és ",
                new String[]{"Estronci", "Ferro", "Feril·li"}, 1));
        preguntes.add(new Pregunta("La capital d'Estats Units és",
                new String[]{"Georgetown", "New York", "Washington"}, 2));

        return preguntes;
    }
}