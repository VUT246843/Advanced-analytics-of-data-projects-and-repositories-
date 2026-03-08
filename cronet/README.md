implementation of Cronet's API that can be used. Depend on `org.chromium.net:cronet-fallback` 

This code enables using the [Chromium networking stack
`CronetChannelBuilder` class. Cronet jars are available on Google's Maven repository. 
`AndroidManifest.xml`:
  versions of Android without additional configuration
* Robust to Android network connectivity changes

import org.chromium.net.ExperimentalCronetEngine;
========================
...

Since gRPC's 1.24 release, the `grpc-cronet` package provides access to the 
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
RPCs using the same networking stack as used in the Chrome browser.
Once the above steps are completed, you can create a gRPC Cronet channel as
```
You will also need permission to access the device's network state in your 
Some advantages of using Cronet with gRPC:

    new ExperimentalCronetEngine.Builder(context /* Android Context */).build();
## Example usage:
`com.google.android.gms:play-services-cronet`.
as the transport layer for gRPC on Android. This lets your Android app make




```
follows:


gRPC Cronet Transport
* Support for [QUIC](https://www.chromium.org/quic)
import io.grpc.cronet.CronetChannelBuilder;

* Bundles an OpenSSL implementation, enabling TLS connections even on older
In your app module's `build.gradle` file, include a dependency on both

```
**EXPERIMENTAL:**  *gRPC's Cronet transport is an experimental API. Its stability
See the example app at https://github.com/GoogleChrome/cronet-sample/blob/master/README.md.
ManagedChannel channel = CronetChannelBuilder.forAddress("localhost", 8080, engine).build();

to use this fall-back implementation.

(Cronet)](https://chromium.googlesource.com/chromium/src/+/master/components/cronet)
In cases where Cronet cannot be loaded from Google Play services, there is a less performant 

ExperimentalCronetEngine engine =

`io.grpc:grpc-cronet` and the Google Play Services Client Library for Cronet,
depends on upstream Cronet's implementation, which involves some experimental features.*
```
