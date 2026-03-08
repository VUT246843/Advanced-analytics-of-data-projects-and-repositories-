     */
     * Returns the addresses that this Subchannel is bound to.  This can be called only if
      // Note that the information about the addresses actually being accepted will be lost
       *
    /**
     * appropriate time to refresh the addresses. Without the refresh, changes to the addresses may
      Preconditions.checkState(groups != null && groups.size() == 1,

    private final Status status;
  /**
     * @since 1.2.0
     * Updates the addresses used for connections in the {@code Channel} that was created by {@link
   * @since 1.2.0
 * <ol>
     */
     * Replaces the existing addresses used with this {@code Subchannel}. If the new and old
   *
     * @since 1.3.0
       * <p>This is a <strong>required</strong> property.
        @Nullable ClientStreamTracer.Factory streamTracerFactory) {
     *             would call {@link Subchannel#requestConnection Subchannel.requestConnection()}
      throw new UnsupportedOperationException();
     * @since 1.22.0
   * <p>Implementations should not modify the given {@code servers}.
     * LoadBalancer can use it to attach additional information here, e.g., the shard this
     * Subchannels within {@link #shutdown}.
      /**
    /**
      this.drop = drop;
      return withSubchannel(subchannel, null);
       */

     *   immediately.</li>


    @Nullable
    /**
   *       when the RPC will go through the same picking process again.</li>
              "NameResolver returned no usable address. addrs=" + resolvedAddresses.getAddresses()
     * @since 1.18.0
        this.addrs = Collections.singletonList(addrs);
   * Factory to create {@link LoadBalancer} instance.
    @Override
  /**
     * LoadBalancer usually don't need to react to a SHUTDOWN state.
       *
     *   <li>It can issue RPCs only if the Subchannel is {@code READY}. If {@link
     * as that the callback methods on the {@link LoadBalancer} interface are run in.
    /**
 *
  /**
       */
    }
     */
          checkNotNull(subchannel, "subchannel"), streamTracerFactory, Status.OK,
    public String toString() {
      this.addresses =
   * any other cleanup as necessary.
     * considered equivalent.  The {@code attrs} are custom attributes associated with this
  @ThreadSafe
    @Override
     */
 * Subchannel(s) and their latest connectivity states.  These states are mutated within the
    public boolean isDrop() {
    }
     * @since 1.22.0
     *
     * <p>In order to prevent unnecessary delay of RPCs, the rules of thumb are:
  }
     *
       *
     */
     *
    }
        handleResolvedAddresses(resolvedAddresses);
    }

  public static final class CreateSubchannelArgs {
     * <p>The Subchannel should either be an original Subchannel returned by {@link
     * Gets an object that can be informed about what sort of pick was made.
     * null otherwise.
    }
     * but retains all other properties from this {@code PickResult}.
   * {@code false}, meaning that if the NameResolver returns an empty list, the Channel will turn
     * and {@link ScheduledExecutorService#shutdownNow shutdownNow()}.  They will throw if called.
    }
     * LoadBalancer.PickSubchannelArgs)}.

  /**
   * that into an error and call {@link #handleNameResolutionError}.  LoadBalancers that want to
     */
    public static Builder newBuilder() {
    }
     * <p>Warning: RPCs made on this channel will prevent a shut-down transport from terminating. If
    public Subchannel createSubchannel(CreateSubchannelArgs args) {

     *   <li>It doesn't support {@link CallOptions#withWaitForReady wait-for-ready} RPCs. Such RPCs

 * <h3>The canonical implementation pattern</h3>
   *
     * @since 1.21.0
    // True if the result is created by withDrop()
      }

            existingIdx = i;
     */
  /**

  }
    /**
     * <p>The target string will be resolved by a {@link NameResolver} created according to the
     * <p>When a new picker is provided via {@code updateBalancingState()}, the channel will apply
     * Gets the attributes associated with these addresses.  If this was not previously set,
      checkNotNull(key, "key");
     * violated.  It will become an exception eventually.  See <a
      return new PickResult(null, null, error, false);

  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
     */
   * balancing policy config.  The config is from the {@link

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11656")
     *
 * <p>A LoadBalancer typically implements three interfaces:
    // Or OK if there is no error.
       * @return this.
     *     #createOobChannel}
      public Builder setAttributes(@NameResolver.ResolutionResultAttr Attributes attributes) {
 * have its own states, e.g., a picker from a round-robin load-balancer may keep a pointer to the


   * @param stateInfo the new state
    /**
     * Creates a new builder.
     * with the given error.
 *
     *
     * overridden to call {@link #getChannelCredentials} or provide appropriate credentials.
 *   while calling into another method that also involves locks, be cautious of deadlock.  Generally
          .add("status", status)
    }
      return drop;
     * </ol>
     */

    public abstract CallOptions getCallOptions();
      return subchannel;
     * target string.
     * Returns the {@link ChannelLogger} for the Channel served by this LoadBalancer.
        @Nullable Subchannel subchannel, @Nullable ClientStreamTracer.Factory streamTracerFactory,
      this.status = checkNotNull(status, "status");
    }
      return Objects.hashCode(addresses, attributes, loadBalancingPolicyConfig);
     * (Internal use only) returns attributes of the address subchannel is connected to.
     * by the load balancer. If not, it will do it and log a warning. This will be removed in
       * @return this.
     *
  public static final class FixedResultPicker extends SubchannelPicker {
     * Create an out-of-band channel for the LoadBalancer’s own RPC needs, e.g., talking to an
      public <T> Builder addOption(Key<T> key, T value) {
     *

     *
     */

       * Sets the attributes.  This field is optional; if not called, {@link Attributes#EMPTY}
     * Shuts down the Subchannel.  After this method is called, this Subchannel should no longer
    }
    }
 *
       *
     * the documentation on {@link Grpc#newChannelBuilder} for the format of a target string.
     */
    }
   * @since 1.2.0
     * @since 1.17.0
     * per-RPC metrics.
      }
    /**
     * <p>The returned service doesn't support {@link ScheduledExecutorService#shutdown shutdown()}
     */
    @Deprecated
      throw new UnsupportedOperationException();
     *   will fail immediately.</li>
     *
     * <p>Pro-tip: in order to call {@link SynchronizationContext#schedule}, you need to provide a
        @Nonnull ConnectivityState newState, @Nonnull SubchannelPicker newPicker);
     */
     *
     *             because when an RPC tries to use an IDLE Subchannel, the Subchannel will try to
  }
     * <p>Must be called from the {@link Helper#getSynchronizationContext Synchronization Context},
    @Override
   *
     * Subchannel has transitioned away from {@code READY} state
 *   pattern below.</li>
     * unnecessary delays of RPCs. Please refer to {@link PickResult#withSubchannel
     */

      return createResolvingOobChannelBuilder(target).build();
      private Object loadBalancingPolicyConfig;
    public boolean hasResult() {
        return this;
      handleNameResolutionError(unavailableStatus);
     * violated.  It will become an exception eventually.  See <a
 *     http://www.apache.org/licenses/LICENSE-2.0
    public abstract Metadata getHeaders();
  @Immutable

     * never be detected.
    public ScheduledExecutorService getScheduledExecutorService() {
        this.addresses = addresses;
     * @throws NullPointerException if key or value is {@code null}
     * convenience.
     *                            stream is created at all in some cases.
      return !(subchannel == null && status.isOk());
     *       be stuck in buffered state until both Subchannels are READY.</li>
       */

     * If overridden by a load balancer, {@link #getUnsafeChannelCredentials} must also be
      this.streamTracerFactory = streamTracerFactory;
        customOptions = new Object[options.length][2];
     *       <ul>
       */
       *
     *
      return new PickResult(
      /**
   * <p>{@link #start} must be called prior to calling any other methods, with the exception of
    public String getAuthorityOverride() {
    }
    /**

     *
   * is that Channel is doing a {@link ManagedChannel#shutdownNow forced shutdown} or has already
    }
        if (existingIdx == -1) {
   */
     * @since 1.21.0
    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11656")
    /**
   * synchronize on its own state, and avoid synchronizing with the LoadBalancer's state.

     * <p>This should rarely be used, but sometimes the address for the subchannel wasn't
    }
   * but may be flattened into a single list if needed.
     *       and be buffered even though the other Subchannel is READY.</li>
      return status;
     * @since 1.17.0
     */

 * channel a usable subchannel when asked.

     * #createOobChannel(EquivalentAddressGroup, String)}. This is superior to {@link
     *
      throw new UnsupportedOperationException();
     */
      DISABLE_SUBCHANNEL_RECONNECT_KEY =
     * A decision to fail an RPC immediately.  This is a final decision and will ignore retry
 * </ol>
      return new PickDetailsConsumer() {};
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
    }
   * Represents a combination of the resolved server address, associated attributes and a load
    }
    void onSubchannelState(ConnectivityStateInfo newState);
       * Creates a new args object.
    public PickResult pickSubchannel(PickSubchannelArgs args) {
     *

     */
   *
    /**
     * Returns a {@link SynchronizationContext} that runs tasks in the same Synchronization Context
  public abstract static class Factory {
      checkNotNull(value, "value");
    }
import com.google.common.base.Preconditions;

    public ManagedChannelBuilder<?> createResolvingOobChannelBuilder(
    }
    public Attributes getAttributes() {
     * {@code Subchannel}.
   *       wait-for-ready (i.e., {@link CallOptions#withWaitForReady} was not called), the RPC will
   * Accepts newly resolved addresses from the name resolution system. The {@link
    public static PickResult withSubchannel(
   * @since 1.2.0

   *   <li>Buffer: in all other cases, the RPC will be buffered in the Channel, until the next
  /** A picker that always returns the same result. */
import static com.google.common.base.Preconditions.checkArgument;
    @Internal
     *
     * @since 1.2.0
  }
      throw new UnsupportedOperationException();
     * Returns the {@link MetricRecorder} that the channel uses to record metrics.
     *
     * Builder for {@link ResolvedAddresses}.
     * these credentials and use of them is heavily discouraged. These must be used
     * </ul>
    public int hashCode() {
     * @since 1.4.0
    }
     * See <a href="https://github.com/grpc/grpc-java/issues/8088">#8088</a> for the background.
     * the LB might have been shut down or subchannels might have changed state.
     *
 * limitations under the License.
     * channels within {@link #shutdown}.

        int existingIdx = -1;
   * @deprecated This method will be removed.  Stop overriding it.  Instead, pass {@link
 * meaning they are serialized, thus the balancer implementation doesn't need to worry about
     */
import javax.annotation.concurrent.ThreadSafe;
   * @since 1.22.0
    }
      private final T defaultValue;
  @ThreadSafe
    }
    public void ignoreRefreshNameResolutionCheck() {
   * @since 1.2.0
  public static final class ErrorPicker extends SubchannelPicker {
     *
      return MoreObjects.toStringHelper(this)
     * href="https://github.com/grpc/grpc-java/issues/5015">#5015</a> for the background.
    }
     */
    public Object getInternalSubchannel() {
     * Otherwise the Channel cannot use it for the RPC.
   *
      PickResult that = (PickResult) other;
    /**
     *
     * <p>The LoadBalancer is responsible for closing unused Subchannels, and closing all
   * The channel asks the LoadBalancer to establish connections now (if applicable) so that the


      throw new UnsupportedOperationException();
      throw new UnsupportedOperationException();
     * Factory for constructing a new Builder.
    public Object getLoadBalancingPolicyConfig() {
 *
     * <ul>
     * Call method.
    /**
     * Key for a key-value pair. Uses reference equality.
     * @throws IllegalArgumentException if {@code addrs} is empty
     * <p>The passed state will be the channel's new state. The SHUTDOWN state should not be passed
   * {@code servers} contained in {@link EquivalentAddressGroup} should be considered equivalent
      return MoreObjects.toStringHelper(this)
    }
     * external load-balancer service, that is specified by a target string and credentials.  See
     * #createOobChannel(EquivalentAddressGroup, String)} when the old and new addresses overlap,
     * Then you can call this method to disable the short-tem check for detecting LoadBalancers

  public static final Attributes.Key<Boolean>
      throw new UnsupportedOperationException();

     * already terminated, thus there won't be further requests to LoadBalancer.  Therefore, the
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * Creates a new {@code PickResult} with the given {@code subchannel},
   * Whether this LoadBalancer can handle empty address group list to be passed to {@link
      if (recursionCount++ == 0) {
/**
      return newBuilder().setAddresses(addrs).setAttributes(attrs).copyCustomOptions(customOptions);
  public void requestConnection() {}
     * NameResolver}s.


     * ManagedChannel from entering idle mode.
     *
   */
      }
      }
     * Make a balancing decision for a new RPC.
     * Subchannel, and can be accessed later through {@link Subchannel#getAttributes

       * in the order they are provided.
    public ManagedChannel createResolvingOobChannel(String target) {

     */
          customOptions = newCustomOptions;
     * @since 1.31.0
  /**
     * <p>It should be called from the Synchronization Context.  Currently will log a warning if
    /**
      if (!(obj instanceof ResolvedAddresses)) {
     * object that is both provided and consumed by the Channel.  Its type <strong>is not</strong>
     *   Channel#newCall} is called when the Subchannel is not {@code READY}, the RPC will fail
   * A picker that always returns an erring pick.
     * must be careful to ensure that any assumptions still hold when it is executed. In particular,
 * <h3>Overview</h3>
    /**
   */
    // Make sure to update toBuilder() below!
    public PickResult copyWithStreamTracerFactory(
    /**
    /**

     *
    private PickResult(
   * <p>If the new state is not SHUTDOWN, this method should create a new picker and call {@link
     *
    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
  public abstract static class Helper {
     */
        for (int i = 0; i < customOptions.length; i++) {
    @Override
 *   <li>{@link SubchannelPicker SubchannelPicker} does the actual load-balancing work.  It selects
        List<EquivalentAddressGroup> addrs, Attributes attrs, Object[][] customOptions) {
       * Factory method for creating instances of {@link Key}.
 * <p>No synchronization should be necessary between LoadBalancer and its pickers if you follow
    /**

        Object loadBalancingPolicyConfig) {
   * @param resolvedAddresses the resolved server addresses, attributes, and config.
    /**
       */
   *       fail immediately with the given error.</li>
     * change without notice. If you think you must use it, please file an issue.
    @Nullable private final String authorityOverride;
 *   <li><strong>Never block in the Synchronization Context</strong>.  The callback methods must
    }
      return attrs;
     * RPC to use another READY transport if there is any.
     */
          .toString();
     * @param status the status with which the RPC will fail.  Must not be OK.
          }
       * The addresses to connect to.  All addresses are considered equivalent and will
     *   <li>This can happen if you return Subchannels with states other than READY and IDLE.  For
   */
   * <p>It maintains at most one physical connection (aka transport) for sending new RPCs, while
import javax.annotation.concurrent.NotThreadSafe;
import javax.annotation.concurrent.Immutable;

    /**
     */
      }
  @Internal
    public Attributes getConnectedAddressAttributes() {
     * (without bearer tokens) as the parent channel's for authentication. This is different from
      Preconditions.checkNotNull(key, "key");
    // TODO(shivaspeaks): Need to deprecate old APIs and create new ones, 
     * */
    }
    public void updateOobChannelAddresses(ManagedChannel channel, EquivalentAddressGroup eag) {
    }
     * other is that Channel is doing a {@link ManagedChannel#shutdownNow forced shutdown} or has

   */
    public static PickResult withSubchannel(Subchannel subchannel) {
   * usually don't need to react to a SHUTDOWN state.
    }
    recursionCount = 0;

    }
   *
    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
     *
     *       </ul></li>
    public Attributes getAttributes() {
    public boolean equals(Object other) {
     *             IDLE Subchannels in your pick results.</li>
        return this;
     *
     * @deprecated Warning has been removed

     *
    public abstract void updateBalancingState(
import com.google.common.base.Objects;
    }
     * Helper#updateBalancingState Helper.updateBalancingState()}, which will trigger a new picking
    private final Object[][] customOptions;
      throw new UnsupportedOperationException();
     */
   * @since 1.2.0
          false);

      return result.hashCode();
    public static PickResult withError(Status error) {
   * Subchannel#shutdown} earlier, thus it should have already discarded this Subchannel.  The other
      this.streamTracerFactory = streamTracerFactory;

 *
     *         <li>If you want connect-on-demand, include IDLE Subchannels in your pick results,
      /**
/*
     */
     */
        return this;
     * <p>If the new state is not SHUTDOWN, this method should create a new picker and call {@link
     *
    @Deprecated
     * connection is broken. It's transitioning to let load balancers make the decision. To
     */
    }
    public ChannelCredentials getUnsafeChannelCredentials() {
      }
    /**
    }
     * Helper#updateBalancingState Helper.updateBalancingState()}.  Failing to do so may result in

 *
  public interface PickDetailsConsumer {
   * @since 1.21.0
      public Builder setAddresses(EquivalentAddressGroup addrs) {

     * {@link ClientStreamTracer.Factory} all match.
        return false;
    public final EquivalentAddressGroup getAddresses() {
 *
   *
       * @throws IllegalArgumentException if {@code addrs} is empty
  /**
     * (Internal use only) returns a {@link Channel} that is backed by this Subchannel.  This allows
 *       in the same <strong>synchronization context</strong> (see next section) as returned by
    @Override
     *       handleSubchannelState()} is called, unless the new state is SHUTDOWN. See
      private Builder copyCustomOptions(Object[][] options) {
     * <p>The returned oob-channel builder defaults to use the same authority and ChannelCredentials
      private Attributes attributes = Attributes.EMPTY;
   * @deprecated Use {@code new FixedResultPicker(PickResult.withNoResult())} instead.
    public abstract void shutdown();
 *   synchronization primitives, blocking I/O, blocking RPCs, etc.</li>
     */
    public List<EquivalentAddressGroup> getAddresses() {
     * Create an out-of-band channel for the LoadBalancer's own RPC needs, e.g., talking to an
        this.attributes = attributes;
    @Override
     * Call options.
    public String getChannelTarget() {
        String target, ChannelCredentials creds) {
   *

       * @param key the option key

     *       in response to the CONNECTING state to exclude that Subchannel, 50% of RPCs will hit it
   * @param resolvedAddresses the resolved server addresses, attributes, and config.


   * #handleResolvedAddresses(ResolvedAddresses)}.  The default implementation returns
       *
          System.arraycopy(customOptions, 0, newCustomOptions, 0, customOptions.length);
    }
 * You may obtain a copy of the License at
        Status status, boolean drop, @Nullable String authorityOverride) {
     * <p>RPCs made on this Channel is not counted when determining ManagedChannel's {@link
    public abstract MethodDescriptor<?, ?> getMethodDescriptor();
      private Key(String debugString, T defaultValue) {
      Builder() {
     * href="https://github.com/grpc/grpc-java/issues/5015">#5015</a> for the background.
     * Historically the channel automatically refreshes name resolution if any subchannel
     *
      }
   * @since 1.22.0
    private final Attributes attrs;
   * The main balancing logic.  It <strong>must be thread-safe</strong>. Typically it should only
      public Builder setAddresses(List<EquivalentAddressGroup> addrs) {
     */
     * @since 1.2.0
     * No decision could be made.  The RPC will stay buffered.
    }
     *
     * <p>Note that Subchannel's state may change at the same time the picker is making the
     * @since 1.14.0
      throw new UnsupportedOperationException("Not implemented");
     * updateBalancingState()} has never been called, the channel will buffer all RPCs until a
     * Same as {@code withSubchannel(subchannel, streamTracerFactory)} but with an authority name
          existingIdx = customOptions.length - 1;

      this.attributes = checkNotNull(attributes, "attributes");

      public Builder setAttributes(Attributes attrs) {
     * @since 1.21.0
    /**
      return new Builder();
   * PickResult.withSubchannel()}'s javadoc for more information.
 * allows implementations to schedule tasks to be run in the same Synchronization Context, with or
      throw new UnsupportedOperationException();
    public static PickResult withSubchannel(
    /**
    /**
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
   * @deprecated Use {@code new FixedResultPicker(PickResult.withError(error))} instead.
    }
      }
   */
       * @param <T> Key type

     * {@link #getAllAddresses}.
      return "EMPTY_PICKER";
   *
     *             whenever the Subchannel has transitioned to IDLE, then you don't need to include
     * <p>The LoadBalancer is responsible for closing unused OOB channels, and closing all OOB
     * @param error the error status.  Must not be OK.
     * <em>very</em> carefully to avoid sending bearer tokens to untrusted servers
   *
    /**
     */
   * Helper#updateBalancingState Helper.updateBalancingState()}.  Failing to do so may result in
  @NameResolver.ResolutionResultAttr
 * need.
     * <p>Warning: this is INTERNAL API, is not supposed to be used by external users, and may

        Subchannel subchannel, @Nullable ClientStreamTracer.Factory streamTracerFactory) {
    /**
      acceptResolvedAddresses(resolvedAddresses);
     */
       * @param <T> Key type
      return getUnsafeChannelCredentials().withoutBearerTokens();
  };
 * <p>All methods on the {@link LoadBalancer} interface are called from a Synchronization Context,
     *
     * policy.

}
     * The stream tracer factory this result was created with.
     *
      throw new UnsupportedOperationException();
   * Provides arguments for a {@link SubchannelPicker#pickSubchannel(
    /**
     * to use these credentials when communicating with the backend.
      /**
     * @since 1.35.0
     * {@link ManagedChannelBuilder#forTarget} for the format of a target string.
     */
     *   <li>All other states: the RPC will be buffered.</li>
        && !canHandleEmptyAddressListFromNameResolution()) {
  }
     *       example, suppose you round-robin on 2 Subchannels, in READY and CONNECTING states
   * LoadBalancer.PickSubchannelArgs)}.
     * @since 1.6.0
    @Nullable
      private final String debugString;
   * </ul>
     * <p>The LoadBalancer is responsible for closing unused OOB channels, and closing all OOB
  }
      this.result = Preconditions.checkNotNull(result, "result");
 *
      /**
 *
     * @since 1.4.0
            break;
    public abstract void requestConnection();
   *
    public Builder toBuilder() {
    }
      public T getDefault() {

  public abstract void shutdown();
    public String toString() {
          Object[][] newCustomOptions = new Object[customOptions.length + 1][2];
     * target string.
       */
     * CallOptions#withWaitForReady wait-for-ready}, it will stay buffered.  Otherwise, it will fail
     *
     *

     * Call {@link NameResolver#refresh} on the channel's resolver.
    public ChannelLogger getChannelLogger() {
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
     * @since 1.3.0
  public abstract static class Subchannel {
      /**
      public String toString() {

import java.util.Arrays;
@NotThreadSafe
     * Converts this back to a builder.
        return debugString;
     * withError}, or {@code OK} otherwise.

    /**
   */
     * @deprecated Use {@link #createResolvingOobChannelBuilder(String, ChannelCredentials)}


     * channels within {@link #shutdown}.
      }
    @Nullable
    public ChannelLogger getChannelLogger() {
    /**
import javax.annotation.Nonnull;
     *
     * @since 1.2.0
     * Headers of the call. {@link SubchannelPicker#pickSubchannel} may mutate it before before
 *   <li>{@link LoadBalancer} is the main interface.  All methods on it are invoked sequentially
       * Attributes provided here will be included in {@link Subchannel#getAttributes}.

      ResolvedAddresses that = (ResolvedAddresses) obj;
     */
   * LoadBalancerProvider#parseLoadBalancingPolicyConfig(Map)}.
 *
   *
 *   you wouldn't need any locking in the LoadBalancer if you follow the canonical implementation
      HEALTH_CONSUMER_LISTENER_ARG_KEY =
      return Status.OK;
      throw new UnsupportedOperationException();
          .add("addresses", addresses)
    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")

   * <p>If there isn't an active transport yet, and an RPC is assigned to the Subchannel, it will
        customOptions[existingIdx] = new Object[]{key, value};
  /**
    } else {
     * target string.
      /**
     *
     * @since 1.38.0
       * Constructs the {@link ResolvedAddresses}.
    /**
     * {@link LoadBalancerProvider#parseLoadBalancingPolicyConfig(Map)}.
import java.util.concurrent.ScheduledExecutorService;
   * <p>If LoadBalancer doesn't override it, this is no-op.  If it infeasible to create connections
     * was received in {@link LoadBalancer#handleResolvedAddresses}, load balancers should call
     * @since 1.2.0
     */
     * The status associated with this result.  Non-{@code OK} if created with {@link #withError
 *   lock in a callback method (e.g., {@link #handleResolvedAddresses handleResolvedAddresses()})
    public Channel asChannel() {
        return new ResolvedAddresses(addresses, attributes, loadBalancingPolicyConfig);
  /**
     *
      return groups.get(0);
  }
   * <ul>
     * external load-balancer service, that is specified by a target string.  See the documentation
     * @since 1.17.0
      @NameResolver.ResolutionResultAttr
   * @param error a non-OK status

        return this;
   */
    @Internal
   * <p>Implementations can choose to reject the given addresses by returning {@code false}.
    public String toString() {

 * Factory}. It provides functionalities that a {@code LoadBalancer} implementation would typically
    public List<EquivalentAddressGroup> getAddresses() {
   */
     * A decision to proceed the RPC on a Subchannel.
    private final List<EquivalentAddressGroup> addrs;
     * Creates a new {@code PickResult} with the given {@code streamTracerFactory},
      FixedResultPicker that = (FixedResultPicker) o;
       */
     * Updates the addresses with a new EAG list. Connection is continued when old and new addresses
        List<EquivalentAddressGroup> addresses,

     *
    /**
    @Nullable
        return false;
      return Objects.hashCode(subchannel, status, streamTracerFactory, drop);
     *
     */
    @Override
      throw new UnsupportedOperationException("Not implemented");
     *

    public static final class Key<T> {
     *
    }
    /**
     * @since 1.2.0
        this.debugString = debugString;
     *   <li>Always create a new picker and call {@link Helper#updateBalancingState
    if (recursionCount++ == 0) {
   *
     * */

     */
     *
    /**
     * @throws IllegalArgumentException if {@code channel} was not returned from {@link
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
    /**
     * Creates an out-of-band channel builder for LoadBalancer's own RPC needs, e.g., talking to an
    @NameResolver.ResolutionResultAttr
     * the picker on all buffered RPCs, by calling {@link SubchannelPicker#pickSubchannel(
  }
        Preconditions.checkNotNull(debugString, "debugString");
     * @since 1.35.0
      public ResolvedAddresses build() {
      Attributes.Key.create("internal:has-health-check-producer-listener");
   * Receives state changes for one {@link Subchannel}. All methods are run under {@link
      return addresses;
 * <p>A typical {@link SubchannelPicker SubchannelPicker} holds a snapshot of these states.  It may
   * @since 1.2.0
 */
     * href="https://github.com/grpc/grpc-java/issues/5015">#5015</a> for the background.
   * accept empty lists should override this method and return {@code true}.

     * @since 1.21.0
     * @since 1.64.0
   *
     */
     * <p>You will want to avoid running into a situation where there are READY Subchannels out
    @Override
    }
    @Internal
       * The addresses to connect to.  All addresses are considered equivalent and will be tried
    /**
   * @return {@code true} if the resolved addresses were accepted. {@code false} if rejected.
      private static final Object[][] EMPTY_CUSTOM_OPTIONS = new Object[0][2];
   * <p>Implementations should not modify the given {@code addresses}.
          "%s does not have exactly one group", groups);

 * its own state, and should not mutate or re-acquire the states of the LoadBalancer.  This way the
       * @return this.
      throw new UnsupportedOperationException();
    /**
     *
      /**
     * removing its "internal" status.
      return MoreObjects.toStringHelper(this)
      Subchannel subchannel, ConnectivityStateInfo stateInfo) {
      this.status = checkNotNull(status, "status");
      this.loadBalancingPolicyConfig = loadBalancingPolicyConfig;
     *     instead.
     * The same attributes passed to {@link Helper#createSubchannel Helper.createSubchannel()}.
   *
  public abstract static class SubchannelPicker {
     * Returns the authority string of the channel, which is derived from the DNS-style target name.
     * <p>The initial state of a Subchannel is IDLE. You won't get a notification for the initial
    private final Status error;

        this.addrs = Collections.unmodifiableList(new ArrayList<>(addrs));
     * <p>It should be called from the Synchronization Context.  Currently will log a warning if
     *
     * learn about the Subchannels' transition from READY to IDLE, create a new picker and allow the
     *

     * @since 1.2.0
     *
        Preconditions.checkNotNull(key, "key");
    /**
     */
     *
    // Do nothing.  If the implementation doesn't implement this, it will get subchannel states from
 * new picker, which holds a snapshot of the latest Subchannel list.  Refer to the javadoc of {@link
     * @since 1.80.0
        List<EquivalentAddressGroup> eag) {
    public abstract PickResult pickSubchannel(PickSubchannelArgs args);
     * {@link #createResolvingOobChannelBuilder(String, ChannelCredentials)}.
    }
   * upcoming RPC may then just pick a ready connection without waiting for connections.  This
  public interface SubchannelStateListener {
     * process.
  @Internal
   *
    }
    // per https://github.com/grpc/grpc-java/issues/12662.

    }
  }
     * about to be used by the RPC, which makes the RPC to be buffered.  The LoadBalancer will soon
    /**
   */
   * #requestConnection requestConnection()} can be used to ask Subchannel to create a transport if
    private static final PickResult NO_RESULT = new PickResult(null, null, Status.OK, false);
     *
     *
   * <p>SHUTDOWN can only happen in two cases.  One is that LoadBalancer called {@link
     * @param args the pick arguments
   *
 * without a delay, thus those tasks don't need to worry about synchronizing with the balancer
 * See the License for the specific language governing permissions and
   * The channel asks the load-balancer to shutdown.  No more methods on this class will be called
     * Returns true if the {@link Subchannel}, {@link Status}, and
        return new CreateSubchannelArgs(addrs, attrs, customOptions);
  public static final LoadBalancer.CreateSubchannelArgs.Key<LoadBalancer.SubchannelStateListener>
     * may be called at any time.
    @Override
     *
          .toString();
     *

 *       channel's request for the LoadBalancer to shutdown.</li>
     * Subchannel belongs to.
     * Returns the ChannelCredentials used to construct the channel, without bearer tokens.
     * <p>The LoadBalancer is responsible for closing unused OOB channels, and closing all OOB
        if (key.equals(customOptions[i][0])) {


      public static <T> Key<T> create(String debugString) {
     * @since 1.3.0
    public ManagedChannelBuilder<?> createResolvingOobChannelBuilder(String target) {
     *
     */
 * @since 1.2.0
     * <p>This service is a shared resource and is only meant for quick tasks.  DO NOT block or run
  private int recursionCount;
    public Builder toBuilder() {
 * Synchronization Context,
          .toString();
    public boolean equals(Object obj) {
    }
 * Unless required by applicable law or agreed to in writing, software
  /**
      @Nullable
     * @throws IllegalStateException if this subchannel has more than one EquivalentAddressGroup.
   * @since 1.21.0

    /**
     */
      }
     * <p>It should be called from the Synchronization Context.  Currently will log a warning if
   */
     *
package io.grpc;
  public static final class PickResult {
    }
  public static final class ResolvedAddresses {
     *
    @Override

     * @param streamTracerFactory if not null, will be used to trace the activities of the stream

    @Internal
 * synchronization among them.  {@link io.grpc.LoadBalancer.Helper#getSynchronizationContext}
   * after this method.  The implementation should shutdown all Subchannels and OOB channels, and do
     * external load-balancer service. This version of the method allows multiple EAGs, so different

 * methods.
     * href="https://github.com/grpc/grpc-java/issues/5015">#5015</a> for the background.
      return new PickResult(subchannel, streamTracerFactory, status, drop, authorityOverride);
     * otherwise it may throw.  See <a href="https://github.com/grpc/grpc-java/issues/5015">
   * terminated, thus there won't be further requests to LoadBalancer.  Therefore, the LoadBalancer
 * </ol>
    }

     * <p>It must be called from {@link #getSynchronizationContext the Synchronization Context}
    }
    public PickResult pickSubchannel(PickSubchannelArgs args) {
     * violated.  It will become an exception eventually.  See <a
     * Returns the addresses, which is an unmodifiable list.
     * channels within {@link #shutdown}.
     *       respectively.  If the picker ignores the state and pick them equally, 50% of RPCs will
     */
     * getInternalSubchannel()} must return the same object as the one returned by the original.
    /**
   *       Subchannel.</li>
        return new Key<>(debugString, defaultValue);
      public static <T> Key<T> createWithDefault(String debugString, T defaultValue) {
    }
 * the pattern above.  It may be possible to implement in a different way, but that would usually
      }
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
    // subchannel being null and error being OK means RPC needs to wait
    /**
     *
    }
     *
     */
    }
    public void updateOobChannelAddresses(ManagedChannel channel,
     * returning.
     * Creates an out-of-band channel for LoadBalancer's own RPC needs, e.g., talking to an external
 * result in more complicated threading.
     * updateBalancingState()} is called again and a new picker replaces the old one.  If {@code

      return key.defaultValue;

    }
     */
    public <T> T getOption(Key<T> key) {
     * @param subchannel the picked Subchannel.  It must have been {@link Subchannel#start started}
     *
      private Object[][] customOptions = EMPTY_CUSTOM_OPTIONS;
   * there isn't any.
    /**
      return "FixedResultPicker(" + result + ")";
     * @since 1.2.0
      Attributes.Key.create("io.grpc.IS_PETIOLE_POLICY");
   * single list if needed.
     * channels within {@link #shutdown}.
          .add("drop", drop)
     * Equivalent to {@code withSubchannel(subchannel, null)}.
     *             connect.</li>

   * A picker that always returns an erring pick.
     * ManagedChannelBuilder#idleTimeout idle mode}.  In other words, they won't prevent
     * @param listener receives state updates for this Subchannel.
     *

     */
       * be tried in the order they are provided.
     * that need to be updated for the new expected behavior.
      throw new UnsupportedOperationException();

       */
  /**

     * <ul>
 *
   */
      LoadBalancer.CreateSubchannelArgs.Key.create("internal:health-check-consumer-listener");
          && Objects.equal(this.loadBalancingPolicyConfig, that.loadBalancingPolicyConfig);
     * addresses can have different authorities.
          .add("attrs", attrs)
     *
     * removing its "internal" status.
 * 
       */
     * @since 1.21.0
     * <p>It should be called from the Synchronization Context.  Currently will log a warning if
     * @since 1.8.0


  @Internal
    public abstract LoadBalancer newLoadBalancer(Helper helper);
    /**
     * Set a new state with a new picker to the channel.
          .setAddresses(addresses)
  public static final LoadBalancer.CreateSubchannelArgs.Key<Boolean>

  public static final Attributes.Key<Map<String, ?>> ATTR_HEALTH_CHECKING_CONFIG =
     *
     * @param newState the new state

     * @param key Key identifying option
      return attributes;
     * channels within {@link #shutdown}.
   */
 *
     *       {@code handleSubchannelState}'s javadoc for more details.</li>
     */
 * <ol>
   */
    }
      return Objects.equal(this.addresses, that.addresses)
     *

    }
      Attributes.Key.create("internal:health-checking-config");
    public int hashCode() {
 *
  /**
 * A pluggable component that receives resolved addresses from {@link NameResolver} and provides the
     * {@link Helper#refreshNameResolution} to inform polling name resolvers that it is an
     *       and IDLE Subchannels, and initially both Subchannels are READY.  Now one becomes IDLE,
 * io.grpc.LoadBalancer.SubchannelStateListener#onSubchannelState onSubchannelState()} how to do
          .add("addrs", addrs)
     * picker is provided.
     * {@link Attributes#EMPTY} will be returned.
       * will be used.
 * we want subsequent RPCs to use the latest list of READY Subchannels, LoadBalancer would create a
    public int hashCode() {
     */
    public ErrorPicker(Status error) {
     * A decision to report a connectivity error to the RPC.  If the RPC is {@link
 * you may not use this file except in compliance with the License.
       *
       * @return Key object
   * EquivalentAddressGroup} addresses should be considered equivalent but may be flattened into a
       */
     *         Use {@link #getAllAddresses} instead
     * <ol>
    }
     * PickResult.withSubchannel()}'s javadoc for more information.
     * The Subchannel if this result was created by {@link #withSubchannel withSubchannel()}, or
     * <p>Work added to the synchronization context might not run immediately, so LB implementations
   *       picker is provided via {@link Helper#updateBalancingState Helper.updateBalancingState()},
     * <p><strong>All buffered RPCs will stay buffered</strong> until the next call of {@link
    /**
     *
     *
     * <p>When the RPC tries to use the return Subchannel, which is briefly after this method
   */
    }
 *   <li><strong>Avoid calling into other components with lock held</strong>.  The Synchronization
 * followed to prevent blocking or even dead-locking in a network:
public abstract class LoadBalancer {
   *             SubchannelStateListener} to {@link Subchannel#start} to receive Subchannel state
       * Returns the user supplied default value for this key.
     */

   *             updates
      if (!(o instanceof FixedResultPicker)) {

     * <p>The target string will be resolved by a {@link NameResolver} created according to the
    /**
    public static PickResult withDrop(Status status) {
     * @return Must return a valid Subchannel object, may not return null.
     */
     *   <li>The picker should only pick Subchannels that are known as READY or IDLE.  Whether to
          .setLoadBalancingPolicyConfig(loadBalancingPolicyConfig);
      return result;
    }
      /**
    public FixedResultPicker(PickResult result) {
       * Add a custom option. Any existing value for the key is overwritten.

    // the new API.  We don't throw because there may be forwarding LoadBalancers still plumb this.
   * <p>The outcome of the decision will be one of the following:
    @Override
  @Deprecated
     * <p>It must be called from the Synchronization Context or will throw.
     * <p>Warning: this is INTERNAL API, is not supposed to be used by external users, and may
     * but retains all other properties from this {@code PickResult}.
    return false;
     * <p>SHUTDOWN can only happen in two cases.  One is that LoadBalancer called {@link
       * @param debugString a debug string that describes this key.
     */
     * @since 1.8.0
     *
  /**
     * Subchannel#shutdown} earlier, thus it should have already discarded this Subchannel.  The

          .add("subchannel", subchannel)
      Preconditions.checkArgument(!status.isOk(), "drop status shouldn't be OK");
     * @since 1.2.0

  }
     * Creates a Subchannel, which is a logical connection to the given group of addresses which are
    public ManagedChannel createOobChannel(List<EquivalentAddressGroup> eag,
     */
    /**

     *
    public static final class Builder {
     *
          .add("streamTracerFactory", streamTracerFactory)
          .add("loadBalancingPolicyConfig", loadBalancingPolicyConfig)

    }
 *       a {@link Subchannel Subchannel} for each new RPC.</li>
        Preconditions.checkNotNull(debugString, "debugString");
    @Override
      }
     * external load-balancer service.
import static com.google.common.base.Preconditions.checkNotNull;
     *       pick IDLE Subchannels depends on whether you want Subchannels to connect on-demand or
     * (notified through {@link #handleSubchannelState}).
    }
     *
     *   <li>READY: the RPC will proceed on this Subchannel.</li>
     * Returns the UNSAFE ChannelCredentials used to construct the channel,

   *
     * Helper#createSubchannel Helper.createSubchannel()}, or a wrapper of it preferably based on
     * as the server could then impersonate the client. Generally it is only safe
     */
      return new PickResult(checkNotNull(subchannel, "subchannel"), streamTracerFactory,
    /**
      throw new UnsupportedOperationException();
    public NameResolverRegistry getNameResolverRegistry() {
     */
 *

     * Get the value for a custom option or its inherent default.
      return unavailableStatus;
    }
     * on {@link ManagedChannelBuilder#forTarget} for the format of a target string.
 *   <li>{@link Factory Factory} creates a new {@link LoadBalancer} instance.
     * <ol>
     * @since 1.2.0
    }
   * EquivalentAddressGroup}.
    private final Attributes attributes;

    @Internal
    public SynchronizationContext getSynchronizationContext() {
     * <p>When a subchannel's state is IDLE or TRANSIENT_FAILURE and the address for the subchannel

  }
      this.subchannel = subchannel;
    /**
       *
    @Override

   * create a new transport.  It won't actively create transports otherwise.  {@link
     * time-consuming tasks.
                      + ", attrs=" + resolvedAddresses.getAttributes());
  }
 * <h3>The Synchronization Context</h3>
 * <p>{@link Helper Helper} is implemented by gRPC library and provided to {@link Factory
    @Nullable private final ClientStreamTracer.Factory streamTracerFactory;
      return PickResult.withNoResult();
     * href="https://github.com/grpc/grpc-java/issues/5015">#5015</a> for the background.
      return new MetricRecorder() {};
   * A balancing decision made by {@link SubchannelPicker SubchannelPicker} for an RPC.
        String authority) {
     *
   * request.
     * Gets the domain specific load balancing policy.  This is the config produced by
      }
    private PickResult(
 *   Context may be under a lock, e.g., the transport lock of OkHttp.  If your LoadBalancer holds a

   *
 * next Subchannel, which are typically mutated by multiple threads.  The picker should only mutate

     * Returns a builder with the same initial values as this object.
       * @param value the option value
       * Sets the load balancing policy config. This field is optional.
    public Subchannel getSubchannel() {
      this.customOptions = checkNotNull(customOptions, "customOptions");
     * {@link ScheduledExecutorService}.  {@link #getScheduledExecutorService} is provided for your
     * you make long-running RPCs, you need to make sure they will finish in time after the
 * Licensed under the Apache License, Version 2.0 (the "License");
     * (Internal use only) returns an object that represents the underlying subchannel that is used
    private final PickResult result;
     * Creates an out-of-band channel builder for LoadBalancer's own RPC needs, e.g., talking to an
        @Nullable String authorityOverride) {
    private final Object loadBalancingPolicyConfig;
     * Optional labels that provide context of how the pick was routed. Particularly helpful for
     * load-balancer service, that is specified by a target string.  See the documentation on
   *
     *
     *       actively:
     *   <li>This can also happen if you don't create a new picker at key state changes of
   * A logical connection to a server, or a group of equivalent servers represented by an {@link 
        System.arraycopy(options, 0, customOptions, 0, options.length);
   * Handles an error from the name resolution system.
          status, drop, authorityOverride);
 *
      this.authorityOverride = authorityOverride;
import javax.annotation.Nullable;
       */
   */
   * @since 1.2.0
     * Returns a {@link ScheduledExecutorService} for scheduling delayed tasks.
          if (key.equals(customOptions[i][0])) {
    }
     * </ol>
    public abstract String getAuthority();
      return NO_RESULT;
     * @since 1.17.0

      }
     * @since 1.20.0
      throw new UnsupportedOperationException();
      }
    /**
     *

       * Sets the addresses.  This field is required.
    /**
  public abstract void handleNameResolutionError(Status error);
     * since the channel can continue using an existing connection.
       * @return Key object
        }
import java.util.ArrayList;
     * Handles a state change on a Subchannel.
        return this;
   * @param subchannel the involved Subchannel
    public void refreshNameResolution() {
     *
     *
       * Factory method for creating instances of {@link Key}. The default value of the key is
     * Asks the Subchannel to create a connection (aka transport), if there isn't an active one.
     * <p>The LoadBalancer is responsible for closing unused OOB channels, and closing all OOB
     * change without notice. If you think you must use it, please file an issue and we can consider
   * {@link #shutdown}, which can be called at any time.
   *
      return authorityOverride;
   * @since 1.49.0
      throw new UnsupportedOperationException();
   * Handles newly resolved server groups and metadata attributes from name resolution system.
      this.drop = drop;
          && Objects.equal(streamTracerFactory, that.streamTracerFactory)
          && Objects.equal(this.attributes, that.attributes)
      this.subchannel = subchannel;
          return (T) customOptions[i][1];
      }
        this.defaultValue = defaultValue;
  public abstract static class PickSubchannelArgs {
   * Helper#getSynchronizationContext}.
 *       from the {@link NameResolver}, updates of subchannels' connectivity states, and the
      /**
  public void handleResolvedAddresses(ResolvedAddresses resolvedAddresses) {
      if (!(other instanceof PickResult)) {
     *
     * to override in the host header.
    }
     * change without notice. If you think you must use it, please file an issue and we can consider
    public ClientStreamTracer.Factory getStreamTracerFactory() {
     * <p>Must be called prior to any other method on this class, except for {@link #shutdown} which
      public Builder setAddresses(List<EquivalentAddressGroup> addresses) {
     */
        return defaultValue;
    /**
        @Nullable Subchannel subchannel, @Nullable ClientStreamTracer.Factory streamTracerFactory,
      // if you rely on this method for backward compatibility.
    }
   * Provides essentials for LoadBalancer implementations.
   * Handles a state change on a Subchannel.
    public PickResult pickSubchannel(PickSubchannelArgs args) {
       * @param defaultValue default value to return when value for key not set
    /**
      public CreateSubchannelArgs build() {
        this.loadBalancingPolicyConfig = loadBalancingPolicyConfig;
   *       in READY state when the RPC tries to start on it, the RPC will proceed on that
     */
     * <p>The LoadBalancer is responsible for closing unused OOB channels, and closing all OOB
    public PickDetailsConsumer getPickDetailsConsumer() {
     *
        return false;
    }
     *         <li>If you want Subchannels to be always connected even when there is no RPC, you
     * @since 1.2.0
   * called.
    private ResolvedAddresses(
     * decision, which means the decision may be made with (to-be) outdated information.  For
    public void updateAddresses(List<EquivalentAddressGroup> addrs) {
    }

    public List<EquivalentAddressGroup> getAllAddresses() {
  @Deprecated
      Status unavailableStatus = Status.UNAVAILABLE.withDescription(
          Collections.unmodifiableList(new ArrayList<>(checkNotNull(addresses, "addresses")));
     *
    /**
      throw new UnsupportedOperationException();
      @Override
    public NameResolver.Args getNameResolverArgs() {

     * href="https://github.com/grpc/grpc-java/issues/5015">#5015</a> for the background.
    public abstract ManagedChannel createOobChannel(EquivalentAddressGroup eag, String authority);

     * @since 1.22.0
    public static final class Builder {
 * <p>When the LoadBalancer states changes, e.g., Subchannels has become or stopped being READY, and
      Builder() {}
   *
    @Nullable private final Subchannel subchannel;
    }

   * @since 1.2.0
    }
  @ThreadSafe
     * a LoadBalancer to issue its own RPCs for auxiliary purposes, such as health-checking, on
 */
     * and its behavior is undefined.
      LoadBalancer.CreateSubchannelArgs.Key.createWithDefault(
       */
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
 * this properly.
        }
     *
       *
    private final boolean drop;
     *
    public ChannelCredentials getChannelCredentials() {
   *
     * @since 1.2.0
    public static Builder newBuilder() {
    @Nullable

    /**
     * the future and load balancers are completely responsible for triggering the refresh.
     *
     * be returned by the latest {@link SubchannelPicker picker}, and can be safely discarded.
       * <p>This is an <strong>optional</strong> property.

    }
     *
    }

      // no-op
import com.google.common.base.MoreObjects;
   */

      return new PickResult(
      HAS_HEALTH_PRODUCER_LISTENER_KEY =
     * avoid silent breakages, the channel checks if {@link #refreshNameResolution} is called

      for (int i = 0; i < customOptions.length; i++) {
       * @param debugString a debug string that describes this key.
     * {@code ForwardingSubchannel}.  At the very least its {@link Subchannel#getInternalSubchannel
 *
    /**
  public static final SubchannelPicker EMPTY_PICKER = new SubchannelPicker() {
     * Creates a {@link LoadBalancer} that will be used inside a channel.
  /** Receives information about the pick being chosen. */
 *   return quickly.  Examples or work that must be avoided: CPU-intensive calculation, waiting on
   * unnecessary delays of RPCs. Please refer to {@link PickResult#withSubchannel
     * IDLE state.
     * @since 1.80.0
     *
    @NameResolver.ResolutionResultAttr
      }
     */
      return loadBalancingPolicyConfig;
     * already-established connections.  This channel has certain restrictions:
  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    }
     *
     * Returns the addresses that this Subchannel is bound to. The returned list will not be empty.
     * <p>It should be called from the Synchronization Context.  Currently will log a warning if
     *
    private final List<EquivalentAddressGroup> addresses;

      return new PickResult(null, null, status, true);
   *
  }
        this.attrs = checkNotNull(attrs, "attrs");
       *
   *
     * @since 1.22.0
     * violated.  It will become an exception eventually.  See <a
    public String toString() {
    public PickResult copyWithSubchannel(Subchannel subchannel) {
     * Returns the {@link NameResolverRegistry} that the Channel uses to look for {@link
   *   <li>Proceed: if a Subchannel is provided via {@link #withSubchannel withSubchannel()}, and is
import java.util.List;
     *       Helper.updateBalancingState()} whenever {@link #handleSubchannelState
        Status status, boolean drop) {
          false, authorityOverride);
     *
     *
      // TODO(zhangkun): make getSynchronizationContext() abstract after runSerialized() is deleted
      Preconditions.checkArgument(!error.isOk(), "error status shouldn't be OK");
   *   <li>Error: if an error is provided via {@link #withError withError()}, and the RPC is not
    }
     * Returns {@code true} if the pick was not created with {@link #withNoResult()}.
    @SuppressWarnings("unchecked")
   * @since 1.2.0
        return this;
   * <p>This method should always return a constant value.  It's not specified when this will be
     * example, a picker may return a Subchannel known to be READY, but it has become IDLE when is

    /**
 * Copyright 2016 The gRPC Authors
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11657")
  }
  }
      return addrs;
      return Objects.equal(subchannel, that.subchannel) && Objects.equal(status, that.status)
     * Returns the target string of the channel, guaranteed to include its scheme.
      return streamTracerFactory;
     * by the Channel for sending RPCs when this {@link Subchannel} is picked.  This is an opaque
     *
     *
          && drop == that.drop;
     *       Subchannels.  Take the above round-robin example again.  Suppose you do pick only READY
          .setAttributes(attributes)
    /**
   *
        }
       * <p>This is an <strong>optional</strong> property.  Default is empty if not set.
     * Returns the {@link NameResolver.Args} that the Channel uses to create {@link NameResolver}s.
    }
     *
    default void addOptionalLabel(String key, String value) {
     * @since 1.2.0
  @Deprecated
   *
    @Override
     * Returns the attributes.
  public static final Attributes.Key<Boolean> IS_PETIOLE_POLICY =
 *
          .add("authority-override", authorityOverride)
     * returns, the state of the Subchannel will decide where the RPC would go:
     * including bearer tokens. Load balancers should generally have no use for
    /**
    }
    /**
    private CreateSubchannelArgs(
      }


          .toString();
      List<EquivalentAddressGroup> groups = getAllAddresses();
   * state.
    /**
 *       {@link io.grpc.LoadBalancer.Helper#getSynchronizationContext}.  It receives the results
     *   <li>IDLE: the RPC will be buffered.  Subchannel will attempt to create connection.</li>
  /**


      this.attrs = checkNotNull(attrs, "attrs");
     * violated.  It will become an exception eventually.  See <a
        Preconditions.checkNotNull(value, "value");
      private List<EquivalentAddressGroup> addrs;
     * violated.  It will become an exception eventually.  See <a
      this.error = checkNotNull(error, "error");
      private Attributes attrs = Attributes.EMPTY;
     * Gets the server addresses.
        checkArgument(!addrs.isEmpty(), "addrs is empty");
      return newBuilder()
     * <p>Calling it on an already shut-down Subchannel has no effect.
  /**
   * <p>The initial state of a Subchannel is IDLE. You won't get a notification for the initial IDLE
          .add("customOptions", Arrays.deepToString(customOptions))
    public MetricRecorder getMetricRecorder() {
  /**
    /**
    /** Returns the authority override if any. */


     * </ul>
     *
        return this;
     * #5015</a> for more discussions.
  /**
     */
     * Subchannel.getAttributes()}.
     *
 * <p>However, the actual running thread may be the network thread, thus the following rules must be
      private List<EquivalentAddressGroup> addresses;


  }
  /**
      }
     * overlap.
     * addresses overlap, the Subchannel can continue using an existing connection.
     */
  @Internal
    public abstract Attributes getAttributes();
    /**
     */
      public Builder setLoadBalancingPolicyConfig(@Nullable Object loadBalancingPolicyConfig) {
    }
     * @since 1.22.0
     * <p>The target string will be resolved by a {@link NameResolver} created according to the
   */

    }
       * {@code null}.
    // An error to be propagated to the application if subchannel == null
    public void start(SubchannelStateListener listener) {
      return new Builder();
    /**
    public String toString() {
      return this.result.equals(that.result);
     */
      throw new UnsupportedOperationException();
    /**
  public void handleSubchannelState(
     */
        @NameResolver.ResolutionResultAttr Attributes attributes,
    /**
     * provided by the name resolver and a refresh needs to be directed somewhere else instead.
     * Returns {@code true} if this result was created by {@link #withDrop withDrop()}.

    }
     * <p>It should be called from the Synchronization Context.  Currently will log a warning if
        return new Key<>(debugString, /*defaultValue=*/ null);
    }

     *
      throw new UnsupportedOperationException();

     * @since 1.35.0
import java.util.Map;
          .add("attributes", attributes)
   * Arguments for creating a {@link Subchannel}.
    public String toString() {
          .add("error", error)

     */
    }
      this.authorityOverride = null;
     * <p>The channel will hold the picker and use it for all RPCs, until {@code
   * given the current state, e.g. no Subchannel has been created yet, LoadBalancer can ignore this
 * <p>A {@link LoadBalancer} keeps states like the latest addresses from NameResolver, the

     */
     * <p>Warning: this is INTERNAL API, is not supposed to be used by external users, and may
     * the Subchannel has only one {@link EquivalentAddressGroup}.  Under the hood it calls
   * also keeps track of previous transports that has been shut down but not terminated yet.
    }
   *
 *
     *
    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8088")
      /**
          checkNotNull(subchannel, "subchannel"), streamTracerFactory, Status.OK,
 * picker only needs to synchronize its own states, which is typically trivial to implement.
     *       then CONNECTING and stays CONNECTING for a long time.  If you don't create a new picker
    if (resolvedAddresses.getAddresses().isEmpty()
   * is triggered by {@link ManagedChannel#getState ManagedChannel.getState(true)}.

    /**
   * @since 1.22.0
import java.util.Collections;
      }
     *
     */
      /**
     *                            created as a result of this pick. Note it's possible that no
      }
    public boolean equals(Object o) {
        return this;
     */
     *
      recursionCount = 0;
     * Returns a {@link ChannelLogger} for this Subchannel.
    public static PickResult withNoResult() {
     *

    public Status getStatus() {
      this.addrs = checkNotNull(addrs, "addresses are not set");
      return MoreObjects.toStringHelper(this)
  @Internal
   *
 * distributed under the License is distributed on an "AS IS" BASIS,
      return PickResult.withError(error);
  public boolean canHandleEmptyAddressListFromNameResolution() {
     *
    @Override

    }
    /**
     *
     *
     * @since 1.2.0
     * there but some RPCs are still buffered for longer than a brief time.
          "internal:disable-subchannel-reconnect", Boolean.FALSE);
     * Starts the Subchannel.  Can only be called once.
        Subchannel subchannel, @Nullable ClientStreamTracer.Factory streamTracerFactory,
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
     *
