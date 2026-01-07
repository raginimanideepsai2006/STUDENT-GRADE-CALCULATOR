import java.util.Scanner;
class Calculation{
    double p;
    int s=0;
    int sum(int[] marks){
        for(int i=0;i<6;i++){
            s+=marks[i];
        }
        return s;
    }
    double percentage(){
         p=(s/600.0)*100;
        return p;
    }
    char grade(){
        if(p>=90 && p<=100) return 'O';
        else if(p>=80 && p<90) return 'A';
        else if(p>=70 && p<80) return 'B';
        else if(p>=60 && p<70) return 'C';
        else if(s>=50 && p<60) return 'D';
        else if(s>=40 && p<50) return 'E';
        else return 'F';
    }
}
class Student
{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int marks[] =new int[6]; 
        System.out.println("enter the marks obtained in 6 subject\n");
        for(int i=0;i<6;i++){
            marks[i]=sc.nextInt();
        }
        Calculation c=new Calculation();
        int total=c.sum(marks);
        double percent=c.percentage();
        char Grade=c.grade();
        System.out.println("Total Marks Obtained:"+total+"\nPercentage:"+percent+"\nGrade:"+Grade);
    }
}