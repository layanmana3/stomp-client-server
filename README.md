# STOMP messaging system

A Java server and C++ client for reporting game events to subscribers over TCP. This SPL231 course project explores two server concurrency models using the same protocol implementation.

## Follow a message

1. The [client](client/src) separates keyboard input from socket reads.
2. The [server entry point](server/src/main/java/bgu/spl/net/impl/stomp/StompServer.java) selects a thread per client or a four-thread reactor.
3. The [protocol handler](server/src/main/java/bgu/spl/net/impl/stomp/StompMessagingProtocolImplemnt.java) processes frames and sends events to individual subscriber connections.

## Build the server

From a checkout with Maven and a JDK supporting Java 8 source compatibility, run one of these configurations.

```bash
cd server
mvn compile
java -cp target/classes bgu.spl.net.impl.stomp.StompServer 7777 tpc
# Alternatively, after stopping the first server
java -cp target/classes bgu.spl.net.impl.stomp.StompServer 7777 reactor
```

## Implementation limits

The channel overload in [ConnectionsImplements](server/src/main/java/bgu/spl/net/srv/ConnectionsImplements.java) is empty. The protocol handler sends to connection IDs directly. Full STOMP 1.2 compliance has not been verified.
