public class Book extends Items{
  private String genre;
  private String title;
  private int numPages;
  private String author;

  /*
  sets default values to 
  instance variables
  */
  public Book(){
    genre="Unknown";
    title="Unknown";
    numPages=0;
    author="Unknown";
  }
  /*
parameterized constructor
*/
  public Book(int quantity, double price, boolean inStock, String genre, String title, int numPages, String author){
    super(quantity, price, inStock); //refers to superclass Items
    this.genre=genre;
    this.title=title;
    this.numPages=numPages;
    this.author=author;
  }
  /*
  getter/accessor methods
  */
  public String getGenre(){
    return genre;
  }
    /*
  getter/accessor method
  */
  public String getTitle(){
  return title;
  }
    /*
  getter/accessor method
  */
  public int getNumPages(){
    return numPages;
  }
    /*
  getter/accessor method
  */
public String getAuthor(){
  return author;
}
    /*
setter method to change
the value of the Title instance variable.
  */
  public void setTitle(String newTitle){
    title=newTitle;
  }
    /*
  toString method
  */
  public String toString(){
    return "BOOK: \n" + super.toString() + "\nGenre: "+ getGenre() + "\nTitle: " + getTitle() + "\nNumber of Pages: " + getNumPages()+ "\nAuthor: "+ getAuthor();
}
}//super.toString() refers to toString() method from superclass Items
