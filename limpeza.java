import java.util.Scanner;
public class Limpeza extends Funcionario {
public Limpeza() {
}
public Limpeza(String nome, int idade, int matricula, String cargo) {
super(nome, idade, matricula, cargo);
}
Scanner ler = new Scanner(System.in);
public void limparEspacos() {
System.out.println("Limpar espaços?");
System.out.println("Digite 1 para sim e 2 para não.");
int resposta = ler.nextInt();
ler.nextLine();
switch (resposta) {
case 1:
System.out.println("Você escolheu limpar espaços!");
break;
case 2:
System.out.println("Você escolheu não limpar espaços.");
break;
default:
System.out.println("Não existe essa opção!");
}
}
}