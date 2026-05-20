package Authentication;

public class Account{
    private static String id;
    private static String email;
    private static String username;

    //getters
    public static String getId(){
        return id;
    }
    public static String getEmail(){
        return email;
    }
    public static String getUsername(){
        return username;
    }

    //setters
    public static void setId(String newId){
        id = newId;
    }
    public static void setEmail(String newEmail){
        email = newEmail;
    }
    public static void setUsername(String newUsername){
        username = newUsername;
    }

    public static boolean checkAuthenticated(){
        return id != null && username != null && email != null;
    }
}
