public class Student extends Member{
    private int grade;


    public Student(int memberID,String name, int grade){
        super(memberID,name,"Student",3);
        if(grade >=1&&grade <= 12){
            this.grade = grade;
        }else {
            System.out.println("Invalid grade entered");
        }
    }

    @Override
    public boolean isValidMember() {
        return super.isValidMember()&&grade >=1&&grade <= 12;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }
}
