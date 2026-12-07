package TPTHREAD;

public class Ex3_MAIN {

	public static void main(String[] args) {
		Runnable sanji_robin = new Ex3_SanjiEtNamiJob();
		
		Thread sanji = new Thread(sanji_robin);
		
		Thread robin = new Thread(sanji_robin);
		
		sanji.setName(" sanji! ");
		robin.setName(" robin! ");
						
		robin.start();
		sanji.start();
	}

}