package academy.devdojo.maratonajava.javacore.Gassociacao.dominio;

public class Jogador {
    private String nome;
    private Time[] times;

    static{
        System.out.println("Jogadores e seus respectivos clubes!\n");
    }

    public Jogador(String nome){
        this.nome = nome;
    }

    public void imprime(){
        System.out.println(this.nome + " jogou por:");
        if(this.times != null){
        for(Time t : times){
            System.out.println(t.getNome());
        }
        }
        System.out.println();
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return this.nome;
    }

    public void setTime(Time[] time){
        this.times = time;
    }

    public Time[] getTime(){
        return this.times;
    }
}
