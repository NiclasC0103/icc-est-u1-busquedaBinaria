package controllers;

import models.Persona;

public class PersonaController {
    public void sortInt(int[] numeros){
        int len = numeros.length;
        int aux;
        for (int i=0; i<len-1; i++)
        {
            boolean hayCambio = false; //swapped
            for (int j=0; j<len-(i+1); j++)
            {
                if(numeros[j]>numeros[j+1])
                {
                    aux=numeros[j];
                    numeros[j]=numeros[j+1];
                    numeros[j+1]=aux;
                    hayCambio=true;
                }
            }
            if (!hayCambio){
                break;
            }
        }
    }

    public void sortPersonByName(Persona[] personas){
        int len = personas.length;
        Persona aux;

        for (int i = 0; i < len - 1; i++)
        {
            boolean hayCambio = false; // swapped
            for (int j = 0; j < len - (i + 1); j++)
            {
                if (personas[j].getName().compareToIgnoreCase(personas[j+1].getName()) > 0)
                {
                    aux = personas[j];
                    personas[j] = personas[j+1];
                    personas[j+1] = aux;
                    hayCambio = true;
                }
            }

            if (!hayCambio){
                break;
            }
        }
    }

}
