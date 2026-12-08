public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(int catalogueID, String title,int issueNumber){
        super(catalogueID,0.25,title,"Magazine");
        if(issueNumber>0) {
            this.issueNumber = issueNumber;
        }else {
            System.out.println("Issue number must be greater than 0");
        }
    }

    @Override
    public boolean isValid() {
        return super.isValid()&&issueNumber>0;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public String getExtraDetail() {
        return "Issue: "+getIssueNumber();
    }
}
