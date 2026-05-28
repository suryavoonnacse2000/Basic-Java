package mar27assignment;

public class GradeSwitch {
    public static void main(String[] args) {

        int marks = 75;

        switch (marks / 10) {

            case 10:
            case 9:
                System.out.println("Grade A");
                break;

            case 8:
            case 7:
                System.out.println("Grade B");
                break;

            case 6:
                System.out.println("Grade C");
                break;

            case 5:
                System.out.println("Grade D");
                break;

            default:
                System.out.println("Grade F");
        }
    }
}
