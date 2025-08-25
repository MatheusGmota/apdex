// RM 557254
// Matheus Gregorio Mota
package com.fiap;

public class Apdex {
    public float calcularApdex(float s, float to, float tt) {
        return (s + (to/2))/tt;
    }
}
