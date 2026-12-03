//* Objetivo: Modelar un reloj en formato 24 horas protegiendo la validez de sus atributos.
//* Requisitos:
//* Atributos privados: horas (0-23), minutos (0-59), segundos (0-59).
//* Métodos: avanzarSegundo(), retrocederSegundo(), establecerHora(int h, int m, int s), formato12Horas() (con AM/PM) y toString() (HH:MM:SS).
//* Validar que ningún valor quede fuera de rango y que al pasar de 23:59:59 reinicie a 00:00:00.

public class RelojDigital {
    private int horas;//formato de 0-23
    private int minutos;//formato de 0-59
    private int segundos;//formato de 0-59

    public RelojDigital(int h, int m, int s) {
        horas = h;
        minutos = m;
        segundos = s;
    }

    public void establecerHora(int h, int m, int s) {
        horas = h;
        minutos = m;
        segundos = s;
    }
    public void avanzarSegundo() {
        segundos++;
        if (segundos == 60){
            segundos =0;
            minutos++;
            if (minutos == 60){
                minutos = 0;
                horas++;
                if (horas == 24){
                    horas = 0;
                }
            }
        }
    }   
    private void retrocederSegundo() {
        segundos--;
        if (segundos == -1){
            segundos = 59;
            minutos--;
            if (minutos == -1){
                minutos = 59;
                horas--;
                if (horas == -1){
                    horas = 23;
                }
            }
        }
    }
    public String formato12Horas() {
        int h = horas;
        String ampm = "AM";
        if (h >= 12) {
            ampm = "PM";
            h -= 12;
        }
        if (h == 0) {
            h = 12;
        }
        return String.format("%02d:%02d:%02d %s", h, minutos, segundos, ampm);
    }
    public String toString() {
        return String.format("%02d:%02d:%02d", horas, minutos, segundos);
    }

    //23:59:59 to 00:00:00
    public void avanzarUnSegundo() {
        segundos++;
        if (segundos == 60) {
            segundos = 0;
            minutos++;
            if (minutos == 60) {
                minutos = 0;
                horas++;
                if (horas == 24) {
                    horas = 0;
                }
            }
        }
    }
}