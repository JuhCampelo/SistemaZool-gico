import java.util.Scanner;

public class Funcionario extends Pessoa {
    Scanner ler = new Scanner(System.in);
    private int matricula;
    private String cargo;

    public Funcionario(){
    }
}

public Funcionario(String nome, int idade, int matricula, String cargo) {
    super(nome, idade);
    this.matricula = matricula;
    this.cargo = cargo;
}

public int getMatricula() {
    return matricula;
}

public void setMatricula(int matricula) {
    this.matricula = matricula;
}

public String getCargo() {
    return cargo;
}

public void setCargo(String cargo) {
    this.cargo = cargo.toUpperCase();
}

public void cadastrarFuncionario() {
    System.out.println("===CADASTRO DE FUNCIONÁRIO===");
    System.out.println("Digite o nome do funcionário:");
    String nome = ler.nextLine();
    setNome(nome);
    System.out.println("Digite a idade do funcionário:");
    int idade = ler.nextInt();
    setIdade(idade);
    System.out.println("Digite a matrícula do funcionário:");
    int matricula = ler.nextInt();
    setMatricula(matricula);
    ler.nextLine(); // Limpar o buffer
    System.out.println("Digite o cargo do funcionário:");
    String cargo = ler.nextLine();
    setCargo(cargo);

    System.out.println("Funcionário cadastrado com sucesso!");
}

public void mostrarInformacoes() {
    System.out.println("===INFORMAÇÕES DO FUNCIONÁRIO===");
    System.out.println("Nome: " + getNome());
    System.out.println("Idade: " + getIdade());
    System.out.println("Matrícula: " + matricula);
    System.out.println("Cargo: " + cargo);
}


public void trabalhar() {
if ("TRATADOR".equals(cargo)) {
if (this instanceof Tratador) {
((Tratador) this).alimentarAnimais();
}
} else if ("GUIA".equals(cargo)) {
if (this instanceof Guia) {
((Guia) this).realizarPasseio();
}
} else if ("LIMPEZA".equals(cargo)) {
if (this instanceof Limpeza) {
((Limpeza) this).limparEspacos();
}
} else {
System.out.println("Cargo não reconhecido.");
}
}
