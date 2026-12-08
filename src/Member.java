public abstract class Member {
    private int  membershipID;
    private String name;
    private String typeName;
    private int  borrowingLimit;
    private int numberOfItemsCurrentlyHeld;

    public  Member(int membershipID,String name,String typeName, int borrowingLimit) {
        if(membershipID>0&&name!=null&&!name.isBlank()){
            this.membershipID = membershipID;
            this.name=name;
            this.typeName=typeName;
            this.borrowingLimit=borrowingLimit;
            this.numberOfItemsCurrentlyHeld=0;
        }else {
            System.out.println("membership ID must be positive, And name cannot be blank");
        }
    }
    public boolean isValidMember(){
        return membershipID>0&&name!=null&&!name.isBlank();
    }

    public int getBorrowingLimit() {
        return borrowingLimit;
    }

    public int getMembershipID() {
        return membershipID;
    }

    public String getName() {
        return name;
    }

    public int getNumberOfItemsCurrentlyHeld() {
        return numberOfItemsCurrentlyHeld;
    }

    public String getTypeName() {
        return typeName;
    }

    public boolean canBorrow(){
        return numberOfItemsCurrentlyHeld < borrowingLimit;
    }

    public void addBorrowed(){
        numberOfItemsCurrentlyHeld++;
    }

    public void removeBorrowed(){
        if(numberOfItemsCurrentlyHeld>0){
            numberOfItemsCurrentlyHeld--;
        }
    }

    public String getSummary(){
        return "Type: "+getTypeName()+" | "+
                "ID: "+getMembershipID()+" | "+
                "Name: "+getName()+" | "+
                getExtraDetail()+" | "+
                "The Held Count Out Of The Timit: "+getNumberOfItemsCurrentlyHeld()+"/"+getBorrowingLimit();
    }


    public String getExtraDetail(){
        return "";
    }
}
