package academy.devdojo.maratonajava.javacore.Gassociacao.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Jogador;
import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Time;

public class JogadorTest {
    public static void main(String[] args) {
        Jogador jogador1 = new Jogador("Neymar");
        Jogador jogador2 = new Jogador("Messi");
        Jogador jogador3 = new Jogador("Luiz Suáres");
        Time time1 = new Time("Santos");
        Time time2 = new Time("Inter de Miami");
        Time time3 = new Time("Barcelona");
        Time time4 = new Time("Grêmio");
        Jogador[] jogadoresSantos = {jogador1};
        Jogador[] jogadoresInterMiami = {jogador2};
        Jogador[] jogadoresBarcelona = {jogador1, jogador2, jogador3};
        Jogador[] jogadoresGremio = {jogador3};
        Time[] timesNeymar = {time1, time3};
        Time[] timesMessi = {time2, time3};
        Time[] timesLuizito = {time4, time3};

        jogador1.setTime(timesNeymar);
        jogador1.imprime();

        jogador2.setTime(timesMessi);
        jogador2.imprime();

        jogador3.setTime(timesLuizito);
        jogador3.imprime();

        time1.setJogadores(jogadoresSantos);
        time1.imprimir();

        time2.setJogadores(jogadoresInterMiami);
        time2.imprimir();

        time3.setJogadores(jogadoresBarcelona);
        time3.imprimir();

        time4.setJogadores(jogadoresGremio);
        time4.imprimir();


    }
}
