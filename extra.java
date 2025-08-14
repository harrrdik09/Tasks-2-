import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class extra {

    Scanner sc = new Scanner(System.in);
    ArrayList<student> st = new ArrayList<>();

    public static void main(String[] args) {

        extra w= new extra();
        boolean flag=true;
        while(flag) {
            System.out.println("Select One option");
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter 1 for Insert Data");
            System.out.println("Enter 2 for delete data");
            System.out.println("Enter 3 for ShowData");
            System.out.println("Enter 4 for Exit");
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    w.addStudent();
                    break;
                case 2:
                    w.deleteSt();
                    break;
                case 3:
                    w.showData();
                    break;
                case 4:
                    flag = false;


            }
        }

        System.out.println("Exit Succesfully");



    }
    public void deleteSt()
    {
        System.out.println("Enter index value which ypu want to delete");
        int id=sc.nextInt();
        st.remove(id);
        System.out.println("Deleted Succesfully");


    }

    public void addStudent()
    {

        System.out.println("Enter Id");
        int id = sc.nextInt();

        System.out.println("Enter Name");
        String name = sc.next();


        System.out.println("Enter Marks");
        int marks= sc.nextInt();

        st.add(new student(id,name,marks));
        //showData();

    }
    public  void showData()

    {
        //ArrayList<student> st = new ArrayList<>();

        if (st == null)
        {
            System.out.println("Please Enter Data Of Student");
        }else
        {
            for (student s:st)
            {
                System.out.println(s);
            }
        }

    }



    public class student
    {
        int id;
        String Name;
        int Marks;

        student(int id,String name,int marks)
        {
            this.id=id;
            this.Name=name;
            this.Marks = marks;
        }

        @Override
        public String toString() {
            return "id:" +id +"Name :" + Name + "Marks:" + Marks;
        }
    }
}
