import  java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Library library = new Library();

        int choice;
        do {
            choice =showMenu(input);
            switch (choice) {
                case 1:
                    addItem(input,library);
                    break;
                case 2:
                    registerMember(input,library);
                    break;
                case 3:
                    displayItems(library);
                    break;
                case 4:
                    displayMembers(library);
                    break;
                case 5:
                    borrowItem(input,library);
                    break;
                case 6:
                    returnItem(input,library);
                    break;
                case 0:
                    System.out.println("Good Bye!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        }while(choice!=0);

    }


    public static int showMenu(Scanner input){
        System.out.println("1. Add Item");
        System.out.println("2. Register member");
        System.out.println("3. Display items");
        System.out.println("4. Display members");
        System.out.println("5. Borrow item");
        System.out.println("6. Return item");
        System.out.println("0. Exit");
        int choice = readInt(input,"Enter Choice: ");
        return choice;
    }

    public static void addItem(Scanner input,Library library){
        System.out.println("---Add Item---");
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");
        int choice = readInt(input,"Choose Item Type: ");

        switch (choice){
            case 1:
                int bookID = readInt(input,"Enter Book ID: ");
                String titleOfBook = readText(input,"Enter Book Title: ");
                String author = readText(input,"Enter Book Author: ");
                Book book = new Book(bookID,titleOfBook,author);
                library.addItem(book);
                break;

            case 2:
                int magazineID = readInt(input,"Enter Magazine ID: ");
                String titleOfMagazine = readText(input,"Enter Magazine Title: ");
                int issueNumber = readInt(input,"Enter Magazine Issue Number: ");
                Magazine magazine = new Magazine(magazineID,titleOfMagazine,issueNumber);
                library.addItem(magazine);
                break;

            case 3:
                int dvdID = readInt(input,"Enter DVD ID: ");
                String titleOfDVD = readText(input,"Enter DVD Title: ");
                int durationInMinutes = readInt(input,"Enter Duration In Minutes: ");
                DVD dvd = new DVD(dvdID,titleOfDVD,durationInMinutes);
                library.addItem(dvd);
                break;

            default:
                System.out.println("Invalid item type!");
        }
    }
    public static void registerMember(Scanner input,Library library){
        System.out.println("---Register Member---");
        System.out.println("1. Student");
        System.out.println("2. Teacher");
        int choice = readInt(input,"Choose Member Type: ");
        switch (choice){
            case 1:
                int studentID =readInt(input,"Enter Student ID: ");
                String studentName = readText(input,"Enter Student Name: ");
                int grade = readInt(input,"Enter Student Grade: ");
                Student student = new Student(studentID,studentName,grade);
                library.registerMember(student);
                break;

            case 2:
                int teacherID = readInt(input,"Enter Teacher ID: ");
                String teacherName = readText(input,"Enter Teacher Name: ");
                String department =readText(input,"Enter Your Department: ");
                Teacher teacher = new Teacher(teacherID,teacherName,department);
                library.registerMember(teacher);
                break;

            default:
                System.out.println("Invalid Member Type!");
        }
    }

    public static void displayItems(Library library){
        System.out.println("---Display Items---");
        library.displayItems();
    }
    public static void  displayMembers(Library library){
        System.out.println("---Display Members---");
        library.displayMembers();
    }

    public static void borrowItem(Scanner input,Library library){
        System.out.println("---Borrow Item---");
        int memberID = readInt(input,"Enter Member ID: ");
        int itemID = readInt(input,"Enter Item ID: ");
        library.borrowItem(memberID,itemID);
    }
    public static void returnItem(Scanner input,Library library){
        System.out.println("---Return Item---");
        int memberID = readInt(input,"Enter Member ID: ");
        int itemID = readInt(input,"Enter Item ID: ");
        int daysLate;

        do {
            daysLate = readInt(input, "Enter Days Late: ");

            if (daysLate < 0) {
                System.out.println("Late days cannot be negative!");
            }

        } while (daysLate < 0);
        double fee=library.returnItem(memberID,itemID,daysLate);
        if (fee >= 0) {
            System.out.printf("Late Fee: EGP %.2f%n", fee);
        }
    }


    public static int readInt(Scanner input, String message) {
        while (true) {
            System.out.print(message);

            if (input.hasNextInt()) {
                int number = input.nextInt();
                input.nextLine();
                return number;
            } else {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine();
            }
        }
    }

    public static String readText(Scanner input, String message) {
        String text;

        do {
            System.out.print(message);
            text = input.nextLine();

            if (text.isBlank()) {
                System.out.println("Input cannot be empty!");
            }

        } while (text.isBlank());

        return text;
    }

}