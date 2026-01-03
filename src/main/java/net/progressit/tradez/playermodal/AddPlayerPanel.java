package net.progressit.tradez.playermodal;

import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import net.miginfocom.swing.MigLayout;
import net.progressit.tradez.TradezMain;
import net.progressit.tradez.model.Player;

public class AddPlayerPanel extends JPanel{
	private static final long serialVersionUID = 1L;

	private TradezMain main;
	public AddPlayerPanel(TradezMain main) {
		init();
		this.main = main;
	}
	
	private JLabel lblName = new JLabel("Player name: ");
	private JTextField tfName = new JTextField();
	private JLabel lblColor = new JLabel("Token color: ");
	private JLabel lblColorDisplay = new JLabel();
	private JButton btnSubmit = new JButton("Add Player");
	
	private static final Color[] defaultColors = new Color[] {
			new Color(0xF2, 0xB6, 0xB6), // soft rose
			new Color(0xB6, 0xD9, 0xF2), // light sky blue
			new Color(0xC1, 0xE1, 0xC1), // mint green
			new Color(0xF2, 0xD6, 0xA2), // warm sand
			new Color(0xD9, 0xC2, 0xE9), // lavender
			new Color(0xF2, 0xC2, 0xE0), // blush pink
			new Color(0xC2, 0xE6, 0xE9), // pale cyan
			new Color(0xE6, 0xE2, 0xC2), // soft olive
			new Color(0xF2, 0xC9, 0xA6), // peach
			new Color(0xC9, 0xC9, 0xF2)  // periwinkle
	};
	
	private void init() {
		setLayout(new MigLayout("insets 5","[]5[300::,grow, fill]20[]5[45::45,fill]20[]","[fill]"));
		
		add(lblName);
		add(tfName);
		add(lblColor);
		add(lblColorDisplay);
		add(btnSubmit);
		
		lblColorDisplay.setBorder(BorderFactory.createLineBorder(Color.gray));
		lblColorDisplay.setBackground( defaultColors[ (int) (Math.random()*9.9)] );
		lblColorDisplay.setOpaque(true);
		
		btnSubmit.addActionListener( (e)->{
			Player player = Player.builder()
					.name(tfName.getText())
					.color(lblColorDisplay.getBackground())
					.build();
			main.addPlayer(player);
		} );
	}
}
