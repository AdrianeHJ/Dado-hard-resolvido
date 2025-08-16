package sp.senac.dado;

public class Jogador {
    private String nome;
    private int vidas = 5;

    public Jogador(String nome){
        this.nome = nome;
    }
    public int rolarDado(Dado dado){
        int resultado = dado.rolar();
        if (resultado % 2 == 0) {
            ganharVida();
        }else{
            perderVida();
        }
        return dado.rolar();
    }
    public void ganharVida(){
        if(vidas < 5 && vidas >= 0){
            vidas++;
        }
    }
    public void perderVida(){
        if(vidas <= 5 && vidas > 0){
            vidas--;
        }
    }
    public boolean estaVivo(){
        if (vidas == 0){
            return false;
        }else{
            return true;
        }
    }
    public String getNome(){
        return nome;
    }
    public int getVidas(){
        return vidas;
    }
}
