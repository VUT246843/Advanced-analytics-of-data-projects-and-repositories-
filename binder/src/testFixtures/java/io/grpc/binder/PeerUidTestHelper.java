   */
  ;

  public static ServerInterceptor newTestPeerIdentifyingServerInterceptor() {
import io.grpc.Metadata;


  public static final Metadata.Key<Integer> UID_KEY =

import io.grpc.Context;
import io.grpc.ServerInterceptor;
        }
}
              Context.current().withValue(PeerUids.REMOTE_PEER, new PeerUid(headers.get(UID_KEY)));


   * testing of gRPC/binder services that depend on {@link PeerUids}.
    return new ServerInterceptor() {
import io.grpc.ServerCallHandler;
public final class PeerUidTestHelper {

   * Creates an interceptor that associates the {@link PeerUids#REMOTE_PEER} key in the request

    }
        if (headers.containsKey(UID_KEY)) {
      Metadata.Key.of("binder-remote-uid-for-unit-testing", PeerUidTestMarshaller.INSTANCE);
import io.grpc.Contexts;
    }
import io.grpc.ServerCall;
          return Contexts.interceptCall(context, call, headers, next);
          ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
  /** The UID of the calling package is set with the value of this key. */
/** Class which helps set up {@link PeerUids} to be used in tests. */
          Context context =
   * {@link Context} with a UID provided by the client in the {@link #UID_KEY} request header, if
    @Override
   * <p>The returned interceptor works with any gRPC transport but is meant for in-process unit
   * present.
   *
    @Override
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(

      @Override
      }
package io.grpc.binder;
      return Integer.parseInt(serialized);
  /**
    };
      return value.toString();
  }
    public static final PeerUidTestMarshaller INSTANCE = new PeerUidTestMarshaller();
    public Integer parseAsciiString(String serialized) {
    public String toAsciiString(Integer value) {
  private static class PeerUidTestMarshaller implements Metadata.AsciiMarshaller<Integer> {
        return next.startCall(call, headers);
  private PeerUidTestHelper() {}
  }
