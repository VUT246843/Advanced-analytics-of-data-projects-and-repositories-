          args.getMetricRecorder(), args);

import java.net.URI;
  }
  }
  public static final Args.Key<Supplier<XdsClient>> XDS_CLIENT_SUPPLIER =
 * You may obtain a copy of the License at
import java.net.InetSocketAddress;
   * A convenient method to allow creating a {@link XdsNameResolverProvider} with custom scheme
  /**
import javax.annotation.Nullable;
   * If provided, the suppler must return non-null when lb.start() is called (which implies not
      String name = targetPath.substring(1);
   * Provides the counter for aggregating outstanding requests per cluster:eds_service_name.

      return new XdsNameResolver(
          bootstrapOverride,
  @Override
 */
  private static final String SCHEME = "xds";
    this(SCHEME, null);

import java.util.Collections;
import java.util.concurrent.atomic.AtomicLong;

 *
  }
          args.getScheduledExecutorService(),
    AtomicLong getOrCreate(String cluster, @Nullable String edsServiceName);

 *
 * you may not use this file except in compliance with the License.
          args.getServiceConfigParser(), args.getSynchronizationContext(),
   */
/*

    return 4;
    return null;
  public XdsNameResolverProvider() {
import io.grpc.xds.client.XdsClient;
package io.grpc.xds;
 * through {@link io.grpc.NameResolverRegistry} with the URI scheme "xds".

  public String getDefaultScheme() {
/**
   */
 * Licensed under the Apache License, Version 2.0 (the "License");
          "the path component (%s) of the target (%s) must start with '/'",
public final class XdsNameResolverProvider extends NameResolverProvider {
 * <p>It resolves a target URI whose scheme is {@code "xds"}. The authority of the
 * slash {@code '/'}, will indicate the name to use in the VHDS query.
   * throwing), and the XdsClient must remain alive until lb.shutdown() returns. It may only be
                                                      @Nullable Map<String, ?> bootstrapOverride) {
  public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
    return Collections.singleton(InetSocketAddress.class);
    return true;
import static com.google.common.base.Preconditions.checkNotNull;
          targetUri, name, args.getOverrideAuthority(),
import java.util.Map;
  protected boolean isAvailable() {
  @Override
  @Override
 * Unless required by applicable law or agreed to in writing, software
    // Set priority value to be < 5 as we still want DNS resolver to be the primary default
      Args.Key.create("io.grpc.xds.XdsNameResolverProvider.XDS_CLIENT_SUPPLIER");
 *


@Internal
   * called from the synchronization context.
    // resolver.
    if (scheme.equals(targetUri.getScheme())) {
                                 @Nullable Map<String, ?> bootstrapOverride) {
  private final Map<String, ?> bootstrapOverride;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  @Override

    return new XdsNameResolverProvider(scheme, bootstrapOverride);
  @Override
   */
 * limitations under the License.
  }
  }
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    }
 *
    this.scheme = checkNotNull(scheme, "scheme");

          targetUri);
 * target URI is never used for current release. The path of the target URI, excluding the leading
import java.util.Collection;
 * A provider for {@link XdsNameResolver}.
  }
  protected int priority() {

  public static XdsNameResolverProvider createForTest(String scheme,
    this.bootstrapOverride = bootstrapOverride;
import io.grpc.NameResolver.Args;
  private XdsNameResolverProvider(String scheme,
      Preconditions.checkArgument(
import io.grpc.NameResolverProvider;
    return scheme;
 */
  }
import java.util.function.Supplier;
import java.net.SocketAddress;
  private final String scheme;
      String targetPath = checkNotNull(targetUri.getPath(), "targetPath");
import io.grpc.Internal;
 * Copyright 2019 The gRPC Authors
  public XdsNameResolver newNameResolver(URI targetUri, Args args) {
          targetPath,
   * and bootstrap.
import com.google.common.base.Preconditions;
  /**
  /**
}
 *
  interface CallCounterProvider {
          targetPath.startsWith("/"),
 *     http://www.apache.org/licenses/LICENSE-2.0
 * <p>This class should not be directly referenced in code. The resolver should be accessed
 * See the License for the specific language governing permissions and

