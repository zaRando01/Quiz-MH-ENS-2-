import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class Questao {
    String enunciado;
    String a, b, c, d;
    String correta;

    Questao(String enunciado, String a, String b, String c, String d, String correta) {
        this.enunciado = enunciado;
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.correta = correta;
    }
}