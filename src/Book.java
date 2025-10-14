import java.util.Objects;

public class Book {
    private String title;
    private String author;
    private double price;
    private int yearPublished;


    //def const
    public Book(){
        this.title=" unknown";
        this.author="Anonymous";
        this.price=0.0;
        this.yearPublished = 0;

    }

  // const with all p
    public Book(String title , String author , double price , int yearPublished){
        this.title= title;
        this.author=author;
        this.price = price;
        this.yearPublished = yearPublished;

    }


//constructor with only title and author
    public Book(String title , String author ){
        this.title= title;
        this.author=author;
        this.price = 0.0;
        this.yearPublished = 0;

    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title){
        this.title=title;

    }


    public String getAuthor(){
        return author;
    }

    public void setAuthor(String author){
        this.author = author;
    }


    public double getPrice(){
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    public int getYearPublished(){
        return yearPublished;
    }

    public void setYearPublished(int yearPublished) {
        this.yearPublished = yearPublished;
    }


    public String toString(){
        return "title" + title + "author " + author + "price " + price + "yearPublished" + yearPublished;

    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book other= (Book) o;
        return title.equals(other.title) && author.equals(other.author);
    }


}
