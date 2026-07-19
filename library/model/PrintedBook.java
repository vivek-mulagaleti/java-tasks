package library.model;

public class PrintedBook extends Book {
    private int ShelfNumber;
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Self Number:"+ShelfNumber);
    }
     public void setData(int BookId,String BookName,float BookPrice,String Author,int AvailableCopies,int ShelfNumber){
        super.setData(BookId, BookName, BookPrice, Author, "PrintedBook",AvailableCopies);
        this.ShelfNumber=ShelfNumber;
    }
}
