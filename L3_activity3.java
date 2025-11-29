import java.util.*;
public class L3_activity3 {
    public static void main(String[] args){
        int sum=0;
        String result;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of courses:");
        int noOfCourses = sc.nextInt();
        int marks[]=new int[noOfCourses];
        System.out.println("Enter the marks of " +noOfCourses+"Courses.Press Enter to give marks of another course");
        for(int i =0; i<noOfCourses; i++){
            marks[i]=sc.nextInt();
        }
        for(int j=0; j<noOfCourses; j++){
            sum=sum+marks[j];
        }
        int percentage=sum/noOfCourses;
        System.out.println(percentage);
        if(percentage >= 95){
            result="You got an A+ or 95 and above. Congratulations on Outstanding achievement";
        }
        else if(percentage>90 && percentage<95){
            result="You got an A or A- which is between 90 and 95. Good effort, better luck next time!";
        }
        else{
            result="You passed.";
        }
        System.out.println(result);
    }
}
