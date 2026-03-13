public class App {
    public static double calcularSalario(int horas, double tarifaHora) {
        double salario = horas * tarifaHora;
        return salario;
    }

    public static void main(String[] args) {
        int horas = 40;
        double tarifaHora = 15.5;
        double resultado = calcularSalario(horas, tarifaHora);
        System.out.println("Salario semanal: $" + resultado);
    } 
}
