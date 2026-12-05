package ooplibrary;

public abstract class LibraryItems {
    //fields
    private  String id;
    private String title;
    private boolean borrowed;
     private static int totalItems=0;
    private static int nextNumber=1;

    // Constructor
    public LibraryItems(String title){

        if (title==null || title.trim(). isEmpty()){
            throw new IllegalArgumentException("Title can not be null or empty.");
        }
        this.title=title;
        this.id="ITEM-"+ nextNumber++;
        totalItems++;
        this.borrowed=false;
    }
    //Getter
    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }
    public static int getTotalItems (){
        return totalItems;
    }
     public static int getNextNumber(){
        return nextNumber;
    }
    public boolean isBorrowed() {
        return borrowed;
    }
    //setter

    public void setTitle(String title) {

        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title can not be null or empty.");
        }
        this.title = title;
    }
    //borrowing method
    public void markBorrowed() {
        this.borrowed = true;
    }
    public void markReturned(){
        this.borrowed=false;
    }
    //display
    public void displayInfo(){
        System.out.println(getId() + " | " + getTitle() + " | " +
                getType() + " | loan: " +
                getLoanPeriodDays() + " days | " +
                (isBorrowed() ? "OUT" : "available"));
    }
    //Abstract methods
    public abstract int getLoanPeriodDays();
    public abstract String getType() ;

}
