class usecase1{
    public void printwel() {
        System.out.println("Welcome to hotel Booking Management System");
        System.out.println("System initialised successfully");
    }

}

public class BookMyStayApp {
    public static void main(String[] args){
        usecase1 uc1=new usecase1();
        uc1.printwel();

    }
}