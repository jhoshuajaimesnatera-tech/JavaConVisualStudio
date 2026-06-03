package Herencia.ClashArena;

public class Jugador {
    private String nickname;
    private int trofeos;

    public Jugador (String nickname, int trofeos){
        this.nickname = nickname;
        this.trofeos = trofeos;
    }

    public String getNickname(){
        return nickname;
    }

    public int getTrofeos(){
        return trofeos;
    }

    public String toString(){
        return "Jugador: " + nickname + ", Trofeos: " + trofeos;
    }
}
