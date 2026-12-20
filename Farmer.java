package farmconnect;

public class Farmer extends User{
    public Farmer(String id, String name) {
        super(id, name);
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Farmer");
    }
}
