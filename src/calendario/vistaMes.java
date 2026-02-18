package calendario;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import java.awt.GridLayout;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
// hola
public class vistaMes extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JButton btnNewButton;
    private JPanel panel;
// hola
    
    
    // ▶ Variable interna donde guardaremos el texto introducido
    private String notaInterna;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    vistaMes frame = new vistaMes();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public vistaMes() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new SoftBevelBorder(BevelBorder.LOWERED, null, null, null, null));
        setContentPane(contentPane);
        contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.X_AXIS));
        contentPane.add(getBtnNewButton());
        contentPane.add(getPanel());
    }

    private JButton getBtnNewButton() {
        if (btnNewButton == null) {
            btnNewButton = new JButton("Añadir evento");
            // ✅ Mejor usar ActionListener para botones
            ActionListener action = e -> pedirYGuardarNota();
            btnNewButton.addActionListener(action);
        }
        return btnNewButton;
    }

    private JPanel getPanel() {
        if (panel == null) {
            panel = new JPanel();
            panel.setLayout(new GridLayout(5, 7, 0, 0));
        }
        return panel;
    }

    // ============================================
    // MÉTODO CLAVE: pedir texto y guardarlo dentro
    // ============================================
    private void pedirYGuardarNota() {
        String entrada = JOptionPane.showInputDialog(
                this,                       // parent
                "Escribe tu nota:",         // mensaje
                "Nueva nota",               // título
                JOptionPane.PLAIN_MESSAGE
        );

        if (entrada == null) {
            // Usuario canceló → no hacemos nada
            return;
        }

        String texto = entrada.trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "La nota no puede estar vacía.",
                "Aviso",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Guardamos en la variable interna
        this.notaInterna = texto;

        // Feedback opcional (puedes quitarlo)
        JOptionPane.showMessageDialog(
            this,
            "Nota guardada:\n" + notaInterna,
            "OK",
            JOptionPane.INFORMATION_MESSAGE
        );

        // Aquí ya podrías "mandarla a otro lado"
        // por ejemplo, llamar a un método de persistencia o a otro servicio:
        // enviarNota(notaInterna);
    }

    // Getter opcional por si quieres leer la nota desde otra clase
    public String getNotaInterna() {
        return notaInterna;
    }

    // Ejemplo de método para "mandarla a otro lado" (llámalo desde pedirYGuardarNota si quieres)
    @SuppressWarnings("unused")
    private void enviarNota(String nota) {
        // Implementa aquí lo que quieras: escribir a archivo, BD, API...
        System.out.println("Enviando nota: " + nota);
    }
}