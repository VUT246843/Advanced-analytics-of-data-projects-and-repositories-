 * <p>Configuration is stored in {@link CallOptions} and is passed to the {@link Channel} when
import com.google.errorprone.annotations.CheckReturnValue;

   * @param channel the channel that this stub will use to do communications
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11021")
   * @since 1.1.0
  /**
    return build(newChannel, callOptions);
  public final S withDeadlineAfter(long duration, TimeUnit unit) {
  /**
 *
   * Returns a new stub that uses the given call credentials.
 */
  public final S withWaitForReady() {
   * @param channel the channel that this stub will use to do communications
    T newStub(Channel channel, CallOptions callOptions);
import io.grpc.Channel;
    return build(channel, callOptions.withDeadline(deadline));
   * Returns a new stub that limits the maximum acceptable message size from a remote peer.
import javax.annotation.Nullable;
   * Returns a new stub that has the given interceptors attached to the underlying channel.
    return build(channel, callOptions.withCompression(compressorName));
import io.grpc.ManagedChannelBuilder;
   * use {@link #withInterceptors}.
  public final CallOptions getCallOptions() {
   *

  public static <T extends AbstractStub<T>> T newStub(
   * @param value the value for the key
    return build(channel, callOptions.withWaitForReady());
   * Sets a custom option to be passed to client interceptors on the channel
  /**
   */
   */
   * @since 1.0.0
 *
    return build(channel, callOptions.withOnReadyThreshold(numBytes));
  public static <T extends AbstractStub<T>> T newStub(
  @Deprecated // use withInterceptors() instead
import io.grpc.ExperimentalApi;
   *
import static io.grpc.InternalTimeUtils.convert;
    this.callOptions = checkNotNull(callOptions, "callOptions");
import io.grpc.Deadline;


 */
   * @since 1.0.0
   *
   * @since 1.0.0
import java.util.concurrent.TimeUnit;
  /**
   *
   * @since 1.8.0
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1869")
 * and may be done before every RPC, such as would be common when using {@link #withDeadlineAfter}.
 * performing an RPC.
   *  Set's the compressor name to use for the call.  It is the responsibility of the application
  /**
  public final S withChannel(Channel newChannel) {
   *
   * @since 1.26.0
  }
   * @param callOptions the runtime call options to be applied to every call on this stub
  /**

 * to create a real channel suitable for testing. It is also possible to mock Channel instead.

    return build(channel, callOptions.withOption(key, value));
import io.grpc.ClientInterceptor;
  public final S withMaxOutboundMessageSize(int maxSize) {
}
   *
  }

  public interface StubFactory<T extends AbstractStub<T>> {

   * @since 1.0.0
   * @since 1.0.0
   * Constructor for use by subclasses.
   * @param channel the channel that this stub will use to do communications

 *
   * queues the RPC until an attempt to connect has completed, but fails RPCs without sending them
   * @since 1.1.0
  protected AbstractStub(Channel channel, CallOptions callOptions) {
      StubFactory<T> factory, Channel channel, CallOptions callOptions) {
  }
  }
   *

  public final S withExecutor(Executor executor) {
  /**
  }
  /**
import java.util.concurrent.Executor;
   * @since 1.0.0
   * Returns a new stub with an absolute deadline.
   * Returns a new stub with a deadline that is after the given {@code duration} from now.

   * Returns a new stub with the given channel for the provided method configurations.
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11657")
 * @since 1.0.0
  }
  }
   */
   * Returns a new stub with the given channel for the provided method configurations.
   * Returns a new stub that uses the given channel.
   *
   * @since 1.1.0
  /**
   * @param compressorName the name (e.g. "gzip") of the compressor to use.
   */
  }
@ThreadSafe
   */
   *
   */
   * recommended way of setting a new deadline,
import io.grpc.CallCredentials;
 * Unless required by applicable law or agreed to in writing, software
    return build(channel, callOptions.withMaxOutboundMessageSize(maxSize));
  }
   * Returns a new stub that limits the maximum number of bytes per stream in the queue.
   */
public abstract class AbstractStub<S extends AbstractStub<S>> {
  }
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2563")
 * <p>DO NOT MOCK: Customizing options doesn't work properly in mocks. Use InProcessChannelBuilder
   */
   * take effect for blocking calls.
  /**
  }
import io.grpc.ClientInterceptors;

   *
  /**
import java.time.Duration;
   */
    return callOptions;

import javax.annotation.concurrent.ThreadSafe;
  }
   * if unable to connect.
   *
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
   * @since 1.0.0
import static com.google.common.base.Preconditions.checkNotNull;
   * @param channel the channel that this stub will use to do communications
   * Returns a new stub with the given executor that is to be used instead of the default one
   * specified with {@link ManagedChannelBuilder#executor}. Note that setting this option may not
   * @param callOptions the runtime call options to be applied to every call on this stub
   * @since 1.0.0

  public final S withCompression(String compressorName) {
   * @since 1.26.0
import io.grpc.CallOptions;
   * @param callOptions the runtime call options to be applied to every call on this stub
   * Returns a new stub that uses
  /**
/**
   * @since 1.0.0
  }
   * <p>This method is vestigial and is unlikely to be useful.  Instead, users should prefer to
   *
  }
   * @param deadline the deadline or {@code null} for unsetting the deadline.
  }
    return build(channel, callOptions.withDeadlineAfter(duration, unit));
  public final S withDeadline(@Nullable Deadline deadline) {
    return build(ClientInterceptors.intercept(channel, interceptors), callOptions);
  }
   *
 * distributed under the License is distributed on an "AS IS" BASIS,
   * The underlying channel of the stub.

   */
  /**
 * Common base type for stub implementations. Stub configuration is immutable; changing the
   * <p>This is mostly used for propagating an existing deadline. {@link #withDeadlineAfter} is the
  /**
 * You may obtain a copy of the License at

    return channel;
   */
  public final S withOnReadyThreshold(int numBytes) {
   */
   * @param channel the channel that this stub will use to do communications

   *  this is the compressor used by the stub to compress messages to the server.
/*
   * @param key the option being set
  }
   *  to make sure the server supports decoding the compressor picked by the client.  To be clear,

   * dramatically increase the latency of the RPC, but avoids failing "unnecessarily." The default
  /**
    return build(channel, callOptions.withExecutor(executor));
   *
   *
  }
  public final <T> S withOption(CallOptions.Key<T> key, T value) {
  private final Channel channel;
   * Returns a new stub that limits the maximum acceptable message size to send a remote peer.
   * @see CallOptions#withDeadlineAfter
   *

 * Copyright 2014 The gRPC Authors
   * Returns a new stub with the given channel for the provided method configurations.
  protected abstract S build(Channel channel, CallOptions callOptions);
@CheckReturnValue
   *
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2563")
  private final CallOptions callOptions;
    return withDeadlineAfter(convert(duration), TimeUnit.NANOSECONDS);
   * @since 1.0.0
 * you may not use this file except in compliance with the License.
  public final S withInterceptors(ClientInterceptor... interceptors) {
   * <p>If unset, the {@link ManagedChannelBuilder#maxInboundMessageSize(int)} limit is used.
  public final S withMaxInboundMessageSize(int maxSize) {
   * @since 1.1.0
   */

    return factory.newStub(channel, callOptions);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * configuration returns a new stub with updated configuration. Changing the configuration is cheap
   */
   * Constructor for use by subclasses, with the default {@code CallOptions}.
 * limitations under the License.
   */

  /**
  /**
   */
  /**
   * A factory class for stub.
   * <a href="https://github.com/grpc/grpc/blob/master/doc/wait-for-ready.md">'wait for ready'</a>

  }
   * The {@code CallOptions} of the stub.
    return build(channel, callOptions.withMaxInboundMessageSize(maxSize));
    return build(channel, callOptions.withCallCredentials(credentials));
  }
   *
    this(channel, CallOptions.DEFAULT);
   */
 * @param <S> the concrete type of this stub.
 *
   *
   * @since 1.0.0
   *

  public final Channel getChannel() {
package io.grpc.stub;
   * @since 1.0.0
   *
  /**
   * @param factory the factory to create a stub
  public final S withCallCredentials(CallCredentials credentials) {
   * @since 1.26.0

 *     http://www.apache.org/licenses/LICENSE-2.0
  @IgnoreJRERequirement
      StubFactory<T> factory, Channel channel) {
  protected AbstractStub(Channel channel) {
 *
   *
   *
   * for the call. Wait-for-ready queues the RPC until a connection is available. This may
   */
 * See the License for the specific language governing permissions and
    return newStub(factory, channel, CallOptions.DEFAULT);
  public final S withDeadlineAfter(Duration duration) {
   */
   */
  /**
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
   * {@link io.grpc.ClientInterceptor} via the CallOptions parameter.

   * @param factory the factory to create a stub
    this.channel = checkNotNull(channel, "channel");
