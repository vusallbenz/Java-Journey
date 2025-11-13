import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Exercise1 {
    private Map<String, ArrayList<String>> friendsMap;

    public Exercise1() {
        friendsMap = new HashMap<>();
    }

    public void addFriendPair(String person1, String person2) {
        addFriend(person1, person2);
        addFriend(person2, person1);
    }

    private void addFriend(String person, String friend) {
        ArrayList<String> friendsList = friendsMap.getOrDefault(person, new ArrayList<>());
        if (!friendsList.contains(friend)) {
            friendsList.add(friend);
            friendsMap.put(person, friendsList);
        }
    }

    public void removeFriendPair(String person1, String person2) {
        removeFriend(person1, person2);
        removeFriend(person2, person1);
    }

    public void removeFriend(String person, String friend) {
        ArrayList<String> friendsList = friendsMap.getOrDefault(person, new ArrayList<>());
        friendsList.remove(friend);
    }

    public Map<String, ArrayList<String>> getFriendsMap() {
        return friendsMap;
    }

    public static void main(String[] args) {
        Exercise1 friendmap = new Exercise1();
        friendmap.addFriendPair("Vusal", "Ali");
        friendmap.addFriendPair("Huseyn", "Vusal");

        friendmap.removeFriendPair("Huseyn", "Vusal");

        Map<String, ArrayList<String>> friendsMap = friendmap.getFriendsMap();
        for (Map.Entry<String, ArrayList<String>> entry : friendsMap.entrySet()) {
            System.out.print(" [" + entry.getKey() + ":" + entry.getValue() + "] ");
        }
    }
}
