  }
    assertSame(reply1, reply2);
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
    Truth.assertThat(cache.internalCache).isEmpty();

    HelloReply reply1 =
              HelloReply.newBuilder().setMessage("Hello " + req.getName() + " " + count++).build();
        public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
  @Test
    HelloReply reply1 =
    HelloReply reply1 =

      Metadata.Key.of("cache-control", Metadata.ASCII_STRING_MARSHALLER);

    sleepAtLeast(1001);
import static org.junit.Assert.fail;
  public void requestWithOnlyIfCachedOption_usesCache() {
  @Test
        internalCache =
        ClientCalls.blockingUnaryCall(

  }

    cacheControlDirectives.add("no-cache");
        ClientCalls.blockingUnaryCall(
import java.util.Map;
  public void requestWithOnlyIfCachedOption_unavailableIfNotInCache() {
        ClientCalls.blockingUnaryCall(
  private final GreeterGrpc.GreeterImplBase greeterServiceImpl =
    assertSame(reply1, reply2);
import io.grpc.examples.helloworld.HelloReply;
    HelloReply reply1 =

  @Test

      assertEquals(
  @Test
  public void safeCallsAreCached() {
import io.grpc.stub.StreamObserver;
        cache.removedKeys.get(0));
            ServerInterceptors.intercept(greeterServiceImpl, injectCacheControlInterceptor));
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
    }
        AnotherGreeterGrpc.getSayHelloMethod().toBuilder().setSafe(true).build();
    assertNotEquals(reply1, reply2);
            ServerCallHandler<ReqT, RespT> next) {
            message);
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message));
        ClientCalls.blockingUnaryCall(
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);

    HelloReply reply2 =

    public void put(

        ClientCalls.blockingUnaryCall(
          HelloReply reply =
  }
          responseObserver.onCompleted();
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
        ClientCalls.blockingUnaryCall(


      fail("Expected call to fail");
    @Override
    public SafeMethodCachingInterceptor.Value get(SafeMethodCachingInterceptor.Key key) {
    private List<SafeMethodCachingInterceptor.Key> removedKeys =
    // Wait for cache entry to expire
        reply1,
            new HashMap<SafeMethodCachingInterceptor.Key, SafeMethodCachingInterceptor.Value>();
    assertNotEquals(

            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message));
            GreeterGrpc.getSayHelloMethod().getFullMethodName(), message),
    HelloReply reply3 =
    HelloReply reply1 =
  public void differentMethodCallsAreNotConflated() {
        public void sayAnotherHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {


    private Map<SafeMethodCachingInterceptor.Key, SafeMethodCachingInterceptor.Value>
          responseObserver.onNext(reply);

        new SafeMethodCachingInterceptor.Key(
import io.grpc.Metadata;
    sleepAtLeast(1001);
    baseChannel.shutdown();
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
  public void safeCallsAreCachedWithCopiedMethodDescriptor() {
  }
        private int count = 1;

          message);
        ClientCalls.blockingUnaryCall(
          sre.getStatus().getDescription());
    assertSame(reply1, reply2);
  }
  private static void sleepAtLeast(long millis) throws InterruptedException {
  private final TestCache cache = new TestCache();
        reply1,
            channelToUse,
import io.grpc.ServerCallHandler;

            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
    Truth.assertThat(cache.internalCache).isEmpty();

              .withOption(SafeMethodCachingInterceptor.NO_CACHE_CALL_OPTION, true)
  @Test
        ClientCalls.blockingUnaryCall(
            channelToUse,
  private final MethodDescriptor<HelloRequest, HelloReply> safeGreeterSayHelloMethod =
    HelloReply reply2 =
  }
    cacheControlDirectives.add("no-transform");
    HelloReply reply1 =
      new ServerInterceptor() {
          responseObserver.onCompleted();
  public void afterResponseMaxAge_cacheEntryInvalidated() throws Exception {
      new AnotherGreeterGrpc.AnotherGreeterImplBase() {
import io.grpc.Status;
        ClientCalls.blockingUnaryCall(
import org.junit.Test;
  @Test
import java.util.concurrent.TimeUnit;

            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
    GreeterGrpc.GreeterBlockingStub stub = GreeterGrpc.newBlockingStub(channelToUse);
    HelloReply reply2 =
    assertNotEquals(reply1, reply2);
    channelToUse = ClientInterceptors.intercept(baseChannel, interceptorWithCustomMaxAge);
  @Test
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
            message);
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
      delay = end - System.nanoTime();

import java.util.ArrayList;
    assertNotEquals(reply1, reply2);
import io.grpc.examples.helloworld.GreeterGrpc;
    HelloReply reply1 =
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
          channelToUse,
  public void responseNoStoreDirective_notCached() throws Exception {
        ClientCalls.blockingUnaryCall(
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
      GreeterGrpc.getSayHelloMethod().toBuilder().setSafe(true).build();
                @Override
        ClientCalls.blockingUnaryCall(
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);

  }
    }
    HelloReply reply1 =
        ClientCalls.blockingUnaryCall(
  public void setUp() throws Exception {
  public void responseMaxAge_caseInsensitive() throws Exception {
  public void invalidResponseMaxAge_usesDefault() throws Exception {
        ClientCalls.blockingUnaryCall(
        SafeMethodCachingInterceptor.newSafeMethodCachingInterceptor(cache, 1);
  }
  @Test

    cacheControlDirectives.add("no-store , no-cache");
      removedKeys.add(key);
                  for (String cacheControlDirective : cacheControlDirectives) {
import io.grpc.ManagedChannel;
    assertNotEquals(reply1, reply2);
          responseObserver.onNext(reply);
  public void responseMaxAgeZero_notAddedToCache() throws Exception {
          CallOptions.DEFAULT

    @Override
  }
        ClientCalls.blockingUnaryCall(
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
        ClientCalls.blockingUnaryCall(

    sleepAtLeast(1001);
  @Test
        ClientCalls.blockingUnaryCall(
    @Override
        ClientCalls.blockingUnaryCall(
          HelloReply reply =
import io.grpc.stub.ClientCalls;
    }
            CallOptions.DEFAULT,
                    headers.put(CACHE_CONTROL_METADATA_KEY, cacheControlDirective);
    @Override
      new GreeterGrpc.GreeterImplBase() {
    HelloReply reply2 =
    Truth.assertThat(cache.removedKeys).isEmpty();
    Truth.assertThat(cache.removedKeys).isEmpty();
    assertNotEquals(reply1, reply2);
      assertEquals(Status.UNAVAILABLE.getCode(), sre.getStatus().getCode());
        ClientCalls.blockingUnaryCall(
        ClientCalls.blockingUnaryCall(
    // Wait for cache entry to expire

            channelToUse, anotherSafeMethod, CallOptions.DEFAULT, message);
    Truth.assertThat(cache.internalCache).isEmpty();
    HelloReply reply1 =
    HelloReply reply2 = stub.sayHello(message);
          CallOptions.DEFAULT.withOption(
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
        ClientCalls.blockingUnaryCall(
    while (delay > 0) {



    Truth.assertThat(cache.removedKeys).hasSize(1);
    Truth.assertThat(cache.internalCache).isEmpty();
            CallOptions.DEFAULT.withOption(SafeMethodCachingInterceptor.NO_CACHE_CALL_OPTION, true),
    Truth.assertThat(cache.removedKeys).isEmpty();
      ClientCalls.blockingUnaryCall(
    Truth.assertThat(cache.internalCache).hasSize(1);
      internalCache.put(key, value);
    HelloReply reply2 =
    HelloReply reply2 =


  }


  }
import java.util.List;
      ClientCalls.blockingUnaryCall(
  @Test

import io.grpc.examples.helloworld.HelloRequest;
        new SafeMethodCachingInterceptor.Key(
  private static final Metadata.Key<String> CACHE_CONTROL_METADATA_KEY =
  @Test
        ClientCalls.blockingUnaryCall(
          safeGreeterSayHelloMethod,
    HelloReply reply1 =

    cacheControlDirectives.add("MaX-aGe=0");
    assertEquals(
    SafeMethodCachingInterceptor interceptorWithCustomMaxAge =
  @Test
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
  @Before
import io.grpc.ClientInterceptors;
            GreeterGrpc.getSayHelloMethod().getFullMethodName(), message),
    Truth.assertThat(cache.removedKeys).isEmpty();
    SafeMethodCachingInterceptor interceptor =
  public void responseMustRevalidateDirective_isIgnored() throws Exception {
                }

    cacheControlDirectives.add("No-CaCHe");
    } catch (StatusRuntimeException sre) {
        }
      };
    channelToUse = ClientInterceptors.intercept(baseChannel, interceptor);
public class SafeMethodCachingInterceptorTest {
    assertNotEquals(reply1, reply2);

import static org.junit.Assert.assertSame;
  public void differentServiceCallsAreNotConflated() {
    Truth.assertThat(cache.internalCache).isEmpty();
                public void sendHeaders(Metadata headers) {
    HelloReply reply2 =
        @Override
        ClientCalls.blockingUnaryCall(
    channelToUse = ClientInterceptors.intercept(baseChannel, interceptorWithCustomMaxAge);
    assertNotEquals(
  }
        ClientCalls.blockingUnaryCall(
        .addService(
    assertEquals(
                  .setMessage("Hello again " + req.getName() + " " + count++)
        }
    assertNotEquals(reply1, reply2);
    Truth.assertThat(cache.removedKeys).hasSize(1);

    long end = System.nanoTime() + delay;
import io.grpc.ServerCall;
import io.grpc.Channel;
    HelloReply reply1 =
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
    }
import org.junit.Before;
  }
  @After
              HelloReply.newBuilder().setMessage("Hey " + req.getName() + " " + count++).build();

    Truth.assertThat(cache.removedKeys).hasSize(1);
    assertNotEquals(reply1, reply2);
    HelloReply reply2 =

        ClientCalls.blockingUnaryCall(
  private final HelloRequest message = HelloRequest.newBuilder().setName("Test Name").build();
      internalCache.remove(key);
        ClientCalls.blockingUnaryCall(
              HelloReply.newBuilder()
  @Test
  @Test
            safeGreeterSayHelloMethod,
        @Override
              .withOption(SafeMethodCachingInterceptor.ONLY_IF_CACHED_CALL_OPTION, true),
    HelloReply reply2 =
        ClientCalls.blockingUnaryCall(
          sre.getStatus().getDescription());
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
  }
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
    MethodDescriptor<HelloRequest, HelloReply> anotherSafeMethod =

    HelloReply reply2 =
        @Override
    HelloReply reply1 =
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);

        ClientCalls.blockingUnaryCall(
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
    HelloReply reply2 =

  public void requestWithNoCacheOptionSkipsCache() {

  }
  public void afterDefaultMaxAge_cacheEntryInvalidated() throws Exception {

          "Unsatisfiable Request (no-cache and only-if-cached conflict)",
    }
import io.grpc.ServerInterceptors;
    HelloReply reply1 =
            GreeterGrpc.getSayHelloMethod().getFullMethodName(), message),
  }
    Truth.assertThat(cache.internalCache).isEmpty();

  }
        @Override
  private static class TestCache implements SafeMethodCachingInterceptor.Cache {

    grpcServerRule.getServiceRegistry().addService(anotherGreeterServiceImpl);
    long delay = TimeUnit.MILLISECONDS.toNanos(millis);
        ClientCalls.blockingUnaryCall(

package io.grpc.clientcacheexample;



  @Test
    Truth.assertThat(cache.internalCache).isEmpty();
      };
        ClientCalls.blockingUnaryCall(
          responseObserver.onCompleted();
            CallOptions.DEFAULT.withOption(
        cache.removedKeys.get(0));
    sleepAtLeast(1001);
    HelloReply reply1 =
  public void cacheHit_doesNotResetExpiration() throws Exception {
        ClientCalls.blockingUnaryCall(
import io.grpc.StatusRuntimeException;
    }

    Truth.assertThat(cache.removedKeys).isEmpty();

                SafeMethodCachingInterceptor.ONLY_IF_CACHED_CALL_OPTION, true),
              requestHeaders);

    assertNotEquals(reply1, reply2);

    cacheControlDirectives.add("must-revalidate");
                  super.sendHeaders(headers);
            channelToUse, anotherSafeMethod, CallOptions.DEFAULT, message);
    cacheControlDirectives.add("max-age=1");
    assertNotEquals(reply1, reply2);
import io.grpc.MethodDescriptor;
    baseChannel = grpcServerRule.getChannel();

  @Test
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);


    assertNotEquals(reply1, reply3);
        cache.removedKeys.get(0));
        ClientCalls.blockingUnaryCall(
          "Unsatisfiable Request (only-if-cached set, but value not in cache)",

import com.google.common.truth.Truth;
    HelloReply reply2 =
            final Metadata requestHeaders,
  @Test
        ClientCalls.blockingUnaryCall(
      fail("Expected call to fail");

            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
import org.junit.Rule;
  @Rule public final GrpcServerRule grpcServerRule = new GrpcServerRule().directExecutor();
  }
        new SafeMethodCachingInterceptor.Key(
    assertNotEquals(
        }
    Truth.assertThat(cache.removedKeys).isEmpty();
  }
  private final List<String> cacheControlDirectives = new ArrayList<>();
                  }
            safeGreeterSayHelloMethod,
    assertNotEquals(reply1, reply2);
    HelloReply reply1 =
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
    Truth.assertThat(cache.removedKeys).isEmpty();
    try {
        public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {

    assertSame(reply1, reply2);
    HelloReply reply1 = stub.sayHello(message);
import io.grpc.ForwardingServerCall;
    Truth.assertThat(cache.internalCache).isEmpty();
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
    try {
        ClientCalls.blockingUnaryCall(
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
  public void responseNoCacheDirective_notCached() throws Exception {

      assertEquals(
    HelloReply reply1 =
import org.junit.After;
  @Test

import io.grpc.testing.GrpcServerRule;

            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
      return internalCache.get(key);
    assertEquals(reply1, reply2);
    HelloReply reply1 =
  public void unsafeCallsAreNotCached() {
    HelloReply reply2 =
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
    grpcServerRule
    HelloReply reply1 =

  public void requestWithNoCacheAndOnlyIfCached_fails() {
        ClientCalls.blockingUnaryCall(
          safeGreeterSayHelloMethod,
  }
        SafeMethodCachingInterceptor.newSafeMethodCachingInterceptor(cache, 1);
  @Test
        public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
        SafeMethodCachingInterceptor.newSafeMethodCachingInterceptor(cache);
  @Test
    assertSame(reply1, reply2);
      assertEquals(Status.UNAVAILABLE.getCode(), sre.getStatus().getCode());
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
    cacheControlDirectives.add("max-age=0");
    HelloReply reply2 =


    HelloReply reply2 =
        GreeterGrpc.getSayAnotherHelloMethod().toBuilder().setSafe(true).build();
import static org.junit.Assert.assertNotEquals;
  public void separateResponseCacheControlDirectives_parsesWithoutError() throws Exception {
import io.grpc.CallOptions;
          responseObserver.onNext(reply);
    HelloReply reply2 =
  public void responseNoCache_caseInsensitive() throws Exception {

    cacheControlDirectives.add("max-age=1,no-store , no-cache");
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
  }
    cacheControlDirectives.add("no-store");
        }
  private ManagedChannel baseChannel;

    cacheControlDirectives.add("max-age=-10");
          message);
import io.grpc.ServerInterceptor;

    assertNotEquals(reply1, reply2);
  public void responseNoTransformDirective_notCached() throws Exception {
  }
  }
    cacheControlDirectives.add("max-age=1");
    SafeMethodCachingInterceptor interceptorWithCustomMaxAge =
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
    assertSame(reply1, reply3);
        ClientCalls.blockingUnaryCall(
    Truth.assertThat(cache.removedKeys).isEmpty();
    assertSame(reply1, reply2);
import java.util.HashMap;
        ClientCalls.blockingUnaryCall(

    public void clear() {}

    Truth.assertThat(cache.removedKeys).hasSize(1);
        private int count = 1;
    cacheControlDirectives.add("max-age=1");
import static org.junit.Assert.assertEquals;

  private Channel channelToUse;
            ServerCall<ReqT, RespT> call,
          return next.startCall(
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message));
        ClientCalls.blockingUnaryCall(
import io.grpc.examples.helloworld.AnotherGreeterGrpc;

              },
  @Test

            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
    // Wait for cache entry to expire
  private ServerInterceptor injectCacheControlInterceptor =
    assertEquals(
}
  private final AnotherGreeterGrpc.AnotherGreeterImplBase anotherGreeterServiceImpl =
      };
        ClientCalls.blockingUnaryCall(
    HelloReply reply3 =

    HelloReply reply2 =

          HelloReply reply =
  @Test
        SafeMethodCachingInterceptor.Key key, SafeMethodCachingInterceptor.Value value) {
    MethodDescriptor<HelloRequest, HelloReply> anotherSafeMethod =
        reply1,
    assertNotEquals(reply1, reply2);
            safeGreeterSayHelloMethod.toBuilder().build(),
        ClientCalls.blockingUnaryCall(
    assertSame(reply1, reply2);
    HelloReply reply2 =


            message);
        ClientCalls.blockingUnaryCall(
    public void remove(SafeMethodCachingInterceptor.Key key) {
  public void combinedResponseCacheControlDirectives_parsesWithoutError() throws Exception {
        .getServiceRegistry()
        ClientCalls.blockingUnaryCall(
        ClientCalls.blockingUnaryCall(

  }

  public void tearDown() {
  }
            channelToUse, safeGreeterSayHelloMethod, CallOptions.DEFAULT, message);
    HelloReply reply2 =
        new ArrayList<SafeMethodCachingInterceptor.Key>();
            channelToUse,

          channelToUse,
        ClientCalls.blockingUnaryCall(
                  .build();
    } catch (StatusRuntimeException sre) {
    HelloReply reply1 =
              SafeMethodCachingInterceptor.ONLY_IF_CACHED_CALL_OPTION, true),

      TimeUnit.NANOSECONDS.sleep(delay);

  }

              new ForwardingServerCall.SimpleForwardingServerCall<ReqT, RespT>(call) {

