enum StatusType {
    ACTIVE, INACTIVE, DELETED
}

public class Status {
    public static void main(String[] args) {
        StatusType status = StatusType.ACTIVE;
        System.out.println(status);

        for(StatusType s : StatusType.values()){
            System.out.println(s);
        }
        //switch case
        switch(status){
            case ACTIVE:
                System.out.println("Active");
                break;
            case INACTIVE:
                System.out.println("Inactive");
                break;
            case DELETED:
                System.out.println("Deleted");
                break;
            default:
                System.out.println("Invalid");
        }
    }
}
