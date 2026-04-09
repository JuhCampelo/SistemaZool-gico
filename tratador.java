import java.util.Scanner;
public class Tratador extends Funcionario {
Scanner ler = new Scanner(System.in);
public Tratador() {
}


public Tratador(String nome, int idade, int matricula, String cargo) {
super(nome, idade, matricula, cargo);
}


public void alimentarAnimais() {
System.out.println("Alimentar animais?");
System.out.println("Digite 1 para sim e 2 para nao.");

int resposta = ler.nextInt();
ler.nextLine();
switch (resposta) {
case 1:
System.out.println("Você escolheu alimentar os animais!");
escolherAnimalAlimentar();
break;
case 2:
System.out.println("Você escolheu não alimentar animais.");
break;
default:
System.out.println("Não existe essa opção!");

}


}
public void escolherAnimalAlimentar() {
System.out.println("\nQual animal você quer alimentar?");
System.out.println("1 - LEAO");
System.out.println("2 - MACACO");
System.out.println("3 - PAPAGAIO");
System.out.println("4 - PAVAO");
System.out.println("5 - BETA");
System.out.println("6 - TILAPIA");
System.out.print("Escolha: ");
int animal = ler.nextInt();
ler.nextLine();
switch (animal) {
case 1:
System.out.println(super.getNome() + " esta alimentando o LEAO Dourado!");
System.out.println("Preparando comidinha...");
System.out.println("Dourado esta comendo feliz!");
break;
case 2:
System.out.println(super.getNome() + " esta alimentando o MACACO Alex!");
System.out.println("Servindo mangas...");
System.out.println("Alex esta gostando de sua comida!");
break;
case 3:
System.out.println(super.getNome() + " esta alimentando o PAPAGAIO Chico!");
System.out.println("Oferecendo sementes...");
System.out.println("Chico esta cantando: Obrigado, amigo!");
break;
case 4:
System.out.println(super.getNome() + " esta alimentando o PAVAO Marx!");
System.out.println("Colocando graos...");
System.out.println("Marx voou de alegria!");
break;
case 5:
System.out.println(super.getNome() + " esta alimentando o BETA Rj de pedras!");
System.out.println("Colocando racao no aquario...");
System.out.println("Rj esta fazendo bolhas de animação!");
break;
case 6:
System.out.println(super.getNome() + " esta alimentando a TILAPIA Sunshine!");
System.out.println("Alimentando no lago...");
System.out.println("Sunshine esta nadando contente!");
break;
default:
System.out.println("Animal nao encontrado!");

}

}

}