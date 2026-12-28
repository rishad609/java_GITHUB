/* Write a Java program that asks the user the length of an array then takes that many integer numbers as elements for the array as input. Then the program asks the user to enter the target value. The program should add exactly two elements of the array to find the target value and their corresponding indices. The program should print the combination of elements that add up to give the target value and its corresponding index. If the target value does not exist, print "Target value not found". [Only consider the first pair if multiple pairs exist.]
Please enter the length of array: 5
Please enter the elements of the array:
3
8
5
4
1
Please enter the target value:
9
Elements need to be added: 81
Index of the elements: 1 and 4 */





import java.util.Scanner;

public class Class3 {
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);

int [] array = new int[];



for (int i=0;i<array.length;i++){
    array[i]=sc.nextInt();
}



System.out.println("Enter target value:");
int taget = sc.nextInt();

int counter =0;



for(int i=0; i<array.length;i++){
    for (int j=i+1;j<array.length;j++){

        int sum = array[i]+array[j];
        if(sum==target){
            System.out.println("Elements need to be added"+array[i]+" "+array[j])
            counter++;
            break;
        }
    }
    if(counter==1)(
        break;
    )
}




    }
    
}
