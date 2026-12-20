package farmconnect;

public class Buyer extends User{
    public Buyer(String id, String name) {
        super(id, name);
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Buyer");
    }
}
