import java.util.*;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        while (true) {
            System.out.println("------------------------------------------");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. View List");
            System.out.println("4. Update Name");
            System.out.println("------------------------------------------");
            System.out.println("Enter choice");
            int n = sc.nextInt();
            sc.nextLine();

            if (n == 1) {
                System.out.println("Enter the name");
                String s = sc.nextLine();
                System.out.println("Enter the age");
                String age = sc.nextLine();
                list.add(s);
                list.add(age);
                System.out.println("added successfully!!!");
            }else if(n==2){
                System.out.println("Enter the name");
                String s2=sc.nextLine();
                if(list.contains(s2)){
                  int index= list.indexOf(s2);
                    list.remove(index);
                    list.remove(index);
                    System.out.println("Student deleted successfully");
                }else{
                    System.out.println("Student not found");
                }
        }else if(n==3) {
                if (list.isEmpty()) {
                    System.out.println("No found");
                } else {
                    System.out.println("----------------------------------------------------");
                    System.out.println("|        Student Name       |           Age         |");
                    System.out.println("----------------------------------------------------");
                    for (int i = 0; i < list.size(); i += 2) {
                        System.out.println("|        " + list.get(i) + "                              " + list.get(i+1) + "        |");
                    }
                    System.out.println("----------------------------------------------------");
                }
            }else if(n==4){
                System.out.println("Enter name");
                String str=sc.nextLine();
                if(list.contains(str)){
                    int index=list.indexOf(str);
                    System.out.println("Enter Updated age");
                    String age=sc.nextLine();
                    list.set(index+1, age);
                    System.out.println("Updated Successfully!!!");
                }else{
                    System.out.println("Not Found");
                }
            }
        }
    }
}