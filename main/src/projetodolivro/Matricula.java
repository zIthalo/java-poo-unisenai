package projetodolivro;

public class Matricula {
    private String aluno;
    private String disciplina;
    private double primeiraNota;
    private double segundaNota;
    private double terceiraNota;
    
    public Matricula(String aluno, String disciplina){
        this.aluno = aluno;
        this.disciplina = disciplina;
    }
    
    // método para validar as notas
    private double validarNota(double valor){
        if (valor < 0) return 0;
        if (valor > 10) return 10;

        return valor;        
    }
    
    // Setter
    public void setPrimeiraNota(double valor){
        this.primeiraNota = validarNota(valor);
    }
    public void setSegundaNota(double valor){
        this.primeiraNota = validarNota(valor);
    }
    public void setTerceiraNota(double valor){
        this.primeiraNota = validarNota(valor);
    }

    // Média simples

    public double calcularMediaSimples(){
        return (primeiraNota + segundaNota + terceiraNota) / 3;
    }

    public double calcularMediaComPesos(double peso1, double peso2, double peso3){
        double somaPesos = peso1 + peso2 + peso3;
        return (primeiraNota * peso1 + segundaNota * peso2 + terceiraNota * peso3) / somaPesos;
    }

    public void imprimirInfo(){
        System.out.println("Nome do aluno: " + aluno);
        System.out.println("Nome da Disciplina: " + disciplina);
        System.out.printf("Média Final: %.2f",   calcularMediaSimples());
    }




    


}
