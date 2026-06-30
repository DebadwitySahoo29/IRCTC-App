
import java.util.HashMap;
import java.util.Map;

public class UserServices {

    public Map<String,User> map = new HashMap<>();
    private User currUser = null;

    public boolean registerUser(String username,String password,String fullName,String contact){
        if(map.containsKey(username)){
            System.out.println("username alrady exist");
            return false;
        }
        User user =  new User(username, password, fullName, contact);
        map.put(username,user);
        System.out.println("Register successfully");
        return true;
    }

    public boolean loginUser(String username,String password){
        if(!map.containsKey(username)){
            System.out.println("User name not found");
            return false;
        }
        User user = map.get(username);
        if(!user.getPassword().equals(password)){
            System.out.println("Password Incorrect");
            return false;
        }
        currUser = user;
        System.out.println("Current User "+currUser.getFullName()+"!");
        return true;
    }

    public void logOutUser(){
        if(currUser != null){
            System.out.println("logOut "+currUser.getFullName());
        }
        currUser = null;
    }

    public User getUser(){
        return currUser;
    }

    public boolean isLoggedIn(){
        return currUser != null;
    }
}
