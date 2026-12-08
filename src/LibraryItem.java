public abstract class LibraryItem {

    private int catalogueID;
    private String title;
    private String typeName;
    private double dailyLateFee;
    private int borrowID;

    public LibraryItem(int catalogueID, double dailyLateFee, String title, String typeName) {

        if(catalogueID > 0 && title != null && !title.isBlank()){
        this.borrowID = 0;
        this.catalogueID = catalogueID;
        this.dailyLateFee = dailyLateFee;
        this.title = title;
        this.typeName = typeName;
        }else {
            System.out.println("Catslogue ID must be positive, And Title cannot be blank");
        }
    }
    public boolean isValid() {
        return catalogueID > 0 &&
                title != null &&
                !title.isBlank();
    }

    public int getBorrowID() {
        return borrowID;
    }

    public int getCatalogueID() {
        return catalogueID;
    }

    public double getDailyLateFee() {
        return dailyLateFee;
    }

    public String getTitle() {
        return title;
    }

    public String getTypeName() {
        return typeName;
    }



    public boolean isAvailable() {
        return borrowID ==0;
    }

    public boolean borrowBy(int memberID){
         if(!isAvailable()||memberID <=0){
            return false;
        }
         borrowID = memberID;
         return true;
    }
    public boolean isBorrowedBy(int memberID) {
        return borrowID == memberID;
    }

    public boolean returnBy(int memberID){
        if(borrowID!=memberID||memberID<=0){
            return false;
        }
        borrowID =0;
        return true;
    }

    public double calculateLateFee(int daysLate){
        if(daysLate < 0){
            System.out.println("Days late cannot be negative");
            return -1;
        }

        return dailyLateFee * daysLate;
    }

    public String getSummary(){
        String statue;
        if(isAvailable()){
            statue = "Available";
        }else {
            statue = "Borrowed ID: "+borrowID;
        }

        return "Type: "+getTypeName() +" | "+
                "ID: "+getCatalogueID()+" | "+
                "Title: "+getTitle()+" | "+
                getExtraDetail()+" | "+
                statue;
    }

    public abstract String getExtraDetail();




}
