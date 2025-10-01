import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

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
		
		JMenuItem itemMostrar = new JMenuItem("Mostrar");
		menuFichero.add(itemMostrar);
		 
		JMenuItem itemLimpiar = new JMenuItem("Limpiar");
		menuFichero.add(itemLimpiar);
		
		JMenuItem itemSalir = new JMenuItem("Salir");
		menuFichero.add(itemSalir);
		setVisible(true);
		
		JTabbedPane panelTabs = new JTabbedPane();
		add(panelTabs,BorderLayout.CENTER);
		
		panelTabs.addTab("Datos personales",new JPanel());
		panelTabs.addTab("Preferencias",new JPanel());
		panelTabs.addTab("Comentarios",new JPanel());
	}
	
	
	public static void main(String[] args) {
		new VentanaSwingGit();

	}

}
