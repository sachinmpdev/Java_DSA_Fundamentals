public class GradeCalculation{
 public static void main(String[] args) {
    int  marks = 100;

    if(marks >= 90){
        System.out.print("A Grade");
    }else if(marks >= 75){
        System.out.print("B Grade");
    }else if(marks >= 60){
        System.out.print("C Grade");
    }else if(marks>=35){
        System.out.print("D Grade");
    }else{
        System.out.print("Fail");
    }
 }  
}