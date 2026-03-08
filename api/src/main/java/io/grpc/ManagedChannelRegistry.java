    StringBuilder error = new StringBuilder();
      if (result.getChannelBuilder() != null) {
 *

    return effectiveProviders;
  private List<ManagedChannelProvider> effectiveProviders = Collections.emptyList();
    refreshProviders();
    }
 * Unless required by applicable law or agreed to in writing, software
    }

    // ProGuard does not detect usages of Class.forName(String, boolean, ClassLoader):
          nameResolverRegistry.getDefaultScheme());
    }
  ManagedChannelProvider provider() {
  }
        error.append(provider.getClass().getName());
      List<ManagedChannelProvider> providerList = ServiceProviders.loadAll(
  private final LinkedHashSet<ManagedChannelProvider> allProviders = new LinkedHashSet<>();
   * {@code false}, this method will throw {@link IllegalArgumentException}.

              ? Uri.parse(target).getScheme()
      return provider.isAvailable();
import java.util.ServiceLoader;
        logger.fine("Service loader found " + provider);

  static List<Class<?>> getHardCodedClasses() {
public final class ManagedChannelRegistry {
   * registration order.
 * Copyright 2020 The gRPC Authors
   *
    } catch (ClassNotFoundException e) {
    @Override
    // Class.forName(String) is used to remove the need for ProGuard configuration. Note that
 * You may obtain a copy of the License at
  @VisibleForTesting
    }
      error.append(provider.getClass().getName());
    if (instance == null) {
  ManagedChannelBuilder<?> newChannelBuilder(String target, ChannelCredentials creds) {
          = provider.newChannelBuilder(target, creds);
 * distributed under the License is distributed on an "AS IS" BASIS,
  /**
    public ProviderNotFoundException(String msg) {

   * Returns the default registry that loads providers via the Java service loader mechanism.
      list.add(Class.forName("io.grpc.netty.UdsNettyChannelProvider"));
    public boolean isAvailable(ManagedChannelProvider provider) {
    return instance;
              : new URI(target).getScheme();
   */
 *
  // For emulating ManagedChannelProvider.provider()
      for (ManagedChannelProvider provider : providerList) {
   */
    }
 * See the License for the specific language governing permissions and
    allProviders.add(provider);
   * Returns effective providers, in priority order.
          ManagedChannelRegistry::getHardCodedClasses,
  /** Immutable, sorted version of {@code allProviders}. Is replaced instead of mutating. */
    }
    Preconditions.checkArgument(provider.isAvailable(), "isAvailable() returned false");
      error.append(": ");
      public int compare(ManagedChannelProvider o1, ManagedChannelProvider o2) {
 * you may not use this file except in compliance with the License.

 * Registry of {@link ManagedChannelProvider}s. The {@link #getDefaultRegistry default instance}
   * <p>Providers will be used in priority order. In case of ties, providers are used in
   * Register a provider.
    // sort() must be stable, as we prefer first-registered providers
      if (!channelProviderSocketAddressTypes.containsAll(nameResolverSocketAddressTypes)) {
   */
   * Deregisters a provider.  No-op if the provider is not in the registry.
    private static final long serialVersionUID = 1;
    } catch (ClassNotFoundException e) {
  /**
      super(msg);
  /** Thrown when no suitable {@link ManagedChannelProvider} objects can be found. */
  }
    NameResolverProvider nameResolverProvider = null;
import java.util.Collection;

      instance.refreshProviders();
        error.append(Arrays.toString(nameResolverSocketAddressTypes.toArray()));
  }
  }
            .iterator(),
 * Licensed under the Apache License, Version 2.0 (the "License");
    if (providers.isEmpty()) {
@Internal
  @VisibleForTesting
    for (ManagedChannelProvider provider : providers()) {
        continue;
import java.net.URISyntaxException;
          = provider.getSupportedSocketAddressTypes();
        instance.addProvider(provider);
      logger.log(Level.FINE, "Unable to find UdsNettyChannelProvider", e);
   * <p>If the provider's {@link ManagedChannelProvider#isAvailable isAvailable()} returns
import java.util.Arrays;
    public int getPriority(ManagedChannelProvider provider) {
        = (nameResolverProvider != null)
      return provider.priority();
 */

  }
    List<ManagedChannelProvider> providers = new ArrayList<>(allProviders);
    }

   * @param provider the provider that was added to the register via {@link #register}.
    try {
        return result.getChannelBuilder();

import java.util.List;
        Collections.emptySet();

    return providers.isEmpty() ? null : providers.get(0);
    addProvider(provider);
    try {
          + "artifact");
import com.google.common.base.Preconditions;
  }
}
@ThreadSafe
          new ManagedChannelPriorityAccessor());
    if (nameResolverProvider == null) {
    throw new ProviderNotFoundException(error.substring(2));
    // Sort descending based on priority.
    }));
    List<ManagedChannelProvider> providers = providers();
      error.append(result.getError());
            .load(ManagedChannelProvider.class, ManagedChannelProvider.class.getClassLoader())
  private static final class ManagedChannelPriorityAccessor
  /**
 * loads providers at runtime through the Java service provider mechanism.
        ? nameResolverProvider.getProducedSocketAddressTypes() :
    }
  public static final class ProviderNotFoundException extends RuntimeException {
package io.grpc;
import java.net.SocketAddress;
    // https://sourceforge.net/p/proguard/bugs/418/
    @Override
import java.util.LinkedHashSet;
  public static synchronized ManagedChannelRegistry getDefaultRegistry() {
          ServiceLoader
        error.append("; ");
  ManagedChannelBuilder<?> newChannelBuilder(NameResolverRegistry nameResolverRegistry,
 *
      }
        error.append(": does not support 1 or more of ");
    effectiveProviders = Collections.unmodifiableList(providers);
import com.google.common.annotations.VisibleForTesting;
      throw new ProviderNotFoundException("No functional channel service provider found. "
 *
      Collection<Class<? extends SocketAddress>> channelProviderSocketAddressTypes
import java.util.logging.Level;
          ManagedChannelProvider.class,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   *
  @VisibleForTesting
      instance = new ManagedChannelRegistry();

    try {
      ManagedChannelProvider.NewChannelBuilderResult result
 *     http://www.apache.org/licenses/LICENSE-2.0

  }
 * @since 1.32.0
      }
  public synchronized void register(ManagedChannelProvider provider) {
  public synchronized void deregister(ManagedChannelProvider provider) {
      String scheme =
    }
import java.util.logging.Logger;
   */
          FeatureFlags.getRfc3986UrisEnabled()
      String target, ChannelCredentials creds) {
 * limitations under the License.
import com.google.errorprone.annotations.concurrent.GuardedBy;
    } catch (URISyntaxException ignore) {

    List<ManagedChannelProvider> providers = providers();
      list.add(Class.forName("io.grpc.netty.NettyChannelProvider"));
    try {
import java.util.Comparator;
      // bad URI found, just ignore and continue

  private static ManagedChannelRegistry instance;
  }

      implements ServiceProviders.PriorityAccessor<ManagedChannelProvider> {
    refreshProviders();
      nameResolverProvider = nameResolverRegistry.getProviderForScheme(

    List<Class<?>> list = new ArrayList<>();
  }

      logger.log(Level.FINE, "Unable to find OkHttpChannelProvider", e);
    }
      list.add(Class.forName("io.grpc.okhttp.OkHttpChannelProvider"));
    }
    return Collections.unmodifiableList(list);
      }
  @GuardedBy("this")
import java.net.URI;
      nameResolverProvider = nameResolverRegistry.getProviderForScheme(scheme);
  @GuardedBy("this")
  }
      }
    Collections.sort(providers, Collections.reverseOrder(new Comparator<ManagedChannelProvider>() {
  /**
  }
 */
  synchronized List<ManagedChannelProvider> providers() {
/*
      error.append("; ");
import javax.annotation.concurrent.ThreadSafe;
    return newChannelBuilder(NameResolverRegistry.getDefaultRegistry(), target, creds);
  private static final Logger logger = Logger.getLogger(ManagedChannelRegistry.class.getName());
  private synchronized void refreshProviders() {
import java.util.Collections;
        return o1.priority() - o2.priority();
      logger.log(Level.FINE, "Unable to find NettyChannelProvider", e);
    } catch (ClassNotFoundException e) {
import java.util.ArrayList;
  private synchronized void addProvider(ManagedChannelProvider provider) {
          + "Try adding a dependency on the grpc-okhttp, grpc-netty, or grpc-netty-shaded "
    allProviders.remove(provider);
/**
      @Override
    Collection<Class<? extends SocketAddress>> nameResolverSocketAddressTypes
  }

   *
