public class AddDigitts {

    public static void main(String[] args) {
        System.out.println(addDigits(38));
    }

    public static int addDigits(int num) {
        while(num/10>0){
            num = num%10 + num/10;
        }
        return num;
    }
}
