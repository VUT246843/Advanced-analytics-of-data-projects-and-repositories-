as 5) so that the application thread can have values waiting for it rather than


Another, minor use case for manual flow control, is when there are lots of small
use cases, you may wish to take explicit control.

value.
onNext block.
essentially duplicates the default behavior.
automatically request 1 message at startup and after each onNext call,
### Incoming Manual Flow Control

Flow control is relevant for streaming RPC calls.
`requestStream.disableAutoRequestWithInitial(1)`
use a blocking buffer, but you may not want to have the thread being used by
telling the stream each time that you would like a new message to be
Also see [gRPC Flow Control Users Guide][user guide]
### Related documents

=====================
   to `ServerCallStreamObserver<> serverCallStreamObserver`
utilize this to start doing reads, which may allow
The most common use case for manual flow control is to avoid requiring your
space to write the next message. This causes the request stream to go into
#### Client side (server or bidi streaming)
application and network threads, you can specify a larger initial value (such
the stream. Manual flow control can be used to avoid buffer overflows. You could
messages and you are using Netty. To avoid switching back and forth between the

explicitly check that the stream is ready for writing before calling onNext to
request 1 more. With manual flow control, you explicitly do the request. Note
 [user guide]: https://grpc.io/docs/guides/flow-controlgRPC Manual Flow Control Example

1. call `serverCallStreamObserver.disableAutoRequest()`

When you are ready to begin processing the next value from the stream call
request stream. If you do so, then you are responsible for asynchronously
method on the request stream to request messages (while this has a count,
When you are ready to begin processing the next value from the stream call
thereby avoiding deadlock.
handle more data) are sent after an onNext call. The onNext method is called

asynchronously sent to onNext when one is available. This is done by calling a
constantly having to block and wait for the network thread to provide the next
`requestStream.request(1)`
generally you request 1). Putting this request at the end of your onNext method
In the `ClientResponseObserver.beforeStart` method, call

the other side of the channel to complete a write and then to do its own reads,
By default, gRPC will configure a stream to request one value at startup and
You can take control of this by disabling AutoRequest on the
then at the completion of each "onNext" invocation requests one more message.
### Outgoing Flow Control

done somewhere else.
The underlying layer (such as Netty) will make the write wait when there is no
a not ready state and the outgoing onNext method invocation waits. You can


that acknowledgements (which is what lets the server know that the receiver can
The default, if you do not disable auto requests, is for the gRPC framework to
when there is both an undelivered message and an outstanding request.
`serverCallStreamObserver.request(1)`
1. cast `StreamObserver<> responseObserver`
avoid blocking. This is done with `CallStreamObserver.isReady()`. You can
By default, gRPC will handle dealing with flow control. However, for specific


In your stub methods supporting streaming, add the following at the top
asynchronous onNext method to block when processing of the read message is being
An example use case is, you have a buffer where your onNext places values from



#### Server side (client or bidi streaming)
