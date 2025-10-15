public class Toy extends Items {


  private String speciesName;
  private String producer;
  private boolean isRealistic;
/*
  sets default values
  to instance variables
  */
  public Toy(){
    speciesName = "Unknown";
    producer = "Unknown";
    isRealistic= false;
  }
  /*
parameterized constructor
*/
  public Toy(int quantity, double price, boolean inStock, String speciesName, String producer, boolean isRealistic){
    super(quantity,  price, inStock); //refers to superclass Items.
    this.speciesName=speciesName;
    this.producer=producer;
    this.isRealistic=isRealistic;
  }/*
  setter method to change 
  value of speciesName
  */
    public void setSpeciesName(String name){
    this.speciesName = name;

  }
  /*
  getter/accessor method
  */
    public boolean getIsRealistic(){
      return isRealistic;
    }
    /*
  getter/accessor method
  */
    public String getProducer(){
      return producer;
    }
    /*
  getter/accessor method
  */
  public String getSpeciesName(){
    return speciesName;
  } 
  /* 
  toString method
  */
  public String toString(){
    return "TOY: \n" + super.toString() + "\nName of Species: "+ getSpeciesName() + "\nProducer: " + getProducer() + "\nisRealistic: " + getIsRealistic();
  }//super.toString() refers to toString() method from superclass Items
  
}