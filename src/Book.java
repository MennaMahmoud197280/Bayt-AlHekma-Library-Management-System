public class Book extends LibraryItem{
    private  String author;

    public Book(int catalogueID, String title, String author) {
        super(catalogueID,0.50,title,"Book");
        if(author!=null&&!author.isBlank()) {
            this.author = author;
        }else {
            System.out.println("Author cannot be blank");
        }
    }

    @Override
    public boolean isValid() {
        return super.isValid()&&author!=null&&!author.isBlank();
    }

    public String getAuthor() {
        return author;
    }


    @Override
    public String getExtraDetail(){
        return "Author: "+getAuthor();
    }
}
