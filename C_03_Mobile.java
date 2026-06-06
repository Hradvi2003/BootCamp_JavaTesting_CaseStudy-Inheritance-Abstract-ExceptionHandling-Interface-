package Abstract_Amazon;

 

public class C_03_Mobile extends C_02_Electronics{
 
 

 

	 
 

	    @Override
	    public void product() {
	        System.out.println("Product is Mobile Phone");
	    }

	    @Override
	    public void price() {
	        System.out.println("Price is 25,000 INR");
	    }

	    public static void main(String args[]) {

	        C_03_Mobile obj = new C_03_Mobile();

	        obj.product();   // same as dept()
	        obj.price();     // same as salary()
	        obj.setup();     // same as Setup()
	        obj.delivery();  // same as support()
	    }
	}
