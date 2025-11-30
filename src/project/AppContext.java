
package project;
public class AppContext {

    private static int userId;
    private static String email;
    private static int role = 1;

    public static void setLoginUser(int id, String em, int userRole) {
        userId = id;
        email = em;
        role = userRole;
    }

    public static int getUserId() {
        return userId;
    }

    public static String getEmail() {
        return email;
    }

    public static int getRole() {
        return role;
    }

    public static void clear() {
        userId = 0;
        email = null;
        role = 0;
    }
    
}
