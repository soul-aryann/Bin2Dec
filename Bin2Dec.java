import java.util.Scanner;
public class Bin2Dec {
    public static void converter(String bString){
        int res = 0;
        for(int i = 0 ; i < bString.length();i++){
            int digit = bString.charAt(i) - '0';
            res = res * 2 + digit; 
        }
        System.out.println(res);
    }
}
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String binary = sc.nextLine();
    sc.close();
    if(binary.length()==0 ||binary.length() >8){
        System.out.println("Invalid input");
        return;
    }
    for(int i = 0 ; i < binary.length(); i++){
        if(binary.charAt(i) != '0' && binary.charAt(i) != '1'){
            System.out.println("Invalid input");
            return;
        }
    }
    Bin2Dec.converter(binary);
}
