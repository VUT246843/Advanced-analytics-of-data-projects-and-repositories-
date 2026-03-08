
    return onReadyThreshold;
  public CallOptions withWaitForReady() {

  @Nullable
    }
   */
     *
  /**
   */
  private final Boolean waitForReady;
        break;
  }
    }
    public static <T> Key<T> createWithDefault(String debugString, T defaultValue) {
    Builder builder = toBuilder(this);
  }
    return streamTracerFactories;
   * {@link ClientCall.Listener#onClose}.
   * Returns the executor override to use for this specific call, or {@code null} if there is no

   */
   *

  }
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.util.Arrays;
    this.deadline = builder.deadline;
  }
   * verification of the overridden value, such as making sure the authority matches the server's
   */

     * Factory method for creating instances of {@link Key}.
    DEFAULT = b.build();
    /**
    Integer onReadyThreshold;
    builder.maxInboundMessageSize = other.maxInboundMessageSize;
    private final T defaultValue;



  public CallOptions withMaxOutboundMessageSize(int maxSize) {
  /**
     * @param debugString a debug string that describes this key.
    Builder builder = new Builder();
   * available. This may dramatically increase the latency of the RPC, but avoids failing
import static com.google.common.base.Preconditions.checkArgument;
  }
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2563")
 *
      this.defaultValue = defaultValue;
  @Nullable
    Integer maxInboundMessageSize;
    Builder builder = toBuilder(this);
   * Returns a new {@code CallOptions} with a {@code ClientStreamTracerFactory} in addition to
    b.streamTracerFactories = Collections.emptyList();
  @Nullable
    /**
    return maxInboundMessageSize;
    private CallOptions build() {
   * TLS certificate.</em>
    int existingIdx = -1;
  public CallOptions clearOnReadyThreshold() {
    builder.maxOutboundMessageSize = maxSize;
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1767")
    return builder.build();
  /**
    return builder.build();
   * Copy CallOptions.
   * call will leave the <a href="https://github.com/grpc/grpc/blob/master/doc/wait-for-ready.md">
    Builder b = new Builder();
   * default to the value set on the {@link ManagedChannelBuilder#maxInboundMessageSize(int)}.
   */

      Preconditions.checkNotNull(debugString, "debugString");
  public Integer getOnReadyThreshold() {
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1767")
   * server is virtually hosting multiple domains and is guaranteed to continue doing so. It is

 * limitations under the License.
   * services, even if those services are hosted on different domain names. That assumes the
    Preconditions.checkNotNull(value, "value");
    Object[][] customOptions;

  static class Builder {
   * rare for a service provider to make such a guarantee. <em>At this time, there is no security
  /**

  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11021")
  }
    return builder.build();

     */
   * considered not ready to send more messages.
/*
  public CallOptions withoutWaitForReady() {
   * <p>It is only safe to call this if the server supports the compression format chosen. There is
  public CallOptions withAuthority(@Nullable String authority) {
  public static final class Key<T> {
   * @since 1.13.0
    Builder builder = toBuilder(this);
    return builder.build();
    }
  /**
   */
    Builder builder = toBuilder(this);
      // Replace an existing option
    Builder builder = toBuilder(this);
    builder.waitForReady = other.waitForReady;
   * A blank {@code CallOptions} that all fields are not set.
     * @deprecated Use {@link #create} or {@link #createWithDefault} instead. This method will
    private Key(String debugString, T defaultValue) {
      return new Key<>(debugString, defaultValue);
 *
   */
   * no negotiation performed; if the server does not support the compression chosen, the call will
   *
    Builder builder = toBuilder(this);

   * Resets to the default number of bytes that must be queued before the
  private final Integer maxInboundMessageSize;
  /**
    }
  private final String authority;
    builder.waitForReady = Boolean.FALSE;
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2563")
  public CallOptions withCallCredentials(@Nullable CallCredentials credentials) {

    this.compressorName = builder.compressorName;
import java.util.List;

        .add("maxOutboundMessageSize", maxOutboundMessageSize)

  public CallOptions withDeadlineAfter(long duration, TimeUnit unit) {
   */

      return debugString;
    return withDeadline(Deadline.after(duration, unit));
   * recommended way of setting a new deadline,
     * @return Key object
   */
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2563")
        .add("deadline", deadline)
    CallCredentials credentials;
    Builder builder = toBuilder(this);
   *
  }
    if (existingIdx == -1) {

  public Deadline getDeadline() {
  public String toString() {
    return builder.build();
    b.customOptions = new Object[0][2];

   * Returns a new {@code CallOptions} with the given call credentials.
    Builder builder = toBuilder(this);

    builder.onReadyThreshold = numBytes;
    }
   * Gets the maximum allowed message size acceptable to send the remote peer.
   * Sets a custom option. Any existing value for the key is overwritten.
import javax.annotation.Nullable;
  /**
   * Returns a new {@code CallOptions} with {@code executor} to be used instead of the default
    return executor;

   * the existing factories.
   * verification of the overridden value, such as making sure the authority matches the server's
      return new Key<>(debugString, defaultValue);
        new ArrayList<>(streamTracerFactories.size() + 1);
   * Specifies how many bytes must be queued before the call is
   */
    builder.onReadyThreshold = other.onReadyThreshold;
      return defaultValue;
  }
    builder.maxInboundMessageSize = maxSize;

        .add("maxInboundMessageSize", maxInboundMessageSize)
     * @since 1.13.0
   */
   */
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2861")
   */
    }
 * The collection of runtime options for a new RPC call.

    builder.streamTracerFactories = Collections.unmodifiableList(newList);
    }
    builder.credentials = other.credentials;

   * <p>This is mostly used for propagating an existing deadline. {@link #withDeadlineAfter} is the
    builder.executor = executor;
/**
      return new CallOptions(this);
    builder.credentials = credentials;
    return builder.build();
     * @param debugString a debug string that describes this key.
   * @param value The option value.
    return maxOutboundMessageSize;
  /**
 * distributed under the License is distributed on an "AS IS" BASIS,
      // Add a new option
      }
   * Returns a new {@code CallOptions} with the given absolute deadline.
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11021")
  /**
    return compressorName;
     */
   */
        .add("callCredentials", credentials)
   *                 positive integer.
   *
  private static Builder toBuilder(CallOptions other) {
     * @param <T> Key type
   * @param numBytes The number of bytes that must be queued. Must be a
  @Nullable
   */
    this.authority = builder.authority;
  public List<ClientStreamTracer.Factory> getStreamTracerFactories() {
  @Override
  @Nullable
  /**
import com.google.errorprone.annotations.CheckReturnValue;

  /**
    this.maxInboundMessageSize = builder.maxInboundMessageSize;

  private final Executor executor;

  /**
    builder.compressorName = compressorName;
import java.util.Collections;
   */
   * call will leave the <a href="https://github.com/grpc/grpc/blob/master/doc/wait-for-ready.md">
    for (int i = 0; i < customOptions.length; i++) {
  @Nullable
    return Boolean.TRUE.equals(waitForReady);
    this.credentials = builder.credentials;
   */
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1869")
        .add("compressorName", compressorName)
   */
  @Nullable
  }
    return builder.build();

   *

   */
        .add("customOptions", Arrays.deepToString(customOptions))
  public boolean isWaitForReady() {
  public <T> CallOptions withOption(Key<T> key, T value) {
   * @param key The option key

  public String getAuthority() {

  @Nullable
    Executor executor;
        return (T) customOptions[i][1];
 */
    return builder.build();
     * @param <T> Key type
  public CallOptions withMaxInboundMessageSize(int maxSize) {
  public String getCompressor() {
   * Returns the call credentials.
    builder.compressorName = other.compressorName;
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2563")
   * @param key Key identifying option
        existingIdx = i;
     * key is {@code null}.
  }
  }
   *
        .toString();
  /**
@CheckReturnValue

  public CallOptions withCompression(@Nullable String compressorName) {
  }
  /**
    Integer maxOutboundMessageSize;
  }
  }
 *
    public String toString() {
  }

  public Executor getExecutor() {
    /**
import com.google.common.base.Preconditions;
    Builder builder = toBuilder(this);
  }
import java.util.concurrent.TimeUnit;
   * Enables <a href="https://github.com/grpc/grpc/blob/master/doc/wait-for-ready.md">
  private final Integer onReadyThreshold;
      }
  }
    return builder.build();
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11021")
  public CallOptions withExecutor(@Nullable Executor executor) {
    Builder builder = toBuilder(this);
    return deadline;
  }
    }
    for (int i = 0; i < customOptions.length; i++) {

  }
   * This method should be rarely used because the default is without 'wait for ready'.

   * Override the HTTP/2 authority the channel claims to be connecting to. <em>This is not
    @Deprecated

        .add("executor", executor != null ? executor.getClass() : null)
    ArrayList<ClientStreamTracer.Factory> newList =
   */
     * @param defaultValue default value to return when value for key not set
   * 'wait for ready'</a> state.
    return builder.build();

  }
}
   * Sets the compression to use for the call.  The compressor must be a valid name known in the
  }
   */
  }
 * Unless required by applicable law or agreed to in writing, software
  }
   * <p>This method doesn't replace existing factories, or try to de-duplicate factories.
     * @return Key object
    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1869")
     * @return Key object
  Boolean getWaitForReady() {
   * Opposite to fail fast.
    checkArgument(maxSize >= 0, "invalid maxsize %s", maxSize);
  private final Deadline deadline;
   */
    this.onReadyThreshold = builder.onReadyThreshold;
  public Integer getMaxInboundMessageSize() {
    builder.deadline = deadline;
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2861")

  @Nullable
   * Returns an immutable list of {@code ClientStreamTracerFactory}s.
     * Factory method for creating instances of {@link Key}.
  @Nullable
   * Returns whether <a href="https://github.com/grpc/grpc/blob/master/doc/wait-for-ready.md">
  /**
   * Override the HTTP/2 authority the channel claims to be connecting to. <em>This is not
 * You may obtain a copy of the License at
  /**
   * Sets the maximum allowed message size acceptable from the remote peer.  If unset, this will
     * Factory method for creating instances of {@link Key}. The default value of the
    this.customOptions = builder.customOptions;
  private final String compressorName;
  /**
    Builder builder = toBuilder(this);
  @Nullable
   * Returns the compressor's name.
import static io.grpc.TimeUtils.convertToNanos;
    this.maxOutboundMessageSize = builder.maxOutboundMessageSize;
   * Get the value for a custom option or its inherent default.
  private final List<ClientStreamTracer.Factory> streamTracerFactories;
    return credentials;
   * fails RPCs without sending them if unable to connect.
  @Nullable
package io.grpc;
   * Disables 'wait for ready' feature for the call.
   */
  /**
    builder.maxOutboundMessageSize = other.maxOutboundMessageSize;
  /**
@Immutable
import java.util.ArrayList;
        .add("waitForReady", isWaitForReady())
    return builder.build();
 * <p>A field that is not set is {@code null}.
  private final Object[][] customOptions;
    checkArgument(numBytes > 0, "numBytes must be positive: %s", numBytes);
   * override. The executor is only for servicing this one call, so is not safe to use after
    builder.onReadyThreshold = null;
     * @param defaultValue default value to return when value for key not set
    this.waitForReady = builder.waitForReady;
   */


  }
 * Licensed under the Apache License, Version 2.0 (the "License");
   * rare for a service provider to make such a guarantee. <em>At this time, there is no security
    Boolean waitForReady;

    // Unmodifiable list
     */
   * generally safe.</em> Overriding allows advanced users to re-use a single Channel for multiple
  /**

   * Gets the maximum allowed message size acceptable from the remote peer.
  public Integer getMaxOutboundMessageSize() {
     * @param <T> Key type
  /**
  /**
  @Nullable

   * "unnecessarily." The default queues the RPC until an attempt to connect has completed, but

    Preconditions.checkNotNull(key, "key");
      builder.customOptions[customOptions.length] = new Object[] {key, value};
    String compressorName;
 * you may not use this file except in compliance with the License.
      return new Key<>(debugString, /*defaultValue=*/ null);
    return builder.build();
import java.time.Duration;
   * Sets the maximum allowed message size acceptable sent to the remote peer.
  /**
      builder.customOptions[existingIdx] = new Object[] {key, value};
  /**
  }
   * Returns the deadline or {@code null} if the deadline is not set.
   * 'wait for ready'</a> for the call. Wait-for-ready queues the RPC until a connection is
    } else {
   * TLS certificate.</em>
public final class CallOptions {
    }
    return withDeadlineAfter(convertToNanos(duration), TimeUnit.NANOSECONDS);

    /**
    public static <T> Key<T> of(String debugString, T defaultValue) {
 * Copyright 2015 The gRPC Authors

     *
    newList.add(factory);
  /**
  public CallOptions withDeadline(@Nullable Deadline deadline) {

    builder.streamTracerFactories = other.streamTracerFactories;
  public CallOptions withOnReadyThreshold(int numBytes) {
     */
    builder.executor = other.executor;
      this.debugString = debugString;
    private final String debugString;
  }
 *
     * @param debugString a string used to describe this key, used for debugging.
  @SuppressWarnings("unchecked")
        .add("authority", authority)
  /**
      Preconditions.checkNotNull(debugString, "debugString");
    return builder;
   * executor specified with {@link ManagedChannelBuilder#executor}.
      Preconditions.checkNotNull(debugString, "debugString");
  }
    builder.deadline = other.deadline;
  @Nullable
   * {@link CompressorRegistry}.  By default, the "gzip" compressor will be available.
  @Nullable
   * services, even if those services are hosted on different domain names. That assumes the
    List<ClientStreamTracer.Factory> streamTracerFactories;
    String authority;
  /**
   * server is virtually hosting multiple domains and is guaranteed to continue doing so. It is
     * @since 1.13.0
  /**
   * Key for a key-value pair. Uses reference equality.
   * Returns a new {@code CallOptions} with a deadline that is after the given {@code duration} from
   * @param deadline the deadline or {@code null} for unsetting the deadline.
  }
    checkArgument(maxSize >= 0, "invalid maxsize %s", maxSize);

    return builder.build();
    this.streamTracerFactories = builder.streamTracerFactories;
 * See the License for the specific language governing permissions and
  public CallOptions withStreamTracerFactory(ClientStreamTracer.Factory factory) {
    builder.authority = other.authority;
    Preconditions.checkNotNull(key, "key");
  private CallOptions(Builder builder) {
  public static final CallOptions DEFAULT;

   * fail.
    }
import java.util.concurrent.Executor;
        .add("onReadyThreshold", onReadyThreshold)
   */
  public CallCredentials getCredentials() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    System.arraycopy(customOptions, 0, builder.customOptions, 0, customOptions.length);
  private final CallCredentials credentials;
  /**
      if (key.equals(customOptions[i][0])) {

    Builder builder = toBuilder(this);
  static {
import javax.annotation.concurrent.Immutable;
  public <T> T getOption(Key<T> key) {
    builder.customOptions = new Object[customOptions.length + (existingIdx == -1 ? 1 : 0)][2];
   * 'wait for ready'</a> state.
    builder.authority = authority;
  }
  @Nullable

   */
  }
    Deadline deadline;
   * now.
    Builder builder = toBuilder(this);
    return waitForReady;
   * generally safe.</em> Overriding allows advanced users to re-use a single Channel for multiple
   * 'wait for ready'</a> option is enabled for the call. 'Fail fast' is the default option for gRPC
 */
     * Returns the user supplied default value for this key.
  }
  }
  @Nullable
    public T getDefault() {
    builder.customOptions = other.customOptions;
    return authority;
   */
      if (key.equals(customOptions[i][0])) {
    @Override

    builder.waitForReady = Boolean.TRUE;
        .add("streamTracerFactories", streamTracerFactories)
    this.executor = builder.executor;
  private final Integer maxOutboundMessageSize;
     *

   * calls and 'wait for ready' is the opposite to it.
  public CallOptions withDeadlineAfter(Duration duration) {
    return MoreObjects.toStringHelper(this)
import com.google.common.base.MoreObjects;
   */
    newList.addAll(streamTracerFactories);
   * Returns to the default number of bytes that must be queued before the
   * @return null if the default threshold is used.

  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11657")
   */
    public static <T> Key<T> create(String debugString) {
    return key.defaultValue;

     *     be removed.
  }

   *
