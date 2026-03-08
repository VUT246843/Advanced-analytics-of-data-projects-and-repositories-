
    List<String> langs = new ArrayList<>();
    try {
        isAndroid);
@RunWith(JUnit4.class)
  @Test

      }
    verify(mockListener).onResult2(resultCaptor.capture());
    assertThat(fakeExecutorResource.createCount.get()).isEqualTo(0);
          return command.toString().contains(
    when(mockAddressResolver.resolveAddress(anyString()))
          (InetSocketAddress) Iterables.getOnlyElement(addrGroup.getAddresses());
    }
  public void shouldUseJndi_trueIfLocalhostOverridden() {
    assertEquals(1, fakeExecutor.runDueTasks());
    List<String> langs = new ArrayList<>();
  private final FakeClock fakeClock = new FakeClock();
      String name,
  }
    resolver.start(mockListener);
    final List<InetAddress> answer1 = createAddressList(2);
    choice.put("serviceConfig", serviceConfig);
import org.junit.runners.JUnit4;
      boolean isAndroid,
  }
        public boolean shouldAccept(Runnable command) {
  }

    assertThat(result).isNotNull();
import java.util.Arrays;
import java.util.Collections;
    Random r = new Random() {

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
    choice.put("percentage", 50D);
import io.grpc.NameResolver.ResolutionResult;

  @Test
  }
    when(mockResolver.resolveAddress(anyString())).thenReturn(answer);
    verify(mockListener).onResult2(resultCaptor.capture());

        return ConfigOrError.fromConfig(rawServiceConfig);
    txtRecords.add("some_record");
        @Override
    choice.put("percentage", 99D);
      }
  @Test
    resolver.start(mockListener);
  public void parseServiceConfig_noChoiceIsNull() {
import static org.junit.Assert.assertNull;
    assertNotNull(DnsNameResolver.maybeChooseServiceConfig(choice, new Random(), "host"));
        .thenReturn(Collections.singletonList("grpc_config=something invalid"));
    // A retry should be scheduled
  private RetryingNameResolver newResolver(
    verify(mockResolver, times(2)).resolveAddress(anyString());

    ResourceResolver mockResourceResolver = mock(ResourceResolver.class);


    verify(mockListener, times(2)).onResult2(resultCaptor.capture());
        () -> DnsNameResolver.maybeChooseServiceConfig(bad, random, "host"));
  }
        .thenReturn(Collections.singletonList(backendAddr));
    InetSocketAddress resolvedBackendAddr =
    assertEquals(0, fakeClock.numPendingTasks());
  public void parseServiceConfig_capturesChoiceError() {
  }
    Map<String, Object> choice = new LinkedHashMap<>();
  @Test

    assertFalse(DnsNameResolver.shouldUseJndi(enableJndi, enableJndiLocalhost, "2001:db8:1234::"));

    assertEquals(0, fakeClock.numPendingTasks());
    verify(mockAddressResolver).resolveAddress(name);
      public int nextInt(int bound) {
    boolean enableJndi = true;

  public void resolve_androidIgnoresPropertyValueCacheForever() throws Exception {
import java.util.Map;
    assertNull(DnsNameResolver.maybeChooseServiceConfig(choice, r, "host"));
    assertThat(e).hasMessageThat().isEqualTo("Bad key: parcentage=1.0");
    Random r = new Random() {
    AddressResolver mockResolver = mock(AddressResolver.class);
import io.grpc.internal.DnsNameResolver.AddressResolver;
  }


    dnsResolver.setAddressResolver(mockResolver);
    assertThat(fakeExecutorResource.createCount.get()).isEqualTo(1);
            .setProxyDetector(GrpcUtil.NOOP_PROXY_DETECTOR)

    assertEquals(0, fakeClock.numPendingTasks());
    List<String> hosts = new ArrayList<>();

    ConfigOrError result = DnsNameResolver.parseServiceConfig(
    String host = "seemingly.valid.host";
    assertEquals(0, fakeClock.numPendingTasks());


    RetryingNameResolver resolver = newResolver(name, 81);
    }
    assertEquals(0, fakeExecutor.numPendingTasks());
  public void maybeChooseServiceConfig_percentageAboveMatches99() {
    assertAnswerMatches(answer, 81, resultCaptor.getValue());
    langs.add("java");

    resolver.start(mockListener);
  public void invalidDnsName_containsUnderscore() {
/*
      };
    dnsResolver.setAddressResolver(mockAddressResolver);
  @Test
    assertThat(resolvedBackendAddr.getAddress()).isEqualTo(backendAddr);
import java.util.logging.Logger;
    verify(mockResolver).resolveAddress(anyString());
  @Test
    assertThat(result.getError().getDescription()).contains("failed to pick");
    choice.put("serviceConfig", serviceConfig);
    ServiceConfigParser serviceConfigParser = new ServiceConfigParser() {
    resolver.start(mockListener);
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
  @Test
  @Test
import com.google.common.collect.ImmutableMap;
    RetryingNameResolver resolver = newResolver(name, 81);
        (InetSocketAddress) Iterables.getOnlyElement(
/** Unit tests for {@link DnsNameResolver}. */

        enableJndi, enableJndiLocalhost, "2001:db8:1234::%3"));

    FakeTicker fakeTicker = new FakeTicker();

    DnsNameResolver.enableTxt = true;
  @Test
  @Test

    assertEquals(0, fakeExecutor.runDueTasks());
            .setServiceConfigParser(serviceConfigParser)
import org.junit.rules.TestRule;
    syncContext.execute(() -> resolver.shutdown());
    txtRecords.add("grpc_config=[\"bogus\"]");
  }
    AddressResolver mockResolver = mock(AddressResolver.class);
        NameResolver.Args.newBuilder()
    flagResetRule.setSystemPropertyForTest(NETWORKADDRESS_CACHE_TTL_PROPERTY, Long.toString(ttl));
 *
    assertEquals(0, fakeExecutor.numPendingTasks());
    boolean enableJndi = true;
    assertNotNull(DnsNameResolver.maybeChooseServiceConfig(choice, r, "host"));
    verify(mockListener).onResult2(resultCaptor.capture());
    when(mockAddressResolver.resolveAddress(anyString()))
            .setProxyDetector(proxyDetector)
    RetryingNameResolver resolver = newResolver(name, Stopwatch.createUnstarted(), false, args);
    verify(mockResourceResolver).resolveTxt("_grpc_config." + name);
    boolean enableJndiLocalhost = false;
    choice.put("percentage", 100D);
    String name = "foo.googleapis.com";
    FakeTicker fakeTicker = new FakeTicker();
import io.grpc.ChannelLogger;
  private RetryingNameResolver newResolver(String name, int defaultPort) {
      txtRecords.add("grpc_config=[{\"\":{}}]"); // 1 record
      @Override
    fakeTicker.advance(ttl + 1, TimeUnit.SECONDS);
    verify(mockListener).onResult2(resultCaptor.capture());
    assertEquals(0, fakeExecutor.runDueTasks());
  @Test
  @Test
    // RetryingNameResolver which adds retry capabilities to it. We use the same setup here.
  @Test
    final AtomicInteger executions = new AtomicInteger();
  }

    when(mockListener.onResult2(isA(ResolutionResult.class))).thenReturn(Status.UNAVAILABLE);
  private NameResolver.Listener2 mockListener;
import static org.junit.Assert.assertNotNull;
  private byte lastByte = 0;
  private RecordFetcher recordFetcher;
        () -> DnsNameResolver.parseTxtResults(txtRecords));
        return 0;
      int defaultPort,
      assertEquals("Addr " + i, port, socketAddr.getPort());


    List<String> langs = new ArrayList<>();
    assertThat(result.getConfig()).isEqualTo(ImmutableMap.of());
        name, 81, GrpcUtil.NOOP_PROXY_DETECTOR, Stopwatch.createUnstarted(fakeTicker));
    assertEquals(1, fakeExecutor.runDueTasks());
  public void skipWrongJndiResolverResolver() throws Exception {
  }
    String name = "foo.googleapis.com";
        .thenReturn(Collections.singletonList(backendAddr));
import static org.mockito.Mockito.times;
      }
  }

  @Test
  public void maybeChooseServiceConfig_percentageHundredAlwaysSucceeds() {



  @Captor
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
    assertThat(ac.getValue().getAddressesOrError().getStatus().getCode()).isEqualTo(
  public void resolve_cacheExpired() throws Exception {
import org.mockito.Captor;
      txtRecords.add("some_record");

    resolver.refresh();
  }
  }
  public void resolve_noPropertyValue() throws Exception {
    choice.put("clientHostname", hosts);
        Arrays.asList("grpc_config=bogus"), new Random(), "localhost");
  }
    txtRecords.add("_grpc_config=[]");
    RetryingNameResolver resolver = newResolver(
import com.google.common.base.Stopwatch;
    dnsResolver.setResourceResolver(mockResourceResolver);

    assertThat(ac.getValue().getAddressesOrError().getStatus().getDescription()).isEqualTo(
        return 99;

    ResolutionResult result = resultCaptor.getValue();

    resolver.refresh();
    Map<String, Object> bad = new LinkedHashMap<>();
  private final class FakeExecutorResource implements Resource<Executor> {
    assertEquals(0, fakeClock.numPendingTasks());
        name, defaultPort, GrpcUtil.NOOP_PROXY_DETECTOR, Stopwatch.createUnstarted(),
    dnsResolver.setAddressResolver(mockResolver);
  @Test
    return newResolver(
  @Test

        return 1;

        "Unable to resolve host addr.fake");
      public int nextInt(int bound) {
    dnsResolver.setResourceResolver(mockResourceResolver);

      public int nextInt(int bound) {
    AddressResolver mockAddressResolver = mock(AddressResolver.class);
    dnsResolver.setAddressResolver(mockAddressResolver);
import org.mockito.junit.MockitoJUnit;
    Map<String, Object> choice = new LinkedHashMap<>();
    langs.add("go");
        public void uncaughtException(Thread t, Throwable e) {

    boolean enableJndi = true;
            .build();
    fakeTicker.advance(ttl - 1, TimeUnit.SECONDS);

    Random r = new Random() {
    public void close(Executor instance) {}
    assertThat(result).isNotNull();
    dnsResolver.setAddressResolver(mockAddressResolver);
        .thenReturn(answer2);
      // expected
        if ("io.grpc.internal.JndiResourceResolverFactory".equals(name)) {
    };
import static com.google.common.truth.Truth.assertThat;
    resolver.start(mockListener);

    assertThat(result.getError()).isNull();
  @Test
    assertThat(eag.getAddresses()).hasSize(1);
    assertAnswerMatches(answer2, 81, resultCaptor.getValue());
    assertThat(fakeExecutor.runDueTasks()).isEqualTo(1);
        .thenReturn(Collections.singletonList(backendAddr));

  @Test
  public void resolve_emptyResult_notAccepted() throws Exception {

    assertEquals(0, fakeExecutor.numPendingTasks());

    ResourceResolver mockResourceResolver = mock(ResourceResolver.class);
import io.grpc.HttpConnectProxiedSocketAddress;
    verify(mockListener).onResult2(resultCaptor.capture());
      list.add(InetAddress.getByAddress(new byte[] {127, 0, 0, ++lastByte}));
    assertThat(resolvedBackendAddr.getAddress()).isEqualTo(backendAddr);
    DnsNameResolver dnsResolver = (DnsNameResolver)resolver.getRetriedNameResolver();
  public void skipMissingJndiResolverResolver() throws Exception {
        (InetSocketAddress) Iterables.getOnlyElement(
    ConfigOrError result = DnsNameResolver.parseServiceConfig(
  @Test
import java.util.concurrent.atomic.AtomicInteger;
    resolver.refresh();
    resolver.start(mockListener);

    Status errorStatus = resultCaptor.getValue().getAddressesOrError().getStatus();
    resolver.start(mockListener);
  public void parseTxtResults_combineAll() throws Exception {
            .setDefaultPort(81)
    RetryingNameResolver resolver = newResolver(
    dnsResolver.setAddressResolver(mockAddressResolver);
    assertEquals(0, fakeClock.numPendingTasks());
    DnsNameResolver.enableTxt = true;
  }

  public void resolve_invalidTtlPropertyValue() throws Exception {
    when(mockAddressResolver.resolveAddress(anyString()))
    assertEquals(0, fakeExecutor.numPendingTasks());
  public void maybeChooseServiceConfig_percentageAboveMatches50() {
    when(mockResolver.resolveAddress(anyString())).thenReturn(answer1).thenReturn(answer2);
    assertThat(fakeExecutor.runDueTasks()).isEqualTo(1);
  }
    verify(mockResourceResolver).resolveTxt(anyString());
    Map<String, Object> choice = new LinkedHashMap<>();

    String name = "foo.googleapis.com";
    assertEquals(1, fakeExecutor.runDueTasks());
import static org.junit.Assert.assertTrue;
      newResolver(null, DEFAULT_PORT);
    InetAddress backendAddr = InetAddresses.fromInteger(0x7f000001);
      fail("Expected NullPointerException");
    assertEquals(0, fakeClock.numPendingTasks());
    boolean enableJndi = true;
  }
  }
import io.grpc.internal.DnsNameResolver.ResourceResolverFactory;
    final List<InetAddress> answer1 = createAddressList(2);

  @Test
  @Test
    EquivalentAddressGroup eag = result.get(0);
import io.grpc.SynchronizationContext;
    dnsResolver.setResourceResolver(mockResourceResolver);

  private ArgumentCaptor<ResolutionResult> resultCaptor;
    @Override
import java.util.concurrent.Executor;
        }
    };
  private final SynchronizationContext syncContext = new SynchronizationContext(
      assertThat(results).hasSize(2 + 1);

  public void maybeChooseServiceConfig_clientLanguageMatchesMulti() {
  public void resolve_nullResourceResolver_addressFailure() throws Exception {
              .setTargetAddress((InetSocketAddress) targetAddress)
    DnsNameResolver.enableTxt = true;
  @Test
    AddressResolver mockResolver = mock(AddressResolver.class);

    assertEquals(1, fakeExecutor.runDueTasks());
import io.grpc.internal.JndiResourceResolverFactory.RecordFetcher;

    hosts.add("LOCALHOST");
import java.util.regex.Pattern;

  public void setUp() {

    verify(mockListener).onResult2(resultCaptor.capture());
    assertEquals(0, fakeClock.numPendingTasks());
    when(mockProxyDetector.proxyFor(any(SocketAddress.class))).thenThrow(new IOException());
    } finally {
    for (int i = 0; i < n; i++) {
      String name,
    assertEquals(0, fakeClock.numPendingTasks());
import org.mockito.Mock;
  @Test

    langs.add("go");
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
  @Test
    assertEquals(1, fakeExecutor.runDueTasks());

    resolver.start(mockListener);
    } catch (IllegalArgumentException e) {
    ConfigOrError result = DnsNameResolver.parseServiceConfig(
  private void resolveDefaultValue() throws Exception {
import java.util.concurrent.TimeUnit;

  @Test
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    dnsResolver.setAddressResolver(mockAddressResolver);
    assertTrue(socketAddress.getTargetAddress().isUnresolved());
    AddressResolver mockResolver = mock(AddressResolver.class);
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
            .setScheduledExecutorService(fakeClock.getScheduledExecutorService())
            .setDefaultPort(DEFAULT_PORT)
    when(mockResourceResolver.resolveTxt(anyString()))
    assertTrue(DnsNameResolver.shouldUseJndi(enableJndi, enableJndiLocalhost, "remotehost"));
      @Override
  }
    choice.put("clientLanguage", langs);
    when(mockResolver.resolveAddress(anyString())).thenReturn(answer);
    try {
    ResolutionResult result = resultCaptor.getValue();
  @Test

    assertFalse(DnsNameResolver.shouldUseJndi(

    dnsResolver.setResourceResolver(null);
    choice.put("serviceConfig", serviceConfig);
    DnsNameResolver.enableTxt = true;
import java.util.logging.Level;
  @Test
    final int port = 81;
  @Test
import java.util.Random;
        enableJndi, enableJndiLocalhost, "2001-db8-1234--as3.ipv6-literal.net"));
    assertThat(result.getServiceConfig().getError()).isNotNull();
    final String name = "foo.googleapis.com";
    ResourceResolver mockResourceResolver = mock(ResourceResolver.class);
    choice.put("percentage", 1D);
    assertThat(results).isEmpty();
  @Test
      final ProxyDetector proxyDetector,
    Map<String, Object> choice = new LinkedHashMap<>();

    DnsNameResolver.enableTxt = true;
    assertNotNull(DnsNameResolver.maybeChooseServiceConfig(choice, r, "host"));

    choice.put("serviceConfig", serviceConfig);
    assertAnswerMatches(answer1, 81, resultCaptor.getValue());
    assertThat(resolutionResult.getAddressesOrError().getValue()).hasSize(addrs.size());
import org.junit.Test;
    // this refresh should return cached result
    assertThat(result).hasSize(1);
    assertThat(ac.getValue().getServiceConfig()).isNull();
  @Rule public final TestRule globalTimeout = new DisableOnDebug(Timeout.seconds(10));
            .setSynchronizationContext(syncContext)
import java.util.ArrayList;
    assertEquals(1, fakeExecutor.runDueTasks());
            .setSynchronizationContext(syncContext)
  public void resolve_androidIgnoresPropertyValue() throws Exception {
  }

    verifyNoMoreInteractions(mockListener);
  private void resolveNeverCache(boolean isAndroid) throws Exception {
    verify(mockResolver, times(2)).resolveAddress(anyString());
    ResourceResolver mockResourceResolver = mock(ResourceResolver.class);
      txtRecords.add("grpc_config=[{}, {}]"); // 2 records

    dnsResolver.setResourceResolver(new JndiResourceResolver(recordFetcher));

  public void parseTxtResults_misspelledName() throws Exception {
  @Test





    flagResetRule.setSystemPropertyForTest(NETWORKADDRESS_CACHE_TTL_PROPERTY, "-1");
  }


  }
  }
    });
  }
  public void maybeChooseServiceConfig_hostnameMatches() {
    AddressResolver mockAddressResolver = mock(AddressResolver.class);
      }



    assertThat(ac.getValue().getAddressesOrError().getValue()).isEmpty();

    assertNotNull(DnsNameResolver.maybeChooseServiceConfig(choice, new Random(), "host"));
    syncContext.execute(() -> resolver.shutdown());
  @Test
        stopwatch, isAndroid);
                    executions.incrementAndGet();
    assertNotNull(DnsNameResolver.maybeChooseServiceConfig(choice, new Random(), "host"));

  private final Map<String, ?> serviceConfig = new LinkedHashMap<>();
}

    assertEquals(0, fakeExecutor.runDueTasks());

    resolveNeverCache(false);
    flagResetRule.setSystemPropertyForTest(NETWORKADDRESS_CACHE_TTL_PROPERTY, "2");
  }
        enableJndi, enableJndiLocalhost, "[2001:db8:1234::]"));

  public void resolve_presentResourceResolver() throws Exception {
    flagResetRule.setSystemPropertyForTest(NETWORKADDRESS_CACHE_TTL_PROPERTY, Long.toString(ttl));
      new FakeClock.TaskFilter() {
        "foo.googleapis.com", Stopwatch.createUnstarted(), false, args);
    assertTrue(DnsNameResolver.shouldUseJndi(enableJndi, enableJndiLocalhost, host));

    ClassCastException e = assertThrows(ClassCastException.class,
    RetryingNameResolver resolver = newResolver("dns:///addr.fake:1234", 443);
    assertEquals(1, fakeExecutor.runDueTasks());
    when(mockResourceResolver.resolveTxt(anyString()))
    List<String> hosts = new ArrayList<>();
  }
    resolver.start(mockListener);
    assertThat(result.getServiceConfig()).isNull();
    verify(mockAddressResolver).resolveAddress(name);
import static org.mockito.Mockito.never;
        .thenThrow(new IOException("no addr"));
  public void shouldUseJndi_trueIfItMightPossiblyBeValid() {
    assertThat(factory).isNull();

    assertNotNull(DnsNameResolver.maybeChooseServiceConfig(choice, new Random(), "host"));
    boolean enableJndiLocalhost = false;
    choice.put("serviceConfig", serviceConfig);
  }
    private final AtomicInteger createCount = new AtomicInteger();
      assertEquals("Addr " + i, addrs.get(i), socketAddr.getAddress());
    hosts.add("localhorse");
    ProxyDetector alwaysDetectProxy = new ProxyDetector() {


  @Test
    List<String> txtRecords = new ArrayList<>();
    final List<InetAddress> answer2 = createAddressList(1);
  }
  @Test
      public int nextInt(int bound) {
    RetryingNameResolver resolver = newResolver(name, 81);
    assertThat(errorStatus.getCause()).hasMessageThat().contains("no addr");
  }
  }
      return fakeExecutor.getScheduledExecutorService();
    }
    NameResolver.Args args =
    Random r = new Random() {
    Level level = logger.getLevel();

    resolver.start(mockListener);

      @Override
    choice.put("percentage", 0D);
    when(mockListener.onResult2(isA(ResolutionResult.class))).thenReturn(Status.UNAVAILABLE);
    assertThat(result).isNull();
    verify(mockListener).onResult2(ac.capture());
    assertThat(errorStatus.getCode()).isEqualTo(Code.UNAVAILABLE);
    when(mockResourceResolver.resolveTxt(anyString()))
        return Collections.emptyList();
    NameResolver.Args args =

    dnsResolver.setResourceResolver(mockResourceResolver);

    String host = "localhost";
  }

      String name,
        (InetSocketAddress) Iterables.getOnlyElement(
    when(mockResolver.resolveAddress(anyString())).thenReturn(answer1).thenReturn(answer2);
    when(mockResourceResolver.resolveTxt(anyString()))
    List<String> hosts = new ArrayList<>();
    return newResolver(name, defaultPort, proxyDetector, stopwatch, false);


    txtRecords.add("some_record");
    HttpConnectProxiedSocketAddress socketAddress =
package io.grpc.internal;
    assertEquals(0, fakeClock.numPendingTasks());
  @Test
  public void parseTxtResults_badTypeFails() {
    assertEquals(1, fakeExecutor.runDueTasks());


import com.google.common.testing.FakeTicker;
            .setServiceConfigParser(mock(ServiceConfigParser.class))

            .build();
            Iterables.getOnlyElement(result.getAddressesOrError().getValue()).getAddresses());
import java.net.InetAddress;
    boolean enableJndiLocalhost = false;
    assertEquals(1, fakeExecutor.runDueTasks());
  @Test
    ConfigOrError result = DnsNameResolver.parseServiceConfig(
    assertSame(proxyAddress, socketAddress.getProxyAddress());
    Map<String, Object> choice = new LinkedHashMap<>();
    assertEquals(0, fakeClock.numPendingTasks());
        "addr.fake:1234", 443, mockProxyDetector, Stopwatch.createUnstarted());
    logger.setLevel(Level.SEVERE);
  private final FakeExecutorResource fakeExecutorResource = new FakeExecutorResource();
  }
    verifyNoMoreInteractions(mockListener);
import java.net.SocketAddress;
import org.mockito.ArgumentCaptor;
    final InetSocketAddress proxyAddress =
import io.grpc.NameResolver;
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
      public List<InetAddress> resolveAddress(String host) throws Exception {
      newResolver("host_1", DEFAULT_PORT);

      Stopwatch stopwatch,
  }
    verify(mockAddressResolver).resolveAddress(name);
 *     http://www.apache.org/licenses/LICENSE-2.0
      }
    when(mockListener.onResult2(isA(ResolutionResult.class))).thenReturn(Status.OK);
import static org.junit.Assert.assertFalse;
    ResourceResolver mockResourceResolver = mock(ResourceResolver.class);
import java.util.LinkedHashMap;
        .thenReturn(Collections.<String>emptyList());
  }
    Random r = new Random() {
    }
    choice.put("clientHostname", hosts);
    assertNull(DnsNameResolver.maybeChooseServiceConfig(choice, r, "host"));
    assertNotNull(DnsNameResolver.maybeChooseServiceConfig(choice, new Random(), "localhost"));
import io.grpc.Status.Code;
    assertNotNull(DnsNameResolver.maybeChooseServiceConfig(choice, r, "host"));
    assertThat(resolvedBackendAddr.getAddress()).isEqualTo(backendAddr);
    choice.put("clientLanguage", langs);
  @Test
  private static final FakeClock.TaskFilter NAME_RESOLVER_REFRESH_TASK_FILTER =
      boolean isAndroid) {
  @Test
    Map<String, Object> choice = new LinkedHashMap<>();
 */
  @Mock
    assertEquals(0, fakeClock.numPendingTasks());
    choice.put("serviceConfig", serviceConfig);
    RetryingNameResolver resolver = newResolver(
    boolean enableJndiLocalhost = true;
    assertEquals(0, fakeExecutor.numPendingTasks());
    when(mockAddressResolver.resolveAddress(anyString()))
    Map<String, Object> choice = new LinkedHashMap<>();
    };
    assertThat(result).isNotNull();
          throw new AssertionError(e);
  @Test
  }
    choice.put("clientLanguage", langs);
  @Test
    choice.put("serviceConfig", serviceConfig);
    verify(mockResourceResolver, never()).resolveSrv(anyString());
    txtRecords.add("some_record");
  }
  public void parseServiceConfig_capturesParseError() {
    dnsResolver.setAddressResolver(mockResolver);
    RetryingNameResolver resolver = newResolver(
        Arrays.asList("grpc_config=[]"), new Random(), "localhost");
        Pattern.compile("io\\.grpc\\..+"));
  }
import static org.mockito.Mockito.verifyNoMoreInteractions;
    RetryingNameResolver resolver = newResolver(
        Arrays.asList("grpc_config=[{\"serviceConfig\":{}}]"), new Random(), "localhost");
    assertThat(factory).isNull();
import io.grpc.internal.JndiResourceResolverFactory.JndiResourceResolver;
      }
      List<InetAddress> addrs, int port, ResolutionResult resolutionResult) {
              .setPassword("password").build();
      @Override

import java.net.UnknownHostException;
    assertThat(ac.getValue().getServiceConfig()).isNull();
    DnsNameResolver.enableTxt = true;
    ArgumentCaptor<ResolutionResult> ac = ArgumentCaptor.forClass(ResolutionResult.class);
    verifyNoMoreInteractions(mockListener);

import com.google.common.net.InetAddresses;

    // A retry should be scheduled
    List<EquivalentAddressGroup> result = resultCaptor.getValue().getAddressesOrError().getValue();
  }
      final int defaultPort,
    langs.add("JAVA");
    choice.put("clientHostname", hosts);
    for (int i = 0; i < addrs.size(); i++) {

        () -> DnsNameResolver.parseTxtResults(txtRecords));



    } catch (NullPointerException e) {

    verify(mockListener, times(2)).onResult2(resultCaptor.capture());
  public void maybeChooseServiceConfig_percentageZeroAlwaysFails() {
  @Test
    assertNull(DnsNameResolver.maybeChooseServiceConfig(choice, r, "host"));
      public ConfigOrError parseServiceConfig(Map<String, ?> rawServiceConfig) {
          return HttpConnectProxiedSocketAddress.newBuilder()
    return newResolver(name, stopwatch, isAndroid, args);

    String name = "foo.googleapis.com";
    bad.put("parcentage", 1.0);

        .thenThrow(new AssertionError("should not reach here."));
  public void maybeChooseServiceConfig_clientLanguageDoesntMatchGo() {
    };
    ResourceResolverFactory factory = DnsNameResolver.getResourceResolverFactory(cl);
    ResourceResolverFactory factory = DnsNameResolver.getResourceResolverFactory(cl);
    assertFalse(DnsNameResolver.shouldUseJndi(
  public void maybeChooseServiceConfig_percentageAboveMatches1() {
import static org.mockito.Mockito.mock;
    String name = "foo.googleapis.com";
    resolveDefaultValue();
    flagResetRule.setSystemPropertyForTest(NETWORKADDRESS_CACHE_TTL_PROPERTY, "0");
    List<String> txtRecords = new ArrayList<>();
    List<String> langs = new ArrayList<>();
  @Test
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertEquals(1, fakeExecutor.runDueTasks());
    Random r = new Random() {
      InetSocketAddress socketAddr =

  public void resolve_usingCache() throws Exception {
  }
    final List<InetAddress> answer2 = createAddressList(1);
import com.google.common.base.VerifyException;
    txtRecords.add("grpc_config={}");
    RetryingNameResolver resolver = newResolver(name, 81);
    boolean enableJndi = true;

    DnsNameResolver dnsResolver = new DnsNameResolver(null, name, args, fakeExecutorResource,
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
    assertFalse(DnsNameResolver.shouldUseJndi(enableJndi, enableJndiLocalhost, host));
  @Test
    assertNull(DnsNameResolver.maybeChooseServiceConfig(choice, new Random(), "localhost"));
        DnsNameResolverTest.class.getClassLoader(),

  private static void assertAnswerMatches(
    InetAddress backendAddr = InetAddresses.fromInteger(0x7f000001);
    Map<String, Object> choice = new LinkedHashMap<>();
    assertEquals(0, fakeExecutor.numPendingTasks());
    Map<String, Object> choice = new LinkedHashMap<>();

    assertThat(result.getServiceConfig()).isNotNull();
 *
            .setDefaultPort(defaultPort)
    DnsNameResolver.enableTxt = true;
    assertEquals(0, fakeExecutor.runDueTasks());
    assertFalse(DnsNameResolver.shouldUseJndi(enableJndi, enableJndiLocalhost, "192.168.0.1"));
      protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
    AddressResolver mockResolver = mock(AddressResolver.class);
                new Executor() {
      @Override
    assertNull(DnsNameResolver.maybeChooseServiceConfig(choice, new Random(), "localhost"));
  public void resolve_serviceConfigLookupFails_nullServiceConfig() throws Exception {
  }
    assertThat(errorStatus.getCode()).isEqualTo(Code.UNAVAILABLE);
  public void shouldUseJndi_alwaysFalseIfDisabled() {


  }
    assertFalse(DnsNameResolver.shouldUseJndi(enableJndi, enableJndiLocalhost, "134744072"));
    assertThat(ac.getValue().getAddressesOrError().getStatus().getCause())
      }
    Map<String, Object> choice = new LinkedHashMap<>();
    dnsResolver.setAddressResolver(new AddressResolver() {
    choice.put("serviceConfig", serviceConfig);

    // A retry should be scheduled

      @Override
      @Override
    assertThat(errorStatus.getCause()).hasMessageThat().contains("no addr");
    flagResetRule.setSystemPropertyForTest(NETWORKADDRESS_CACHE_TTL_PROPERTY, "not_a_number");
    });
  public void resolve_neverCache() throws Exception {
    assertFalse(DnsNameResolver.shouldUseJndi(enableJndi, enableJndiLocalhost, "127.0.0.1"));
  }

  public void parseTxtResults_badInnerTypeFails() {
    assertTrue(DnsNameResolver.shouldUseJndi(enableJndi, enableJndiLocalhost, "f.q.d.n."));
    resolver.refresh();
        name, 81, GrpcUtil.NOOP_PROXY_DETECTOR, Stopwatch.createUnstarted(fakeTicker));
    // In practice the DNS name resolver provider always wraps the resolver in a
    assertEquals(0, fakeClock.numPendingTasks());
import io.grpc.internal.DnsNameResolver.ResourceResolver;
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
    boolean enableJndi = true;
    resolver.start(mockListener);
  }
                    command.run();
    };

    resolver.start(mockListener);
  @Test
    assertNull(DnsNameResolver.maybeChooseServiceConfig(choice, new Random(), "host"));
import static org.junit.Assert.fail;
        .thenThrow(new IOException("no addr"));
    assertThat(executions.get()).isEqualTo(1);
  // Load balancer rejects the empty addresses.
    // By default the mock listener processes the result successfully.

  private RetryingNameResolver newResolver(String name, int defaultPort, boolean isAndroid) {
  public void maybeChooseServiceConfig_hostnameMatchesEmpty() {

    verify(mockListener).onResult2(resultCaptor.capture());
    Status errorStatus = resultCaptor.getValue().getAddressesOrError().getStatus();
  public void parseServiceConfig_matches() {
  @Mock
    hosts.add("localhost");
    verifyNoMoreInteractions(mockListener);
        @Override
  public void maybeChooseServiceConfig_clientLanguageMatchesJava() {
import org.mockito.junit.MockitoRule;
    RetryingNameResolver resolver = newResolver(
    assertNotNull(DnsNameResolver.maybeChooseServiceConfig(choice, new Random(), "host"));
    syncContext.execute(() -> assertThat(fakeExecutor.runDueTasks()).isEqualTo(1));
    assertEquals(0, fakeClock.numPendingTasks());
    long ttl = 60;
    String name = "foo.googleapis.com";
        return Collections.emptyList();

      };

  }
      });
        }
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
    assertThat(ac.getValue().getAddressesOrError().getValue()).isEmpty();
    assertAnswerMatches(answer1, 81, resultCaptor.getValue());
      fail("Expected IllegalArgumentException");
    when(mockResolver.resolveAddress(anyString()))
    DnsNameResolver.enableTxt = true;
 * you may not use this file except in compliance with the License.
    resolveNeverCache(true);
    resolver.start(mockListener);
    verify(mockListener).onResult2(ac.capture());
    };
  public void shouldUseJndi_falseForIpv6() {

    when(mockResourceResolver.resolveTxt(anyString()))

            .setChannelLogger(mock(ChannelLogger.class))
    List<String> langs = new ArrayList<>();
    resolveDefaultValue();
  public void resolve_addressFailure_neverLookUpServiceConfig() throws Exception {
              RetryingNameResolver.DelayedNameResolverRefresh.class.getName());
    syncContext.execute(() -> resolver.shutdown());
    assertEquals(0, fakeExecutor.numPendingTasks());
    assertNull(DnsNameResolver.maybeChooseServiceConfig(choice, new Random(), "host"));
import java.util.List;
    assertAnswerMatches(answer2, 81, resultCaptor.getValue());
    verify(mockListener).onResult2(ac.capture());
    resolver.start(mockListener);
  @Test
        .thenThrow(new Exception("something like javax.naming.NamingException"));
                })
  @Test


    dnsResolver.setAddressResolver(mockResolver);

    assertEquals(1, fakeExecutor.runDueTasks());
    final List<InetAddress> answer1 = createAddressList(2);
      EquivalentAddressGroup addrGroup = resolutionResult.getAddressesOrError().getValue().get(i);
            .setScheduledExecutorService(fakeExecutor.getScheduledExecutorService())
  @Test
    fakeTicker.advance(1, TimeUnit.SECONDS);
    assertEquals("username", socketAddress.getUsername());
    final List<InetAddress> answer = createAddressList(2);
    assertAnswerMatches(answer, 81, resultCaptor.getValue());
  public void maybeChooseServiceConfig_clientLanguageCaseSensitive() {
    return list;
    assertEquals("password", socketAddress.getPassword());
    resolver.start(mockListener);
    syncContext.execute(() -> resolver.shutdown());
    AddressResolver mockAddressResolver = mock(AddressResolver.class);
import io.grpc.NameResolver.ConfigOrError;


    Map<String, Object> choice = new LinkedHashMap<>();
    verify(mockResolver, times(2)).resolveAddress(anyString());
    syncContext.execute(() -> resolver.shutdown());
    flagResetRule.clearSystemPropertyForTest(NETWORKADDRESS_CACHE_TTL_PROPERTY);
  @Test

    dnsResolver.setAddressResolver(new AddressResolver() {
    verify(mockListener).onResult2(resultCaptor.capture());
  @Test
    assertEquals(0, fakeClock.numPendingTasks());
  public void testExecutor_default() throws Exception {
        .thenReturn(Collections.<String>emptyList());
import io.grpc.NameResolver.ServiceConfigParser;
  @Test
      @Override
    langs.add("java");
    choice.put("serviceConfig", serviceConfig);
  @Test
    assertEquals(0, fakeClock.numPendingTasks());
  }
    when(mockAddressResolver.resolveAddress(anyString())).thenThrow(new AssertionError());


import io.grpc.ProxyDetector;
    choice.put("percentage", 1D);

    assertEquals(0, fakeExecutor.numPendingTasks());
      Stopwatch stopwatch) {
    Map<String, Object> choice = new LinkedHashMap<>();

    verify(mockResourceResolver, never()).resolveTxt(anyString());

    ResourceResolver mockResourceResolver = mock(ResourceResolver.class);
    fakeTicker.advance(DnsNameResolver.DEFAULT_NETWORK_CACHE_TTL_SECONDS, TimeUnit.SECONDS);
import static org.mockito.ArgumentMatchers.isA;
  public void resolve_nullResourceResolver() throws Exception {
    choice.put("serviceConfig", serviceConfig);

    final List<InetAddress> answer = createAddressList(2);
    ArgumentCaptor<ResolutionResult> ac = ArgumentCaptor.forClass(ResolutionResult.class);
    dnsResolver.setAddressResolver(mockResolver);
  }


      public List<InetAddress> resolveAddress(String host) throws Exception {
  }
    resolver.start(mockListener);

  public void resolve_serviceConfigMalformed_serviceConfigError() throws Exception {
    Map<String, Object> choice = new LinkedHashMap<>();
import org.junit.rules.DisableOnDebug;
      }
 * Copyright 2015 The gRPC Authors
    assertEquals(1, fakeExecutor.runDueTasks());
        .thenReturn(Collections.singletonList(backendAddr));
  @Test
    ArgumentCaptor<ResolutionResult> ac = ArgumentCaptor.forClass(ResolutionResult.class);
 * distributed under the License is distributed on an "AS IS" BASIS,
    dnsResolver.setResourceResolver(mockResourceResolver);
    List<String> hosts = new ArrayList<>();
  public void maybeChooseServiceConfig_percentageAtFails1() {
              .setProxyAddress(proxyAddress)
    try {


    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
    when(mockListener.onResult2(isA(ResolutionResult.class))).thenReturn(Status.UNAVAILABLE);

    final List<InetAddress> answer1 = createAddressList(2);

    Map<String, Object> choice = new LinkedHashMap<>();
        (InetSocketAddress) Iterables.getOnlyElement(
      ProxyDetector proxyDetector,

      public List<InetAddress> resolveAddress(String host) throws Exception {
  private RetryingNameResolver newResolver(
    InetSocketAddress resolvedBackendAddr =
    }
  }
    long ttl = 60;
      @Override
    FakeTicker fakeTicker = new FakeTicker();
    verify(mockListener).onResult2(resultCaptor.capture());



            .setScheduledExecutorService(fakeExecutor.getScheduledExecutorService())
            .setChannelLogger(mock(ChannelLogger.class))
  private RetryingNameResolver newResolver(
    when(mockResourceResolver.resolveTxt(anyString()))
    String name = "foo.googleapis.com";
import io.grpc.Status;
    boolean enableJndiLocalhost = false;
    assertEquals(0, fakeExecutor.numPendingTasks());
                  public void execute(Runnable command) {
    choice.put("clientLanguage", langs);
            .build();
            .setProxyDetector(GrpcUtil.NOOP_PROXY_DETECTOR)
    assertThat(resolvedBackendAddr.getAddress()).isEqualTo(backendAddr);

    AddressResolver mockAddressResolver = mock(AddressResolver.class);
    assertTrue(DnsNameResolver.shouldUseJndi(

    when(mockAddressResolver.resolveAddress(anyString()))
    when(mockAddressResolver.resolveAddress(anyString()))
  }
    assertEquals(0, fakeClock.numPendingTasks());
 * limitations under the License.
    assertFalse(DnsNameResolver.shouldUseJndi(enableJndi, enableJndiLocalhost, ""));
    assertEquals(1, fakeExecutor.runDueTasks());
import io.grpc.FlagResetRule;
            Iterables.getOnlyElement(result.getAddressesOrError().getValue()).getAddresses());
      Stopwatch stopwatch,

        }
    assertEquals(1, fakeExecutor.runDueTasks());
import com.google.common.collect.Iterables;
    choice.put("clientLanguage", langs);
      public int nextInt(int bound) {
    fakeTicker.advance(1, TimeUnit.DAYS);
    verify(mockListener).onResult2(resultCaptor.capture());
        return Collections.emptyList();
        .thenReturn(answer1)

  public void maybeChooseServiceConfig_hostnameMatchesMulti() {
    NameResolver.Args args =
  }
    assertEquals(0, fakeClock.numPendingTasks());
  public void resolve_emptyResult() throws Exception {
    verify(mockListener).onResult2(resultCaptor.capture());
  }
import static io.grpc.internal.DnsNameResolver.NETWORKADDRESS_CACHE_TTL_PROPERTY;
  @Test
    assertEquals(0, fakeExecutor.numPendingTasks());
    assertThat(fakeExecutor.numPendingTasks(NAME_RESOLVER_REFRESH_TASK_FILTER)).isEqualTo(1);
import io.grpc.EquivalentAddressGroup;


    verify(mockResolver).resolveAddress(anyString());
    RetryingNameResolver resolver = newResolver(name, 81, isAndroid);
        name, 81, GrpcUtil.NOOP_PROXY_DETECTOR, Stopwatch.createUnstarted(fakeTicker));
    hosts.add("localhost");
  }


    InetAddress backendAddr = InetAddresses.fromInteger(0x7f000001);
        public HttpConnectProxiedSocketAddress proxyFor(SocketAddress targetAddress) {
    assertThat(result.getError().getDescription()).contains("failed to parse TXT records");
    InetSocketAddress resolvedBackendAddr =
                "grpc_config=[{\"clientLanguage\": [\"java\"], \"serviceConfig\": {}}]"));
 * See the License for the specific language governing permissions and
    Logger logger = Logger.getLogger(DnsNameResolver.class.getName());
    choice.put("clientHostname", hosts);
    choice.put("clientHostname", hosts);


  private static final int DEFAULT_PORT = 887;
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
    hosts.add("localhorse");
      }
    final List<InetAddress> answer = createAddressList(2);
    ClassLoader cl = new StaticTestingClassLoader(
      @Override
            .setSynchronizationContext(syncContext)
  public void maybeChooseServiceConfig_hostnameDoesntMatch() {
  }
    ResolutionResult result = resultCaptor.getValue();
import io.grpc.internal.SharedResourceHolder.Resource;
    RetryingNameResolver resolver = newResolver(name, 81);
  }
 * Unless required by applicable law or agreed to in writing, software
import static org.mockito.ArgumentMatchers.anyString;
    assertTrue(DnsNameResolver.shouldUseJndi(
    String name = "foo.googleapis.com";
    AddressResolver mockAddressResolver = mock(AddressResolver.class);
    assertFalse(DnsNameResolver.shouldUseJndi(enableJndi, enableJndiLocalhost, "LOCALHOST"));
import org.junit.rules.Timeout;
    public Executor create() {
import static org.mockito.Mockito.verify;
import org.junit.runner.RunWith;
    };
        new InetSocketAddress(InetAddress.getByName("10.0.0.1"), 1000);

  public void maybeChooseServiceConfig_percentageAtFails99() {
    assertThat(result.getServiceConfig()).isNull();
    DnsNameResolver.enableTxt = true;

public class DnsNameResolverTest {
  public void resolve_cacheForever() throws Exception {
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
    assertNotNull(DnsNameResolver.maybeChooseServiceConfig(choice, new Random(), "host"));
    assertEquals(0, fakeClock.numPendingTasks());

  public void maybeChooseServiceConfig_failsOnMisspelling() {
    boolean enableJndi = false;
  }
    choice.put("percentage", 50D);
    AddressResolver mockResolver = mock(AddressResolver.class);

      public int nextInt(int bound) {
    dnsResolver.setAddressResolver(mockAddressResolver);
  @Test
import org.junit.Rule;
    assertThat(e).hasMessageThat().isEqualTo("wrong type {}");
    ClassCastException e = assertThrows(ClassCastException.class,
    verify(mockAddressResolver).resolveAddress(name);
    assertThat(fakeExecutor.numPendingTasks(NAME_RESOLVER_REFRESH_TASK_FILTER)).isEqualTo(1);
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
  public void doNotResolveWhenProxyDetected() throws Exception {
                  }
    resolver.refresh();
    dnsResolver.setResourceResolver(mockResourceResolver);
    choice.put("percentage", 99D);
    ResolutionResult result = resultCaptor.getValue();
    Map<String, Object> choice = new LinkedHashMap<>();
    RetryingNameResolver resolver = newResolver(
            .setOffloadExecutor(
    choice.put("serviceConfig", serviceConfig);
    dnsResolver.setAddressResolver(mockResolver);
        return 50;
    AddressResolver mockAddressResolver = mock(AddressResolver.class);
      // expected
import static org.mockito.ArgumentMatchers.any;
    assertAnswerMatches(answer1, 81, resultCaptor.getValue());
  }
  }

    assertAnswerMatches(answer, 81, resultCaptor.getValue());
  }
    dnsResolver.setAddressResolver(new AddressResolver() {
  }
    RetryingNameResolver resolver = newResolver("foo.googleapis.com", 81);
    // By default, using the mocked ResourceResolver to avoid I/O

    verify(mockListener).onResult2(resultCaptor.capture());

  public void maybeChooseServiceConfig_clientLanguageCaseInsensitive() {
import org.junit.Before;
  public void resolve_addressResolutionError() throws Exception {
                  @Override
    assertFalse(DnsNameResolver.shouldUseJndi(enableJndi, enableJndiLocalhost, "::1"));
    assertFalse(DnsNameResolver.shouldUseJndi(enableJndi, enableJndiLocalhost, "localhost"));
    assertTrue(DnsNameResolver.shouldUseJndi(enableJndi, enableJndiLocalhost, "remotehost.gov"));

        return super.loadClass(name, resolve);
        return 49;
      @Override
            Iterables.getOnlyElement(result.getAddressesOrError().getValue()).getAddresses());
    return newResolver(
    DnsNameResolver dnsResolver = (DnsNameResolver) resolver.getRetriedNameResolver();
      NameResolver.Args args) {
    verifyNoMoreInteractions(mockListener);
  }
    assertEquals(0, fakeExecutor.numPendingTasks());

    assertThat(e).hasMessageThat().isEqualTo("value bogus for idx 0 in [bogus] is not object");
    assertAnswerMatches(answer2, 81, resultCaptor.getValue());
    InetAddress backendAddr = InetAddresses.fromInteger(0x7f000001);
import java.io.IOException;
    assertEquals(0, fakeClock.numPendingTasks());
    resolver.refresh();
    assertEquals(1, fakeExecutor.runDueTasks());
  }

      }
import io.grpc.StaticTestingClassLoader;
  @Test
    AddressResolver mockResolver = mock(AddressResolver.class);
    choice.put("serviceConfig", serviceConfig);
        .thenThrow(new AssertionError("should not called twice"));

        @Override
    VerifyException e = assertThrows(VerifyException.class,
    choice.put("serviceConfig", serviceConfig);

    when(mockResolver.resolveAddress(anyString())).thenReturn(answer1)
    DnsNameResolver.enableJndi = true;
  @Test
    flagResetRule.setSystemPropertyForTest(NETWORKADDRESS_CACHE_TTL_PROPERTY, "-1");
    boolean enableJndiLocalhost = true;
    dnsResolver.setResourceResolver(mockResourceResolver);
    final List<InetAddress> answer2 = createAddressList(1);
    List<String> hosts = new ArrayList<>();

 *
    InetSocketAddress resolvedBackendAddr =
  public void maybeChooseServiceConfig_clientLanguageMatchesEmpty() {
import static org.junit.Assert.assertEquals;
    dnsResolver.setResourceResolver(null);
    String name = "foo.googleapis.com";

    assertEquals(0, fakeClock.numPendingTasks());

      logger.setLevel(level);
    resolveNeverCache(true);
    ResourceResolver mockResourceResolver = mock(ResourceResolver.class);
  @Rule public final FlagResetRule flagResetRule = new FlagResetRule();
    syncContext.execute(() -> resolver.shutdown());
  private final FakeClock fakeExecutor = new FakeClock();



  }
      List<? extends Map<String, ?>> results = DnsNameResolver.parseTxtResults(txtRecords);


    verify(mockResourceResolver).resolveTxt(anyString());
    dnsResolver.setAddressResolver(mockResolver);
    });
    return (RetryingNameResolver) RetryingNameResolver.wrap(dnsResolver, args);
    verify(mockResourceResolver, never()).resolveSrv(anyString());
    Map<String, Object> choice = new LinkedHashMap<>();
        (HttpConnectProxiedSocketAddress) eag.getAddresses().get(0);
  }
import static org.junit.Assert.assertThrows;

    assertThat(fakeExecutor.numPendingTasks(NAME_RESOLVER_REFRESH_TASK_FILTER)).isEqualTo(1);
  @Mock private ProxyDetector mockProxyDetector;
        return 98;
    RetryingNameResolver resolver = newResolver("dns:///addr.fake:1234", 443);

    resolver.start(mockListener);
    AddressResolver mockAddressResolver = mock(AddressResolver.class);
  private List<InetAddress> createAddressList(int n) throws UnknownHostException {
    verify(mockListener).onResult2(resultCaptor.capture());

    assertEquals(1, fakeExecutor.runDueTasks());



    verifyNoMoreInteractions(mockListener);
import java.net.InetSocketAddress;
        name, port, alwaysDetectProxy, Stopwatch.createUnstarted());
    assertFalse(DnsNameResolver.shouldUseJndi(enableJndi, enableJndiLocalhost, "::"));
 * You may obtain a copy of the License at
    assertThat(result.getServiceConfig().getConfig()).isNotNull();

        Status.UNAVAILABLE.getCode());

    };
  @Test
    Map<String, Object> choice = new LinkedHashMap<>();
      new Thread.UncaughtExceptionHandler() {
    List<InetAddress> list = new ArrayList<>(n);
  public void nullDnsName() {
    List<? extends Map<String, ?>> results = DnsNameResolver.parseTxtResults(txtRecords);
import static org.mockito.Mockito.when;
        name, 81, GrpcUtil.NOOP_PROXY_DETECTOR, Stopwatch.createUnstarted(fakeTicker));
    String name = "foo.googleapis.com";
    choice.put("serviceConfig", serviceConfig);

    FakeTicker fakeTicker = new FakeTicker();
          throw new ClassNotFoundException();
  public void testExecutor_custom() throws Exception {
  }
import static org.junit.Assert.assertSame;
  @Test
        name, defaultPort, GrpcUtil.NOOP_PROXY_DETECTOR, Stopwatch.createUnstarted());
            Collections.singletonList(
    assertAnswerMatches(answer1, 81, resultCaptor.getValue());
  @Before
    verify(mockListener, times(2)).onResult2(resultCaptor.capture());
    assertThat(result.getError().getCode()).isEqualTo(Status.Code.UNKNOWN);

  public void maybeChooseServiceConfig_percentageAtFails50() {
        NameResolver.Args.newBuilder()
        }
    String name = "foo.googleapis.com";
    choice.put("serviceConfig", serviceConfig);
    verify(mockListener).onResult2(resultCaptor.capture());
    assertNotNull(DnsNameResolver.maybeChooseServiceConfig(choice, new Random(), "localhost"));
    Random random = new Random();
        .thenReturn(Collections.<String>emptyList());
    syncContext.execute(() -> resolver.shutdown());
    assertEquals(0, fakeClock.numPendingTasks());
      createCount.incrementAndGet();
    dnsResolver.setAddressResolver(mockAddressResolver);
    Map<String, Object> choice = new LinkedHashMap<>();

    assertThat(result.getError().getCode()).isEqualTo(Status.Code.UNKNOWN);
    choice.put("serviceConfig", serviceConfig);
      }

  }
  @Test

            .setServiceConfigParser(mock(ServiceConfigParser.class))


      List<String> txtRecords = new ArrayList<>();
        enableJndi, enableJndiLocalhost, "8.8.8.8.in-addr.arpa."));
            Iterables.getOnlyElement(result.getAddressesOrError().getValue()).getAddresses());
        .thenReturn(
    }
    List<String> txtRecords = new ArrayList<>();

    choice.put("serviceConfig", serviceConfig);
  }
    @Override
        .thenReturn(answer)
  public void shouldUseJndi_falseIfDisabledForLocalhost() {
  }

        Arrays.asList("grpc_config=[{\"hi\":{}}]"), new Random(), "localhost");
              .setUsername("username")
    ClassLoader cl = new ClassLoader() {
    when(mockResolver.resolveAddress(anyString()))

  public void shouldUseJndi_falseForEmpty() {
    boolean enableJndiLocalhost = false;
    choice.put("serviceConfig", serviceConfig);

  }
  public void shouldUseJndi_falseForIpv4() {

        NameResolver.Args.newBuilder()
  }
        .isInstanceOf(IOException.class);

