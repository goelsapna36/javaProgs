package interfaces;

public class Finalizeclass {
	public void finalize() {
		System.out.println("finalize metthode call just before garbag colector");
	}

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Finalizeclass f1 = new Finalizeclass();
		Finalizeclass f2 = new Finalizeclass();
		f1=null;
		f2=null;
		System.out.println();
        System.gc(); // Request Garbage Collector

		
		

	}

}
