public class Empresa {

    public static void main(String[] args) {

        Funcionario funcionario1 = new Gerente("Carlos", 8000);
        Funcionario funcionario2 = new Desenvolvedor("Ana", 5000);

        funcionario1.calcularBonus();
        System.out.println();

        funcionario2.calcularBonus();
    }
}

// Abstração
abstract class Funcionario {

    // Encapsulamento
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    // Método abstrato
    public abstract void calcularBonus();
}

// Herança
class Gerente extends Funcionario {

    public Gerente(String nome, double salario) {
        super(nome, salario);
    }

    // Polimorfismo
    @Override
    public void calcularBonus() {
        double bonus = getSalario() * 0.20;

        System.out.println("Cargo: Gerente");
        System.out.println("Nome: " + getNome());
        System.out.println("Salário: R$ " + getSalario());
        System.out.println("Bônus: R$ " + bonus);
    }
}

// Herança
class Desenvolvedor extends Funcionario {

    public Desenvolvedor(String nome, double salario) {
        super(nome, salario);
    }

    // Polimorfismo
    @Override
    public void calcularBonus() {
        double bonus = getSalario() * 0.10;

        System.out.println("Cargo: Desenvolvedor");
        System.out.println("Nome: " + getNome());
        System.out.println("Salário: R$ " + getSalario());
        System.out.println("Bônus: R$ " + bonus);
    }
}