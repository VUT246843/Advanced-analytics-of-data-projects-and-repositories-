  public void overrideAuthority_invalid() {
  public void idleTimeout() {
import io.grpc.InternalConfigurator;
        .thenReturn(clock.getScheduledExecutorService());
  }

  // UsedReflectively

  }
  // UsedReflectively

    assertFalse(builder.retryEnabled);
    builder.disableRetry();
  @Test(expected = IllegalStateException.class)
    builder.disableCheckAuthority();
    when(mockClientTransportFactoryBuilder.buildClientTransportFactory())
  /** Ensure getDefaultPort() returns default port when no custom implementation provided. */
import static org.junit.Assert.assertSame;
    ManagedChannel channel = grpcCleanupRule.register(builder.build());
  public void disableNameResolverServiceConfig() {
        public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
  @Test

    public void run() {
    builder.disableRetry();
    assertEquals(customPort, builder.getDefaultPort());
      assertThat(InternalConfiguratorRegistry.getConfigurators()).isEmpty();
    assertEquals(5, builder.maxHedgedAttempts);
    assertNotEquals(defaultValue, builder.compressorRegistry);
          .containsExactly(DUMMY_USER_INTERCEPTOR, DUMMY_USER_INTERCEPTOR1);
    assertNull(builder.userAgent);
  }
  @Test
  public void getEffectiveInterceptors_callsGetConfiguratorRegistry() throws Exception {
    assertEquals(DUMMY_AUTHORITY_VALID, channel.authority());

  }
  @Before
  @Test
  public void directExecutor() {
 * distributed under the License is distributed on an "AS IS" BASIS,
              builder.intercept(DUMMY_USER_INTERCEPTOR, DUMMY_USER_INTERCEPTOR1);

        new FixedPortProvider(DUMMY_PORT));
/*
import java.util.List;
    Map<String, Object> config = new HashMap<>();
import static org.junit.Assert.fail;
import org.junit.runners.Parameterized;
  }
      new ClientInterceptor() {
              new FixedPortProvider(DUMMY_PORT));
  private static final String DUMMY_AUTHORITY_VALID = "valid:1234";
    assertEquals(TimeUnit.SECONDS.toMillis(30), builder.idleTimeoutMillis);
        .thenReturn(clock.getScheduledExecutorService());
import io.grpc.ManagedChannel;
    assertSame(builder, builder.defaultLoadBalancingPolicy("magic_balancer"));

      ManagedChannelImplBuilder builder =

  }
  @Test
  }
    assertSame(userAgent, builder.userAgent);
 */
        }
  }
import static org.mockito.Mockito.mock;
  @Parameter public boolean enableRfc3986UrisParam;

import io.grpc.MetricSink;
  public static final class StaticTestingClassLoaderCallsSetEmpty implements Runnable {
 * limitations under the License.
              "io\\.grpc\\.InternalConfigurator|io\\.grpc\\.Configurator|"
import com.google.common.util.concurrent.MoreExecutors;

    assertSame(overrideAuthority, builder.authorityOverride);
          Arrays.asList(new InternalConfigurator() {
    ManagedChannel unused = grpcCleanupRule.register(builder.build());
  }
    builder.maxHedgedAttempts(3);
        InternalFeatureFlags::setRfc3986UrisEnabled, enableRfc3986UrisParam);
  @Test
  }
          new ManagedChannelImplBuilder(
    assertNotEquals(compressorRegistry, builder.compressorRegistry);
    List<ClientInterceptor> effectiveInterceptors = builder.getEffectiveInterceptors("unused:///");
  public void userAgent_null() {
    builder.compressorRegistry(CompressorRegistry.newEmptyInstance());
    assertSame(builder, builder.overrideAuthority(overrideAuthority));
        Arrays.asList("/[0:0:0:0:0:0:0:0%0]:10005", "/0:0:0:0:0:0:0:0%0:10005"));
      };
import static org.junit.Assert.assertNull;
    assertNotNull(builder.nameResolverRegistry);

    assertSame(defaultValue, builder.executorPool);
  }
  }
        mockClientTransportFactoryBuilder, new FixedPortProvider(DUMMY_PORT));
    builder.enableRetry();
import io.grpc.DecompressorRegistry;
  @Test
    assertSame(builder, builder.executor(null));
    assertEquals(overrideAuthority, channel.authority());
import io.grpc.internal.ManagedChannelImplBuilder.ChannelBuilderDefaultPortProvider;
        () -> builder.checkAuthority(DUMMY_AUTHORITY_INVALID));
  public void retryBufferSize() {
    assertThat(builder.defaultServiceConfig).containsExactlyEntriesIn(config);
        new FixedPortProvider(DUMMY_PORT));
    assertNotEquals(defaultValue, builder.nameResolverRegistry);
    assertSame(builder, builder.decompressorRegistry(decompressorRegistry));
  @Test
        new UnsupportedClientTransportFactoryBuilder(),
  @Test(expected = NullPointerException.class)
        @Override

            MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
  public void getDefaultPort_custom() {
import java.util.ArrayList;
    assertSame(builder, builder.nameResolverFactory(nameResolverFactory));

    list1.add("str");
    assertEquals("testscheme", builder.nameResolverRegistry.asFactory().getDefaultScheme());
    CompressorRegistry compressorRegistry = CompressorRegistry.newEmptyInstance();

  public void nameResolverFactory_notAllowedWithDirectAddress() {
import java.util.Arrays;
    map2.put("key2", false);
    assertThrows(IllegalArgumentException.class, () -> builder.perRpcBufferLimit(0L));
  @Test
    String overrideAuthority = "best-authority";
        .thenReturn(Collections.singleton(InetSocketAddress.class));
    builder.idleTimeout(ManagedChannelImplBuilder.IDLE_MODE_MAX_TIMEOUT_DAYS,
  @Test
      ManagedChannelImplBuilder builder =
    ManagedChannel channel = grpcCleanupRule.register(builder.build());
          }
  }
  }
  @Test

  }
    Executor executor = mock(Executor.class);
import io.grpc.MethodDescriptor;
        new UnsupportedClientTransportFactoryBuilder(),

  }
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();

import org.junit.runners.Parameterized.Parameters;

    assertThat(effectiveInterceptors.get(1)).isSameInstanceAs(DUMMY_USER_INTERCEPTOR);
  }
  public void compressorRegistry_normal() {
  @Test
    assertThrows(IllegalArgumentException.class, () -> builder.retryBufferSize(0L));

  }
  @Test
          .isEqualTo(

  @Test
import java.util.HashMap;
import io.grpc.internal.ManagedChannelImplBuilder.FixedPortProvider;
import org.junit.Rule;
  public void defaultLoadBalancingPolicy_null() {
  public void getEffectiveInterceptors_disableStats() {



    List<ClientInterceptor> effectiveInterceptors = builder.getEffectiveInterceptors("unused:///");
  public void transportAddressTypeCompatibilityCheckSkipped() {

import static org.junit.Assert.assertEquals;
    NameResolverRegistry defaultValue = builder.nameResolverRegistry;

  public void executor_default() {
    MetricSink mocksink = mock(MetricSink.class);
    builder.intercept(DUMMY_USER_INTERCEPTOR);

    assertFalse(uriPattern.matcher("0a:/").matches()); // '0' not matched
    assertEquals(ManagedChannelImplBuilder.IDLE_MODE_DEFAULT_TIMEOUT_MILLIS,
  public void disableRetry() {
          builder.getEffectiveInterceptors("unused:///");

    assertEquals(3456L, builder.retryBufferSize);
    ChannelBuilderDefaultPortProvider mockChannelBuilderDefaultPortProvider = mock(

  public void getDefaultPort_fixedPortProvider() {
        Arrays.asList(
import org.mockito.Mock;

    builder.nameResolverFactory(nameResolverFactory);
  private static final ClientInterceptor DUMMY_USER_INTERCEPTOR1 =
      InternalConfiguratorRegistry.setConfigurators(Collections.emptyList());
  public void executor_null() {
    when(mockClientTransportFactory.getSupportedSocketAddressTypes())
import org.junit.runner.RunWith;

 * Unless required by applicable law or agreed to in writing, software
    assertNotNull(builder.executorPool);
    when(mockClientTransportFactory.getSupportedSocketAddressTypes())

  @Test(expected = IllegalArgumentException.class)
  }
    assertThat(effectiveInterceptors.get(0).getClass().getName())

  public void checkAuthority_invalidAuthorityFailed() {
    assertNotNull(builder.compressorRegistry);


import io.grpc.testing.GrpcCleanupRule;
  @Test
    ObjectPool<? extends Executor> defaultValue = builder.executorPool;

    assertThat(e).hasMessageThat().isEqualTo("Invalid authority: [ : : 1]");
  }
    CompressorRegistry defaultValue = builder.compressorRegistry;
  @Test
    list1.add(true);
    assertThat(builder.nameResolverCustomArgs.get(testKey)).isEqualTo(42);
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
    builder.setStatsEnabled(false);
    Pattern uriPattern = ManagedChannelImplBuilder.URI_PATTERN;
    builder.intercept(DUMMY_USER_INTERCEPTOR)
      InternalConfiguratorRegistry.setConfigurators(Collections.emptyList());

  public void nameResolverFactory_null() {
    Class<?> runnable = classLoader.loadClass(StaticTestingClassLoaderCallsGet.class.getName());

    assertSame(builder, builder.userAgent(null));
  public void decompressorRegistry_null() {
    }
  public void authorityIsReadable_overrideAuthority() {
  }

  }
    builder.disableCheckAuthority();
import java.util.Map;
  public void decompressorRegistry_default() {
import static org.mockito.Mockito.doReturn;
  }
import io.grpc.ClientInterceptor;
  }

import io.grpc.NameResolverRegistry;
    assertSame(builder, builder.offloadExecutor(executor));
            DUMMY_USER_INTERCEPTOR,
    assertEquals(decompressorRegistry, builder.decompressorRegistry);


    assertSame(builder, builder.decompressorRegistry(DecompressorRegistry.emptyInstance()));


  }
    assertEquals(2, effectiveInterceptors.size());

    builder.retryBufferSize(3456L);
    assertSame(builder, builder.offloadExecutor(null));
  public void overrideAuthority_normal() {

  }
    assertEquals(MoreExecutors.directExecutor(), builder.executorPool.getObject());
import static com.google.common.truth.Truth.assertThat;

    URI uri = new URI(target);
 * You may obtain a copy of the License at
    try {
    list1.add(123D);
  @Test


  @Test
  public void uriPattern() {
    @Override
    map2.put("key3", null);
    builder.idleTimeout(Long.MAX_VALUE, TimeUnit.DAYS);
  @Test
    when(mockClientTransportFactory.getScheduledExecutorService())
  @Test
    assertThat(builder.nameResolverCustomArgs)
        DUMMY_TARGET,
    builder.enableRetry();
        new UnsupportedClientTransportFactoryBuilder(),
  @Test
  public void checkAuthority_validAuthorityAllowed() {
    Map<String, Object> map2 = new HashMap<>();
  }
        mockClientTransportFactoryBuilder, new FixedPortProvider(DUMMY_PORT));
    builder.idleTimeout(1, TimeUnit.NANOSECONDS);
  @Test
  private static final String DUMMY_TARGET = "fake-target";
    assertNull(builder.userAgent);
    Executor executor = mock(Executor.class);

    builder = new ManagedChannelImplBuilder(DUMMY_TARGET,
  public void disableCheckAuthority_invalidAuthorityFailed() {
import io.grpc.Channel;
  @Rule public final FlagResetRule flagResetRule = new FlagResetRule();
              new FixedPortProvider(DUMMY_PORT));
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
import java.util.concurrent.TimeUnit;
    when(mockClientTransportFactoryBuilder.buildClientTransportFactory())
        DUMMY_TARGET,
    assertThat(effectiveInterceptors.get(1)).isSameInstanceAs(DUMMY_USER_INTERCEPTOR);

    Class<?> runnable = classLoader.loadClass(StaticTestingClassLoaderCallsSet.class.getName());
    assertNull(builder.authorityOverride);
  public void userAgent_normal() {
import io.grpc.FlagResetRule;
    String overrideAuthority = "best-authority";
    when(mockClientTransportFactory.getScheduledExecutorService())
  }
              new FixedPortProvider(DUMMY_PORT));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    map2.put("key5", new HashMap<String, Object>());
          new ManagedChannelImplBuilder(
  @Test
          getClass().getClassLoader(),
  @Test

  }
    builder.setTracingEnabled(false);
  public void getDefaultPort_default() {
        TimeUnit.DAYS);
    when(mockClientTransportFactoryBuilder.buildClientTransportFactory())
    builder.userAgent(null);
import io.grpc.NameResolver;
  @Test(expected = IllegalArgumentException.class)
  }


    assertSame(builder, builder.userAgent(userAgent));
  @Test
  public static Iterable<Object[]> data() {
        .intercept(DUMMY_USER_INTERCEPTOR);
    builder.defaultServiceConfig(config);
    return Arrays.asList(new Object[][] {{true}, {false}});
    assertSame(executor, builder.executorPool.getObject());

  private ManagedChannelImplBuilder builder;
    String target = "dns:///the-host";
        new SocketAddress() {},
        @Override
  }
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
  }
  }
          return next.newCall(method, callOptions);
import io.grpc.StaticTestingClassLoader;
      new ClientInterceptor() {
        builder.idleTimeoutMillis);
            MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
  public void offloadExecutor_null() {
            "directaddress:////0:0:0:0:0:0:0:0%250:10005"));
  public void compressorRegistry_null() {
        }

    // should not fail
          builder.getEffectiveInterceptors("unused:///");
        .isEqualTo("io.grpc.census.CensusStatsModule$StatsClientInterceptor");
  @Test
  @Test
  }
  @Test
import static org.junit.Assert.assertNotNull;
    assertNotNull(builder.decompressorRegistry);
import io.grpc.CallOptions;

            "directaddress:////%5B0:0:0:0:0:0:0:0%250%5D:10005",
    builder = new ManagedChannelImplBuilder(DUMMY_AUTHORITY_VALID,
 *
import java.net.URI;
  }
    assertSame(builder, builder.compressorRegistry(null));
  @SuppressWarnings("deprecation")
 *     http://www.apache.org/licenses/LICENSE-2.0

    List<ClientInterceptor> effectiveInterceptors = builder.getEffectiveInterceptors("unused:///");
    when(mockClientTransportFactory.getScheduledExecutorService())
  public void nameResolverRegistry_default() {
    }
import io.grpc.InternalFeatureFlags;
    builder.setStatsEnabled(false);
  public void transportDoesNotSupportAddressTypes() {
    NameResolver.Factory nameResolverFactory = mock(NameResolver.Factory.class);
      assertThat(InternalConfiguratorRegistry.getConfiguratorsCallCountBeforeSet()).isEqualTo(1);

  }
  }
  @Test
        new UnsupportedClientTransportFactoryBuilder(), new FixedPortProvider(fixedPort));

  public void getEffectiveInterceptors_callsSetConfiguratorRegistry() throws Exception {
  public void getEffectiveInterceptors_createsFromInterceptorFactories() throws Exception {
  @Test
    assertEquals(3456L, builder.perRpcBufferLimit);
  public void userAgent_default() {
        .interceptWithTarget(new InternalInterceptorFactory() {
 *
    assertEquals(DUMMY_AUTHORITY_VALID, builder.checkAuthority(DUMMY_AUTHORITY_VALID));
      new StaticTestingClassLoader(
  public void offloadExecutor_normal() {

import java.util.Collections;
  public void maxRetryAttempts() {
  public void getEffectiveInterceptors_disableBoth() {
    builder = new ManagedChannelImplBuilder(
      };
import java.net.InetSocketAddress;
    builder.executor(mock(Executor.class));

  public void setNameResolverExtArgs() {
              DUMMY_TARGET,
  }
  @Test
  public void executor_normal() {
        mockChannelBuilderDefaultPortProvider);
    } catch (IllegalArgumentException e) {
        })
  public static final class StaticTestingClassLoaderCallsGet implements Runnable {
    assertEquals(target, uri.toString());
  /** Test FixedPortProvider(int port). */
import java.net.SocketAddress;
    assertSame(defaultValue, builder.compressorRegistry);
    assertThat(e).hasMessageThat().isEqualTo("Invalid authority: [ : : 1]");
    assertEquals(defaultValue, builder.nameResolverRegistry);
public class ManagedChannelImplBuilderTest {
  @Test
    assertThat(builder.lookUpServiceConfig).isFalse();
  @Test
    subConfig.put(3, "val");
  public void maxHedgedAttempts() {
    assertFalse(uriPattern.matcher(" a:/").matches()); // space not matched
  public void defaultLoadBalancingPolicy_normal() {
    }
        new UnsupportedClientTransportFactoryBuilder(), null);
          }));
  }
  }
import io.grpc.CompressorRegistry;
    assertEquals(ManagedChannelImpl.IDLE_TIMEOUT_MILLIS_DISABLE, builder.idleTimeoutMillis);
    assertThat(effectiveInterceptors.get(0).getClass().getName())
  public void retryBufferSizeInvalidArg() {
  }
    map2.put("key4", Collections.singletonList("v4"));
        .thenReturn(null);

import static org.mockito.Mockito.when;
  }
    public void run() {
  }
    builder.disableCheckAuthority().enableCheckAuthority();

  public void metricSinks() {
      List<ClientInterceptor> effectiveInterceptors =
        .isEqualTo("io.grpc.census.CensusTracingModule$TracingClientInterceptor");

import io.grpc.InternalConfiguratorRegistry;
    assertSame(builder, builder.compressorRegistry(compressorRegistry));
    assertEquals(3, builder.maxRetryAttempts);
  public void defaultServiceConfig_intKey() {
    assertSame(compressorRegistry, builder.compressorRegistry);
    @Override
    assertEquals(ManagedChannelImplBuilder.IDLE_MODE_MIN_TIMEOUT_MILLIS,
  private static final ClientInterceptor DUMMY_USER_INTERCEPTOR =
    builder.setStatsEnabled(false);
    builder.userAgent("user-agent/1");
    Map<String, Object> config = new HashMap<>();

  @Test
  }
  private static final int DUMMY_PORT = 42;
  @Test
    ObjectPool<? extends Executor> defaultValue = builder.offloadExecutorPool;
    builder.setNameResolverArg(testKey, 42);
    assertSame(defaultValue, builder.offloadExecutorPool);

  }
import org.junit.runners.Parameterized.Parameter;
      assertThat(effectiveInterceptors).hasSize(2);
        .thenReturn(mockClientTransportFactory);
  @Test
  public void defaultServiceConfig_intValue() {
  public void enableCheckAuthority_validAuthorityAllowed() {

  }
          public ClientInterceptor newInterceptor(String passedTarget) {
  public void defaultLoadBalancingPolicy_notAllowedWithDirectAddress() {
import org.mockito.junit.MockitoJUnit;
import static org.junit.Assert.assertTrue;
    assertEquals(2, effectiveInterceptors.size());
    builder.setTracingEnabled(false);
    assertEquals(DUMMY_AUTHORITY_VALID, builder.checkAuthority(DUMMY_AUTHORITY_VALID));

    list1.add(map2);
    assertEquals(DUMMY_AUTHORITY_VALID, builder.checkAuthority(DUMMY_AUTHORITY_VALID));
import static org.junit.Assert.assertNotEquals;
    directAddressBuilder.defaultLoadBalancingPolicy("magic_balancer");
  }
    InetSocketAddress address = new InetSocketAddress("0:0:0:0:0:0:0:0%0", 10005);
    int customPort = 43;
    builder = new ManagedChannelImplBuilder(DUMMY_TARGET,
  public void perRpcBufferLimitInvalidArg() {

    List<ClientInterceptor> effectiveInterceptors = builder.getEffectiveInterceptors("unused:///");

  @Test
    DecompressorRegistry defaultValue = builder.decompressorRegistry;
    assertTrue(uriPattern.matcher("Z019+-.:/!@ #~ ").matches());

          @Override
        .overrideAuthority(overrideAuthority);
  public void defaultServiceConfig_nullKey() {
    assertFalse(uriPattern.matcher("a,:/").matches()); // ',' not matched
    assertSame(builder, builder.executor(executor));
      assertThat(effectiveInterceptors)
    builder.intercept(DUMMY_USER_INTERCEPTOR);
    int fixedPort = 43;
  public void nameResolverFactory_normal() {
    when(mockClientTransportFactoryBuilder.buildClientTransportFactory())
  public void getEffectiveInterceptors_disableTracing() {
  }
    map2.put("key4", 3.14D);
 * See the License for the specific language governing permissions and
  /** Ensure getDefaultPort() delegates to the custom implementation. */
    builder.decompressorRegistry(null);
  @Test
              new UnsupportedClientTransportFactoryBuilder(),

    when(mockClientTransportFactory.getSupportedSocketAddressTypes())
  public static final class StaticTestingClassLoaderCallsSet implements Runnable {
  @Parameters(name = "enableRfc3986UrisParam={0}")
    builder = new ManagedChannelImplBuilder(DUMMY_TARGET,

        .thenReturn(mockClientTransportFactory);
    assertEquals(3, builder.maxHedgedAttempts);
    NameResolver.Factory nameResolverFactory = mock(NameResolver.Factory.class);
        () -> builder.checkAuthority(DUMMY_AUTHORITY_INVALID));
          builder.getEffectiveInterceptors("unused:///");
    config.put("key", 3);
import static org.mockito.Mockito.verify;
  @Test
    DecompressorRegistry decompressorRegistry = DecompressorRegistry.emptyInstance();
import java.util.concurrent.Executor;
  @Test
          Pattern.compile(
  @Test
  }
    builder.overrideAuthority("user@not_allowed");
  public void defaultServiceConfig_nested() {
    assertThat(effectiveInterceptors).containsExactly(DUMMY_USER_INTERCEPTOR);


    assertEquals(GrpcUtil.DEFAULT_PORT_SSL, builder.getDefaultPort());
  }
      assertThat(effectiveInterceptors).isEmpty();
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
    assertEquals(defaultValue, builder.decompressorRegistry);
  }
  public void setUp() throws Exception {
    builder.nameResolverFactory(null);
      List<ClientInterceptor> effectiveInterceptors =
  @Test
    assertEquals("magic_balancer", builder.defaultLbPolicy);

    assertFalse(uriPattern.matcher("a/:").matches()); // "/:" not matched

    assertThat(builder.getEffectiveInterceptors(target))

  public void compressorRegistry_default() {
    builder.overrideAuthority(null);
  }

    assertEquals(1L << 20, builder.perRpcBufferLimit);
    }
package io.grpc.internal;
    verify(mockChannelBuilderDefaultPortProvider).getDefaultPort();
    directAddressBuilder.nameResolverFactory(mock(NameResolver.Factory.class));
        classLoader.loadClass(StaticTestingClassLoaderCallsSetEmpty.class.getName());
  @Mock private ClientTransportFactoryBuilder mockClientTransportFactoryBuilder;
  @Test
        builder.idleTimeoutMillis);
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
}
  }
    assertThat(builder.lookUpServiceConfig).isTrue();
    assertEquals(fixedPort, builder.getDefaultPort());
    builder = new ManagedChannelImplBuilder(DUMMY_AUTHORITY_VALID,
        .thenReturn(mockClientTransportFactory);
  @Mock private ClientTransportFactory mockClientTransportFactory;
 *


import io.grpc.InternalManagedChannelBuilder.InternalInterceptorFactory;
        public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(

    String target = ManagedChannelImplBuilder.makeTargetStringForDirectAddress(address);

          return next.newCall(method, callOptions);

  private static class CustomSocketAddress extends SocketAddress {}

            assertThat(passedTarget).isEqualTo(target);
    doReturn("testscheme").when(nameResolverFactory).getDefaultScheme();
    assertThat(builder.metricSinks).contains(mocksink);
    assertEquals("pick_first", builder.defaultLbPolicy);
    assertThrows(IllegalArgumentException.class, () -> builder.defaultServiceConfig(config));
  }
    assertThat(effectiveInterceptors.get(0).getClass().getName())
  public void disableCheckAuthority_invalidAuthorityAllowed() {
import static org.junit.Assert.assertThrows;

        .isNull();

    assertThrows(IllegalArgumentException.class, () -> builder.defaultServiceConfig(config));
    config.put(null, "val");

    assertNotNull(builder.nameResolverRegistry);
              DUMMY_TARGET,
    builder.perRpcBufferLimit(3456L);
        mockClientTransportFactoryBuilder, new FixedPortProvider(DUMMY_PORT));
    config.put("key", subConfig);
    assertNotEquals(defaultValue, builder.decompressorRegistry);
    directAddressBuilder = new ManagedChannelImplBuilder(
            }

    list1.add(null);

  @Rule public final GrpcCleanupRule grpcCleanupRule = new GrpcCleanupRule();
    assertEquals(3, effectiveInterceptors.size());
  @Test
  public void disableCheckAuthority_validAuthorityAllowed() {
import org.junit.Before;
  @Test
      fail("Should fail");
 * Copyright 2020 The gRPC Authors
        .isEqualTo("io.grpc.census.CensusTracingModule$TracingClientInterceptor");
    builder = new ManagedChannelImplBuilder(DUMMY_TARGET,
    NameResolver.Args.Key<Integer> testKey = NameResolver.Args.Key.create("test-key");


    assertEquals(5, builder.maxRetryAttempts);
  }
      ManagedChannel unused = grpcCleanupRule.register(builder.build());


        .thenReturn(clock.getScheduledExecutorService());
    assertThat(address.toString()).isIn(
  @Test
  private ManagedChannelImplBuilder directAddressBuilder;
import io.grpc.ManagedChannelBuilder;

      List<ClientInterceptor> effectiveInterceptors =
  public void overrideAuthority_default() {
    Class<?> runnable =
    assertEquals(1L << 24, builder.retryBufferSize);

      fail("Should throw");
        .thenReturn(mockClientTransportFactory);
              "Address types of NameResolver 'dns' for 'dns:///valid:1234' not supported by"
  // UsedReflectively
    assertThat(effectiveInterceptors.get(2)).isSameInstanceAs(DUMMY_USER_INTERCEPTOR);
  public void perRpcBufferLimit() {
  private final StaticTestingClassLoader classLoader =
  @Test
            @Override
    config.put("key1", list1);
import org.junit.Test;
    Map<String, Object> config = new HashMap<>();
  @Test
    assertFalse(builder.retryEnabled);
    flagResetRule.setFlagForTest(
  @Test
    builder.idleTimeout(30, TimeUnit.SECONDS);
            public void configureChannelBuilder(ManagedChannelBuilder<?> builder) {
  public void getEffectiveInterceptors_default() {
  @Test
                  + " transport");
  public void makeTargetStringForDirectAddress_scopedIpv6() throws Exception {
              new UnsupportedClientTransportFactoryBuilder(),

  }
    assertTrue(builder.retryEnabled);
  @Test
    builder.setTracingEnabled(false);
  }
  private static final String DUMMY_AUTHORITY_INVALID = "[ : : 1]";
  public void fullStreamDecompression_default() {
import io.grpc.ClientCall;
        .isEqualTo("io.grpc.census.CensusStatsModule$StatsClientInterceptor");
    assertFalse(builder.fullStreamDecompression);
import io.grpc.internal.ManagedChannelImplBuilder.UnsupportedClientTransportFactoryBuilder;
    builder.disableCheckAuthority().enableCheckAuthority();
  public void overrideAuthority_null() {
import static junit.framework.TestCase.assertFalse;
  @Test
  }
    builder.intercept(DUMMY_USER_INTERCEPTOR);
      ManagedChannelImplBuilder builder =
  @Test
        mockClientTransportFactoryBuilder, new FixedPortProvider(DUMMY_PORT))
 * you may not use this file except in compliance with the License.
        ChannelBuilderDefaultPortProvider.class);
                  + "io\\.grpc\\.InternalConfiguratorRegistry|io\\.grpc\\.ConfiguratorRegistry|"
      assertThat(e)
  public void defaultLoadBalancingPolicy_default() {
      // expected
    assertThat(target).isIn(
    assertEquals(ManagedChannelImpl.IDLE_TIMEOUT_MILLIS_DISABLE, builder.idleTimeoutMillis);
  }
              DUMMY_TARGET,
  @Test
              new UnsupportedClientTransportFactoryBuilder(),

    assertNotEquals(decompressorRegistry, builder.decompressorRegistry);
    String userAgent = "user-agent/1";
      InternalConfiguratorRegistry.setConfigurators(
    assertTrue(builder.retryEnabled);
            return DUMMY_USER_INTERCEPTOR1;
  }
    assertTrue(uriPattern.matcher("a:/").matches());
    } catch (IllegalArgumentException e) {
    builder.addMetricSink(mocksink);

    builder.maxRetryAttempts(3);
                  + "io\\.grpc\\.internal\\.[^.]+"));

  @Test

  }
    assertNull(builder.userAgent);
import org.mockito.junit.MockitoRule;
/** Unit tests for {@link ManagedChannelImplBuilder}. */
            DUMMY_USER_INTERCEPTOR1,
    assertSame(executor, builder.offloadExecutorPool.getObject());

      builder.idleTimeout(0, TimeUnit.SECONDS);
  @Test
        .isEqualTo(Arrays.asList(
  @Test
  public void getEffectiveInterceptors_setEmptyConfiguratorRegistry() throws Exception {

    assertSame(builder, builder.directExecutor());
          new ManagedChannelImplBuilder(
  @Test
    doReturn("testscheme").when(nameResolverFactory).getDefaultScheme();
  public void authorityIsReadable_default() {
  private final FakeClock clock = new FakeClock();
  }
    when(mockChannelBuilderDefaultPortProvider.getDefaultPort()).thenReturn(customPort);

    builder.defaultLoadBalancingPolicy(null);
    when(mockClientTransportFactory.getScheduledExecutorService())
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
  @Test(expected = IllegalStateException.class)
  }
          .hasMessageThat()
  @SuppressWarnings("deprecation")
        .thenReturn(clock.getScheduledExecutorService());
  @SuppressWarnings("deprecation")
    public void run() {

    builder.offloadExecutor(mock(Executor.class));
import java.util.regex.Pattern;

  @Test
  }
    builder.intercept(DUMMY_USER_INTERCEPTOR);
    Map<Integer, Object> subConfig = new HashMap<>();
  }
    builder = new ManagedChannelImplBuilder(DUMMY_AUTHORITY_VALID,
  }
    }
  }
@RunWith(Parameterized.class)
    assertThrows(IllegalArgumentException.class, () -> builder.defaultServiceConfig(config));

  @Test
  public void decompressorRegistry_normal() {
  }
import io.grpc.internal.ManagedChannelImplBuilder.ClientTransportFactoryBuilder;
    when(mockClientTransportFactory.getSupportedSocketAddressTypes())

  }
        .thenReturn(Collections.singleton(InetSocketAddress.class));
  @Test
    @Override
  }
    List<Object> list1 = new ArrayList<>();
    try {

        .thenReturn(Collections.singleton(CustomSocketAddress.class));
            DUMMY_USER_INTERCEPTOR));


    Map<String, Object> config = new HashMap<>();

    assertEquals(DUMMY_AUTHORITY_INVALID, builder.checkAuthority(DUMMY_AUTHORITY_INVALID));
    assertThat(effectiveInterceptors.get(1).getClass().getName())
    builder.disableServiceConfigLookUp();
  @Test
