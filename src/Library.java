public class Library {

    private LibraryItem libraryItems[]=new LibraryItem[10];
    private Member members[]=new Member[10];

    private int itemCount=0;
    private int memberCount=0;


    public boolean addItem(LibraryItem item) {
        if(item==null||!item.isValid()){
            System.out.println("Invalid Item Details.");
            return false;
        }
        if(itemCount>=libraryItems.length){
            System.out.println("Library catalogue is full!");
            return false;
        }
        for(int i=0;i<itemCount;i++){
            if(libraryItems[i].getCatalogueID()==item.getCatalogueID()){
                System.out.println("This item ID already exists!");
                return false;
            }
        }
        libraryItems[itemCount] = item;
        itemCount++;

        System.out.println("Item added successfully!");
        System.out.println(item.getSummary());
        return true;
    }
    public boolean registerMember(Member member){

        if(member==null||!member.isValidMember()){
            System.out.println("Invalid Member Details.");
           return false;
        }
        if(memberCount>=members.length){
            System.out.println("Member register is full!");
            return false;
        }
        for(int i=0;i<memberCount;i++){
            if (members[i].getMembershipID()==member.getMembershipID()){
                System.out.println("This member ID already exists!");
                return false;
            }
        }
        members[memberCount]=member;
        memberCount++;
        System.out.println("Member added successfully!");
        System.out.println(member.getSummary());

        return true;
    }

    public LibraryItem findItem(int id){
        for(int i=0;i<itemCount;i++){
            if(libraryItems[i].getCatalogueID()==id){
                return libraryItems[i];
            }
        }
        return null;
    }
    public Member findMember(int id){
        for(int i=0;i<memberCount;i++){
            if(members[i].getMembershipID()==id){
                return members[i];
            }
        }
        return null;
    }

    public boolean  borrowItem(int memberId, int itemId){
        Member member=findMember(memberId);
        if(member==null){
            System.out.println("Member not found!");
            return false;
        }
        LibraryItem item=findItem(itemId);
        if(item==null){
            System.out.println("Item not found!");
            return false;
        }
        if(!item.isAvailable()){
        System.out.println("Item is already borrowed!");
        return false;
        }
        if (!member.canBorrow()){
            System.out.println("Member reached the borrowing limit!");
            return false;
        }
        if(item.borrowBy(memberId)){
            member.addBorrowed();
            System.out.println("Item borrowed successfully!");
            return true;
        }
        return false;
    }
    public double returnItem(int memberId,int itemId,int daysLate){
        Member member=findMember(memberId);
        if(member==null){
            System.out.println("Member not found!");
            return -1;
        }
        LibraryItem item=findItem(itemId);
        if(item==null){
            System.out.println("Item not found!");
            return -1;
        }
        if(daysLate<0){
            System.out.println("Late days cannot be negative!");
            return -1;
        }
        if(item.isAvailable()){
            System.out.println("This item is not borrowed!");
            return -1;
        }
        if(!item.isBorrowedBy(memberId)){
            System.out.println("This member does not hold this item!");
            return -1;
        }
        double fee=item.calculateLateFee(daysLate);
        if (!item.returnBy(memberId)) {
            System.out.println("Returning failed!");
            return -1;
        }
        member.removeBorrowed();
        System.out.println("Item returned successfully!");
        return fee;
        }

    public void displayItems(){
        if(itemCount==0){
            System.out.println("No items registered in the library!");
            return;
        }
        for(int i=0;i<itemCount;i++){
            System.out.println(libraryItems[i].getSummary());
        }
    }
    public void displayMembers(){
        if(memberCount==0){
            System.out.println("No Members registered in the library!");
            return;
        }
        for(int i=0;i<memberCount;i++){
            System.out.println(members[i].getSummary());
        }
    }

}


