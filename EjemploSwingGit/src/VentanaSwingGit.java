import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;

public class VentanaSwingGit extends JFrame {

	
	private static final long serialVersionUID = 1L;
	
	public VentanaSwingGit() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Ejemplo Swing + Git");
		setSize(640,480);
		setLocationRelativeTo(null);
		
		JMenuBar barraMenu = new JMenuBar();
		setJMenuBar(barraMenu);
		
		JMenu menuFichero = new JMenu("Fichero");
		barraMenu.add(menuFichero);
		 
		setVisible(true);
		
	}
	
	
	public static void main(String[] args) {
		new VentanaSwingGit();

	}

}
