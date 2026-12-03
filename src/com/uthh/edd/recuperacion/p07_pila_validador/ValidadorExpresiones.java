package com.uthh.edd.recuperacion.p07_pila_validador;

public class ValidadorExpresiones {

    public static boolean estaBalanceada(String expresion) {
        if (expresion == null) {
            return false;
        }
        Pila<Character> pila = new Pila<>();
        for (int i = 0; i < expresion.length(); i++) {
            char c = expresion.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                pila.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (pila.estaVacia()) {
                    return false;
                }
                char apertura = pila.pop();
                if (!coinciden(apertura, c)) {
                    return false;
                }
            }
        }
        return pila.estaVacia();
    }

    private static boolean coinciden(char apertura, char cierre) {
        return (apertura == '(' && cierre == ')')
                || (apertura == '[' && cierre == ']')
                || (apertura == '{' && cierre == '}');
    }
}
