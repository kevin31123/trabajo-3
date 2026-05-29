import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.DecimalFormat;

abstract class Figura3D {
    abstract double volumen();
    abstract double superficie();
    abstract String nombre();
}

class Cilindro extends Figura3D {
    private final double radio;
    private final double altura;

    public Cilindro(double radio, double altura) {
        this.radio = radio;
        this.altura = altura;
    }

    @Override
    double volumen() {
        return Math.PI * radio * radio * altura;
    }

    @Override
    double superficie() {
        return 2 * Math.PI * radio * (radio + altura);
    }

    @Override
    String nombre() {
        return "Cilindro";
    }
}

class Esfera extends Figura3D {
    private final double radio;

    public Esfera(double radio) {
        this.radio = radio;
    }

    @Override
    double volumen() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radio, 3);
    }

    @Override
    double superficie() {
        return 4 * Math.PI * radio * radio;
    }

    @Override
    String nombre() {
        return "Esfera";
    }
}

class Piramide extends Figura3D {
    private final double base;
    private final double altura;
    private final double apotema;

    public Piramide(double base, double altura, double apotema) {
        this.base = base;
        this.altura = altura;
        this.apotema = apotema;
    }

    @Override
    double volumen() {
        return (base * base * altura) / 3.0;
    }

    @Override
    double superficie() {
        return base * base + 2 * base * apotema;
    }

    @Override
    String nombre() {
        return "Pirámide";
    }
}

public class Figuras {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Figuras::createAndShowGui);
    }

    private static void createAndShowGui() {
        JFrame frame = new JFrame("Figuras Geométricas");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(480, 380);
        frame.setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Cilindro", createCilindroPanel(frame));
        tabs.addTab("Esfera", createEsferaPanel(frame));
        tabs.addTab("Pirámide", createPiramidePanel(frame));

        frame.setContentPane(tabs);
        frame.setVisible(true);
    }

    private static JPanel createCilindroPanel(JFrame frame) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel input = new JPanel(new GridLayout(3, 2, 8, 8));
        JTextField radioField = new JTextField();
        JTextField alturaField = new JTextField();

        input.add(new JLabel("Radio (cm):"));
        input.add(radioField);
        input.add(new JLabel("Altura (cm):"));
        input.add(alturaField);
        JButton boton = new JButton("Calcular");
        input.add(new JLabel());
        input.add(boton);

        JTextArea resultado = createResultadoArea();
        boton.addActionListener((ActionEvent e) -> {
            calcularFigura(resultado, () -> {
                double radio = parsePositivo(radioField.getText().trim());
                double altura = parsePositivo(alturaField.getText().trim());
                Figura3D figura = new Cilindro(radio, altura);
                return calcularTexto(figura);
            }, frame);
        });

        panel.add(input, BorderLayout.NORTH);
        panel.add(new JScrollPane(resultado), BorderLayout.CENTER);
        return panel;
    }

    private static JPanel createEsferaPanel(JFrame frame) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel input = new JPanel(new GridLayout(2, 2, 8, 8));
        JTextField radioField = new JTextField();

        input.add(new JLabel("Radio (cm):"));
        input.add(radioField);
        JButton boton = new JButton("Calcular");
        input.add(new JLabel());
        input.add(boton);

        JTextArea resultado = createResultadoArea();
        boton.addActionListener((ActionEvent e) -> {
            calcularFigura(resultado, () -> {
                double radio = parsePositivo(radioField.getText().trim());
                Figura3D figura = new Esfera(radio);
                return calcularTexto(figura);
            }, frame);
        });

        panel.add(input, BorderLayout.NORTH);
        panel.add(new JScrollPane(resultado), BorderLayout.CENTER);
        return panel;
    }

    private static JPanel createPiramidePanel(JFrame frame) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel input = new JPanel(new GridLayout(4, 2, 8, 8));
        JTextField baseField = new JTextField();
        JTextField alturaField = new JTextField();
        JTextField apotemaField = new JTextField();

        input.add(new JLabel("Base (cm):"));
        input.add(baseField);
        input.add(new JLabel("Altura (cm):"));
        input.add(alturaField);
        input.add(new JLabel("Apotema (cm):"));
        input.add(apotemaField);
        JButton boton = new JButton("Calcular");
        input.add(new JLabel());
        input.add(boton);

        JTextArea resultado = createResultadoArea();
        boton.addActionListener((ActionEvent e) -> {
            calcularFigura(resultado, () -> {
                double base = parsePositivo(baseField.getText().trim());
                double altura = parsePositivo(alturaField.getText().trim());
                double apotema = parsePositivo(apotemaField.getText().trim());
                Figura3D figura = new Piramide(base, altura, apotema);
                return calcularTexto(figura);
            }, frame);
        });

        panel.add(input, BorderLayout.NORTH);
        panel.add(new JScrollPane(resultado), BorderLayout.CENTER);
        return panel;
    }

    private static JTextArea createResultadoArea() {
        JTextArea resultado = new JTextArea(6, 30);
        resultado.setEditable(false);
        resultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        resultado.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        return resultado;
    }

    @FunctionalInterface
    private interface Calculador {
        String calcular();
    }

    private static void calcularFigura(JTextArea resultado, Calculador calculador, JFrame frame) {
        try {
            resultado.setText(calculador.calcular());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame,
                    "Por favor ingrese valores numéricos válidos y mayores a cero.",
                    "Entrada inválida",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private static double parsePositivo(String texto) {
        double valor = Double.parseDouble(texto);
        if (valor <= 0) {
            throw new NumberFormatException();
        }
        return valor;
    }

    private static String calcularTexto(Figura3D figura) {
        DecimalFormat df = new DecimalFormat("0.00");
        return figura.nombre() + "\n"
                + "Volumen: " + df.format(figura.volumen()) + " cm³\n"
                + "Superficie: " + df.format(figura.superficie()) + " cm²";
    }

    private static JTextArea result(JTextArea area) {
        return area;
    }
}