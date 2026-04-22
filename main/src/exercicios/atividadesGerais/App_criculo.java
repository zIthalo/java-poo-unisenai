package exercicios.atividadesGerais;
public class App_criculo {
    public static void main(String[] args) {
        Circulo c1 = new Circulo();
		c1.raio = 5;
		
		double area = c1.calcularArea();
		double perimetro = c1.calcularPerimetro();
		
		System.out.printf("Raio: %.2f, Área: %.2f, Perímetro: %.2f", c1.raio, area, perimetro);

/*
%d → números inteiros

%f → números decimais (float/double)

%s → strings

%c → caracteres
*/
    }
}
