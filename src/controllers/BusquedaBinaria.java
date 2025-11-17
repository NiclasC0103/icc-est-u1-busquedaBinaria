package controllers;

import models.Persona;

public class BusquedaBinaria {
    public Integer busquedaBinaria(int[] arr, int objetivo){
        int izquierda = 0;
        int derecha = arr.length - 1;

        while(izquierda <= derecha){
            int medio = izquierda + (derecha - izquierda) / 2;

            if(arr[medio] == objetivo){
                return medio;
            }else if(arr[medio] < objetivo){
                izquierda = medio + 1; 
            } else {
                derecha = medio - 1;
            }
        }
        return null;
    }

    public Integer busquedaBinariaByName(Persona[] arr, String objetivo){
        int izquierda = 0;
        int derecha = arr.length - 1;

        while(izquierda <= derecha){
            int medio = izquierda + (derecha - izquierda) / 2;

            if( (arr[medio].getName().compareTo(objetivo)) == 0 ){
                return medio;
            }else if((arr[medio].getName().compareTo(objetivo)) < 0){
                izquierda = medio + 1; 
            } else {
                derecha = medio - 1;
            }
        }
        return null;
    }
}
