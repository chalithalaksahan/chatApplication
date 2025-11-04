
package chatapplication;
        

public class ChatManager {

    public static void main(String[] args) {
        ChatControlRoom chatControlRoom = new ChatControlRoom();
  
        chatControlRoom.addChatWindow(new ChatWindow(chatControlRoom,"Sender 1"));
        chatControlRoom.addChatWindow(new ChatWindow(chatControlRoom,"Sender 2"));
        chatControlRoom.addChatWindow(new ChatWindow(chatControlRoom,"Sender 3"));
    }

}
