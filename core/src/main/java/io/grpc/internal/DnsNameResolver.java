import java.util.Set;
    List<String> resolveTxt(String host) throws Exception;
  /**
    this.resourceResolver.set(resourceResolver);
   */
      String name,
    this.syncContext = checkNotNull(args.getSynchronizationContext(), "syncContext");
  private final String authority;

import java.util.Collections;
  private static final String JNDI_PROPERTY =
              Arrays.asList(
              .toString();
  /**
import java.util.HashSet;
          public void run() {
    this.stopwatch = checkNotNull(stopwatch, "stopwatch");
      } catch (UnknownHostException e) {
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
      if (c != '.') {
      return null;
  }
   */
  }
    if (clientLanguages != null && !clientLanguages.isEmpty()) {
        throw new ClassCastException("wrong type " + rawChoices);
        if (rawServiceConfig.getError() != null) {
import javax.annotation.Nullable;

    }
  }
        result.error =
  /**

    return rrf;
    if (rrf.unavailabilityCause() != null) {
    resolve();
  @VisibleForTesting
  private final Random random = new Random();
    List<SrvRecord> resolveSrv(String host) throws Exception;
      return;
    }
    return !alldigits;

      // This can happen if JndiResourceResolverFactory was removed by something like Proguard
            maybeChooseServiceConfig(possibleServiceConfigChoice, random, localHostname);
    }

    @Override
  // from any thread.
              resolved = true;
     */
    /**

    try {
      }
    }
   * Determines if a given Service Config choice applies, and if so, returns it.
    List<String> txtRecords = Collections.emptyList();
    private ConfigOrError config;
   */
      // while also not properly filtering dependencies in the parent that should be hidden. If the
      return new EquivalentAddressGroup(proxiedAddr);
      }
    for (Map.Entry<String, ?> entry : choice.entrySet()) {
      } catch (RuntimeException e) {
          return ConfigOrError.fromError(rawServiceConfig.getError());
    if (resolving || shutdown || !cacheRefreshRequired()) {
 * <p>Each {@code A} or {@code AAAA} record emits an {@link EquivalentAddressGroup} in the list
                .setAddressesOrError(
  protected void setResourceResolver(ResourceResolver resourceResolver) {
     */
  protected volatile AddressResolver addressResolver = JdkAddressResolver.INSTANCE;
                  SERVICE_CONFIG_CHOICE_PERCENTAGE_KEY,
  @VisibleForTesting
    this.cacheTtlNanos = getNetworkAddressCacheTtlNanos(isAndroid);
  private final SynchronizationContext syncContext;
   * <p>Default value is -1 (cache forever) if security manager is installed. If security manager is
  public interface ResourceResolver {
    INSTANCE;
        alldigits &= (c >= '0' && c <= '9');
  }
    return port;

    List<EquivalentAddressGroup> servers = new ArrayList<>(addresses.size());
  private void resolve() {
              if (cacheTtlNanos > 0) {
      if (obj == null || getClass() != obj.getClass()) {
      int pct = percentage.intValue();
      }
              }
      return null;
 *
            InternalResolutionResult finalResult = result;
  }
    }
    this.proxyDetector = checkNotNull(args.getProxyDetector(), "proxyDetector");
  /**
    }
        serviceConfigChoice, SERVICE_CONFIG_CHOICE_CLIENT_LANGUAGE_KEY);
  }

          break;
      if (random.nextInt(100) >= pct) {
  protected InternalResolutionResult doResolve(boolean forceTxt) {
    this.addressResolver = addressResolver;
  }
    return result;
      jndiClazz =
    return null;
    if (resourceResolver != null) {
      List<String> rawTxtRecords, Random random, String localHostname) {
        txtRecords = resourceResolver.resolveTxt(SERVICE_CONFIG_NAME_PREFIX + host);
      if (!txtRecord.startsWith(SERVICE_CONFIG_PREFIX)) {
  private ConfigOrError resolveServiceConfig() {

  @VisibleForTesting
  @VisibleForTesting
    ProxiedSocketAddress proxiedAddr = proxyDetector.proxyFor(destination);
  private static String localHostname;
  }
  @VisibleForTesting
            logger.finer("Using proxy address " + proxiedAddr);
        cacheTtl = Long.parseLong(cacheTtlPropertyValue);
  }
import com.google.common.base.VerifyException;
    }
      logger.log(
      return jndiLocalhostEnabled;
  @VisibleForTesting
    return ConfigOrError.fromConfig(possibleServiceConfig);
  /** Default DNS cache duration if network cache ttl value is not specified ({@code null}). */
    if (!txtRecords.isEmpty()) {
  }
    // Must prepend a "//" to the name when constructing a URI, otherwise it will be treated as an
 * passed to {@link NameResolver.Listener2#onResult2(ResolutionResult)}.
  private Executor executor;
    for (String txtRecord : txtRecords) {
  private List<EquivalentAddressGroup> resolveAddresses() throws Exception {
      ConfigOrError rawServiceConfig = parseServiceConfig(txtRecords, random, getLocalHostname());
  private static final Logger logger = Logger.getLogger(DnsNameResolver.class.getName());
    } catch (IOException | RuntimeException e) {
  public String getServiceAuthority() {
          }
    try {
    InetSocketAddress destination =
      // been loaded from the parent. If the class loader filtered deps, then
      Verify.verify(SERVICE_CONFIG_CHOICE_KEYS.contains(entry.getKey()), "Bad key: %s", entry);
        throw new RuntimeException(e);
    }

      this.executorPool = SharedResourcePool.forResource(executorResource);
      if (possibleServiceConfig != null) {
 * distributed under the License is distributed on an "AS IS" BASIS,
   *     Service Config in DNS</a>
      port = nameUri.getPort();
   *
      }
import io.grpc.StatusOr;
    for (Map<String, ?> possibleServiceConfigChoice : possibleServiceConfigChoices) {
      Args args,
          savedListener.onResult2(resolutionResultBuilder.build());
    return host;
  private boolean resolving;
      return false;

        syncContext.execute(() ->
      return null;
    String cacheTtlPropertyValue = System.getProperty(NETWORKADDRESS_CACHE_TTL_PROPERTY);
    Map<String, ?> sc =
      SrvRecord that = (SrvRecord) obj;
          }
      }
import java.util.concurrent.Executor;
      }
      port = args.getDefaultPort();
  @Nullable
  }
  @Nullable
        break;
    @Override
      }
      try {
    public int hashCode() {
  }

          rrf.unavailabilityCause());
   * Returns value of network address cache ttl property if not Android environment. For android,
    }
              .add("port", port)
  private final AtomicReference<ResourceResolver> resourceResolver = new AtomicReference<>();
      }
        continue;
  static List<Map<String, ?>> parseTxtResults(List<String> txtRecords) throws IOException {
    @Override
            Level.WARNING,
    }
  }
  private final Stopwatch stopwatch;

          Level.FINE,

    }
 *
              .add("host", host)
  /** Access through {@link #getLocalHostname}. */
      }

  }
 */
            return;
import java.util.logging.Level;
import java.lang.reflect.Constructor;
  private static final List<String> getHostnamesFromChoice(Map<String, ?> serviceConfigChoice) {
            resolutionResultBuilder.setAttributes(result.attributes);
import com.google.common.base.MoreObjects;
  protected static boolean enableTxt = Boolean.parseBoolean(JNDI_TXT_PROPERTY);

    if (nameUri.getPort() == -1) {
public class DnsNameResolver extends NameResolver {
      boolean hostnamePresent = false;

      InternalResolutionResult result = null;
      Object rawChoices = JsonParser.parse(txtRecord.substring(SERVICE_CONFIG_PREFIX.length()));
      logger.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", e);
    if (target.contains(":")) {
  private static final String JNDI_LOCALHOST_PROPERTY =
      return;
      char c = target.charAt(i);
            }
import com.google.common.base.Objects;
    // opaque URI, thus the authority and host of the resulted URI would be null.
  }
import static com.google.common.base.Preconditions.checkNotNull;
    } catch (ClassCastException e) {
      return null;
    resolving = true;
    }
  interface ResourceResolverFactory {

        if (clientHostname.equals(hostname)) {
    return cacheTtl > 0 ? TimeUnit.SECONDS.toNanos(cacheTtl) : cacheTtl;
          javaPresent = true;
  @VisibleForTesting

      result.addresses = resolveAddresses();
    return JsonUtil.getListOfStrings(
  static final String SERVICE_CONFIG_PREFIX = "grpc_config=";
            resolving = false;
  }
import java.util.logging.Logger;
            resolutionResultBuilder.setAddressesOrError(StatusOr.fromValue(result.addresses));
 */
   * {@link ResourceResolver} is a Dns ResourceRecord resolver.
    }
  }
  private static final String SERVICE_CONFIG_NAME_PREFIX = "_grpc_config.";
      possibleServiceConfigChoices.addAll(JsonUtil.checkObjectList(listChoices));
      }

    }
   * optionally checking if the factory is available.
   *
        }
    executor = executorPool.getObject();
import java.util.concurrent.TimeUnit;
     * {@link #unavailabilityCause()} is not null;
    Double percentage = getPercentageFromChoice(choice);
import java.util.concurrent.atomic.AtomicReference;

    long cacheTtl = DEFAULT_NETWORK_CACHE_TTL_SECONDS;
    if (executor != null) {
   * @param choice The service config choice.
  protected static final class InternalResolutionResult {
        syncContext.execute(new Runnable() {
      }
package io.grpc.internal;
        rr = resourceResolverFactory.newResourceResolver();
    } catch (Exception e) {
    if (!jndiEnabled) {
  }
    }
      return null;
    if (proxiedAddr != null) {


    return Collections.unmodifiableList(servers);

          if (result.error != null) {
  static final long DEFAULT_NETWORK_CACHE_TTL_SECONDS = 30;
      }
        InetSocketAddress.createUnresolved(host, port);
  static Map<String, ?> maybeChooseServiceConfig(
  }
                  SERVICE_CONFIG_CHOICE_CLIENT_LANGUAGE_KEY,
import java.util.Arrays;
    List<Map<String, ?>> possibleServiceConfigChoices = new ArrayList<>();

  // From https://github.com/grpc/proposal/blob/master/A2-service-configs-in-dns.md
  /**
    }
    }


  @VisibleForTesting
  private static final Double getPercentageFromChoice(Map<String, ?> serviceConfigChoice) {
  }

      return 0;
      if (logger.isLoggable(Level.FINER)) {
    this.listener = checkNotNull(listener, "listener");
    }
    if (localHostname == null) {
    // Check if this name looks like IPv6
    @Nullable ResourceResolver newResourceResolver();
 * Unless required by applicable law or agreed to in writing, software
      // class loader prefers loading from the parent then ResourceresolverFactory would have also
    InternalResolutionResult result = new InternalResolutionResult();
  private static final String SERVICE_CONFIG_CHOICE_PERCENTAGE_KEY = "percentage";
import java.util.Random;
    // Each address forms an EAG
                  SERVICE_CONFIG_CHOICE_CLIENT_HOSTNAME_KEY,
      throw new VerifyException(String.format(
        syncContext.execute(() -> {

    // https://www.captechconsulting.com/blogs/accessing-the-dusty-corners-of-dns-with-java
  private final long cacheTtlNanos;
  // The field must be accessed from syncContext, although the methods on an Listener2 can be called
              StatusOr.fromValue(Collections.singletonList(proxiedAddr)));
  /**
    if (clientHostnames != null && !clientHostnames.isEmpty()) {
          result = doResolve(false);
  @VisibleForTesting
      return Objects.hashCode(host, port);
        localHostname = InetAddress.getLocalHost().getHostName();

  @VisibleForTesting
          }
  /**
    if (enableTxt) {
      logger.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", e);
          @Override
/**
import com.google.common.base.Stopwatch;

    }
import io.grpc.SynchronizationContext;

    public final String host;
      try {
      }
     * Creates a new resource resolver.  The return value is {@code null} iff
  }
    private Status error;
    if (offloadExecutor != null) {
      @Nullable String nsAuthority,
import java.util.List;
          MoreObjects.toStringHelper(this)
   */

      if (!javaPresent) {
    @Nullable Throwable unavailabilityCause();
  private boolean cacheRefreshRequired() {
    if (sc == null) {
   * @return The service config object or {@code null} if this choice does not apply.
      }
    /**
    checkNotNull(args, "args");
  static boolean enableJndiLocalhost = Boolean.parseBoolean(JNDI_LOCALHOST_PROPERTY);
import java.util.ArrayList;
    }
    try {
/*

import java.net.URI;
        });

      logger.log(Level.FINE, "Address resolution failure", e);
  private final String host;
 * you may not use this file except in compliance with the License.
    } catch (ClassNotFoundException e) {
    public List<InetAddress> resolveAddress(String host) throws UnknownHostException {
    if (cacheTtlPropertyValue != null) {
      return Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(host)));
    } catch (Exception e) {
import com.google.common.base.Preconditions;
            savedListener.onResult2(ResolutionResult.newBuilder()
                savedListener.onResult2(ResolutionResult.newBuilder()
      try {
    }
    if (shutdown) {
  @Nullable
  private static final Set<String> SERVICE_CONFIG_CHOICE_KEYS =
  // From https://github.com/grpc/proposal/blob/master/A2-service-configs-in-dns.md
  private final int port;
  }
          if (logger.isLoggable(Level.FINER)) {
    // TODO: if a DNS server is provided as nsAuthority, use it.
        }
 * A DNS-based {@link NameResolver}.
        EquivalentAddressGroup proxiedAddr = detectProxy();
  }
     * {@code null} if {@link #newResourceResolver()} is suitable for use.
        }
    this.serviceConfigParser = checkNotNull(args.getServiceConfigParser(), "serviceConfigParser");
    public final int port;
        return null;
  public static final class SrvRecord {
        serviceConfigChoice, SERVICE_CONFIG_CHOICE_CLIENT_HOSTNAME_KEY);
import java.net.InetAddress;
        logger.log(Level.FINE, "Ignoring non service config {0}", new Object[]{txtRecord});
    Preconditions.checkState(this.listener == null, "already started");
      boolean javaPresent = false;
        return ConfigOrError.fromError(
      // JndiResourceResolverFactory wouldn't have been found.
            if (succeed) {
        ResolutionResult.Builder resolutionResultBuilder = ResolutionResult.newBuilder();
            resolutionResultBuilder.setServiceConfig(result.config);
                stopwatch.reset().start();
 *
      if (!hostnamePresent) {
   * Java networking system properties name for caching DNS result.
  public void shutdown() {
      // combined with a broken ClassLoader that prefers classes from the child over the parent
    return authority;
      }
        || (cacheTtlNanos > 0 && stopwatch.elapsed(TimeUnit.NANOSECONDS) > cacheTtlNanos);
  static boolean enableJndi = Boolean.parseBoolean(JNDI_PROPERTY);
  private static final String SERVICE_CONFIG_CHOICE_CLIENT_LANGUAGE_KEY = "clientLanguage";
      List<?> listChoices = (List<?>) rawChoices;
            new Object[] {NETWORKADDRESS_CACHE_TTL_PROPERTY, cacheTtlPropertyValue, cacheTtl});
          hostnamePresent = true;
    List<Map<String, ?>> possibleServiceConfigChoices;

  static ResourceResolverFactory getResourceResolverFactory(ClassLoader loader) {
    public Attributes attributes;
      try {
    // Check if this might be IPv4.  Such addresses have no alphabetic characters.  This also
  @Override


      boolean jndiEnabled, boolean jndiLocalhostEnabled, String target) {

  @VisibleForTesting
      return ConfigOrError.fromError(
        Map<String, ?> verifiedRawServiceConfig = (Map<String, ?>) rawServiceConfig.getConfig();
    authority = Preconditions.checkNotNull(nameUri.getAuthority(),
  @Nullable
    Preconditions.checkArgument(nameUri.getHost() != null, "Invalid DNS name: %s", name);
  /**
import io.grpc.Status;

 * limitations under the License.
  private static String getLocalHostname() {
      if (!(rawChoices instanceof List)) {
    }
                    .setAddressesOrError(StatusOr.fromStatus(finalResult.error))
        logger.log(Level.FINE, "ServiceConfig resolution failure", e);
    }
      }
                            "Unable to resolve host " + host).withCause(e))).build()));
  @VisibleForTesting
          }
    private final Listener2 savedListener;
      servers.add(new EquivalentAddressGroup(new InetSocketAddress(inetAddr, port)));
            Status.UNAVAILABLE.withDescription("Unable to resolve host " + host).withCause(e);
  @Override
  }
        return null;
  private EquivalentAddressGroup detectProxy() throws IOException {
  protected boolean resolved;
  @Override
  @Override

      Verify.verify(pct >= 0 && pct <= 100, "Bad percentage: %s", percentage);
  private boolean shutdown;
      logger.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", e);
 * @see DnsNameResolverProvider
    List<? extends InetAddress> addresses = addressResolver.resolveAddress(host);
  protected DnsNameResolver(
  @Nullable
      return
      if (!forceTxt) {
          if (result.config != null) {
      this.executorPool = new FixedObjectPool<>(offloadExecutor);
   * {@link ResourceResolverFactory} is a factory for making resource resolvers.  It supports
  @VisibleForTesting
    }
      // on Android, ignore dns cache.
    List<String> clientLanguages = getClientLanguagesFromChoice(choice);
        return result;
  protected String getHost() {
      } finally {


    if (!shouldUseJndi(enableJndi, enableJndiLocalhost, host)) {
      possibleServiceConfigChoices = parseTxtResults(rawTxtRecords);
  @VisibleForTesting
      Map<String, ?> serviceConfigChoice) {
        @SuppressWarnings("unchecked")
  private static final String JNDI_TXT_PROPERTY =
import io.grpc.internal.SharedResourceHolder.Resource;
  }
import io.grpc.ProxiedSocketAddress;
      result.config = resolveServiceConfig();
      return port == that.port && host.equals(that.host);
    } catch (Exception e) {
   * not installed, the ttl value is {@code null} which falls back to {@link
      rrf = jndiCtor.newInstance();
      } catch (NumberFormatException e) {
  public interface AddressResolver {
  }
      logger.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", e);

  protected static boolean shouldUseJndi(
    Preconditions.checkState(listener != null, "not started");
      } catch (IOException e) {
    List<String> clientHostnames = getHostnamesFromChoice(choice);
 *
    return JsonUtil.getListOfStrings(

    Executor offloadExecutor = args.getOffloadExecutor();

    return possibleServiceConfigChoices;
    if (isAndroid) {
    return !resolved
  @VisibleForTesting

   * Main logic of name resolution.
                        Status.UNAVAILABLE.withDescription(
    }
    ResourceResolverFactory rrf;
import io.grpc.Attributes;
  public void start(Listener2 listener) {
     * Returns the reason why the resource resolver cannot be created.  The return value is
 * You may obtain a copy of the License at
    Class<? extends ResourceResolverFactory> jndiClazz;

import com.google.common.base.Verify;
      for (String lang : clientLanguages) {

      getResourceResolverFactory(DnsNameResolver.class.getClassLoader());
import io.grpc.ProxyDetector;


    } else {
import com.google.common.annotations.VisibleForTesting;
 *     http://www.apache.org/licenses/LICENSE-2.0
   * #DEFAULT_NETWORK_CACHE_TTL_SECONDS gRPC default value}.
  private static final String SERVICE_CONFIG_CHOICE_SERVICE_CONFIG_KEY = "serviceConfig";
    try {
        possibleServiceConfig =
      Resource<Executor> executorResource,
  public void refresh() {
    ResourceResolver resourceResolver = getResourceResolver();
        "nameUri (%s) doesn't have an authority", nameUri);
      } catch (Exception e) {
      System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
  /**
          "JndiResourceResolverFactory not available, skipping.",
    // checks the target is empty.
      for (String clientHostname : clientHostnames) {

  private final ObjectPool<Executor> executorPool;
    } else {
  }
      Map<String, ?> choice, Random random, String hostname) {

        });
    }

    executor.execute(new Resolve(listener));
        return false;
  }
              .asSubclass(ResourceResolverFactory.class);
      }
            syncContext.execute(() ->
        return true;
import java.util.Map;
    }
      System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
    }
          Status.UNKNOWN.withDescription("failed to parse TXT records").withCause(e));
   * DnsNameResolver does not cache the dns lookup result.

    for (InetAddress inetAddr : addresses) {
  private enum JdkAddressResolver implements AddressResolver {
      }
  private NameResolver.Listener2 listener;
   * Used as a DNS-based name resolver's internal representation of resolution result.
  static ConfigOrError parseServiceConfig(
    public String toString() {
  @Nullable
   * AddressResolver resolves a hostname into a list of addresses.
          }
  }
          new HashSet<>(

    private InternalResolutionResult() {}
          if (result.attributes != null) {
   */
      }
   * Describes a parsed SRV record.

    return rr;
    if ((rr = resourceResolver.get()) == null) {
      return null;
      boolean isAndroid) {
        JsonUtil.getObject(choice, SERVICE_CONFIG_CHOICE_SERVICE_CONFIG_KEY);
                    .build()));
  final int getPort() {
    }
    try {
    return null;

      }
    public void run() {
    }
  private static final String SERVICE_CONFIG_CHOICE_CLIENT_HOSTNAME_KEY = "clientHostname";
      Stopwatch stopwatch,

      System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");

      this.savedListener = checkNotNull(savedListener, "savedListener");
                  SERVICE_CONFIG_CHOICE_SERVICE_CONFIG_KEY)));
    }
  private static final ResourceResolverFactory resourceResolverFactory =
        || cacheTtlNanos == 0
        if (proxiedAddr != null) {
    }
import io.grpc.EquivalentAddressGroup;
      jndiCtor = jndiClazz.getConstructor();
      logger.log(Level.FINE, "No TXT records found for {0}", new Object[]{host});
  }
  private static long getNetworkAddressCacheTtlNanos(boolean isAndroid) {

  protected ResourceResolver getResourceResolver() {
    return sc;
   * @throws IOException if one of the txt records contains improperly formatted JSON.
            Status.UNKNOWN.withDescription("failed to pick service config choice").withCause(e));
            "Property({0}) valid is not valid number format({1}), fall back to default({2})",
    URI nameUri = URI.create("//" + checkNotNull(name, "name"));
    Map<String, ?> possibleServiceConfig = null;
  }
        return serviceConfigParser.parseServiceConfig(verifiedRawServiceConfig);

   */
      if (resourceResolverFactory != null) {
   */
    if (possibleServiceConfig == null) {
      if (rawServiceConfig != null) {
        }
   *
  static final String NETWORKADDRESS_CACHE_TTL_PROPERTY = "networkaddress.cache.ttl";
    }
  }
}
    if (percentage != null) {

   *
                    StatusOr.fromStatus(
    boolean alldigits = true;
    @Override
   * <p>For android, gRPC doesn't attempt to cache; this property value will be ignored.
      this.port = port;
      return null;
      this.host = host;
   */
    public boolean equals(Object obj) {


    private List<EquivalentAddressGroup> addresses;
    }
      Collections.unmodifiableSet(
    }

import java.net.UnknownHostException;
    resolve();
        return null;
    for (int i = 0; i < target.length(); i++) {
    }
    return localHostname;
  private final ServiceConfigParser serviceConfigParser;
    Resolve(Listener2 savedListener) {
  private static final List<String> getClientLanguagesFromChoice(
      try {
  final ProxyDetector proxyDetector;
    }
    public SrvRecord(String host, int port) {
    if ("localhost".equalsIgnoreCase(target)) {
          Class.forName("io.grpc.internal.JndiResourceResolverFactory", true, loader)
  @VisibleForTesting
import io.grpc.NameResolver;
   * Parse TXT service config records as JSON.
          resolutionResultBuilder.setAddressesOrError(
 * See the License for the specific language governing permissions and
        final boolean succeed = result != null && result.error == null;
  protected void setAddressResolver(AddressResolver addressResolver) {
   */
          if (result.addresses != null) {
          }
    } else {
  }
        if ("java".equalsIgnoreCase(lang)) {
        } else {
import java.net.InetSocketAddress;
    return JsonUtil.getNumberAsDouble(serviceConfigChoice, SERVICE_CONFIG_CHOICE_PERCENTAGE_KEY);
          "key '%s' missing in '%s'", choice, SERVICE_CONFIG_CHOICE_SERVICE_CONFIG_KEY));
import java.io.IOException;
        assert resourceResolverFactory.unavailabilityCause() == null;

    Constructor<? extends ResourceResolverFactory> jndiCtor;
    }
    ResourceResolver rr;
    host = nameUri.getHost();

      return false;
  @Nullable
    List<InetAddress> resolveAddress(String host) throws Exception;
 * Copyright 2015 The gRPC Authors
      executor = executorPool.returnObject(executor);
  @Nullable
          break;

   */
   * @see <a href="https://github.com/grpc/proposal/blob/master/A2-service-configs-in-dns.md">
  // Following fields must be accessed from syncContext
    }
  private final class Resolve implements Runnable {
    shutdown = true;
        logger.log(
      if (this == obj) {
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
        logger.finer("Attempting DNS resolution of " + host);
  @Nullable
    @Override
