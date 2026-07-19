package library.model;

public class Book {
    private String BookName;
    private float BookPrice;
    private int BookId;
    private String Author;
    private String BookType;
    private int AvailableCopies=0;


    public void displayDetails(){
        System.out.println("Book id:"+this.BookId);
        System.out.println("Book Name:"+this.BookName);
        System.out.println("Book Price:"+this.BookPrice);
        System.out.println("Book Author:"+this.Author);
        System.out.println("AvailableCopies:"+AvailableCopies);
    }
    public void setData(int BookId,String BookName,float BookPrice,String Author,String BookType,int copies){
        this.BookId=BookId;
        this.BookName=BookName;
        this.Author=Author;
        this.BookType=BookType;
        this.AvailableCopies=copies;

    }
    public String getBookName(){
        return this.BookName;
    }
    public String getBookType(){
        return this.BookType;
    }
    public int getCopies(){
        return AvailableCopies;
    }
    public void updateAvalibleCopies(){
        AvailableCopies--;
    }
    public void returnBook(){
        AvailableCopies++;
    }
}
