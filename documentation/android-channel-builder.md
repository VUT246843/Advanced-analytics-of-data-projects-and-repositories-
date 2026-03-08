<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
automatically responds to changes in the device's network state, avoiding
device on a cellular network connects to a wifi network, there is a brief

(typically 30 second) interval when both cellular and wifi networks remain
OkHttp. We plan to offer additional Android-specific features compatible with
In your `build.gradle` file, include a dependency on both `io.grpc:grpc-android` and

`AndroidChannelBuilder` class. Given an Android Context, this builder
the connection. This delay is removed when `AndroidChannelBuilder` is provided
...
You also need permission to access the device's network state in your
connection. Without listening for pending network changes, new RPCs sent on an
registered by `AndroidChannelBuilder` will be unregistered.
```
both the OkHttp and Cronet transports in the future, but the network listener
```
 The `grpc-android` package provides access to the


available, then any connections on the cellular network are terminated.  By
***Note:*** *Currently, `AndroidChannelBuilder` is only compatible with gRPC
your app's Context:
```
connection management on Android devices.*
channel. gRPC will now monitor and respond to the device's network state

this could result in a  one minute or longer delay before gRPC re-establishes

`io.grpc:grpc-okhttp`.
cause the channel to immediately reconnect upon network recovery.
When constructing your channel, use `AndroidChannelBuilder` and provide it with
You continue to use the constructed channel exactly as you would any other

import io.grpc.android.AndroidChannelBuilder;
# AndroidChannelBuilder
ManagedChannel channel = AndroidChannelBuilder.forAddress("localhost", 8080)
allows graceful switching from cellular to wifi connections. When an Android
sends new RPCs via wifi rather than using an already-established cellular
## Example usage:
```
By default, gRPC uses exponential backoff to recover from connection failures.
Depending on the scheduled backoff delay when the device regains connectivity,
listening for changes in the device's default network, `AndroidChannelBuilder`

    .context(getApplicationContext())
mechanism is only necessary with OkHttp; the Cronet library internally handles

    .build();
delays and interrupted RPCs that may otherwise occur.
with the app's Android Context.  Notifications from the network listener
cellular connections.
automatically. When you shutdown the managed channel, the network listener
`AndroidManifest.xml`:
On Android API levels 24+, `AndroidChannelBuilder`'s network listener mechanism


registers a network event listener upon channel construction.  The listener

already established cellular connection would fail when the device terminates
