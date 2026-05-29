import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.DecimalFormat;

public class Notas {

    private double[] notas;

    public Notas(double[] notas) {
        this.notas = notas;
    }

    public double promedio() {
        double suma = 0;
        for (double n : notas) suma += n;
        return suma / notas.length;
    }

    public double desviacion() {
        double prom = promedio();
        double suma = 0;
        for (double n : notas) {
            suma += Math.pow(n - prom, 2);
        }
        return Math.sqrt(suma / notas.length);
    }

    public double mayor() {
        double max = notas[0];
        for (double n : notas) if (n > max) max = n;
        return max;
    }

    public double menor() {
        double min = notas[0];
        for (double n : notas) if (n < min) min = n;
        return min;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Notas::createAndShowGui);
    }

    private static void createAndShowGui() {
        JFrame frame = new JFrame("Notas del Estudiante");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 360);
        frame.setLocationRelativeTo(null);

        JPanel container = new JPanel(new BorderLayout(10, 10));
        container.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 8, 8));
        JTextField[] campos = new JTextField[5];

        for (int i = 0; i < campos.length; i++) {
            inputPanel.add(new JLabel("Nota " + (i + 1) + ":"));
            campos[i] = new JTextField();
            inputPanel.add(campos[i]);
        }

        JButton calcular = new JButton("Calcular");
        inputPanel.add(new JLabel());
        inputPanel.add(calcular);

        JTextArea resultado = new JTextArea(6, 30);
        resultado.setEditable(false);
        resultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        resultado.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        container.add(inputPanel, BorderLayout.NORTH);
        container.add(new JScrollPane(resultado), BorderLayout.CENTER);

        calcular.addActionListener((ActionEvent e) -> {
            try {
                double[] notas = new double[5];
                for (int i = 0; i < campos.length; i++) {
                    notas[i] = Double.parseDouble(campos[i].getText().trim());
                }
                Notas datos = new Notas(notas);
                DecimalFormat df = new DecimalFormat("0.00");
                String texto = "Promedio: " + df.format(datos.promedio()) + "\n"
                        + "Desviación estándar: " + df.format(datos.desviacion()) + "\n"
                        + "Mayor nota: " + df.format(datos.mayor()) + "\n"
                        + "Menor nota: " + df.format(datos.menor());
                resultado.setText(texto);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Por favor ingrese valores numéricos válidos en todas las notas.",
                        "Entrada inválida",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.setContentPane(container);
        frame.setVisible(true);
    }
}