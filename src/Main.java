public class Main {
    public static void main(String[] args) {
        System.out.println("POJO:\n");
        for (int i = 1; i <= 5; i++) {
            StudentPOJO s = new StudentPOJO("ss7899"+ i, switch(i){
                case 1 -> "Rizwan";
                case 2 -> "Humayun";
                case 3 -> "Ekram";
                case 4 -> "Shafin";
                case 5 -> "Mahathir";
                default -> "Anonymous";
            },"20/10/1996","Java Masterclass");
            System.out.println(s);
        }

        System.out.println("\n");
        System.out.println("Record:\n");
        for (int i = 1; i <= 5; i++) {
            StudentRecord s = new StudentRecord("ss7899"+ i, switch(i){
                case 1 -> "Rizwan";
                case 2 -> "Humayun";
                case 3 -> "Ekram";
                case 4 -> "Shafin";
                case 5 -> "Mahathir";
                default -> "Anonymous";
            },"20/10/1996","Java Masterclass");
            System.out.println(s);
        }
    }
}
