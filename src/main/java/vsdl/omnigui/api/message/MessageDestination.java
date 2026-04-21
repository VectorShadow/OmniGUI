package vsdl.omnigui.api.message;

import vsdl.omnigui.api.message.Message;

public interface MessageDestination {
    void receiveMessage(Message message);
}
