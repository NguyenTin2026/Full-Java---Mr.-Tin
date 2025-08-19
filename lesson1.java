
/*public class lesson1 {
    public static void main(String[] args) {
        System.out.println("Tin Tưởng đang làm bài tập về nha");
    
    }
} */

/*  public class lesson2 {
    public static void main(String[] args) {
        int number1 = 200;
        int number2 = 800;
        int sum = number1 + number2;
        int minus = number2 - number1;
        int multiply = number1 * number2;
        int divide = number1 / number2;
        int divide2 = number1 % number2;
        int power =  number1 ^ number2;
        System.out.println("Tổng của " + number1 + " và " + number2 + " là: " + sum);
        System.out.println("Hiệu của " + number1 + " và " + number2 + " là: " + minus);
        System.out.println("Tích của " + number1 + " và " + number2 + " là: " + multiply);
        System.out.println("Thương của " + number1 + " và " + number2 + " là: " + divide);
        System.out.println("Số dư của " + number1 + " và " + number2 + " là: " + divide2);

    }} */

    // Thực hành với chuỗi(String) trong Java
    /* public class lesson3 {
        public static void main(String[] args) {
            String name = "Do Nguyen Tin Tin học ở Đại Học Drew University, New Jersey, USA";
            int len = name.length();
            System.out.println("The length of String is: " + len);

        }
    }  */

    // Nối hai chuỗi thành một với phương thức concat()
    /* public class lesson4 {
        public static void main(String[] args) {
            String string1 = "Do"; 
            String string2 = "Nguyen";
            String string3 = "Tin";
            String string4 = "Tin";
            String string5 = string1.concat(" ").concat(string2).concat(" ").concat(string3).concat(" ").concat(string4);
            System.out.println("Chuỗi sau khi nối là: " + string1 + string2 + string3 + string4);
        }
    }  */

    // Có thể sử dụng toán tử + để nối chuỗi
    /* public class Lesson4 {
        public static void main(String[] args) {
            String string1 = "Do"; 
            String string2 = "Nguyen";
            String string3 = "Tin";
            String string4 = "Tin";
            String string5 = string1 + " " + string2 + " " + string3 + " " + string4;
            System.out.println("Chuỗi sau khi dùng toán tử + nối là: " + string5);
        }  
    }  */

// Ví dụ tổng hợp về Chuỗi (String) trong Java
/* public class StringMethodsDemo {
    public static void main(String[] args) {
        String targetString = "Java is fun to learn";
        String s1= "JAVA";
        String s2= "Java";
        String s3 = "  Hello Java  ";

        System.out.println("Char at index 2(third position): " + targetString.charAt(2));
        System.out.println("After Concat: "+ targetString.concat("-Enjoy-"));
        System.out.println("Checking equals ignoring case: " +s2.equalsIgnoreCase(s1));
        System.out.println("Checking equals with case: " +s2.equals(s1));
        System.out.println("Checking Length: "+ targetString.length());
        System.out.println("Replace function: "+ targetString.replace("fun", "easy"));
        System.out.println("SubString of targetString: "+ targetString.substring(8));
        System.out.println("SubString of targetString: "+ targetString.substring(8, 12));
        System.out.println("Converting to lower case: "+ targetString.toLowerCase());
        System.out.println("Converting to upper case: "+ targetString.toUpperCase());
        System.out.println("Triming string: " + s3.trim());
        System.out.println("searching s1 in targetString: " + targetString.contains(s1));
        System.out.println("searching s2 in targetString: " + targetString.contains(s2));

        char [] charArray = s2.toCharArray();
        System.out.println("Size of char array: " + charArray.length);
        System.out.println("Printing last element of array: " + charArray[3]);

    }

} */

// Điều kiện if trong Java
/* import java.util.Scanner;
public class Lesson5 { // Chú ý 'public' phải viết thường
    public static void main(String[] args) {
        int a = 10;
        if (a < 20) {
            System.out.println("a is less than 20");
        }
    }
} */
// Điều kiện if-else trong Java
/* import java.util.Scanner;
public class Program {
    public static void main(String[] args) {
        int age;
        Scanner agescan = new Scanner(System.in);
        age= agescan.nextInt();
        if (age < 16) {
            System.out.println("Too Young");
        } else {
            System.out.println("Welcome!");
        }
    }
} */
// Điều kiện else if trong Java
/* import java.util.Scanner;
public class Program {
 public static void main(String[] args) {
   int age = 21;
   Scanner ageScan = new Scanner(System.in);
   age = ageScan.nextInt();

if (age <= 0) {
   System.out.println("Error");
} else if (age <= 26) {
   System.out.println("Too young");
} else if (age < 100) {
   System.out.println("Welcome!");
} else {
   System.out.println("Really?");
  }
 }
}  */
// Toán tử && trong Java
/* int age = 21;
int money = 1000000;
if (age > 18) {
    if (money > 1000000) {
        System.out.println("You are eligible to be rich");
    }
} // Cách này giống toán tử lồng ghép(nested operator) 
// Viết lại ngắn gọn thành:
if ((age > 18) && (money > 1000000)) {
    System.out.println("You are eligible to be rich");
} */
// Toán tử || trong Java
/* int age = 21;
int money = 1000000;
if (age > 18) {
    if (money > 1000000) {
        System.out.println("You are eligible to be rich");
    } 
}  */
// Viết lại ngắn gọn thành:
/* if ((age > 18) || (money > 1000000)) {
    System.out.println("You are eligible to be rich");
} */
// Toán tử phủ định  !  trong Java
/* int age = 21;
if (!(age > 20)) {
    System.out.println("You are very young");
} else {
    System.out.println( "Your are an adult");
} */
// Lệnh switch trong Java
/* import java.util.Scanner;
public class Lesson6 {
    public static void main(String[] args) {
    int day = 5;  //int day = 6;

switch(day) {
    case 6:
        System.out.println("Saturday");
    break;
    case 7:
        System.out.println("Sunday");
    break;
    default:
        System.out.println("Weekday");
}
//Xuất "Weekday"
//Nếu int day = 6; xuất: "Saturday"
    }
} */
//Vòng lặp while trong Java
/* import java.util.Scanner;
public class Lesson7 {
    public static void main(String[] args) {
        int x = 5;
while(x > 0) {
    System.out.println("Value of x: " + x);
    x++;
    }
  }
} */
// Vòng lặp for trong Java
/* import java.util.Scanner;
public class Lesson8 {
public static void main(String[] args) {
    for(int x = 0; x < 10; x++) {
        System.out.println(x);   // hoặc System.out.print("Value of x: " + x); //hoặc System.out.printf(x + " ");
        } 
    }
} */
// Ví dụ khác về vòng lặp for trong Java  
/* import java.util.Scanner;
public class baitaplessson8 {
    public static void main(String[] args) {
        for(int i = 0; i <= 10; i++) {
    System.out.println("Value of i: " + i);
    }
  }
} */
// Vòng lặp do-while trong Java 
/* public class Lesson8 {
public static void main(String[] args) {
int y = 1;
do {
    System.out.println(y);
    y++;
} while(y < 20); // Xuất: 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19
  }
} */
//Điều khiển vòng lặp bằng break; trong Java
/* import java.util.Scanner;
public class Lesson9 {
    public static void main(String[] args) {
        int x = 1;
        while (x>0) {
            if ( x == 10) {
                break;
            }
            x++;
        }
    }
} */  // Xuất "1, 2, 3, 4, 5, 6, 7, 8, 9" và dừng lại ở "10" do lệnh break;
//Điều khiển vòng lặp bằng continue; trong Java
/* import java.util.Scanner;
public class Lesson10 {
    public static void main(String[] args) {
        for(int i = 10; i <=50; i++) {
            if ( i == 20) {
                continue; // Bỏ qua số 20
            }
        }
    }
}  */
// Mảng trong Java
/* import java.util.Arrays;
public class Lesson11 {
    public static void main(String[] args) {
        String[] alphabets = {"A", "B", "C", "D"};
        System.out.println(alphabets[1]); // Xuất "B"
    }
} */
//Duyệt qua số phần tử trong mảng(dùng từ khóa length)
/* public class Program {
  public static void main(String[] args) {
    int[ ] intArr = new int[100];
    System.out.println(intArr.length);
  }
} */
//Duyệt qua phần tử mảng với vòng lặp for
//Ví dụ: tính tổng cộng giá trị các phần tử mảng
/* public class Program {
  public static void main(String[] args) {
    int [ ] myArr = {6, 42, 3, 10, 5, 7,12, 8};
    int sum = 0;
    
    for(int x = 0; x < myArr.length; x++) {
    sum += myArr[x];
  }
  System.out.println(sum); // Xuất 73
  }
} */
//Câu lệnh trên duyệt qua các phần tử mảng từ đầu đến cuối, áp dụng sửa lại ví dụ trên:
/* import java.util.Arrays;
public class program {
  public static void main(String[] args) {
  int[] myArr = {7, 46, 64, 86, 98, 14, 53};
   int sum=0;
   for (int ele: myArr)
     sum += ele;
   System.out.println(sum);
  }
} */
// Output is 368
// Để trỏ đến phần tử mảng, chỉ cần cung cấp chỉ số(index) theo số chiều.
/* public class Program {
  public static void main(String[] args) {
    int[ ] [ ] sample = {{1,2,3}, {4,5,6} };  //hoặc sample = new int[ ] [ ] {{1,2,3}, {4,5,6} };
    int x;    
    x = sample[0],[0];
    System.out.println(x);

    x = sample[0],[1];
    System.out.println(x);

    x = sample[0],[2];
    System.out.println(x);

    x = sample[1],[0];
    System.out.println(x);

    x = sample[1],[1];
    System.out.println(x);

    x = sample[1],[2];
    System.out.println(x);

     x = sample[0],[1];
    System.out.println(x);

  }
} */ // Output is 1, 2, 3, 4, 5, 6
 
// DEMO Full về mảng trong Java
/* import java.util.Arrays;
 public class ArrayDemo {
    public static void main(String[] args) {
        int iArr[] = {2,1,8,6,5,7,12,42,65};
        for (int number: iArr) {
            System.out.println("Number: " + number);
        }
// Sắp xếp mảng
java.util.Arrays.sort(iArr);
 System.out.println("The array has been rearranged:");
  for (int number: iArr) {
    System.out.println("Number = " + number);
     }
   }
 } */

 // Lớp(class) trong Java
 /*  public class Classname {
    // ... Định nghĩa các thuộc tính
    // ... Định nghĩa các phương thức
 } */

 // Phương thức trong Java
/* class MyClass {

    // Khai báo phương thức sayHello
    public static void sayHello() {
        System.out.println("Xin chào, Mình là AI Chatbox do Tin Tin Lập Trình riêng cho mình!");
    }

    public static void main(String[] args) {
        // Gọi phương thức
        sayHello();
    }
}  */

// Làm ví dụ về phương thức trong Java
/*  class Familyclass {
    static void myfamily(String family) {   // Khai báo phương thức hoặc truyền dữ liệu vào phương thức
        System.out.println("Gia đình tôi có 5 thành viên: " + family);
    }
    static void age(int age) {
        System.out.println("Tuổi của gia đình tôi là: " + age);
    }
        public static void main(String[] args) {   // Gọi Phương thức
            myfamily("Nguyen Tin Tin");
            myfamily("Nguyen Tin Tín");
            myfamily("Nguyen Tin Tuong");
            myfamily("Van Cuong");
            myfamily("Thi Thanh phuong");
            age(20);
            age(18);
            age(40);
            age(69);
            age(90);
        }
    
}  */

// 