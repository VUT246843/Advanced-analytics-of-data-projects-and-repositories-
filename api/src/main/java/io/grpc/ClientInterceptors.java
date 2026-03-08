            Status.fromThrowable(e),
 *
      channel = new InterceptorChannel(channel, interceptor);
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    @Override
        };
   * given channel. The first interceptor will have its {@link ClientInterceptor#interceptCall}
      return delegate;
   * Create a new {@link Channel} that will call {@code interceptors} before starting a call on the
   * allowed.
      }


              }
   * @return a new channel instance with the interceptors applied.
import com.google.common.base.Preconditions;
   * given channel. The first interceptor will have its {@link ClientInterceptor#interceptCall}
/*
  public abstract static class CheckedForwardingClientCall<ReqT, RespT>
            wrappedCall.sendMessage(wReq);
 *
    /**
     * called multiple times.
      final ClientInterceptor interceptor,
  }
  };
      return interceptor.interceptCall(method, callOptions, channel);
    Collections.reverse(copy);
  /**
   * called first.

    List<? extends ClientInterceptor> copy = new ArrayList<>(interceptors);
    private ClientCall<ReqT, RespT> delegate;
    private final Channel channel;

        delegate = (ClientCall<ReqT, RespT>) NOOP_CALL;
            }, headers);
      extends io.grpc.ForwardingClientCall<ReqT, RespT> {
  private static class InterceptorChannel extends Channel {
   */
        // Because start() doesn't throw, the caller may still try to call other methods on this
        throws Exception;
  public static Channel interceptForward(Channel channel,

    @Override
   * {@code WRespT} before passing them into the {@code interceptor}.
 * See the License for the specific language governing permissions and
          public void start(final Listener<RespT> responseListener, Metadata headers) {
   * Creates a new ClientInterceptor that transforms requests into {@code WReqT} and responses into
    }
      @Override
   * Create a new {@link Channel} that will call {@code interceptors} before starting a call on the
          @Override
      return false;
import java.util.Arrays;
        checkedStart(responseListener, headers);
    @SuppressWarnings("unchecked")
    public final void start(Listener<RespT> responseListener, Metadata headers) {
            trailers != null ? trailers : new Metadata()
    /**
    protected abstract void checkedStart(Listener<RespT> responseListener, Metadata headers)
 */
      final Marshaller<WReqT> reqMarshaller,
              }
 * you may not use this file except in compliance with the License.

      try {
     *
   * @return a new channel instance with the interceptors applied.
  }

    return channel;
import java.util.ArrayList;
                                         List<? extends ClientInterceptor> interceptors) {
    protected CheckedForwardingClientCall(ClientCall<ReqT, RespT> delegate) {
    }
import io.grpc.MethodDescriptor.Marshaller;
   * exception other than those caused by misuse, e.g., {@link IllegalStateException}.  {@code
          final MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {

    private final ClientInterceptor interceptor;
 */
 * distributed under the License is distributed on an "AS IS" BASIS,
   * @param interceptors a list of interceptors to bind to {@code channel}.
                return responseListener;
   * <p>{@link ClientCall#start(ClientCall.Listener, Metadata)} should not throw any

   * @return a new channel instance with the interceptors applied.

     * responseListener}.  Exceptions <em>must not</em> be thrown after calling {@code
    }
package io.grpc;
      this.interceptor = Preconditions.checkNotNull(interceptor, "interceptor");
   * @param interceptors array of interceptors to bind to {@code channel}.
     * Subclasses implement the start logic here that would normally belong to {@code start()}.
    public void cancel(String message, Throwable cause) {}
    public boolean isReady() {
import java.util.Collections;
import java.util.List;
 *     http://www.apache.org/licenses/LICENSE-2.0
        // IllegalStateException because delegate().start() was not called. We switch the delegate
    Preconditions.checkNotNull(channel, "channel");
  }
   * given channel. The last interceptor will have its {@link ClientInterceptor#interceptCall}
  /**

          @Override
            WReqT wReq = reqMarshaller.parse(bytes);
    }
      this.delegate = delegate;
          protected ClientCall<?, ?> delegate() {
     * this.delegate().start()}, as this can result in {@link ClientCall.Listener#onClose} being
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
   *
  /**
/**
   * called first.

  static <WReqT, WRespT> ClientInterceptor wrapClientInterceptor(
     * may safely be thrown prior to calling {@code this.delegate().start()}. Such exceptions will
    private InterceptorChannel(Channel channel, ClientInterceptor interceptor) {
  private ClientInterceptors() {}
   */
 * limitations under the License.
              @Override
  public static Channel interceptForward(Channel channel, ClientInterceptor... interceptors) {
 * Copyright 2014 The gRPC Authors
        );
   * @param interceptors array of interceptors to bind to {@code channel}.
    for (ClientInterceptor interceptor : interceptors) {
            InputStream bytes = method.getRequestMarshaller().stream(message);
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions) {
 * Utility methods for working with {@link ClientInterceptor}s.
   * CheckedForwardingClientCall} provides {@code checkedStart()} in which throwing exceptions is
   */
        return new PartialForwardingClientCall<ReqT, RespT>() {
              protected Listener<?> delegate() {
     * be handled by {@code CheckedForwardingClientCall} and be delivered to {@code
                InputStream bytes = respMarshaller.stream(wMessage);
                RespT message = method.getResponseMarshaller().parse(bytes);
  }


    public <ReqT, RespT> ClientCall<ReqT, RespT> newCall(
    protected final ClientCall<ReqT, RespT> delegate() {
    @Override

        final ClientCall<WReqT, WRespT> wrappedCall =

        final MethodDescriptor<WReqT, WRespT> wrappedMethod =

   * call listener.
  // Prevent instantiation
 * You may obtain a copy of the License at
   *
              public void onMessage(WRespT wMessage) {
     * Always returns {@code false}, since this is only used when the startup of the {@link

   * @param interceptors a list of interceptors to bind to {@code channel}.

    @Override
    @Override
   */
  private static final ClientCall<Object, Object> NOOP_CALL = new ClientCall<Object, Object>() {
        // to a NO-OP one to prevent the IllegalStateException. The user will finally get notified
   *
 * Licensed under the Apache License, Version 2.0 (the "License");
}
      final Marshaller<WRespT> respMarshaller) {
  /**
      } catch (Exception e) {
    return intercept(channel, Arrays.asList(interceptors));
          }
                responseListener.onMessage(message);
  }
   *
    public String authority() {
    };
    @Override

    @Override
    return new ClientInterceptor() {
   * @return a new channel instance with the interceptors applied.
 * Unless required by applicable law or agreed to in writing, software
    @Override
  }

  /**

     * ClientCall} fails (i.e. the {@link ClientCall} is closed).
  public static Channel intercept(Channel channel, List<? extends ClientInterceptor> interceptors) {
   * Create a new {@link Channel} that will call {@code interceptors} before starting a call on the

   * called first.
    }
   * @param channel the underlying channel to intercept.
    return intercept(channel, copy);

  public static Channel intercept(Channel channel, ClientInterceptor... interceptors) {

   * @param channel the underlying channel to intercept.
   * @param channel the underlying channel to intercept.
    return interceptForward(channel, Arrays.asList(interceptors));
    public void start(Listener<Object> responseListener, Metadata headers) {}
import java.io.InputStream;
   *
    public void sendMessage(Object message) {}
          @Override
   */
     * <p>Implementation should call {@code this.delegate().start()} in the normal path. Exceptions
     */

    @Override
      return channel.authority();
 *
  /**
   * A {@link io.grpc.ForwardingClientCall} that delivers exceptions from its start logic to the
   * given channel. The last interceptor will have its {@link ClientInterceptor#interceptCall}
      }
          public void sendMessage(ReqT message) {
        // call object. Passing these invocations to the original delegate will cause
            return wrappedCall;
              @Override


public class ClientInterceptors {
   * @param channel the underlying channel to intercept.
          }
        responseListener.onClose(
   * called first.
     */
  }
    }
            interceptor.interceptCall(wrappedMethod, callOptions, next);
        // about the error through the listener.
      this.channel = channel;
            wrappedCall.start(new PartialForwardingClientCallListener<WRespT>() {
    public void halfClose() {}
   * Create a new {@link Channel} that will call {@code interceptors} before starting a call on the
          }
    @Override
    public void request(int numMessages) {}
        Metadata trailers = Status.trailersFromThrowable(e);
            method.toBuilder(reqMarshaller, respMarshaller).build();
    }
   */
