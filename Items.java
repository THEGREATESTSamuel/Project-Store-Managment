public class Items{
  private int quantity;
  private double price;
  private boolean inStock;

/*
  sets default values to 
  instance variables
  */
public Items(){
quantity=0;
  price=0.00;
  inStock=false;
  }
/*
parameterized constructor
*/
  public Items(int quantity, double price, boolean inStock){
    this.quantity=quantity;
    this.price=price;
    this.inStock=inStock;
  }
  /*
  setter method to change value of variable quantity
  */
public void setQuantity(int newQuantity){
    if (newQuantity <= 0){ //ensures newQuantity cannot be below 0.
    quantity = 0;
      inStock=false; //sets inStock to false if the quantity is zero.
    }else {
    quantity = newQuantity;
      inStock=true;
    }
    
}


  /*
  getter/accessor method
  */
    public int getQuantity(){
      return quantity;
    }
    /*
  getter/accessor method
  */
    public boolean getInStock(){
      return inStock;
    }
    /*
  getter/accessor method
  */
  public double getPrice(){
    return price;
  } 
  /*
  toString method
  */
  public String toString(){
    return "Quantity: "+ getQuantity() + "\nIn Stock: " + getInStock() + "\nPrice: $" + getPrice();
  }
  
}