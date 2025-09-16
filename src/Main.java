import entities.Funcionario;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;


public class Main {
    public static Locale brasil = new Locale("pt", "BR");
    public static NumberFormat formatoMoeda = NumberFormat.getNumberInstance(brasil);
    public static DateTimeFormatter formatoBr = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static List<Funcionario> funcionarios = new ArrayList<>();
    public static Map<String, List<Funcionario>> funcionariosPorFuncao = new HashMap<>();


    public static void main(String[] args) {
        formatoMoeda.setMinimumFractionDigits(2);
        formatoMoeda.setMaximumFractionDigits(2);
        insertFuncionarios();
        funcionarios.removeIf(f -> f.getNome().equals("João"));
        printFuncionarios();
        increaseSalario();
        orderFuncionariosFuncao();
        printFuncionariosAniversario();
        printFuncionarioMaisVelho();
        printFuncionariosOrderByName();
        printTotalSalarioFuncionario();
        printQuantidadeSalariosMinimosFuncionarios();
    }

    public static void insertFuncionarios() {
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

    }

    public static void printFuncionarios() {
        System.out.println("Funcionários: ");
        System.out.println("==============================================");
        funcionarios.forEach(f -> {
            System.out.println("Nome: " + f.getNome());
            System.out.println("Data de nascimento: " + f.getDataNascimento().format(formatoBr));
            System.out.println("Salário: " + formatoMoeda.format(f.getSalario()));
            System.out.println("Função: " + f.getFuncao());
            System.out.println("----------------------------------------------");
        });
        System.out.println();
        //Coloquei o total de funcionários para demonstrar que o João foi removido
        System.out.println("Total de funcionários: " + funcionarios.size());
    }

    public static void increaseSalario() {
        for (Funcionario f : funcionarios) {
            BigDecimal salario = f.getSalario();
            f.setSalario(salario.multiply(new BigDecimal("1.1")).setScale(2, RoundingMode.HALF_UP));
        }
    }

    public static void orderFuncionariosFuncao() {
        funcionariosPorFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));
        System.out.println();
        System.out.println("==============================================");
        System.out.println();
        System.out.println("Funcionários ordenados por função");
        System.out.println();
        for (Map.Entry<String, List<Funcionario>> map : funcionariosPorFuncao.entrySet()) {
            System.out.println("Função: " + map.getKey());
            System.out.println("----------------------------------------------");
            for (Funcionario f : map.getValue()) {
                System.out.println("Nome: " + f.getNome());
                System.out.println("Data de nascimento: " + f.getDataNascimento().format(formatoBr));
                System.out.println("Salário: " + formatoMoeda.format(f.getSalario()));
                System.out.println();
            }
            System.out.println("==============================================");
        }
    }

    public static void printFuncionariosAniversario() {
        System.out.println();
        System.out.println("Funcionários que fazem aniversário no mes de outubro e dezembro: ");
        System.out.println();
        System.out.println("----------------------------------------------");
        funcionarios.stream().filter(f -> {
            int mes = f.getDataNascimento().getMonthValue();
            return mes == 10 || mes == 12;
        }).forEach(f -> {
            System.out.println("Nome: " + f.getNome());
            System.out.println("Data de nascimento: " + f.getDataNascimento().format(formatoBr));
            System.out.println("Salário: " + formatoMoeda.format(f.getSalario()));
            System.out.println("Função: " + f.getFuncao());
            System.out.println("----------------------------------------------");
        });
        System.out.println("==============================================");
    }

    public static void printFuncionarioMaisVelho() {
        Funcionario maisVelho = funcionarios.stream().min(Comparator.comparing(Funcionario::getDataNascimento)).orElse(null);
        System.out.println("Funcionário com maior idade ");
        System.out.println();
        if(maisVelho != null) {
            int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
            System.out.println("Nome: " + maisVelho.getNome());
            System.out.println("Idade: " + idade);
            System.out.println();
            System.out.println("==============================================");
        }
    }

    public static void printFuncionariosOrderByName() {
        System.out.println();
        System.out.println("Funcionário por ordem alfabética: ");
        System.out.println();
        System.out.println("----------------------------------------------");
        funcionarios.stream().sorted(Comparator.comparing(Funcionario::getNome)).forEach(f -> {
            System.out.println();
            System.out.println("Nome: " + f.getNome());
            System.out.println("Data de nascimento: " + f.getDataNascimento().format(formatoBr));
            System.out.println("Salário: " + formatoMoeda.format(f.getSalario()));
            System.out.println("Função: " + f.getFuncao());
            System.out.println();
            System.out.println("----------------------------------------------");
        });
        System.out.println("==============================================");

    }

    public static void printTotalSalarioFuncionario() {
        BigDecimal totalSalarios = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println();
        System.out.println("Total dos salários: " + formatoMoeda.format(totalSalarios));
        System.out.println();
        System.out.println("==============================================");
    }

    public static void printQuantidadeSalariosMinimosFuncionarios() {
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        System.out.println();
        System.out.println("Quantidade de salários mínimos de cada funcionário: ");
        System.out.println();
        System.out.println("----------------------------------------------");

        funcionarios.forEach(f -> {
           BigDecimal salariosMinimos = f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.println("Nome: " + f.getNome());
            System.out.println("Salário: " + formatoMoeda.format(f.getSalario()));
            System.out.println("Salários mínimos: " + formatoMoeda.format(salariosMinimos));
            System.out.println("----------------------------------------------");
        });
        System.out.println();
        System.out.println("==============================================");

    }
}