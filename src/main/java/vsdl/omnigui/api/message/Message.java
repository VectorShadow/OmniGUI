package vsdl.omnigui.api.message;

public record Message(Object content) {
    /**
     * Retained for call-site compatibility with the removed org.vsdl.common.mmo.comm.Message API.
     * New code should prefer the canonical record accessor {@link #content()}.
     */
    public Object getMessageContent() {
        return content;
    }
}
