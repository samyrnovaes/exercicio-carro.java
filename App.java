public class App {
    public static void main(String[] args) {
        carro meuCarro = new carro("Toyota", "Corolla", 2020, "Preto", 180);
        System.out.println(meuCarro);
    }
}               
private String cor; 
    private int velocidadeMaxima;   
    public carro(String marca, String modelo, int ano, String cor, int velocidadeMaxima) {
        super(marca, modelo, ano);
        this.cor = cor;
        this.velocidadeMaxima = velocidadeMaxima;               
    
    }   
    public String getCor() {
        return cor;
    }   
    public void setCor(String cor) {
        this.cor = cor;
    }
    public int getVelocidadeMaxima() {
        return velocidadeMaxima;
    }
    public void setVelocidadeMaxima(int velocidadeMaxima) {                 
        this.velocidadeMaxima = velocidadeMaxima;
    }