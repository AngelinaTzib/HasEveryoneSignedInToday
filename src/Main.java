import java.util.HashMap;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        HashMap<String, Boolean> students = new HashMap<>();
        System.out.println("Please provide the student names and then q to quit ");

        while (true){
            System.out.println("> ");
            String name = scanner.nextLine();
            if (name.equals("q")){
                break;
            }
            students.put(name, false);
        }

        if (students.isEmpty()){
            System.out.println("No students were provided");
            return;
        }

        while (true){
            System.out.println("[check] sign ins, [sign] in, or [q]uit:");
            String choice = scanner.nextLine();
            if (choice.equals("q")){
                break;
            }
            else if(choice.equals("check")){
                for (String student : students.keySet()){
                    boolean signedIn = students.get(student);
                    String status;
                    if (signedIn == true) {
                        status = "Y";
                    }
                    else{
                        status = "N";
                    }
                    System.out.println("> " + student + ":" + status);

                }

            }

            else if(choice.equals("sign")){
                String studentName = scanner.nextLine();
                if(students.containsKey(studentName)) {
                    students.put(studentName, true);
                }
            }

        }
        scanner.close();
    }
}