package library.model;

public class Ebook extends Book {
    private String link;
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Book Link:"+link);
    }
    public void setData(int BookId,String BookName,float BookPrice,String Author,String Link,int copies){
        super.setData(BookId, BookName, BookPrice, Author,"Ebook",copies);
        this.link=Link;
    }
    
}
