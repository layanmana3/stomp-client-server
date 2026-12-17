import bgu.spl.net.srv.ConnectionHandler;
import bgu.spl.net.srv.ConnectionsImplements;
import java.util.ArrayList;
import java.util.List;

public class ConnectionCheck {
    static class Inbox implements ConnectionHandler<String> {
        final List<String> messages = new ArrayList<>();
        public void send(String value) { messages.add(value); }
        public void close() {}
    }
    public static void main(String[] args) {
        ConnectionsImplements<String> registry = new ConnectionsImplements<>();
        Inbox one = new Inbox(), two = new Inbox();
        int first = registry.addConnection(one);
        int second = registry.addConnection(two);
        if (first == second || !registry.send(first, "hello") ||
            !one.messages.equals(java.util.Collections.singletonList("hello")) ||
            !two.messages.isEmpty()) throw new AssertionError("Delivery isolation");
        registry.disconnect(first);
        if (registry.send(first, "late") || !registry.send(second, "ok") ||
            two.messages.size() != 1) throw new AssertionError("Disconnect isolation");
    }
}
