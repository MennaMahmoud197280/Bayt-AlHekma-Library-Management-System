public class Teacher extends Member {

    private String department;

    public Teacher(int membershipID,String name,String department) {
        super(membershipID,name,"Teacher",5);
        if(department!=null&&!department.isBlank()){
            this.department = department;
        }else {
            System.out.println("Department Mustn't be blank");
        }
    }

    @Override
    public boolean isValidMember() {
        return super.isValidMember()&&department!=null&&!department.isBlank();
    }

    public String getDepartment() {
        return department;
    }
    @Override
    public String getExtraDetail(){
        return "Department: "+getDepartment();
    }
}

