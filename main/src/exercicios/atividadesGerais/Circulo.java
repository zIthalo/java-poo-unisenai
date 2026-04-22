package exercicios.atividadesGerais;
public class Circulo {
    public double raio;

    public double calcularArea(){
        return Math.PI * raio * raio;
    }
    public double calcularPerimetro(){
        return 2 * Math.PI * raio;
    }

    public void retornar(){
        System.out.printf("Raio: %.2f, Área: %.2f, Perímetro: %.2f.", raio, calcularArea(), calcularPerimetro());
    }
}
