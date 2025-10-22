import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {


public static void multiplicationTable(int numMal)throws Exception{
    if (numMal==0){
        throw  new Exception("the multiplication table of zero for all number will be zero");
    }else {
        for (int i = 1; i <= 10; i++) {
            System.out.println(numMal + "*" + i + "=" + numMal * i);//print multiplication table
        }
    }
}//


//3

public  static  void findPermeterAndAreaOfCircle( int r)throws Exception{
    double bi =3.14;
    if(r<0){
        throw  new Exception("the reduse must be postive");
    } else if (r==0) {
        throw new ArithmeticException("the reduse must be not equle to 0");
    }else {
        System.out.println("peremeter is "+(2*bi*r));
        System.out.println("area is "+(bi*(r*r)));
    }
}



//4
    public static void avrage(Scanner input){
    try {
        System.out.println("enter count of number ");
        int count = input.nextInt();
        double sum = 0;
        for (int i=1;i<=count;i++){
            System.out.println("Enter an integer:");
            double avrageNum=input.nextDouble();//user input the integars value
            sum=sum+avrageNum; // sum of user inpute
        }
        System.out.println("the average is "+(sum/count));//pri


    }catch (InputMismatchException e){
        System.out.println("Enter only numbers");
    }

    }
//Write a Java program to reverse a word.

    public static void reversWord (String wordRev)throws Exception{
    if(wordRev.length()==1){
        throw new Exception("you entered just one charcter");
    }else {
        for(int i=wordRev.length()-1;i>=0;i--){
            System.out.print(wordRev.charAt(i));
        }
    }
    }

//Java program to check whether the given number is even or odd
//Enter a number:

    public  static void  checkOddOrEven(Scanner input)throws Exception{
        while (true){
            System.out.println("Enter numbers to check if its even or odd (and 0 to exite)");
            int num = input.nextInt();
            if (num<0) {
                throw  new Exception("Enter only positive number");
            }
            if (num==0){
                break;
            } else if (num%2==0) {
                System.out.println("is even number");

            }   else {
                System.out.println("is odd number");
            }

        }

    }//


    //8
    public  static  void convertTemp(Scanner input){

    try {
        System.out.println("Enter temperature in Centigrade: ");
        double centiTem = input .nextDouble();// get temp from user
        input.nextLine();
        double fahrenheit = (centiTem*9/5)+32; //equation of convert
        System.out.println("Temperature in Fahrenheit is:" +fahrenheit );

    }catch (InputMismatchException e){
        System.out.println("Enter only numbers");
    }catch (Exception e){
        System.out.println(e.getMessage());
    }

}//
    //10. Write a Java program to print the area and perimeter of a rectangle.


    public static void findPermeterAndAreaOfRecAngler(double width,double high) throws Exception{
    if (high<0|| width<0){
        throw  new Exception(" high and width must be positive number");
    }
        double areaRecangula = (width*high);
        double permiterRectangular =2*(high+width);
        System.out.println("Area is: "+ areaRecangula);
        System.out.println("Perimeter"+permiterRectangular);
}//




public static void getCharFroIndex (Scanner input)throws Exception{
    System.out.println("enter string ");
    String str1=input.nextLine();
    if(str1.length()==1){
        throw new Exception("You have entered only one Charter");
    }
    System.out.println("enter the index");
    int index = input.nextInt();
    System.out.println(str1.charAt(index));
}





//11. Write a Java program to compare two numbers.
    public  static void compareTowNumber(Scanner input ){
     try {
         System.out.println("Enter the first number");
         int numCom= input.nextInt();
         System.out.println("Enter the second number");
         int num2Com= input.nextInt();
         boolean notequal = numCom != num2Com;
         boolean greaterthan = numCom < num2Com;
         boolean greaterthaOrEqual = numCom <= num2Com;
         if (notequal) {
             System.out.println(numCom + "!=" + num2Com);
         } else if (greaterthan) {

             System.out.println(numCom + "<" + num2Com);

         } else if (greaterthaOrEqual) {
             System.out.println(numCom + "<=" + num2Com);

         }

     }catch (InputMismatchException e){
         System.out.println("Enter only numbers ");
     }
    }

    //12. Write a Java program to convert seconds to hours, minutes and seconds.
public static void converSeconds(int seconds)throws  Exception{
    if (seconds<0){
        throw new Exception("seconds must be positive");
    }
    int sec = (seconds%60);
    int hours = seconds/60;
    int mints = (hours%60);
    hours = hours/60;

    System.out.println(hours+":"+mints+":"+sec);


}

public static void countOfa(Scanner input)throws Exception{
    int countA=0; //counter to count numbers of a's
    System.out.println("enter string to count how many a's in string");
    String strCh=input.nextLine();

    if (strCh.matches(".*\\d.*"))
    {
        throw new Exception("enter only words");
    }
    for(int t =strCh.length()-1;t>=0;t--){//to check all letters in String
        if(strCh.toLowerCase().charAt(t)=='a'){//chek if its contain a or not
            countA++; //increment the counter of a's

        }


    }
    System.out.println("number of a's:"+countA);
}



    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("-----------Q1---------");

        //Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of
        //two numbers , takes two numbers as input
        int num1 =0;
        int num2 =0;

        try {
            System.out.println("enter the first number");
             num1 = input.nextInt();

            System.out.println("enter the second number");
             num2 = input.nextInt();


            System.out.println("calculator");

            System.out.println("the sum of " +num1+"+"+num2 +"="+(num1+num2));
            System.out.println("the multiply of " +num1+"*"+num2 +"="+(num1*num2));
            System.out.println("the subtract of " +num1+"-"+num2 +"="+(num1-num2));
            System.out.println("the divide of " +num1+"/"+num2 +"="+(num1/num2));
            System.out.println("the reminder of " +num1+"%"+num2 +"="+(num1%num2));
        }catch (  ArithmeticException e){
            System.out.println(e.getMessage());
        }catch (InputMismatchException e){
            System.out.println("Enter only numbers");
        }
input.nextLine();

        // ///////////////////////////////////////////////////////////

        // ////Q2:Write a Java program that takes a number as input and prints its multiplication table up to
        //        //10.
        System.out.println("-----------Q2---------");

        try{

    System.out.println("enter number to print the multiplication table");
    int numMal= input.nextInt();
   // input.nextLine();
    multiplicationTable(numMal);

}catch (InputMismatchException e){
    System.out.println("Enter only numbers");
}catch (Exception e){
    System.out.println(e.getMessage());
}
input.nextLine();

//3. Write a Java program to print the area and perimeter of a circle.;
        System.out.println("-----------Q3---------");
//
        try {
    System.out.println("enter the  raidus");
    int r = input.nextInt();
            findPermeterAndAreaOfCircle(r);
}catch (InputMismatchException e){
    System.out.println("Enter only numbers ");
}catch (Exception e){
    System.out.println(e.getMessage());
}
        input.nextLine();

//4. Java program to find out the average of a set of integers
        System.out.println("-----------Q4---------");

        avrage(input);
        input.nextLine();

// 5:// Write a Java program that accepts three integers as input, adds the first two integers
//        //together, and then determines whether the sum is equal to the third integer
        System.out.println("-----------Q5---------");

        try{
    System.out.println("enter the first number ");
    int numS1 = input.nextInt();
    System.out.println("enter the second number ");
    int numS2= input.nextInt();
    System.out.println("enter the third number ");
    int numS3= input.nextInt();
    //input.nextLine();
    int sumOftwoNumber= numS1+numS2; //sum of first two numbers
    if (sumOftwoNumber==numS3){ //compaer if they equal
        System.out.println("true");
    }else{
        System.out.println("false");
    }
}catch (InputMismatchException e){
    System.out.println("Enter only numbers");
}catch (Exception e){
    System.out.println(e.getMessage());
}
input.nextLine();
        //6: Write a Java program to reverse a word.
        System.out.println("-----------Q6---------");

        try {
            System.out.println("enter word to reversed");
            String wordRev = input.nextLine();//get String
           // System.out.println("reverse String is: ");
reversWord(wordRev);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
       // input.nextLine();
        System.out.println("-----------Q7---------");
//Java program to check whether the given number is even or odd
//Enter a number:
        try {
            checkOddOrEven(input);

        } catch (InputMismatchException e) {
            System.out.println("Enter only numbers");
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
        input.nextLine();
        System.out.println("-----------Q8---------");

        //Java program to convert the temperature in Centigrade to Fahrenheit

                    convertTemp(input);
                    input.nextLine();

//Write a Java program that takes a string and a number from the user,then prints the
        //character in the given index.
        System.out.println("-----------Q9---------");
        try {
            getCharFroIndex(input);

        } catch (StringIndexOutOfBoundsException e){
            System.out.println("out of the String index ");
        }catch (InputMismatchException e){
            System.out.println("you must enter number for index");
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
        input.nextLine();

        //10. Write a Java program to print the area and perimeter of a rectangle.

        System.out.println("-----------Q10---------");
     try {
         System.out.println("enter width");
         double width = input.nextDouble();
         System.out.println("enter heigh");
         double high = input.nextDouble();
         findPermeterAndAreaOfRecAngler(width, high);
     }catch (InputMismatchException e){
         System.out.println("Enter only numbers");
     }catch (Exception e){
         System.out.println(e.getMessage());
     }
input.nextLine();

        //11. Write a Java program to compare two numbers.

        System.out.println("-----------Q11---------");
     compareTowNumber(input);
input.nextLine();
        System.out.println("-----------Q12---------");
        //12. Write a Java program to convert seconds to hours, minutes and seconds.
try{
    System.out.println("Enter seconds to conver it to hour and seconds");
    int seconds = input.nextInt();
    converSeconds(seconds);
}catch (InputMismatchException e){
    System.out.println("enter only numbers");
}catch (Exception e){
    System.out.println(e.getMessage());
}
    input.nextLine();

        //Write a Java program that accepts four integers from the user and prints equal if all
        //four are equal, and not equal otherwise.
        System.out.println("-----------Q13---------");

        try{
            System.out.println("enter the first number");
            int firstNum=input.nextInt();
            System.out.println("enter the second number");
            int secondNum=input.nextInt();

            System.out.println("enter the third number");
            int thirdNum=input.nextInt();

            System.out.println("enter the fourth number");
            int fourthNum=input.nextInt();
            if(firstNum==secondNum&&secondNum==thirdNum&&thirdNum==fourthNum){
                System.out.println("all equal");
            }else{
                System.out.println("Numbers are not equal!");
            }
        } catch (InputMismatchException e){
            System.out.println("Enter only numbers");
        }
        input.nextLine();

//Write a Java program that reads an integer and check whether it is negative, zero, or
        //positive.
        System.out.println("-----------Q14---------");
try {
    System.out.println("enter inger number");
    int numInt =input.nextInt();
    if (numInt>0){
        System.out.println("Number is positive ");
    } else if (numInt<0) {
        System.out.println("Number is negative ");
    }else {
        System.out.println("zero");
    }


}catch (InputMismatchException e){
    System.out.println("enter only numbers ");
}
        input.nextLine();

//Write a program to enter the numbers till the user wants and at the end it
//should display the count of positive, negative and zeros entered  (End loop use -1 ,
//Don’t count -1).
        System.out.println("-----------Q15---------");
try{
    System.out.println("enter numbers (to exite enter -1) ");
    int counterPostive =0;
    int counterNegative =0;
    int counterzero =0;
    while (true){
        int number = input.nextInt();

        if (number>0){
            counterPostive++;
        } else if (number<0&&number!=-1) {
            counterNegative++;

        }else if(number==0){
            counterzero++;
        }else if(number==-1){//to exite
            break;
        }

    }
    System.out.println(counterPostive +" postive");
    System.out.println(counterzero +" zero");
    System.out.println(counterNegative +" negative");
}catch (InputMismatchException e){
    System.out.println("entre only numbers");
}

input.nextLine();

//- Write a program that prompts the user to input an integer and then outputs the
//number with the digits reversed.


        System.out.println("-----------Q16---------");
        System.out.println("enter number to revrese");
try {
    int orginal = input.nextInt();
    int rev = 0;

    while (orginal != 0) {
        int reminder = orginal % 10;
        rev = (rev * 10) + reminder;
        orginal = orginal / 10;
    }

}catch (InputMismatchException e){
    System.out.println("enter only numbers");
}
input.nextLine();

//  //Write a program to enter the numbers till the user wants and at the end the
// //program should display the largest and smallest numbers entered.
        System.out.println("-----------Q17---------");

try{
    int max =Integer.MIN_VALUE;//save last maximum value
    int min = Integer.MAX_VALUE;// save last minimum value
    String userCoise;
    int numberUser;
    do{
        System.out.println("enter number to check the largest and smallest number");
        numberUser=input.nextInt();

        if(numberUser>max){
            max=numberUser;
        }
        if(numberUser<min){
            min=numberUser;
        }
        System.out.println("do you want continue(yse)?");

        userCoise = input.next();
        input.nextLine();

    }while(userCoise.equalsIgnoreCase("yes"));
    System.out.println("the large number "+max);
    System.out.println("the smallest number "+min);

}catch (InputMismatchException e){
    System.out.println("Enter only numbers");
}
input.nextLine();

// Determine and print the number of times the character ‘a’ appears in the input
        //entered by the user.
        System.out.println("-----------Q18---------");

try{
    countOfa(input);

}catch (Exception e){
    System.out.println(e.getMessage());
}









    }// end main
}