package Task2;

import java.util.Scanner;

import javax.xml.catalog.Catalog;


public class main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
    Product [] catalog=new Product[10];
    catalog[0]=new Product(1, "Laptop", 2000, "Core i5 Dell");
     catalog[1]=new Product(2, "Phone", 3000, "Core i7 Dell");
      catalog[2]=new Product(3, "Tablet", 5000, "Core i8 Dell");
    int productCount=3;

    int choice;
    do{
        System.out.println(".......................Product Catalog Menu............................");
        System.out.println("1.Add Product");
System.out.println("2.Display All Products");
System.out.println("3.Search for Products");
System.out.println("4.Exit");

System.out.println("Enter Choice:");
choice=sc.nextInt();

switch (choice) {
    case 1:
        if(productCount>=catalog.length){
    System.out.println("Catalog is full");
        }
    else{
System.out.println("Enter Product ID");
int id=sc.nextInt();
sc.nextLine();
System.out.println("Enter Product Name");
String name=sc.nextLine();
System.out.println("Enter Product Price");
double price=sc.nextDouble();
System.out.println("Enter Product Description");
String description=sc.nextLine();
catalog[productCount]=new Product(id,name,price,description);
productCount++;
System.out.println("Product Added Successfully!");

    }
    break;






case 2:
if(productCount==0){
System.out.println("No Product to Display");

}
else{
    for(int i=0;i<catalog.length;i++){
        catalog[i].displayAllProducts();
    }
}
break;




case 3:
   System.out.println("Search Product By ID");
   int searchId=sc.nextInt();
   for(int i=0;i<productCount;i++){
    if(catalog[i].productId==searchId){
System.out.println("Product Found");
catalog[i].displayAllProducts();
    }
   }
     case 4:
        System.out.println("Thanks for using");
break;
        default:
            System.out.println("Invalid Choice");
}
    }while(choice!=4);
sc.close();

    
    
    }
}