2. The target package is installed but does not declare the target Service in its manifest.

   <td>Some other RemoteException
1. The binding Intent is not explicit.

   </td>

  </tr>
  </tr>
   <td rowspan="5" ><p>PERMISSION_DENIED<p>
   </td>
   <td rowspan="3" >bindService() throws SecurityException
  </tr>
   </td>
## Detailed Discussion of Binder Failure Modes

  </tr>
   <td rowspan="4" >Give up - This is a programming error that only the app or grpc developers can fix
   <td rowspan="6" ><p>UNAVAILABLE

   </td>
   <td>
   </td>

   </td>
   </td>
### bindService() returns false
  <tr>
   </td>
   </td>
   </td>
  </tr>
   <td>These are usually transient. A retry is likely to succeed later when demand for the IPC buffer subsides.
Status code mapping: **UNAVAILABLE**
   <td>7

  </tr>
[BinderChannel](https://github.com/grpc/proposal/blob/master/L73-java-binderchannel.md) is a gRPC transport that lets Android apps communicate across processes using familiar gRPC concepts and APIs. A BinderChannel-backed gRPC request can fail for many Android-specific reasons, both at `ServiceConnection` establishment and at `transact()` time. These transport-specific failures must be reported to clients using [gRPC’s standard canonical status code abstraction](https://github.com/grpc/grpc/blob/master/doc/statuscodes.md#status-codes-and-their-use-in-grpc). This document enumerates the BinderChannel errors one can expect to encounter, specifies a canonical status code mapping for each possibility and discusses how clients should handle them.
   <td rowspan="2" >N/A
   <td>IBinder.transact() throws TransactionTooLargeException
   <td><strong>Android API Manifestation</strong>

  </tr>
   <td>19
<p>
   <td rowspan="2" ><p>CANCELLED
   </td>

   </td>
   </td>
   </td>
   </td>
   <td>Client application cancelled the request
  <tr>
   <td><strong>#</strong>
   <td>8
  <tr>
  <tr>

(1) and (2) are interesting new possibilities unique to on-device RPC. (1) is straightforward and the most likely cause of (2) is that the user has an old version of the server app installed that predates its gRPC integration. Many clients will want to handle these cases, likely by directing the user to the app store in order to install/upgrade the server.
   <td>16
  <tr>

   <td rowspan="10" ><p>UNIMPLEMENTED<p>“The operation is not implemented or is not supported / enabled in this service.”
   <td rowspan="2" >onBindingDied() ServiceConnection callback
   </td>
   <td><strong>Error Case</strong>
   </td>
  <tr>
   </td>




  </tr>
   </td>
The use of `<android:permission>`s for inter-app IPC access control (error case 11) is uncommon. Instead, we recommend that server apps only allow IPC from a limited set of client apps known in advance and identified by signature.
   <td>Server app predates <a href="https://developer.android.com/guide/topics/permissions/overview">the Android M permissions model</a> and the user must review and approve some newly requested permissions before it can run.
   </td>
4. The caller is an `android:isolatedProcess`.

  <tr>

“This means that some invariants expected by the underlying system have been broken. … Reserved for serious errors.”
   <td>Source Context for bindService() is destroyed with a request in flight
`UNAVAILABLE` is used here since a retry is likely to succeed against a newly restarted instance of the server.
   <td>5
   </td>
   </td>
   </td>

(Re. 19: The caller can try again later when the user opens the source Activity or restarts the source Service) 
   </td>
  </tr>
  <tr>

## Background
  </tr>
Status code mapping: **UNIMPLEMENTED**
  <tr>
According to the [docs](https://developer.android.com/reference/android/content/Context#bindService(android.content.Intent,%20android.content.ServiceConnection,%20int)), SecurityException is thrown “if the calling app does not have permission to bind to the given service”. There are quite a few specific cases:
   <td>3
   <td>INTERNAL
   <td>UNAVAILABLE

  </tr>
   </td>
   </td>

The mapping above has only one apparently ambiguous status code: `PERMISSION_DENIED`. However, this isn’t so bad because of the following:
   <td rowspan="2" >So the caller doesn’t bother retrying
  </tr>
   </td>
   </td>
5. The caller requested certain security-related flags on the binding without the necessary permission (gRPC/BinderChannel doesn’t do this)
   </td>
   </td>
   </td>
   </td>
  </tr>


### onBindingDied() ServiceConnection callback

   <td rowspan="2" >N/A
   <td>9
We say a status code is ambiguous if it maps to two error cases that reasonable clients want to handle differently. For instance, a client may have good reasons to handle error cases 10 and 11 above differently. But they can’t do so based on status code alone because those error cases map to the same one. 
### bindService() throws IllegalArgumentException
6. … according to the source code, a long tail of unlikely security-related internal errors.
   <td>bindService() throws IllegalArgumentException
   <td>22
  <tr>
  <tr>
   </td>
   </td>
### Source Context for bindService() is Destroyed
   </td>
  <tr>
Status code mapping: **PERMISSION_DENIED**.
According to the docs, `transact()` can throw `RemoteException` but the significance of this exception [isn’t documented](https://developer.android.com/reference/android/os/IBinder#transact(int,%20android.os.Parcel,%20android.os.Parcel,%20int)). By inspection of the AOSP source, we see there are several cases:
#### Non-Ambiguity of UNIMPLEMENTED
According to the [docs](https://developer.android.com/reference/android/os/IBinder#transact(int,%20android.os.Parcel,%20android.os.Parcel,%20int)), false “generally means the transaction code was not understood.” This is true for synchronous transactions but all gRPC/BinderChannel transactions are `FLAG_ONEWAY` meaning the calling thread doesn’t wait around for the server to return from `onTransact()`. Examination of the AOSP source code shows several additional undocumented reasons `transact()` could return false but all of these cases should be impossible and aren’t things that reasonable apps want to handle.
Status code mapping: **UNIMPLEMENTED**
   <td>IBinder.transact() returns false
2. The binding Intent contains file descriptors.
3. Certain internal errors from the underlying `ioctl()` system call.
   </td>
### IBinder.transact() returns false
<table>

   <td>4
   <td rowspan="2" >N/A
   <td>onBinderDied() IBinder.DeathRecipient callback
   <td>Target android.app.Service is disabled
   </td>
  <tr>
  </tr>
  <tr>
   </td>
According to the [docs](https://developer.android.com/reference/android/content/ServiceConnection#onBindingDied(android.content.ComponentName)): “... This means the interface will never receive another connection. The application will need to unbind and rebind the connection to activate it again. This may happen, for example, if the application hosting the service it is bound to has been updated.”
   </td>
   </td>
   <td>IBinder.transact() throws DeadObjectException
  <tr>
   </td>

   </td>
   </td>
   </td>
2. The IPC buffer is full (`android.os.TransactionTooLargeException`)
   </td>
### bindService() throws SecurityException
(4) and (5) are intentially indistinguishable from (1) by Android design so we can't handle them differently. However, as an error in its own manifest, (4) isn't something a reasonable client would handle at runtime anyway. (5) is an error in the server manifest and so, just like the other cases, the best practice for handling it is to send the user to the app store in the hope that the server can be updated with a fix.
   </td>
   </td>
   <td><strong>Status Code</strong>
   <td><strong>Status Code</strong>
  <tr>
   <td>android.os.TransactionTooLargeException
  </tr>
   </td>
  </tr>
</table>
   <td>Violations of the security policy for miscellaneous Android features like android:isolatedProcess, android:externalService, android:singleUser, instant apps, BIND_TREAT_LIKE_ACTIVITY, etc, 


   <td>Calling Android UID not allowed by ServerSecurityPolicy 
   </td>

  <tr>
1. The target Service sets `android:exported = “false”` in its manifest but the caller is in a different app.
2. The target Service declares a required permission in its manifest but the calling package doesn’t have it. 
Consider the table that follows as an BinderChannel-specific addendum to the “[Codes that may be returned by the gRPC libraries](https://github.com/grpc/grpc/blob/master/doc/statuscodes.md#status-codes-and-their-use-in-grpc)” document. Mappings in that table that share a status code with one of the binder-specific mappings are repeated here for comparison.
   <td>Direct the user to update the server app in the hopes that a newer version fixes this error in its manifest.

  </tr>
  <tr>

   <td><a href="https://developer.android.com/training/package-visibility">Server app not visible</a>.
There are a couple cases:
  </tr>
   <td>UNAVAILABLE
   </td>
### Ambiguity
   <td>Server app not installed
   </td>
   <td>18
   </td>
   </td>
   <td>onDestroy()
“The service is currently unavailable. This is most likely a transient condition, which can be corrected by retrying with a backoff ...”

   </td>
  </tr>
  </tr>
“The operation was cancelled, typically by the caller.”
<p>

   <td rowspan="3" >Give up - This is a programming or packaging error that only the app developer can fix.

   </td>

   <td>20
   </td>

According to the [docs](https://developer.android.com/reference/android/content/ServiceConnection#onServiceDisconnected(android.content.ComponentName)): “Called when a connection to the Service has been lost. This typically happens when the process hosting the service has crashed or been killed ...”
   <td>11

  <tr>



   <td>onNullBinding() ServiceConnection callback
  </tr>
   </td>
  </tr>

   <td>The whole server app is disabled
   </td>
   <td><strong>Rationale</strong>
   <td>6
   </td>
The `UNIMPLEMENTED` status code corresponds to quite a few different problems with the server app: It’s either not installed, too old, misconfigured, or disabled in whole or in part. Despite the diversity of underlying error cases, we believe most client apps will and should handle `UNIMPLEMENTED` in the same way: by sending the user to the app store to (re)install the server app. Reinstalling might be overkill for the disabled cases but most end users don't know what it means to enable/disable an app and there’s neither enough space in a UI dialog nor enough reader attention to explain it. Reinstalling is something users likely already understand and likely to cure problems 0-9 (once a fixed version of the server is available).
   <td>17
   <td rowspan="2" >21
  <tr>
   <td>Can’t parse request/response proto
  <tr>
  <tr>
  </tr>
### onServiceDisconnected() ServiceConnection callback
   <td>Some other RuntimeException
   </td>
# Android gRPC/BinderChannel Status Codes

   <td rowspan="2" >Give up for now.
  <tr>
   <td>Server app is currently being upgraded to a new version
   <td rowspan="4" ><p>INTERNAL

  <tr>
  <tr>
However, there may be gRPC server apps that want to use custom &lt;android:permission&gt;’s to let the end user decide which arbitrary other apps can make use of its gRPC services. In that case, clients should preempt error case 11 simply by [checking whether they hold the required permissions](https://developer.android.com/training/permissions/requesting) before sending a request.
   </td>

Android’s Parcel class exposes a mechanism for marshalling certain types of `RuntimeException`s between traditional Binder IPC peers. However we won’t consider this case because gRPC/BinderChannel doesn’t use this mechanism. In fact, all BinderChannel transactions are `FLAG_ONE_WAY` so there is no response Parcel.
   <td>0
1. The remote process is no longer alive (`android.os.DeadObjectException`)
   </td>
  <tr>
  <tr>

   <td>Old version of the server app exposes target android.app.Service but doesn’t android:export it.

   <td><strong>Exception</strong>
   </td>
### onNullBinding() ServiceConnection callback
### Response Parcel Contains an Exception
   <td>INTERNAL


   <td>Target android.app.Service doesn’t recognize grpc binding Intent (old version of server app?)
   </td>
   </td>
   <td rowspan="8" >Direct the user to install/reinstall the server app.
   </td>
  </tr>
   </td>
   <td>23
  </tr>
  </tr>
  </tr>

According to a review of the AOSP source code, there are in fact several cases:
   <td>Request cardinality violation (old version of server app expects unary rather than streaming, say)
   <a href="https://developer.android.com/about/versions/15/behavior-changes-15#safer-intents">Safer Intents</a> violation.
  </tr>

  <tr>
   </td>
According to the [docs](https://developer.android.com/reference/android/content/Context#bindService(android.content.Intent,%20android.content.ServiceConnection,%20int)), this bindService() returns false when “the system couldn't find the service or if your client doesn't have permission to bind to it.” However, the part about permission is somewhat misleading.
   <td rowspan="2" >Bug in Android itself or the way the io.grpc.binder transport uses it.
“The caller does not have permission to execute the specified operation …”
   </td>
5. One of the new [Safer Intents](https://developer.android.com/about/versions/15/behavior-changes-15#safer-intents) rules is violated. Most commonly, the bind `Intent` specifies a `ComponentName` explicitly but doesn't match any of its &lt;intent-filter&gt;s. 
   </td>
   </td>
   </td>
   <td>1
   </td>
In contrast, for example, even though error case 19 and 20 both map to the status code (`CANCELLED`), they are not ambiguous because we see no reason that clients would want to distinguish them. In both cases, clients will simply give up on the request.
   </td>


Status code mappings: 
Status code mapping: **CANCELLED**

<table>

   </td>
  </tr>
   <td>Flow-control protocol violation

   </td>
   <td>2
Only error cases 12 - 14 remain, making `PERMISSION_DENIED` unambiguous for the purpose of error handling. Reasonable client apps can handle it in a generic way by displaying an error message and/or proceeding with degraded functionality.

  <tr>
   <td>Binder transaction buffer overflow
4. The target package is not visible to the client due to [Android 11 package visibility rules](https://developer.android.com/training/package-visibility).
   <td>android.os.DeadObjectException
   </td>
   <td>10
3. The target Service is marked as `android:singleton` in the manifest but doesn’t hold the `INTERACT_ACROSS_USERS` permission. 
   <td>So the caller can retry against a new incarnation of the server process
  <tr>
### IBinder.transact() Throws an Exception
1. The target package is not installed
  <tr>
   </td>

`UNIMPLEMENTED` is used here because a retry is likely to fail for the same reason. The most likely root cause for a null binding is an older version of the server app where the `android.app.Service` exists but either doesn’t implement `onBind()` or doesn’t recognize the `grpc.io.action.BIND` Intent action.
According to the [docs](https://developer.android.com/reference/android/content/ServiceConnection#onNullBinding(android.content.ComponentName)): “Called when the service being bound has returned null from its `onBind()` method. This indicates that the attempting service binding represented by this `ServiceConnection` will never become usable.”

   </td>

   <td rowspan="3" >15
Unfortunately `UNIMPLEMENTED` doesn’t capture (3) but none of the other canonical status codes do either and we expect this case to be extremely rare.
   <td rowspan="3" >Server process crashed or killed with request in flight.

   </td>
  <tr>
#### Ambiguity of PERMISSION_DENIED and Mitigations

   <td><strong>Expected Client Handling</strong>
<p>

   <td rowspan="7" >bindService() returns false
   </td>
   </td>
Status code mapping: **UNAVAILABLE**
   </td>
   </td>
  </tr>
   <td>Method not found on the io.grpc.Server (old version of server app?)
   </td>
   </td>
   </td>
## Status Code Mapping
   <td>N/A
   <td>onDisconnected() ServiceConnection callback
   </td>
  </tr>
   </td>
   </td>
   <td>Prompt the user to grant the needed Android permission
   <td>The whole server app or the target android.app.Service was disabled
   </td>
   <td>13
   </td>
   <td>Old version of the server app doesn’t declare the target android.app.Service in its manifest.
   </td>
   <td>Target android.app.Service requires an &lt;android:permission&gt; that client doesn’t hold. 
   <td>12
Status Code mapping: **INTERNAL**. These cases should be impossible. 
   <td>14
   <td>Server Android UID not allowed by client’s SecurityPolicy

  </tr>
   <td rowspan="6" >Retry with exponential backoff and deadline (see <a href="https://grpc.github.io/grpc-java/javadoc/io/grpc/ManagedChannelBuilder.html#enableRetry--">ManagedChannelBuilder#enableRetry()</a>
   <td>Give up - This is an error in the client manifest.


<p>
</table>
`UNAVAILABLE` is the best mapping since a retry is likely to succeed in the near future once the server application finishes updating. 

  <tr>
The calling Activity or Service Context might be destroyed with a gRPC request in flight. Apps should cease operations when the Context hosting it goes away and this includes cancelling any outstanding RPCs.  
   </td>

3. The target package requests dangerous permissions but targets sdk &lt;= M and therefore requires a permissions review, but the caller is not running in the foreground and so it would be inappropriate to launch the review UI.
  </tr>
   </td>
Server apps can avoid error case 10 by never reusing an android.app.Service as a gRPC host if it has ever been android:exported=false in some previous app version. Instead they should simply create a new android.app.Service for this purpose.
