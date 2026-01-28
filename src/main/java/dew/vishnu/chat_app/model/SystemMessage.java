package dew.vishnu.chat_app.model;

/**
 * SystemMessage is for notification for this will help frontend which is notification( user joined or user left) message and which is message sent by user
 */
public class SystemMessage {

    private String type = "SYSTEM";
    private String content;

    public SystemMessage(String content){
        this.content = content;
    }

    //=== Getters/Setters ===


    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
