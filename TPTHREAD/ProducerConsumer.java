package TPTHREAD;

// wuth anonymous class inside the main 

public class ProducerConsumer {
    public static void main(String[] args) throws InterruptedException{
        Thread producer, consumer ;
		
		producer = new Thread() {
            @Override 
			public void run()
			{
				for (int i = 0 ; i < 4 ; i++ )
				{
					System.out.println("producer" + i);
					
				}
				
			}
		};
		
		consumer = new Thread( new Runnable() {
			
			@Override
			public void run() {
				for (int i = 0 ; i < 4 ; i++ )
				{
					Thread.yield();
					System.out.println("consumer " + i);
				}
			}
		}) ;
		
		producer.setPriority(Thread.MIN_PRIORITY);
		consumer.setPriority(Thread.MAX_PRIORITY);
		
		producer.start();
        
        producer.join();  // attend la fin du producer
		consumer.start();
        
		/* 
		System.out.println("====MAIN===1");
		System.out.println("====MAIN===2");
		System.out.println("====MAIN===3");*/
		
		
	}
}
