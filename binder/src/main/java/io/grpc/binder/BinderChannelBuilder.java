   * change over time. Clients that require the v2 strategy should configure it explicitly using
  }
        sourceContext,
import io.grpc.binder.internal.BinderClientTransportFactory;
   *
   * ManagedChannelBuilder#idleTimeout(long, TimeUnit)} or triggered manually with {@link
      @Nullable String target,
  @DoNotCall("Unsupported. Use forAddress(AndroidComponentAddress, Context) instead")
        null, checkNotNull(target, "target"), sourceContext, channelCredentials);
  }
    transportFactoryBuilder.setUseLegacyAuthStrategy(false);
    return managedChannelImplBuilder;
   * @return this
      AndroidComponentAddress directAddress,
   */
import static com.google.common.base.Preconditions.checkState;
  }
        checkNotNull(directAddress, "directAddress"),
   *
   * this method. Eventually, this strategy will become the default and legacy support will be
   * ManagedChannelBuilder#idleTimeout(long, TimeUnit)} or triggered manually with {@link
  /**

   *
   *

  private BinderChannelBuilder(
    throw new UnsupportedOperationException(
   * after 30 minutes without use by default but can be configured via {@link
 *
    return this;
  @Override
   * Disables the channel idle timeout and prevents it from being enabled. This allows a centralized
  @SuppressWarnings("deprecation") // Not extending ForwardingChannelBuilder2 to preserve ABI.

  /** Sets the policy for inbound parcelable objects. */
   *
   * @return a new builder
   *
   * <p>Callers need not specify an authorization strategy, but the default is unspecified and will
    return this;
  public static BinderChannelBuilder forTarget(
  protected ManagedChannelBuilder<?> delegate() {
   * <p>You the caller are responsible for managing the lifecycle of any channels built by the
   * <p>You the caller are responsible for managing the lifecycle of any channels built by the
   * <p>You the caller are responsible for managing the lifecycle of any channels built by the
        new FixedObjectPool<>(checkNotNull(scheduledExecutorService, "scheduledExecutorService")));
    } else {
   * ManagedChannelBuilder#idleTimeout(long, TimeUnit)} or triggered manually with {@link
    transportFactoryBuilder =
   * resulting builder. They will not be shut down automatically.

   * <p>Note that, unlike ordinary authorization, pre-authorization is performed against the server
   * Provides a custom {@link Executor} for accessing this application's main thread.
/*
   * Creates a channel builder that will bind to a remote Android service.
   * <p>You the caller are responsible for managing the lifecycle of any channels built by the
    return new BinderChannelBuilder(
  private boolean strictLifecycleManagement;
        BinderChannelCredentials.forDefault());
        "call forAddress(AndroidComponentAddress, Context) instead");
   * BinderChannelCredentials.
   * "keep-alive" and "background activity launch" abuse, even if it's ultimately unauthorized.
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/12191")
   * when the channel is built, the builder will use a static cached thread pool.
   * check against a server app's PackageManager-registered identity without actually creating an
   *
        checkNotNull(directAddress, "directAddress"), null, sourceContext, channelCredentials);
      AndroidComponentAddress directAddress, Context sourceContext) {
 * Copyright 2020 The gRPC Authors
   */
import io.grpc.internal.FixedObjectPool;
   */
  /**
    return this;
import io.grpc.ForwardingChannelBuilder;
      managedChannelImplBuilder =
      BinderChannelCredentials channelCredentials) {
 * Unless required by applicable law or agreed to in writing, software
   * ManagedChannel#enterIdle()}.
   * communicate with the same application UID.
import static com.google.common.base.Preconditions.checkNotNull;
   * <p>The default value of this property is false but it will become true in a future release.
   *
  @Override
  }
   * <p>The underlying Android binding will be torn down when the channel becomes idle. This happens
   */
   * resulting builder. They will not be shut down automatically.
   * ManagedChannel#enterIdle()}.
  public BinderChannelBuilder useLegacyAuthStrategy() {
   * <p>Android users can be tricked into installing a malicious app with the same package name as a
  /**
   * behavior change and the small performance cost.
import java.util.concurrent.ScheduledExecutorService;
    return this;

   * Specifies how and when to authorize a server against this Channel's {@link SecurityPolicy}.
      Context sourceContext,
import com.google.errorprone.annotations.DoNotCall;
   * Creates a channel builder that will bind to a remote Android service, via a string target name
 *
   *
        "Idle timeouts are not supported when strict lifecycle management is enabled");
    transportFactoryBuilder.setPreAuthorizeServers(preAuthorize);
   * preferred for two reasons: First, the legacy strategy considers the UID of the server *process*
 * you may not use this file except in compliance with the License.
    transportFactoryBuilder.setScheduledExecutorPool(
}
  /** Specifies certain optional aspects of the underlying Android Service binding. */
   * work with all versions of the grpc-binder server.
   * Creates a channel builder that will bind to a remote Android service, via a string target name
   * fake Service component is registered with `ShadowPackageManager` using `addOrUpdateService()`.
  }
      ScheduledExecutorService scheduledExecutorService) {
   * <p>Pre-authorization is strongly recommended but it remains optional for now because of this
   *
   * means the calling UID must be rechecked on every subsequent RPC. For these reasons, prefer
 *     Services</a>
   * @return this
 * @see <a href="https://developer.android.com/guide/components/bound-services.html">Bound
    transportFactoryBuilder.setInboundParcelablePolicy(inboundParcelablePolicy);
 */
  public static BinderChannelBuilder forAddress(
   * <p>Optional. A default implementation will be used if no custom Executor is provided.
   * after 30 minutes without use by default but can be configured via {@link
  }
   * @return this
  }
   *


import io.grpc.ManagedChannel;

   *
      String target, Context sourceContext, BinderChannelCredentials channelCredentials) {
 *
   * <p>Callers need not specify an authorization strategy, but the default is unspecified and can
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/10173")

   * after 30 minutes without use by default but can be configured via {@link
            .setChannelCredentials(channelCredentials);
  }
   * instance of it. This is especially important for security when the server's direct address
    return super.build();
        new BinderClientTransportFactory.Builder()
  }
   */
  public static BinderChannelBuilder forAddress(String name, int port) {
   */
   * @return a new builder
  }
   *
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/12397")
   *
  }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  /**
  }
   * ManagedChannel#enterIdle()}.
   * an appropriate {@link SecurityPolicy}. But merely binding to a malicious server can enable
    return new BinderChannelBuilder(
      InboundParcelablePolicy inboundParcelablePolicy) {
            .setSourceContext(sourceContext)
    idleTimeout(60, TimeUnit.SECONDS);
   * we connect to. This is problematic for services using the `android:isolatedProcess` attribute,

   * @param target A target uri which should resolve into an {@link AndroidComponentAddress}
  }
          new ManagedChannelImplBuilder(target, transportFactoryBuilder, null);
  public BinderChannelBuilder inboundParcelablePolicy(

    return this;

        !strictLifecycleManagement,
   *
    strictLifecycleManagement = true;
   * @param sourceContext the context to bind from (e.g. The current Activity or Application).
  public BinderChannelBuilder preAuthorizeServers(boolean preAuthorize) {
    setNameResolverArg(
 * See the License for the specific language governing permissions and
   * ManagedChannelBuilder#idleTimeout(long, TimeUnit)} or triggered manually with {@link
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/10173")
import io.grpc.ExperimentalApi;

        "call forAddress(AndroidComponentAddress, Context) instead");
 * limitations under the License.
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/8022")
   * @return a new builder
   * Pre-authorization mitigates these threats by performing a preliminary {@link SecurityPolicy}
   *
   * @param sourceContext the context to bind from (e.g. The current Activity or Application).
   */
   * @return this
   * <p>The underlying Android binding will be torn down when the channel becomes idle. This happens
        null,
/**
   */
   * rather than relying on the default.
  public BinderChannelBuilder strictLifecycleManagement() {
   * @param directAddress the {@link AndroidComponentAddress} referencing the service to bind to.
 *
  public static BinderChannelBuilder forTarget(String target, Context sourceContext) {
    return new BinderChannelBuilder(
   * commonly due to services that set `android:isolatedProcess=true`.
   * ({@link #useLegacyAuthStrategy}), by considering the UID of the server *app* we connect to,
public final class BinderChannelBuilder extends ForwardingChannelBuilder<BinderChannelBuilder> {
   *
  /**

   * <p>The underlying Android binding will be torn down when the channel becomes idle. This happens
   * hosting app -- any non-trivial SecurityPolicy would fail to authorize it. Second, the legacy
   * deprecated and removed.
 * You may obtain a copy of the License at
   * Provides a custom scheduled executor service.
   *     referencing the service to bind to.
    return this;
   *
    transportFactoryBuilder.setOffloadExecutorPool(
   *
  }
        managedChannelImplBuilder.getOffloadExecutorPool());
    return this;
   * Creates a channel builder that will bind to a remote Android service with provided
   * but under a different "ephemeral" UID that any non-trivial SecurityPolicy would fail to
   * <p>Furthermore, the v2 authorization strategy performs SecurityPolicy checks earlier in the
import io.grpc.ManagedChannelBuilder;
   * Checks servers against this Channel's {@link SecurityPolicy} *before* binding.
   *
   * legitimate server. That's why we don't send calls to a server until it has been authorized by
   *

   * app's UID, not the UID of the process hosting the bound Service. These can be different, most
   *
   * Provides a custom security policy.
   * ManagedChannel#enterIdle()}.
   * after 30 minutes without use by default but can be configured via {@link

  public static BinderChannelBuilder forAddress(
    transportFactoryBuilder.setBindServiceFlags(bindServiceFlags);
  public BinderChannelBuilder securityPolicy(SecurityPolicy securityPolicy) {
    return this;
    super.idleTimeout(value, unit);

   *     establish a binder connection.
   * @param directAddress the {@link AndroidComponentAddress} referencing the service to bind to.
   * the `android:isolatedProcess` attribute, which run with the same authority as the hosting app,
   * <p>The underlying Android binding will be torn down when the channel becomes idle. This happens
  public BinderChannelBuilder mainThreadExecutor(Executor mainThreadExecutor) {
   * work with all versions of the grpc-binder server.
   *     establish a binder connection.

 * distributed under the License is distributed on an "AS IS" BASIS,

 * Builder for a gRPC channel which communicates with an Android bound service.
  private final BinderClientTransportFactory.Builder transportFactoryBuilder;
   * without further UID checks. For these reasons, clients should prefer the v2 strategy.
   * <p>This is an optional parameter. If the user has not provided a scheduled executor service
  }
   * @param channelCredentials the arbitrary binder specific channel credentials to be used to
import io.grpc.internal.ManagedChannelImplBuilder;
        ApiConstants.SOURCE_ANDROID_CONTEXT, transportFactoryBuilder.getSourceContext());
    return this;
   *
   * <p>The server does not know which authorization strategy a client is using. Both strategies
   * eventually become {@link #useV2AuthStrategy()}. Clients that require the legacy strategy should
  }
import java.util.concurrent.TimeUnit;
   *
  private final ManagedChannelImplBuilder managedChannelImplBuilder;
    super.idleTimeout(1000, TimeUnit.DAYS); // >30 days disables timeouts entirely.
  /** Always fails. Call {@link #forAddress(AndroidComponentAddress, Context)} instead. */
   * isn't known in advance but rather resolved via target URI or discovered by other means.
   * @param sourceContext the context to bind from (e.g. The current Activity or Application).
  }
   *     referencing the service to bind to.
 *     http://www.apache.org/licenses/LICENSE-2.0
   * <p>This method selects the original "legacy" authorization strategy, which is no longer
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/12397")
  /**
   * Specifies how and when to authorize a server against this Channel's {@link SecurityPolicy}.
package io.grpc.binder;
    checkState(
   * connection handshake, which allows subsequent RPCs over that connection to proceed securely
   * <p>The server does not know which authorization strategy a client is using. Both strategies
   * @param channelCredentials the arbitrary binder specific channel credentials to be used to
      Context sourceContext,
    }
    return this;
   * which will be resolved.
   *
 */
   * {@link #useV2AuthStrategy} instead.
    transportFactoryBuilder.setMainThreadExecutor(mainThreadExecutor);
   *

   * <p>This is optional. If the user has not provided a security policy, this channel will only
      @Nullable AndroidComponentAddress directAddress,
import javax.annotation.Nullable;
   */
   * <p>If moving to the new authorization strategy causes a robolectric test to fail, ensure your
      managedChannelImplBuilder =
   * <p>This method selects the v2 authorization strategy. It improves on the original strategy
  public static BinderChannelBuilder forTarget(String target) {
  /**
   */
   * resulting builder. They will not be shut down automatically.
    transportFactoryBuilder.setSecurityPolicy(securityPolicy);
   * which runs them under a different "ephemeral" UID. This UID lacks all the privileges of the
   *

   *
   * another part of the application accidentally enabling the idle timeout.
    transportFactoryBuilder.setUseLegacyAuthStrategy(true);

 * Licensed under the Apache License, Version 2.0 (the "License");
   *
   *
   * @param target A target uri which should resolve into an {@link AndroidComponentAddress}
   * authorize.
   * Clients that require a particular behavior should configure it explicitly using this method
  /**
          new ManagedChannelImplBuilder(

  /** Always fails. Call {@link #forAddress(AndroidComponentAddress, Context)} instead. */
   * resulting builder. They will not be shut down automatically.
   *
   * which will be resolved.
  public BinderChannelBuilder idleTimeout(long value, TimeUnit unit) {
  /**
  public BinderChannelBuilder useV2AuthStrategy() {
  }
   * application method to configure the channel builder and return it, without worrying about
    return new BinderChannelBuilder(
  }
import android.content.Context;
    throw new UnsupportedOperationException(
import java.util.concurrent.Executor;
  public BinderChannelBuilder setBindServiceFlags(BindServiceFlags bindServiceFlags) {
  public ManagedChannel build() {
   */
  /**
   *
  @Override
      BinderChannelCredentials channelCredentials) {
   * removed.
        null, checkNotNull(target, "target"), sourceContext, BinderChannelCredentials.forDefault());
    if (directAddress != null) {
   * @return a new builder
   * configure it explicitly using this method. Eventually, however, legacy support will be
  /**
   * authorization strategy performs SecurityPolicy checks later in the connection handshake, which
              directAddress, directAddress.getAuthority(), transportFactoryBuilder, null);

  public BinderChannelBuilder scheduledExecutorService(

  @DoNotCall("Unsupported. Use forTarget(String, Context) instead")
   * @return this
   * rather than the server *process*. This allows clients to connect to services configured with
   * @param sourceContext the context to bind from (e.g. The current Activity or Application).
