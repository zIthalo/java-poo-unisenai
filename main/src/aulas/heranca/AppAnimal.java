package aulas.heranca;


public class AppAnimal {
    
    public static void main(String[] args) {
        
        Cachorro c = new Cachorro("Floquinho", 10);

        System.out.println(c.nome);
        c.Comer();
        c.andar();
        c.Dormir();

    }

}
