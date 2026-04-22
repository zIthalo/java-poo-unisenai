package exercicios.aluno;

public class AppAluno {
    public static void main(String[] args) {
    
        Aluno aluno = new Aluno();

        aluno.setIdade(29);
        aluno.setNome("Ithalo Willian");

        aluno.apresentar();
        aluno.estudar();
        
    }
}
