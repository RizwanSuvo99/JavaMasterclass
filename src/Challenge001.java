public class Challenge001 {
    public static void main(String[] args) {
        double num1 = 20.00d;
        double num2 = 80.00d;
        double sumWithMultiply = ( num1 + num2 ) * 100.00d;
        double  reminder = sumWithMultiply % 40.00d;
        boolean isReminder = reminder == 0 ? true : false;

        System.out.println("ANS: " + isReminder);
        if(!isReminder){
            System.out.println("Got some reminder");
        }

    }
}
