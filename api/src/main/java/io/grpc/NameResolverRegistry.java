  private ImmutableMap<String, NameResolverProvider> effectiveProviders = ImmutableMap.of();

import java.util.logging.Logger;
    ArrayList<Class<?>> list = new ArrayList<>();
import java.util.ServiceLoader;
import java.util.HashMap;

  /**
      }
import java.util.List;

  private static final String UNKNOWN_SCHEME = "unknown";
    if (scheme == null) {
  static List<Class<?>> getHardCodedClasses() {
   */

    try {
 *

      List<NameResolverProvider> providerList = ServiceProviders.loadAll(
  private static final class NameResolverPriorityAccessor
          NameResolverProvider.class,
   * <p>Providers will be used in priority order. In case of ties, providers are used in

   * {@code false}, this method will throw {@link IllegalArgumentException}.
import java.net.URI;
 */

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
import java.util.Collections;
    } catch (ClassNotFoundException e) {

    @Override
 * loads providers at runtime through the Java service provider mechanism.
    }
    refreshProviders();
  private static final Logger logger = Logger.getLogger(NameResolverRegistry.class.getName());
      list.add(Class.forName("io.grpc.binder.internal.IntentNameResolverProvider"));
    }
 * Unless required by applicable law or agreed to in writing, software
   *
 * See the License for the specific language governing permissions and
import javax.annotation.concurrent.ThreadSafe;

  }


        instance.addProvider(provider);
  }
 * @since 1.21.0
    // Class.forName(String) is used to remove the need for ProGuard configuration. Note that
  @GuardedBy("this")
    return providers().get(scheme.toLowerCase(Locale.US));
  }
      return null;
  private final LinkedHashSet<NameResolverProvider> allProviders = new LinkedHashSet<>();
    return factory;
        logger.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This "
 *
    }
    addProvider(provider);
      NameResolverProvider provider = getProviderForScheme(targetUri.getScheme());
    checkArgument(provider.isAvailable(), "isAvailable() returned false");
      instance.refreshProviders();
    public int getPriority(NameResolverProvider provider) {
import javax.annotation.Nullable;
 *
  @GuardedBy("this")
import java.util.Locale;
  /** Generated from {@code allProviders}. Is mapping from scheme key to the highest priority
  /**
import java.util.LinkedHashSet;
      NameResolverProvider existing = refreshedProviders.get(scheme);
      }
    }
 * Copyright 2019 The gRPC Authors
  private final NameResolver.Factory factory = new NameResolverFactory();
    @Override
   * {@link NameResolverProvider}. Is replaced instead of mutating. */
    }
import com.google.common.collect.ImmutableMap;
  public NameResolverProvider getProviderForScheme(String scheme) {
      logger.log(Level.FINE, "Unable to find IntentNameResolverProvider", e);

  }
    public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {
   * Deregisters a provider.  No-op if the provider is not in the registry.
    allProviders.add(provider);
    @Nullable
      return provider.isAvailable();
          ServiceLoader
      if (maxPriority < provider.priority()) {

  public synchronized void deregister(NameResolverProvider provider) {
    allProviders.remove(provider);
  }
      instance = new NameResolverRegistry();
import java.util.ArrayList;
import java.util.logging.Level;
      return provider == null ? null : provider.newNameResolver(targetUri, args);
    @Override
      for (NameResolverProvider provider : providerList) {
public final class NameResolverRegistry {
      return provider == null ? null : provider.newNameResolver(targetUri, args);
    @Override
import static com.google.common.base.Preconditions.checkArgument;
    return instance;

    }
  @VisibleForTesting
    // https://sourceforge.net/p/proguard/bugs/418/
    return Collections.unmodifiableList(list);
   * Returns the default registry that loads providers via the Java service loader mechanism.
   *
    effectiveProviders = ImmutableMap.copyOf(refreshedProviders);
            .iterator(),
        maxPriority = provider.priority();
        refreshedProviders.put(scheme, provider);
    refreshProviders();
    int maxPriority = Integer.MIN_VALUE;
  /**
      return NameResolverRegistry.this.getDefaultScheme();
   */
    public boolean isAvailable(NameResolverProvider provider) {
}
  @VisibleForTesting
  private static NameResolverRegistry instance;
   */

  }
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Registry of {@link NameResolverProvider}s.  The {@link #getDefaultRegistry default instance}
    @Nullable
        logger.fine("Service loader found " + provider);
   * Register a provider.
  public synchronized void register(NameResolverProvider provider) {
    return defaultScheme;
      }
          new NameResolverPriorityAccessor());
   */
      if (existing == null || existing.priority() < provider.priority()) {
  public NameResolver.Factory asFactory() {
    }
import com.google.common.annotations.VisibleForTesting;
      if (providerList.isEmpty()) {
package io.grpc;
 *     http://www.apache.org/licenses/LICENSE-2.0
  private synchronized void addProvider(NameResolverProvider provider) {
  private String defaultScheme = UNKNOWN_SCHEME;
    String refreshedDefaultScheme = UNKNOWN_SCHEME;
            .load(NameResolverProvider.class, NameResolverProvider.class.getClassLoader())
/**
   * that scheme.
      implements ServiceProviders.PriorityAccessor<NameResolverProvider> {
    }
      String scheme = provider.getScheme();
    // ProGuard does not detect usages of Class.forName(String, boolean, ClassLoader):
import com.google.errorprone.annotations.concurrent.GuardedBy;
    } catch (ClassNotFoundException e) {
  }
    @Override

  private synchronized void refreshProviders() {
 */
  }
    return effectiveProviders;
   * @param provider the provider that was added to the register via {@link #register}.
  synchronized Map<String, NameResolverProvider> providers() {
  }
      }
            + "is probably due to a broken build. If using ProGuard, check your configuration");
  @GuardedBy("this")
    defaultScheme = refreshedDefaultScheme;
 * You may obtain a copy of the License at

      list.add(Class.forName("io.grpc.internal.DnsNameResolverProvider"));
 *
    // We prefer first-registered providers
    for (NameResolverProvider provider : allProviders) {
          NameResolverRegistry::getHardCodedClasses,
   * registration order.
/*
   *
      return provider.priority();
  public static synchronized NameResolverRegistry getDefaultRegistry() {
  }
      NameResolverProvider provider = getProviderForScheme(targetUri.getScheme());
  public synchronized String getDefaultScheme() {
  private final class NameResolverFactory extends NameResolver.Factory {
  /**
   * Returns effective providers map from scheme to the highest priority NameResolverProvider of
@ThreadSafe


    public String getDefaultScheme() {
    try {
    Map<String, NameResolverProvider> refreshedProviders = new HashMap<>();
    }
      logger.log(Level.FINE, "Unable to find DNS NameResolver", e);
import java.util.Map;
    }
 * you may not use this file except in compliance with the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.

    public NameResolver newNameResolver(io.grpc.Uri targetUri, NameResolver.Args args) {
        refreshedDefaultScheme = provider.getScheme();
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/4159")
  }
   * <p>If the provider's {@link NameResolverProvider#isAvailable isAvailable()} returns

    if (instance == null) {
