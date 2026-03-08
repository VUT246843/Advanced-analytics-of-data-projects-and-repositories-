        return this;
 * {@link Listener} is responsible for eventually (after an appropriate backoff period) invoking
     * @since 1.21.0
      this.config = checkNotNull(config, "config");

      }
      /**
     * address resolution error in {@link ResolutionResult}'s addressesOrError. This method exists
      builder.customArgs = cloneCustomArgs(customArgs);


     */
       */
    public MetricRecorder getMetricRecorder() {
    public abstract NameResolver newNameResolver(URI targetUri, final Args args);
import java.util.Map;
     */
    public static final class Builder {
     * @since 1.21.0
   */
        this.proxyDetector = checkNotNull(proxyDetector);
      /**
  /**
 * you may not use this file except in compliance with the License.
        return this;
          @Override
    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/6454")
  /**
  /**
  public static final class ConfigOrError {
      public Builder setMetricRecorder(MetricRecorder metricRecorder) {
      stringHelper.add("addressesOrError", addressesOrError.toString());
  /**
    }
     * ManagedChannelBuilder#forTarget(String)} is given an authority string instead of a compliant
   *
    /**

        throw new IllegalStateException("ScheduledExecutorService not set in Builder");
     *
      this.status = null;
      return new Builder();
     * @since 1.21.0
     * {@link ConfigOrError} should implement {@code equals()} and {@code hashCode()}.
      return Objects.equal(this.addressesOrError, that.addressesOrError)
    @Override
     * Handles an error from the resolver. The listener is responsible for eventually invoking
     * The port number used in case the target or the underlying naming system doesn't provide a
     * @since 1.21.0
   * Args#getArg} for more.
      private StatusOr<List<EquivalentAddressGroup>> addresses =
    // <p>TODO: Only meaningful for InetSocketAddress producers. Make this a custom arg?
    private final ConfigOrError serviceConfig;
      if (nameResolverRegistry == null) {
          && Objects.equal(this.serviceConfig, that.serviceConfig);
      public Builder setSynchronizationContext(SynchronizationContext syncContext) {
      // any IllegalArgumentException thrown here would happened anyway, just earlier. That's
      builder.setMetricRecorder(metricRecorder);
    public static ConfigOrError fromError(Status status) {
       *
      this.serviceConfig = serviceConfig;
     * Handles updates on resolved addresses and attributes.
     *
    /**
          .add("proxyDetector", proxyDetector)
     *
    }
     * <p>{@link Args} are normally reserved for information in *support* of name resolution, not
    @Nullable
      /**
   *
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
       */



     */
        return false;
     *
      this.overrideAuthority = builder.overrideAuthority;
  public void start(final Listener listener) {
        replacement = "this.onResult(ResolutionResult.newBuilder().setAddressesOrError("
     * <p>New NameResolver implementations should prefer calling onResult2 which will have the
    }
 * <p>The addresses and attributes of a target may be changed over time, thus the caller registers a
     * <p>Uses reference equality so keys should be defined as global constants.
   *
       *


     * @deprecated Will be superseded by getAddressesOrError
     */
     * Gets the attributes associated with the addresses resolved by name resolution.  If there are
          @Nullable IdentityHashMap<Args.Key<?>, Object> customArgs) {
      }
    }
 * {@link #start(Listener2)}, {@link #shutdown} and {@link #refresh} are called from the same
     */
     * eventually replace {@link #newNameResolver(URI, Args)}. For backwards compatibility, this
     * @since 1.21.0
import com.google.errorprone.annotations.InlineMe;
     *
     * to facilitate older implementations using {@link Listener} to migrate to {@link Listener2}.
      /** See {@link Args#getArg(Key)}. */
     * called.
     *     typically the result from a load balancer.
  @ResolutionResultAttr
    @Nullable private final IdentityHashMap<Key<?>, Object> customArgs;
    /**
      this.defaultPort = checkNotNull(builder.defaultPort, "defaultPort not set");
    }
 *
     * {@link Status} representing the failure to parse.  Implementations are expected to not throw
       * See {@link Args#getServiceConfigParser}.  This is a required field.
  }
     */
    /**
  /**
     * no attributes, {@link Attributes#EMPTY} will be returned.
      this.syncContext = checkNotNull(builder.syncContext, "syncContext not set");
    @SuppressWarnings("UnusedTypeParameter")
     *  and {@link ScheduledExecutorService#shutdownNow shutdownNow()}. They will throw if called.
      /**
      return new Builder();
      }
     * from the channel.
              listener.onError(addressesOrError.getStatus());
     *
  }
                resolutionResult.getAddressesOrError();
      ResolutionResult that = (ResolutionResult) obj;
    /**
    }
      @Deprecated
    @Immutable
      // Factory impls are picky about targetUri and throw IAE when it doesn't look how they expect.
   * Channel that the name resolver is serving to crash. Errors should be propagated
      public Builder setChannelLogger(ChannelLogger channelLogger) {
    }

      private ProxyDetector proxyDetector;

import com.google.common.base.Objects;
     * @since 1.21.0
     * @since 1.3.0
      if (!(obj instanceof ResolutionResult)) {
    }
 * {@link SynchronizationContext} as returned by {@link Args#getSynchronizationContext}. <strong>Do
      });
       *
        this.nameResolverRegistry = registry;
   */
       */
 * <p>A {@code NameResolver} uses the URI's scheme to determine whether it can resolve it, and uses
      /**
    public Builder toBuilder() {
   */
       * Constructs a new {@link ResolutionResult} from this builder.
     */
    /**
     */

      return addressesOrError;

     * @param resolutionResult the resolved server addresses, attributes, and Service Config.
      this.config = null;
/**
    public static Builder newBuilder() {
    }
    /**
     * <p>The returned service doesn't support {@link ScheduledExecutorService#shutdown shutdown()}
     * @param error a non-OK status
     * Creates a {@link NameResolver} for the given target URI.
   *
   * Represents the results from a Name Resolver.
        return new ResolutionResult(addresses, attributes, serviceConfig);
   * immediately. It should never throw.
    /**
        setAddressesOrError(StatusOr.fromValue(addresses));
     *
    public Executor getOffloadExecutor() {

    /**
   *
      }
      public Builder setOverrideAuthority(String authority) {
    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1770")
     *
      Attributes.Key.create("io.grpc.NameResolver.ATTR_BACKEND_SERVICE");
     * converted to a java.net.URI.
 * See the License for the specific language governing permissions and
     * type of {@link java.net.SocketAddress}, or even an individual {@link NameResolver} subclass.
     *
      public <T> Builder setArg(Key<T> key, T value) {
      // TODO(jihuncho) need to promote Listener2 if we want to use ConfigOrError
 * {@link #refresh()}.
            StatusOr<List<EquivalentAddressGroup>> addressesOrError =
   *
            .toString();
        return true;
     *
     * Returns a builder with the same initial values as this object.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          .add("metricRecorder", metricRecorder)
      return status;
      } else {
    public ScheduledExecutorService getScheduledExecutorService() {
       * required.
     * @since 1.21.0
    public abstract ConfigOrError parseServiceConfig(Map<String, ?> rawServiceConfig);
  /**
     */
   * Represents either a successfully parsed service config, containing all necessary parts to be
  public void refresh() {}
   * attackers which may leak sensitive user data.
    ResolutionResult(
      return metricRecorder;
      return new ConfigOrError(config);
       */
     * @param <T> type of values that can be stored under this key
     * Returns the default scheme, which will be used to construct a URI when {@link
      return newNameResolver(URI.create(targetUri.toString()), args);
       * See {@link Args#getOverrideAuthority()}. This is an optional field.
    private final Status status;
      return nameResolverRegistry;
       * See {@link Args#getOffloadExecutor}. This is an optional field.
     * <p>All {@link NameResolver.Factory} implementations should override this method, as it will
     * @param targetUri the target URI to be resolved
        customArgs.put(key, value);

       * @since 1.26.0
      public Builder setAttributes(Attributes attributes) {
    private final ServiceConfigParser serviceConfigParser;
     */
    if (listener instanceof Listener2) {
      private MetricRecorder metricRecorder;
       * Sets the Service Config parsed by {@link Args#getServiceConfigParser}.
    /**

     */
        return MoreObjects.toStringHelper(this)
       *
     *
    @Override
   * <p>The default implementation is no-op.
    private final int defaultPort;
   * <p>Can only be called after {@link #start} has been called.
     * Null if no Executor was set.
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11989")
    @Nullable private final ScheduledExecutorService scheduledExecutorService;
      start(new Listener2() {
    }
     * java.net.URI} to {@code io.grpc.Uri}. Implementations will override {@link
      this.status = checkNotNull(status, "status");

     * Returns the Executor on which this resolver should execute long-running or I/O bound work.
    @Nullable
   * getters. This container can also hold externally-defined "custom" args that aren't so widely
      return defaultPort;
import java.util.concurrent.Executor;

      return Objects.hashCode(status, config);
import java.lang.annotation.Documented;
    }
     * default implementation delegates to {@link #newNameResolver(URI, Args)} if 'targetUri' can be
     * Returns a {@link ScheduledExecutorService} for scheduling delayed tasks.
     */
     * Creates a {@link NameResolver} for the given target URI, or {@code null} if the given URI
      }
     */
   * Parses and validates service configuration.
     * @since 1.21.0

      start((Listener2) listener);
       */
 * Licensed under the Apache License, Version 2.0 (the "License");
    public int hashCode() {
     * Returns error status if exists, otherwise null.
    @Override
    }
     *

   * @since 1.0.0
     *
       * @since 1.21.0
   * <p>Args applicable to all {@link NameResolver}s are defined here using ordinary setters and
     *
import static com.google.common.base.Preconditions.checkNotNull;
     * Handles updates on resolved addresses and attributes.  If
     * Returns a {@link ConfigOrError} for the failure to parse the config.

      return customArgs != null ? (T) customArgs.get(key) : null;
   * Annotation for name resolution result attributes. It follows the annotation semantics defined
        ConfigOrError serviceConfig) {
    public Object getConfig() {
     * {@link ResolutionResult#getAddressesOrError()} is empty, {@link #onError(Status)} will be
       *
    public NameResolver newNameResolver(Uri targetUri, final Args args) {
     * @return a tuple of the fully parsed and validated channel configuration, else the Status.
    /**
    @Deprecated
        return new Args(this);
   */
     */
        return false;
    }
     * URI.
     *
   * from a trusted source, because if the authority is tampered with, RPCs may be sent to the
     * <p>This service is a shared resource and is only meant for quick tasks. DO NOT block or run
    @Nullable
   *
        this.addresses = checkNotNull(addresses, "StatusOr addresses cannot be null.");
    public abstract void onResult(ResolutionResult resolutionResult);
       * @since 1.25.0

    /**
      }
     * <p>Implementations return {@code null} if 'targetUri' cannot be resolved by this factory. The

    /**
     *
 * the components after the scheme for actual resolution.
      /**
     * Gets the addresses resolved by name resolution.
      return config;
    public ChannelLogger getChannelLogger() {
   * with the same argument must return the same authority.
    /**
  @Documented
          .add("channelLogger", channelLogger)
      }
     * Creates a new builder.

   */
    public StatusOr<List<EquivalentAddressGroup>> getAddressesOrError() {
     * If the NameResolver wants to support proxy, it should inquire this {@link ProxyDetector}.
  public abstract static class ServiceConfigParser {
    }
    }
     *
          .add("syncContext", syncContext)
        }
    @Nullable private final Executor executor;
       * Sets the attributes for the addresses resolved by name resolution.  If unset,
          checkNotNull(builder.serviceConfigParser, "serviceConfigParser not set");
      private IdentityHashMap<Key<?>, Object> customArgs;
     *
    /**
      stringHelper.add("attributes", attributes);
     * URI.
    }
     */
     * @return status indicating whether the resolutionResult was accepted by the listener,
        assert status != null;
     * Gets the addresses resolved by name resolution or the error in doing so.
   */
    } else {
     *
      }
        throw new IllegalStateException("NameResolverRegistry is not set in Builder");
 *
       */
  public interface Listener {
       */
    void onAddresses(
      Builder() {
    /**
        return this;
      this.metricRecorder = builder.metricRecorder;
     * defined in a java package and class appropriate for the argument's scope.
      /**
  public static final Attributes.Key<String> ATTR_BACKEND_SERVICE =
  }
        @ResolutionResultAttr Attributes attributes,
       */
 * A pluggable component that resolves a target {@link URI} and return addresses to the caller.
       *
     * @since 1.21.0
   * <p>All methods are expected to return quickly.
          .add("scheduledExecutorService", scheduledExecutorService)
     * <p>Custom args can also be used simply to avoid adding inappropriate deps to the low level
    @Nullable private final NameResolverRegistry nameResolverRegistry;
   * Receives address updates.
import javax.annotation.Nullable;
   *
    @SuppressWarnings("unchecked") // Cast is safe because all put()s go through the setArg() API.
  /**
     * @since 1.21.0
     */
      private Attributes attributes = Attributes.EMPTY;
     * Returns the {@link MetricRecorder} that the channel uses to record metrics.
     * @since 1.21.0
      private Executor executor;
      private ServiceConfigParser serviceConfigParser;

import java.util.Collections;
       * See {@link Args#getScheduledExecutorService}.
      public Builder setScheduledExecutorService(
     */
    public int getDefaultPort() {

 *

      return stringHelper.toString();
   *
            } else {
import java.util.concurrent.ScheduledExecutorService;
          .setAttributes(attributes)

     *
       * @deprecated Will be superseded by setAddressesOrError
     * io.grpc package.


   * by {@link Attributes}.
       * See {@link Args#getNameResolverRegistry}.  This is an optional field.
      @ExperimentalApi("https://github.com/grpc/grpc-java/issues/6454")
       * @param <T> Key type
        return this;
      public Builder setDefaultPort(int defaultPort) {

     */
    return customArgs != null ? new IdentityHashMap<>(customArgs) : null;
    @Nullable
import java.lang.annotation.Retention;
    }
      builder.setOffloadExecutor(executor);
            + "StatusOr.fromValue(servers)).setAttributes(attributes).build())",
    public ServiceConfigParser getServiceConfigParser() {
    /**
        return this;
          public void onError(Status error) {

      /**
     *
      /**
     * these cases.
 *
     * @throws IllegalArgumentException if targetUri does not have the expected form
   * @since 1.20.0
        return this;
   * Stops the resolution. Updates to the Listener will stop.
          }
      @Override
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1770")
     * @param error a non-OK status
          }
   */

   *
   * @since 1.0.0
      // because parse/toString is transparent so java.net.URI#create here sees the original target
      this.serviceConfigParser =
     * @since 1.0.0
     * <p>NB: Conversion is not always possible, for example {@code scheme:#frag} is a valid {@link
     * @param args other information that may be useful
      this.executor = builder.executor;


       * @param addresses Resolved addresses or an error in resolving addresses
    }
   *
    @Override
     */
      // synchronization context.
      return new ConfigOrError(status);
      @Nullable
   * @since 1.21.0
     * @param args other information that may be useful

   *

    }
 *
      }
  public @interface ResolutionResultAttr {}
    public ConfigOrError getServiceConfig() {
     * {@link #refresh()} to re-attempt resolution.
     *
      return channelLogger;
    /**
      }
     *
   * @param listener used to receive updates on the target
    }
        List<EquivalentAddressGroup> servers, @ResolutionResultAttr Attributes attributes);
      public Builder setAddressesOrError(StatusOr<List<EquivalentAddressGroup>> addresses) {
     * Handles updates on resolved addresses and attributes.
          ScheduledExecutorService scheduledExecutorService) {
   * @since 1.0.0
     * Builder for {@link Args}.
      }

       *
     * name can't be represented by any standard URI scheme or can't be encoded as a String at all.
        List<EquivalentAddressGroup> servers, @ResolutionResultAttr Attributes attributes) {
 *
       * {@link Attributes#EMPTY} will be used as a default.
     * <p>Implementations will not modify the given {@code servers}.
      }
              listener.onAddresses(addressesOrError.getValue(),
      }

   * 
       * See {@link Args#getChannelLogger}.
  /**
   * <p>An instance may not be started more than once, by any overload of this method, even after
      return builder;
      public String toString() {
   */
      }
  @Retention(RetentionPolicy.SOURCE)
   *
    private final Attributes attributes;
        return this;
      /**
   * <strong>must</strong> keep it unchanged. {@code NameResolver}s created from the same factory
       *
    public abstract String getDefaultScheme();
     * decision should be solely based on the target's scheme.
     */
     * @since 1.65.0
      }

       * See {@link Args#getDefaultPort}.  This is a required field.
      if (channelLogger == null) {
      @ExperimentalApi("https://github.com/grpc/grpc-java/issues/9406")
          .setServiceConfig(serviceConfig);
        return debugString;
       *

     * @param servers the resolved server addresses. An empty list will trigger {@link #onError}
       * See {@link Args#getSynchronizationContext}.  This is a required field.
  }
     */
  }
    public static ConfigOrError fromConfig(Object config) {
   * @param listener used to receive updates on the target
     * Returns config if exists, otherwise null.
      this.customArgs = cloneCustomArgs(builder.customArgs);
      }
    }
     * NameResolver}s.
import java.net.URI;
   * @since 1.0.0

    /**
     * <p>This method will eventually be deprecated and removed as part of a migration from {@code
     * @since 1.21.0
          .add("nameResolverRegistry", nameResolverRegistry)
    public abstract void onError(Status error);
   *
     * @since 1.21.0
    /**
    void onError(Status error);
              StatusOr.fromValue(servers)).setAttributes(attributes).build());
      /**
       * Sets the addresses resolved by name resolution.  This field is required.
    /**
    public static final class Key<T> {
     */
     *
   */
      //
        throw new IllegalStateException("ChannelLogger is not set in Builder");

    @Nullable
    public boolean equals(Object o) {
    }
     */

          @Override
    }
    /**
      // Not every io.grpc.Uri can be converted but in the ordinary ManagedChannel creation flow,
    /**
      builder.setSynchronizationContext(syncContext);
        checkNotNull(key, "key");
     */
     * <p>While ordinary {@link Args} should be universally useful and meaningful, custom arguments
 * limitations under the License.
     * Returns the overrideAuthority from channel {@link ManagedChannelBuilder#overrideAuthority}.
   * 
      }


            }
   * @since 1.21.0

     *
     *
        return this;
     * @since 1.66
       */
        return this;

  @ThreadSafe
      return MoreObjects.toStringHelper(this)
       * @since 1.49.0
      onResult(resolutionResult);

       *
        return new Key<>(debugString);
      public Builder setServiceConfigParser(ServiceConfigParser parser) {
      }
   *
    }
     *
     * Overrides the host name for L7 HTTP virtual host matching. Almost all name resolvers should
    @ResolutionResultAttr
    }
      }
            listener.onError(error);

  /**
    private ConfigOrError(Object config) {
      builder.setChannelLogger(channelLogger);
                  resolutionResult.getAttributes());
     * @param status a non-OK status
     *
    }
   *
      builder.setDefaultPort(defaultPort);
          .add("customArgs", customArgs)
    @Nullable private final MetricRecorder metricRecorder;
     * #newNameResolver(Uri, Args)} instead.
       * Creates a new instance of {@link Key}.
     * <p>Newer NameResolver implementations should prefer calling onResult2. This method exists to
     *
     */
       * @since 1.21.0
          .add("serviceConfigParser", serviceConfigParser)

       */
     * IllegalArgumentException in these cases.
     * return a {@link ConfigOrError} which contains either the successfully parsed config, or the
    /**
  }
     * @since 1.49.0
      checkArgument(!status.isOk(), "cannot use OK status: %s", status);
      /**
    public SynchronizationContext getSynchronizationContext() {
    public NameResolverRegistry getNameResolverRegistry() {
       * @param debugString a string used to describe the key, used for debugging.
            .add("config", config)
   */
   * Returns the authority used to authenticate connections to servers.  It <strong>must</strong> be
   * through {@link Listener2#onError}.
 *
 * not block</strong> within the synchronization context; blocking I/O and time-consuming tasks
       */
      private String overrideAuthority;

@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1770")
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1770")
    /**
 * You may obtain a copy of the License at
     * Returns the {@link NameResolverRegistry} that the Channel uses to look for {@link
      ConfigOrError that = (ConfigOrError) o;
    public Status getError() {
     *

     */
      return Objects.equal(status, that.status) && Objects.equal(config, that.config);
    public String getOverrideAuthority() {
     *
      public Builder setProxyDetector(ProxyDetector proxyDetector) {
      private ChannelLogger channelLogger;
       * @since 1.21.0
 * should be offloaded to a separate thread, generally {@link Args#getOffloadExecutor}.
  /**
      // string just like it did before the io.grpc.Uri migration.
 * Unless required by applicable law or agreed to in writing, software
      return syncContext;
     * @since 1.25.0
      private SynchronizationContext syncContext;
      Builder() {}
      private Integer defaultPort;
     * Useful for testing.  May be slow to calculate.
    /**
    public int hashCode() {
   * an intervening call to {@link #shutdown}.

          customArgs = new IdentityHashMap<>();
    @Nullable
    @Nullable
      this.scheduledExecutorService = builder.scheduledExecutorService;
      return serviceConfigParser;
   * <p>All methods are expected to return quickly.
      builder.setProxyDetector(proxyDetector);
      return Status.OK;
   * Channel that the name resolver is serving to crash. Errors should be propagated
import com.google.common.base.MoreObjects;
       * Builds an {@link Args}.
      }
   * useful or that would be inappropriate dependencies for this low level API. See {@link
       */
    /**
    public String toString() {
    @Override
    /**
    private final StatusOr<List<EquivalentAddressGroup>> addressesOrError;
    @Deprecated
  }
   * Receives address updates.
      public Args build() {
    @InlineMe(

    }
     * @since 1.74.0
       * See {@link Args#getMetricRecorder()}. This is an optional field.
   * @since 1.21.0
  public abstract static class Factory {
     * @since 1.0.0

      builder.setScheduledExecutorService(scheduledExecutorService);
        this.executor = executor;

       * @since 1.21.0
      if (scheduledExecutorService == null) {

      this.addressesOrError = addressesOrError;
    public boolean equals(Object obj) {
        return MoreObjects.toStringHelper(this)
       * @since 1.21.0
     *
    private final SynchronizationContext syncContext;

    @Nullable private final String overrideAuthority;
    public List<EquivalentAddressGroup> getAddresses() {
      return serviceConfig;

      }
    public ProxyDetector getProxyDetector() {
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1770")
      builder.setServiceConfigParser(serviceConfigParser);
     * Useful for testing.  May be slow to calculate.
     *
    /**
     * See documentation on {@link ProxyDetector} about how proxies work in gRPC.
        return this;
    /**
     *
      private NameResolverRegistry nameResolverRegistry;
    public static Builder newBuilder() {
    @ResolutionResultAttr
    private ConfigOrError(Status status) {
    /**
      private final String debugString;
     * Parses and validates the service configuration chosen by the name resolver.  This will

            .toString();

       * @return a new instance of Key
     * A builder for {@link ResolutionResult}.

    @Override
      /**
        return this;
 * be called sequentially.  Additionally, all methods that have side-effects, i.e.,
      }
     * the name to be resolved itself. However, there are rare cases where all or part of the target
   * @since 1.0.0
      return addressesOrError.getValue();
    }
      //  Make sure to update #toBuilder above!

      public Builder setNameResolverRegistry(NameResolverRegistry registry) {
       *
        this.syncContext = checkNotNull(syncContext);
     */
   * Starts the resolution. The method is not supposed to throw any exceptions. That might cause the
    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/6438")
     *
      }
 */
    }
     * cannot be resolved by this factory. The decision should be solely based on the scheme of the

/*
      /**
       * @since 1.74.0
        this.overrideAuthority = authority;
 * <p>Implementations <strong>don't need to be thread-safe</strong>.  All methods are guaranteed to
    @Nullable private final ChannelLogger channelLogger;

    @Override
   * Factory that creates {@link NameResolver} instances.
   * Information that a {@link Factory} uses to create a {@link NameResolver}.
   * @since 1.0.0
    }
     */
          public void onResult(ResolutionResult resolutionResult) {
      this.proxyDetector = checkNotNull(builder.proxyDetector, "proxyDetector not set");
     * not use this.

     *
     * time-consuming tasks.
 * Copyright 2015 The gRPC Authors
            if (addressesOrError.hasValue()) {
import java.lang.annotation.RetentionPolicy;
      @ExperimentalApi("https://github.com/grpc/grpc-java/issues/6438")
      public Builder setAddresses(List<EquivalentAddressGroup> addresses) {

     * Returns the {@link SynchronizationContext} where {@link #start(Listener2)}, {@link #shutdown}
  public abstract String getServiceAuthority();
       * This field is optional.
     * @since 1.79
  public static final class ResolutionResult {
   * Starts the resolution. The method is not supposed to throw any exceptions. That might cause the
   * through {@link Listener#onError}.
      return overrideAuthority;
  public abstract static class Listener2 implements Listener {
   *
      /**
     */
   */
        this.attributes = attributes;
     * Gets the Service Config parsed by {@link Args#getServiceConfigParser}.


  public void start(Listener2 listener) {
      return attributes;
      ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
     * @since 1.21.0
     * Returns a {@link ConfigOrError} for the successfully parsed config.
      stringHelper.add("serviceConfigOrError", serviceConfig);
 * {@link Listener} to receive continuous updates.
     * @since 1.21.0
   * <p>An implementation must generate it without blocking, typically in line, and
      public Builder setServiceConfig(@Nullable ConfigOrError serviceConfig) {
   * <p>This is only a hint. Implementation takes it as a signal but may not start resolution
     *     attributes, and Service Config or error
        return this;
     * port number.
     *
     *
      public ResolutionResult build() {
   * again, so we aren't yet encouraging mass-migration to it. It is fine to use and works.

        imports = {"io.grpc.NameResolver.ResolutionResult", "io.grpc.StatusOr"})
      this.channelLogger = builder.channelLogger;
public abstract class NameResolver {
      }
     * Returns the {@link ChannelLogger} for the Channel served by this NameResolver.
     *
     */
      private Key(String debugString) {
    @Override
       */
       *
      }
     * @since 1.26.0
    public final void onAddresses(
    public Status onResult2(ResolutionResult resolutionResult) {
    private Args(Builder builder) {
    /**
    public <T> T getArg(Key<T> key) {
import com.google.common.base.MoreObjects.ToStringHelper;
          StatusOr.fromValue(Collections.emptyList());
    public Builder toBuilder() {
      this.nameResolverRegistry = builder.nameResolverRegistry;
        this.serviceConfigParser = checkNotNull(parser);
        checkNotNull(value, "value");
        return this;
      return executor;
     */
    public String toString() {
     * Identifies an externally-defined custom argument that can be stored in {@link Args}.
      // Calling onResult and not onResult2 because onResult2 can only be called from a
    }
    }
       * @since 1.21.0
  /**
     * @param attributes extra information from naming system.
        this.channelLogger = checkNotNull(channelLogger);
    }
    }
      public Builder setOffloadExecutor(Executor executor) {
import java.util.IdentityHashMap;
     */
     * facilitate older {@link Listener} implementations to migrate to {@link Listener2}.
      /**
        this.scheduledExecutorService = checkNotNull(scheduledExecutorService);

     * {@link SynchronizationContext} available in {@link NameResolver.Args} that is passed
     * Custom args, in contrast, can hold arbitrary Java types, making them a useful work around in
   * later applied by the channel, or a Status containing the error encountered while parsing.
          .add("executor", executor)
     * Handles updates on resolved addresses and attributes. Must be called from the same
      builder.setNameResolverRegistry(nameResolverRegistry);
    public Attributes getAttributes() {
          .toString();
  private static IdentityHashMap<Args.Key<?>, Object> cloneCustomArgs(
        this.debugString = debugString;
      /**
import javax.annotation.concurrent.Immutable;
     * Returns the {@link ServiceConfigParser}.
    }
     * and {@link #refresh} are run from.
        StatusOr<List<EquivalentAddressGroup>> addressesOrError,
  /**

      return Objects.hashCode(addressesOrError, attributes, serviceConfig);
      return proxyDetector;
 * @since 1.0.0
   * <p>This is a replacement API of {@code Listener}. However, we think this new API may change
       * Sets the addresses resolved by name resolution or the error in doing so. This field is
     * can apply just to resolvers of a certain URI scheme, just to resolvers producing a particular

     */
        return this;
       * @since 1.21.0
     * Converts these results back to a builder.
     * @since 1.21.0
       */
     * @since 1.21.0
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/4972")
    private final Object config;
       *
     *
       *
  public static final class Args {
     * Constructs a new builder of a name resolution result.
  @Nullable
   * Re-resolve the name.
     */
     *
 * <p>A {@code NameResolver} does not need to automatically re-resolve on failure. Instead, the
    /**
        this.metricRecorder = metricRecorder;
   * an intervening call to {@link #shutdown}.

   */
      private ConfigOrError serviceConfig;
    }
   *
   * @since 1.21.0
    private final ProxyDetector proxyDetector;
  public abstract void shutdown();

        return this;
        if (customArgs == null) {
package io.grpc;
  }
   * <p>An instance may not be started more than once, by any overload of this method, even after
     * @since 1.26.0
          ResolutionResult.newBuilder().setAddressesOrError(
      return newBuilder()
    /**
     *
     */
  /**
     * Custom args are identified by an instance of {@link Args.Key} which should be a constant
     * Returns the value of a custom arg named 'key', or {@code null} if it's not set.

    }
       * See {@link Args#getProxyDetector}.  This is required field.
    /**
    }

          && Objects.equal(this.attributes, that.attributes)
    }
     */
            .add("error", status)

       * @since 1.21.0
       */

  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1770")
        this.defaultPort = defaultPort;
      if (o == null || getClass() != o.getClass()) {
      }
    public static final class Builder {

      Builder builder = new Builder();
    /**
     *
          .add("overrideAuthority", overrideAuthority)
          .add("defaultPort", defaultPort)
   * @since 1.21.0
     * exceptions but return a Status representing the failure.  The value inside the
    @Override

     * Uri} but not a valid {@link URI} because its path is empty. The default implementation throws
import java.util.List;
      builder.setOverrideAuthority(overrideAuthority);
   * <p>Note this class overrides neither {@code equals()} nor {@code hashCode()}.
     * Handles a name resolving error from the resolver. The listener is responsible for eventually
    /**
  }
     * @param rawServiceConfig The {@link Map} representation of the service config
      // Throwing IAE shouldn't surprise non-framework callers either. After all, many existing
   */
     *
}
    public String toString() {
    }
      private ScheduledExecutorService scheduledExecutorService;
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1770")

     * @param targetUri the target URI to be resolved, whose scheme must not be {@code null}
import static com.google.common.base.Preconditions.checkArgument;
import javax.annotation.concurrent.ThreadSafe;
      }
 *
      this.attributes = checkNotNull(attributes, "attributes");
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1770")
     * @deprecated This will be removed in 1.22.0
    @Nullable
   *
    /**

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/9406")
       * @since 1.21.0
       */
        this.serviceConfig = serviceConfig;
      public static <T> Key<T> create(String debugString) {
    start((Listener) listener);
 */
     * invoking {@link NameResolver#refresh()} to re-attempt resolution.
     */
      return scheduledExecutorService;
   *
      if (config != null) {

       */
 * distributed under the License is distributed on an "AS IS" BASIS,
     * @param resolutionResult the resolved server addresses or error in address resolution,
     *
      if (this == o) {
          .setAddressesOrError(addressesOrError)
      onResult(
   *
     */
    }
      }
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1770")
