package library;

public abstract class User {
    protected String name;

    public User(String n){
        name=n;
    }

    public abstract void showRole();
}
