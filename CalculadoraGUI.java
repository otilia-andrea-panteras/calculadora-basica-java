import javax.swing.*;
import java.awt.*;

public class CalculadoraGUI extends JFrame {

    private JTextField campoNum1, campoNum2, campoResultado;
    private JComboBox<String> comboOperacion;

    public CalculadoraGUI() {
        setTitle("Calculadora");
        setSize(350, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Primer número:"));
        campoNum1 = new JTextField();
        add(campoNum1);

        add(new JLabel("Segundo número:"));
        campoNum2 = new JTextField();
        add(campoNum2);

        add(new JLabel("Operación:"));
        comboOperacion = new JComboBox<>(new String[]{"+", "-", "*", "/", "^"});
        add(comboOperacion);

        JButton btnCalcular = new JButton("Calcular");
        btnCalcular.addActionListener(e -> calcular());
        add(btnCalcular);

        add(new JLabel("Resultado:"));
        campoResultado = new JTextField();
        campoResultado.setEditable(false);
        add(campoResultado);
    }

    private void calcular() {
        try {
            double num1 = Double.parseDouble(campoNum1.getText());
            double num2 = Double.parseDouble(campoNum2.getText());
            String op = (String) comboOperacion.getSelectedItem();
            double resultado;

            switch (op) {
                case "+": resultado = Calculadora.sumar(num1, num2); break;
                case "-": resultado = Calculadora.restar(num1, num2); break;
                case "*": resultado = Calculadora.multiplicar(num1, num2); break;
                case "/": resultado = Calculadora.dividir(num1, num2); break;
                case "^": resultado = Calculadora.potencia(num1, num2); break;
                default: throw new ArithmeticException("Operación no válida");
            }
            campoResultado.setText(String.valueOf(resultado));
        } catch (ArithmeticException e) {
            campoResultado.setText(e.getMessage());
        } catch (NumberFormatException e) {
            campoResultado.setText("Entrada no válida");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CalculadoraGUI().setVisible(true);
        });
    }
}   