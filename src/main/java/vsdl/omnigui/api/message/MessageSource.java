package vsdl.omnigui.api.message;

import vsdl.omnigui.api.message.Message;

public interface MessageSource {
    void addMessenger(Messenger messenger);
    void notify(Message message);
}
