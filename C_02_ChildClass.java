package Interface_ShoppingApplication;

public class C_02_ChildClass extends C_01_BaseShopping { 
	  

	 
	    public void addToCart() {
	        System.out.println("Item added to cart");
	    }

	    public void checkout() {
	        System.out.println("Checkout successful");
	    }

	    public static void main(String[] args) {

	        C_02_ChildClass obj1 = new C_02_ChildClass();

	        obj1.displayShop();
	        obj1.offer();
	        obj1.addToCart();
	        obj1.checkout();

	        System.out.println("==========");

	        C_01_BaseShopping obj2 = new C_01_BaseShopping();
	        obj2.displayShop();
	        obj2.offer();
	    }
}