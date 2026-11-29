package TPTHREAD;

import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class Horloge extends JLabel {

	public Horloge()
	{
		// parametres du JLabel
		this.setHorizontalAlignment(JLabel.CENTER);
		Font font = this.getFont();
		this.setFont(new Font(font.getName(), font.getStyle(), 50));

		// initialisation
		Runnable afficheur = new Ex1_Afficheur(this);
		Thread thread = new Thread(afficheur);

		// lancement du thread
		thread.start();
	}

	public static void main(String[] args) {
		JFrame frame = new JFrame(" exercice 1 : horloge et multithreading ");
		frame.setSize(400, 256); // fenetre plus large pour afficher HH : MM : SS
		frame.getContentPane().add(new Horloge()); // ajout du label a la fenetre
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}

	private class Ex1_Afficheur implements Runnable {

		int counterSeconds, counterMinutes, counterHours;
		String hours, minutes, seconds;
		Horloge horloge;

		public Ex1_Afficheur(Horloge horloge)
		{
			this.horloge = horloge;
			this.counterSeconds = -1; // car on incremente d'abord puis on fait le traitement
			this.counterMinutes = 0;
			this.counterHours = 0;
			this.hours = "";
			this.minutes = "";
			this.seconds = "";
		}

		@Override
		public void run() // traitement du thread
		{
			while (true)
			{
				// traitement
				counterSeconds++;

				if (counterSeconds == 60)
				{
					counterSeconds = 0;
					counterMinutes++;
				}

				if (counterMinutes == 60)
				{
					counterMinutes = 0;
					counterHours++;
				}

				if (counterHours == 24)
					counterHours = counterMinutes = counterSeconds = 0;

				// traitement d'affichage
				seconds = (counterSeconds < 10) ? "0" : "";
				seconds += String.valueOf(counterSeconds);

				minutes = (counterMinutes < 10) ? "0" : "";
				minutes += String.valueOf(counterMinutes);

				hours = (counterHours < 10) ? "0" : "";
				hours += String.valueOf(counterHours);

				// actualisation du JLabel Horloge (dans le thread Swing)
				final String texte = hours + " : " + minutes + " : " + seconds;
				SwingUtilities.invokeLater(new Runnable() {
					@Override
					public void run() {
						horloge.setText(texte);
					}
				});

				// attente d'une seconde
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
	}
}