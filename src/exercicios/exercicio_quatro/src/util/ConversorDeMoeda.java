package exercicios.exercicio_quatro.src.util;

public class ConversorDeMoeda {
    public double valorEmDolar;
    public double cotacaoDolar;

    public static double ConverterDolarEmReal(double valorEmDolar, double cotacaoDolar) {
        return cotacaoDolar * valorEmDolar;
    }

    public static double valorTotal(double valorEmDolar, double cotacaoDolar) {
        double _IOF = 0.06;
        double calculoIOF = valorEmDolar * _IOF;
        valorEmDolar+= calculoIOF;
        return ConverterDolarEmReal(cotacaoDolar, valorEmDolar);
    }
}
