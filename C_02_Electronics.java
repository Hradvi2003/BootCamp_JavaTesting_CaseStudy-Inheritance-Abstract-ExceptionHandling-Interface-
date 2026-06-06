package Abstract_Amazon;

 

public abstract class C_02_Electronics implements C_01_Amazon {
 
	 

	    public abstract void product();

	    public abstract void price();

	    @Override
	    public void setup() {
	        System.out.println("Setup: Product listing and warehouse allocation");
	    }

	    @Override
	    public void delivery() {
	        System.out.println("Delivery: Amazon logistics and fast shipping");
	    }
	}
	