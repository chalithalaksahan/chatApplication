
package chatapplication;

import java.util.ArrayList;


public class ChatControlRoom {
    private ArrayList<ChatWindow>chatWindowList = new ArrayList<>();
    
    public void addChatWindow(ChatWindow chatWindow){
        chatWindowList.add(chatWindow);
    }
    public void removeChatWindow(ChatWindow chatWindow){
        chatWindowList.remove(chatWindow);
    }
    public void sendMessage(String message){
        for (ChatWindow chatWindow : chatWindowList) {
            chatWindow.setMessage(message);
        }
    }
    
}
