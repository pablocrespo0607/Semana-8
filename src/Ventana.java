import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {

    private JPanel panelGeneral;
    private JTextField txtNumero;
    private JButton btnCalcular;
    private JTable tbResultado;

    public Ventana() {

        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    int numero = Integer.parseInt(txtNumero.getText());

                    long factorial = calcularFactorial(numero);

                    DefaultTableModel model =
                            new DefaultTableModel(
                                    new Object[]{"Número", "Factorial"}, 0);

                    model.addRow(new Object[]{numero, factorial});

                    tbResultado.setModel(model);

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Ingrese un número válido"
                    );
                }
            }
        });
    }

    // Método recursivo
    private long calcularFactorial(int n) {

        if (n == 0) {
            return 1;
        } else {
            return n * calcularFactorial(n - 1);
        }
    }

    public JPanel getPanelGeneral() {
        return panelGeneral;
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Factorial");

        frame.setContentPane(new Ventana().panelGeneral);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.pack();

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }
}