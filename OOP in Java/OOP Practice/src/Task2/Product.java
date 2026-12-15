package Task2;


public class Product {
    
    int productId;
    private String productName;
    private double price;
    private String description;






    public Product(  int productId,          
        String productName,
    double price,
     String description){
this.productId=productId;
this.productName=productName;
this.price=price;
this.description=description;
    }

  
   public void displayAllProducts(){
System.out.println("Product name is " +productName);
System.out.println("Product Id is "+ productId);
System.out.println("Product Price is "+ price);
System.out.println("Product Description is " + description);
   }

}
