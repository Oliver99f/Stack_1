import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel principal;
    private JTextField txtCodigo;
    private JTextField txtTitulo;
    private JTextArea txtMensaje;
    private JButton btninsertar;
    private JTextArea txtListar;

    Pila pila = new Pila();

    public Ventana() {
        btninsertar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int codigo = Integer.parseInt(txtCodigo.getText());
                    String titulo = txtTitulo.getText();
                    String mensaje = txtMensaje.getText();

                    Publicacion post = new Publicacion(codigo, titulo, mensaje);
                    pila.push(post);
                    txtListar.setText(pila.toString());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Código debe ser un número entero.");
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}

