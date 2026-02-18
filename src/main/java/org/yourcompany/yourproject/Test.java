package org.yourcompany.yourproject;

import java.util.ArrayList;
import java.util.Arrays;

public class Test {
    private ArrayList<Pregunta> preguntes;
    private int[] respostesUsuari; // Guardarà l'índex de la resposta triada (0 based)
    private int posicioActual;

    // Constructor
    public Test(ArrayList<Pregunta> preguntes) {
        this.preguntes = preguntes;
        this.posicioActual = 0;
        
        // Inicialitzem l'array de respostes amb la mateixa mida que les preguntes
        this.respostesUsuari = new int[preguntes.size()];
        
        // Omplim l'array amb -1 per indicar que encara no s'ha contestat
        Arrays.fill(this.respostesUsuari, -1);
    }

    // Retorna l'enunciat de la pregunta actual
    public String getEnunciatPreguntaActual() {
        return preguntes.get(posicioActual).getEnunciat();
    }

    // Retorna les opcions de la pregunta actual
    public String[] getRespostesPreguntaActual() {
        return preguntes.get(posicioActual).getRespostes();
    }

    // Retorna el número de pregunta (per visualitzar, sumem 1 a l'índex)
    public int getNumeroPregunta() {
        return posicioActual + 1;
    }

    // Guarda la resposta. L'usuari introdueix valors 1,2,3... però guardem 0,1,2...
    public void respondre(int resposta) {
        // Guardem la resposta restanta 1 perquè els arrays comencen a 0
        if (posicioActual >= 0 && posicioActual < respostesUsuari.length) {
            respostesUsuari[posicioActual] = resposta - 1;
        }
    }

    // Avança una posició si no som al final
    public boolean anarEndavant() {
        if (posicioActual < preguntes.size() - 1) {
            posicioActual++;
            return true;
        }
        return false;
    }

    // Retrocedeix una posició si no som al principi
    public boolean anarEndarrera() {
        if (posicioActual > 0) {
            posicioActual--;
            return true;
        }
        return false;
    }

    // Calcula la nota final
    public double solucionarTest() {
        double puntuacio = 0.0;
        double valorEncert = 10.0 / preguntes.size();

        for (int i = 0; i < preguntes.size(); i++) {
            int respostaUsuari = respostesUsuari[i];
            
            // Si l'usuari no ha contestat (-1), no suma ni resta
            if (respostaUsuari != -1) {
                Pregunta p = preguntes.get(i);
                
                if (respostaUsuari == p.getCorrecta()) {
                    // Resposta Correcta
                    puntuacio += valorEncert;
                } else {
                    // Resposta Incorrecta: Penalització = (ValorEncert / NumOpcions)
                    double penalitzacio = valorEncert / p.getRespostes().length;
                    puntuacio -= penalitzacio;
                }
            }
        }
        
        // Evitar notes negatives si tot està malament (opcional però recomanable)
        return Math.max(puntuacio, 0.0);
    }
}
