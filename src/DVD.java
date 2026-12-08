public class DVD extends LibraryItem{

    private int durationInMinutes;

    public DVD(int catalogueID, String title,int durationInMinutes){
        super(catalogueID,1.00,title,"DVD");
        if(durationInMinutes>0){
            this.durationInMinutes=durationInMinutes;
        }else {
            System.out.println("Duration must be greater than 0");
        }
    }

    @Override
    public boolean isValid() {
        return super.isValid()&&durationInMinutes>0;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }


    @Override
    public String getExtraDetail() {
        return "Duration: "+getDurationInMinutes()+" minutes";
    }
}


