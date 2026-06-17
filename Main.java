//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println("Digite o primeiro número: ");
    double num1 = Double.parseDouble(IO.readln());

    double num3 = IO.readln();

    IO.println("Digite o segundo número: ");
    double num2 = Double.parseDouble(IO.readln());

    IO.println("Digite a operação desejada (+, -, *, /): ");
    String operacao = IO.readln();

    double resultado = 0;
    boolean operacaoValida = true;

    switch (operacao){
        case "+" -> resultado = num1 + num2;
        case "-" -> resultado = num1 - num2;
        case "*" -> resultado = num1 * num2;
        case "/" -> {
            if(num2 != 0){
                resultado = num1 / num2;
            } else{
                IO.println("Erro: divisão invalida!!");
                operacaoValida = false;
            }
        }
        default -> {
            IO.println("Operacao invalida!");
            operacaoValida = false;
        }
    }
    if(operacaoValida){
        IO.println("Resultado: " + resultado);
    }
}