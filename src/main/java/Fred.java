/**
 *
 * @author Karen Ariana Marquez Lopez
 */
import java.awt.Color;
import java.awt.GridLayout;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;

public class Fred extends JFrame {

    JButton[] casillas = new JButton[4];
    int secuencia[] = new int[10];
    Random random = new Random();

    Color[] colores = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW};

    public Fred() {
        setSize(300, 300);
        setDefaultCloseOperation(3);
        setTitle("Fred 20");
        setLayout(new GridLayout(2, 2));

        for (int i = 0; i < 4; i++) {
            casillas[i] = new JButton();
            casillas[i].setBackground(Color.LIGHT_GRAY);

            int index = i; // importante para lambda

            // 🔥 LAMBDA (sin clase anónima)
            casillas[i].addActionListener(e -> presionarBoton(index));

            add(casillas[i]);
        }

        crearSecuencia();
        mostrarSecuencia();
    }

    public void crearSecuencia() {
        for (int i = 0; i < secuencia.length; i++) {
            secuencia[i] = random.nextInt(4);
        }

        for (int x : secuencia) {
            System.out.print(x + " ");
        }
    }

    public void mostrarSecuencia() {

        Thread h = new Thread(() -> { 
            for (int i = 0; i < secuencia.length; i++) {
                int indice = secuencia[i];
                try {
                    casillas[indice].setBackground(colores[indice]);
                    Thread.sleep(500);
                    casillas[indice].setBackground(Color.LIGHT_GRAY);
                    Thread.sleep(200);
                } catch (Exception e) {}
            }
        });

        h.start();
    }

    public void presionarBoton(int i) {
        Thread h = new Thread(() -> {
            try {
                casillas[i].setBackground(colores[i]);
                Thread.sleep(300);
                casillas[i].setBackground(Color.LIGHT_GRAY);
            } catch (Exception e) {}
        });
        h.start();
    }

    public static void main(String[] args) {
        Fred f = new Fred();
        f.setVisible(true);
    }
}