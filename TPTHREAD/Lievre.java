package TPTHREAD;


public class Lievre extends Thread{
	private int distance_lievre ;
	private int maxDistance ;// distance maximal à parcourir
	
	public Lievre(int maxDistance )
	{	
		this.distance_lievre = 0 ; 
		this.maxDistance = maxDistance ;
	}
	
	//thread lievre
	public void run()
	{
		while ( distance_lievre < maxDistance )
		{
			System.out.println("=> distance Lievre : " + distance_lievre + "m !");
			distance_lievre++;
			try
			{
				Thread.sleep(300); // .sleep(300)  generate an InterruptedException 
                //met en pause l'exécution du thread courant pendant 300 millisecondes
			}catch(InterruptedException e ){System.out.println(e);}
			
			if ( distance_lievre == (maxDistance/2) )
			{
				System.out.println("===> lievre : Bon je vais dormir un petit peu ! ");
				try {
					sleep(10000);
				}catch (Exception e) {
					  System.out.println(e);
				}
			}
		}
		System.out.println(" *****arrivé du lievre*****");

	}
}