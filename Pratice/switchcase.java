public class switchcase {
    
    public static void main(String[] args) {
        // int n=4;
        // switch (n) {
        //     case 1:
        //         System.out.println("monday");
        //         break;
        //     case 2:
        //         System.out.println("Tuesday");
        //         break;
        //     case 3:
        //         System.out.println("thursday");
        //         break;
        //     default:
        //     System.out.println("None of this matching");
        //         break;
        // }

        String day="sunday";
        String result="";

        result = switch(day){
            case "saturday","sunday" -> "6am";
            case "monday" -> "8am";
            default -> "7am";
        };

        System.out.println(result);
    }
}
