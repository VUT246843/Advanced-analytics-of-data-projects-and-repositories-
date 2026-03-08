
    addressesAcceptanceStatus = lb.acceptResolvedAddresses(
      }
import io.grpc.ChannelLogger;
    assertThat(lb.getDelegate()).isSameInstanceAs(testLbBalancer);
  }
    }
        });
            .build());
    addressesAcceptanceStatus = lb.acceptResolvedAddresses(

    AutoConfiguredLoadBalancer lb = lbf.newLoadBalancer(new TestHelper());
import java.util.Collections;
    public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
  private final LoadBalancer testLbBalancer = mock(LoadBalancer.class);
      @Override
    AutoConfiguredLoadBalancer lb = new AutoConfiguredLoadBalancerFactory("test_lb")
import io.grpc.internal.AutoConfiguredLoadBalancerFactory.AutoConfiguredLoadBalancer;
    AutoConfiguredLoadBalancer lb = new AutoConfiguredLoadBalancerFactory("test_lb")
 * you may not use this file except in compliance with the License.
    ConfigOrError lbConfigs = lbf.parseLoadBalancingPolicyConfig(rawServiceConfig);
  }
          delegatesTo(

    ArgumentCaptor<ResolvedAddresses> resultCaptor =
    assertThat(parsed.getConfig()).isInstanceOf(PolicySelection.class);
        assertThat(args.getAddresses()).isEqualTo(servers);
        ArgumentCaptor.forClass(ResolvedAddresses.class);
        return new TestSubchannel(args);
  }
      return syncContext;
    assertThat(lbConfigs.getConfig()).isNotNull();
  @Test
import static org.mockito.Mockito.when;
    assertThat(parsed.getError().getDescription())
      return channelLogger;
          ? PickFirstLeafLoadBalancer.class
 */
  }
    assertThat(calls.getAndSet(0)).isEqualTo(2);
import io.grpc.LoadBalancerRegistry;
    }
        Collections.singletonList(new EquivalentAddressGroup(new InetSocketAddress(9090){}));
      assertThat(policySelection.config).isInstanceOf(PickFirstLeafLoadBalancerConfig.class);
    ConfigOrError lbConfig = lbf.parseLoadBalancingPolicyConfig(serviceConfig);
    verify(testLbBalancer2).acceptResolvedAddresses(resultCaptor.capture());
    }
  }
  @Test
  }
    verify(channelLogger).log(
    }
  public void parseLoadBalancingConfig_firstValidSecondInvalidPolicy() throws Exception {
    assertThat(parsed.getError().getDescription())

        ResolvedAddresses.newBuilder()
    Status addressesAcceptanceStatus = lb.acceptResolvedAddresses(
    PolicySelection policySelection = (PolicySelection) parsed.getConfig();
    }
        new AutoConfiguredLoadBalancerFactory(GrpcUtil.DEFAULT_LB_POLICY).newLoadBalancer(helper);
  }
  private final LoadBalancer testLbBalancer2 = mock(LoadBalancer.class);
    addressesAcceptanceStatus = lb.acceptResolvedAddresses(
    public ScheduledExecutorService getScheduledExecutorService() {
      @Override
      public Subchannel createSubchannel(CreateSubchannelArgs args) {
        ResolvedAddresses.newBuilder()
        .isEqualTo("io.grpc.util.RoundRobinLoadBalancer");
import io.grpc.internal.PickFirstLeafLoadBalancer.PickFirstLeafLoadBalancerConfig;
      return addrs;
      public void handleSubchannelState(Subchannel subchannel, ConnectivityStateInfo stateInfo) {
            .build());
    Map<String, ?> rawServiceConfig =
          }
  public void acceptResolvedAddresses_delegateDoNotAcceptEmptyAddressList_nothing()
  @SuppressWarnings("deprecation")
    Helper helper = new TestHelper();
  private final AutoConfiguredLoadBalancerFactory lbf =
    assertThat(lb.getDelegateProvider()).isInstanceOf(PickFirstLoadBalancerProvider.class);

    verifyNoMoreInteractions(testLbBalancer);
      public Subchannel createSubchannel(CreateSubchannelArgs args) {
    assertThat(lb.getDelegateProvider()).isSameInstanceAs(testLbBalancerProvider);
    assertThat(((PolicySelection) parsed.getConfig()).provider.getClass().getName())

    Map<String, ?> serviceConfig =
    lb.setDelegate(testlb);
            .build());

  @Before

    ConfigOrError parsed = lbf.parseLoadBalancingPolicyConfig(rawServiceConfig);


  public void acceptResolvedAddresses_propagateLbConfigToDelegate() throws Exception {
    Status addressesAcceptanceStatus = lb.acceptResolvedAddresses(

            .build());
    Helper helper = new TestHelper() {
    assertThat(lb.getDelegate().getClass().getName()).contains("PickFirst");
          .isTrue();
        ResolvedAddresses.newBuilder()
    lb.shutdown();
 *
      this.policyName = policyName;
    List<EquivalentAddressGroup> servers =
  }
  }

    when(testLbBalancerProvider.parseLoadBalancingPolicyConfig(any(Map.class)))
  }
import static org.mockito.Mockito.verify;

    }
  public void acceptResolvedAddresses_noLbPolicySelected_defaultToPickFirst() {
    verify(channelLogger).log(

        .thenReturn(ConfigOrError.fromError(Status.UNKNOWN));
    public void requestConnection() {
  }
import io.grpc.SynchronizationContext;
      @Override
      this.delegate = delegate;
            .setLoadBalancingPolicyConfig(lbConfigs.getConfig())
    AutoConfiguredLoadBalancer lb = lbf.newLoadBalancer(helper);
import io.grpc.LoadBalancer.CreateSubchannelArgs;
        parseConfig("{\"loadBalancingConfig\": [{\"round_robin\": {}}]}");
  private static Map<String, ?> parseConfig(String json) throws Exception {
    ConfigOrError parsed = lbf.parseLoadBalancingPolicyConfig(serviceConfig);
      }
            .setLoadBalancingPolicyConfig(lbConfigs.getConfig())
      return 5;
    ConfigOrError parsed = lbf.parseLoadBalancingPolicyConfig(serviceConfig);
        lbf.parseLoadBalancingPolicyConfig(rawServiceConfig);
            .setLoadBalancingPolicyConfig(null)

            "{\"loadBalancingConfig\": ["
    Map<String, ?> rawServiceConfig =
    @Override
        ArgumentCaptor.forClass(ResolvedAddresses.class);
  @Test
            .setLoadBalancingPolicyConfig(lbConfigs.getConfig())
  @Test
        return new TestSubchannel(args);
import io.grpc.LoadBalancer.Subchannel;
    public boolean isAvailable() {
        eq("Load-balancing config: {0}"),
import io.grpc.LoadBalancer.Helper;
            .build());
import static org.mockito.ArgumentMatchers.isA;
import java.util.concurrent.atomic.AtomicBoolean;
    assertThat(parsed.getError()).isNull();
  @SuppressWarnings("unchecked")
    }
      new AtomicReference<>(ConfigOrError.fromConfig("default"));
    lbConfigs = lbf.parseLoadBalancingPolicyConfig(rawServiceConfig);

        ResolvedAddresses.newBuilder()
    Map<String, ?> serviceConfig =

                + "] }");
        parseConfig(
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
import io.grpc.LoadBalancer.SubchannelStateListener;
    when(testLbBalancer.acceptResolvedAddresses(isA(ResolvedAddresses.class))).thenReturn(
    Map<String, ?> serviceConfig =
        .isEqualTo("io.grpc.util.SecretRoundRobinLoadBalancerProvider$Provider");
import io.grpc.EquivalentAddressGroup;
 * You may obtain a copy of the License at
    }
  private static final LoadBalancerRegistry defaultRegistry =
            .setAttributes(Attributes.EMPTY)
            .setLoadBalancingPolicyConfig(null)
    ConfigOrError lbConfigs = lbf.parseLoadBalancingPolicyConfig(serviceConfig);
    assertThat(parsed.getError()).isNotNull();
            .setLoadBalancingPolicyConfig(lbConfigs.getConfig())

    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    }
                + "\"loadBalancingPolicy\": \"pick_first\" }");
        parseConfig("{\"loadBalancingConfig\": [ "
    };
    List<EquivalentAddressGroup> addrs;
        .newLoadBalancer(new TestHelper());
            .setAddresses(servers)
    ConfigOrError lbConfigs = lbf.parseLoadBalancingPolicyConfig(serviceConfig);

import org.junit.runners.JUnit4;
import static org.mockito.Mockito.verifyNoMoreInteractions;
    verify(testLbBalancer).acceptResolvedAddresses(resultCaptor.capture());
        parseConfig("{\"loadBalancingConfig\": [ {\"round_robin\": { } } ] }");
    assertThat(lb.getDelegate()).isSameInstanceAs(testLbBalancer);

      public void handleNameResolutionError(Status error) {
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    ArgumentCaptor<ResolvedAddresses> resultCaptor =
    AutoConfiguredLoadBalancer lb = lbf.newLoadBalancer(helper);
          .isTrue();
 * Unit tests for {@link AutoConfiguredLoadBalancerFactory}.
        Collections.singletonList(new EquivalentAddressGroup(new SocketAddress(){}));
  }
    assertThat(lb.getDelegate()).isInstanceOf(pfLbClass);
    @Override
    private final AtomicReference<ConfigOrError> nextParsedLbPolicyConfig;
  @Test
            .build());
            "{\"loadBalancingConfig\": [{\"round_robin\": {} } ],"
  public void channelTracing_lbPolicyChanged() throws Exception {
  public void acceptResolvedAddresses_useSelectedLbPolicy() throws Exception {
import java.util.Map;

    }
        assertThat(args.getAddresses()).isEqualTo(servers);
    Status addressesAcceptanceStatus = lb.acceptResolvedAddresses(
        return super.parseLoadBalancingPolicyConfig(rawLoadBalancingPolicyConfig);
import io.grpc.LoadBalancer.SubchannelPicker;
        eq(ChannelLogLevel.DEBUG),
import io.grpc.ChannelLogger.ChannelLogLevel;
      }
  }
        // noop
  public void parseLoadBalancingConfig_multipleValidPolicies() throws Exception {
            .setLoadBalancingPolicyConfig(lbConfigs.getConfig())
import static org.mockito.Mockito.times;
    Status addressesAcceptanceStatus = lb.acceptResolvedAddresses(
        .isEqualTo(nextParsedConfigOrError2.get().getConfig());
            .setAddresses(servers)
import java.net.SocketAddress;
    ConfigOrError lbConfigs =
        shutdown.set(true);
        Collections.singletonList(new EquivalentAddressGroup(new SocketAddress(){}));
    // The test LB will NOT accept the addresses we give them.
  public void parseLoadBalancingConfig_failedOnUnknown() throws Exception {
    assertThat(lb.getDelegate()).isSameInstanceAs(testLbBalancer);
import io.grpc.LoadBalancer.ResolvedAddresses;
          public void uncaughtException(Thread t, Throwable e) {
    @Override
            .setAddresses(servers)
 *     http://www.apache.org/licenses/LICENSE-2.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            "{\"loadBalancingConfig\": [{\"magic_balancer\": {} } ],"
  @Test
    Map<String, ?> serviceConfig =

  @Test

 *
            .setLoadBalancingPolicyConfig(lbConfigs.getConfig())
    verify(testLbBalancerProvider, times(2))
    }
/**
  }
        .isEqualTo("io.grpc.util.SecretRoundRobinLoadBalancerProvider$Provider");
    AutoConfiguredLoadBalancer lb = lbf.newLoadBalancer(helper);
    assertThat(parsed.getConfig()).isNull();
import org.mockito.ArgumentCaptor;
    TestSubchannel(CreateSubchannelArgs args) {
    public List<EquivalentAddressGroup> getAllAddresses() {
    defaultRegistry.deregister(testLbBalancerProvider);
        Collections.singletonList(new EquivalentAddressGroup(new SocketAddress(){}));
  }
    Map<String, ?> rawServiceConfig =
    return (Map<String, ?>) JsonParser.parse(json);
        return new TestSubchannel(args);
    ArgumentCaptor<ResolvedAddresses> resultCaptor =
        ResolvedAddresses.newBuilder()

  @Test
    if (PickFirstLoadBalancerProvider.isEnabledNewPickFirst()) {
    ConfigOrError lbConfigs = lbf.parseLoadBalancingPolicyConfig(rawServiceConfig);

        eq(testLbParsedConfig.getConfig()));
public class AutoConfiguredLoadBalancerFactoryTest {
  public void parseLoadBalancingConfig_someProvidesAreNotAvailable() throws Exception {
  @Test
    @Override
    };
@RunWith(JUnit4.class)
            .setAddresses(Collections.<EquivalentAddressGroup>emptyList())
    assertThat(parsed.getError()).isNotNull();
import java.util.concurrent.ScheduledExecutorService;
      return nextParsedLbPolicyConfig.get();
    assertThat(parsed).isNotNull();

        Collections.singletonList(new EquivalentAddressGroup(new SocketAddress(){}));
    }
    Helper helper = new TestHelper() {
      }
      delegate().shutdown();
import java.net.InetSocketAddress;
  private final ChannelLogger channelLogger = mock(ChannelLogger.class);
        ResolvedAddresses.newBuilder()
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
      @Override
            .build());
import static org.mockito.Mockito.verifyNoInteractions;
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    assertThat(resultCaptor.getValue().getAddresses()).containsExactlyElementsIn(servers).inOrder();
    assertThat(calls.getAndSet(0)).isEqualTo(1);
                + "{\"test_lb\": {} } ] }");
    defaultRegistry.deregister(testLbBalancerProvider2);
    };
            + "{\"magic_balancer\": {} },"

    assertThat(resultCaptor.getValue().getLoadBalancingPolicyConfig())
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
  }
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    Map<String, ?> rawServiceConfig =
      public void shutdown() {
    public void start(SubchannelStateListener listener) {
    }
    ConfigOrError parsed = lbf.parseLoadBalancingPolicyConfig(serviceConfig);
  }
    verifyNoInteractions(channelLogger);

    assertThat(parsed).isNotNull();
    assertThat(addressesAcceptanceStatus.isOk()).isFalse();

      }
        .isEqualTo("io.grpc.util.SecretRoundRobinLoadBalancerProvider$Provider");
    rawServiceConfig =
        ArgumentCaptor.forClass(ResolvedAddresses.class);

            .setAddresses(servers)
      return true;
        eq(testLbBalancer.getClass().getSimpleName()));
    ArgumentCaptor<Map<String, ?>> lbConfigCaptor = ArgumentCaptor.forClass(Map.class);
                + "{\"round_robin\": {}},"
    Status addressesAcceptanceStatus = lb.acceptResolvedAddresses(
      PickFirstLoadBalancerProvider.isEnabledNewPickFirst()
    assertThat(parsed.getError()).isEqualTo(Status.UNKNOWN);
    nextParsedConfigOrError.set(testLbParsedConfig);
    assertThat(parsed.getError().getDescription())
        return new TestSubchannel(args);
        assertThat(args.getAddresses()).isEqualTo(servers);


    Map<String, ?> rawServiceConfig =

  @Test

    assertThat(parsed.getConfig()).isNotNull();
import static org.mockito.ArgumentMatchers.any;
      throws Exception {
    verify(testLbBalancerProvider).newLoadBalancer(same(helper));
    assertThat(resultCaptor.getValue().getAddresses()).containsExactlyElementsIn(servers).inOrder();
      delegate().handleNameResolutionError(error);
  }

      if (nextParsedLbPolicyConfig == null) {
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
      // noop
    } else {
    assertThat(((PolicySelection) parsed.getConfig()).config).isNotNull();
            .setLoadBalancingPolicyConfig(lbConfigs.getConfig())


        ResolvedAddresses.newBuilder()

    protected Helper delegate() {
    final List<EquivalentAddressGroup> servers =
    assertThat(parsed).isNotNull();

        Collections.singletonList(new EquivalentAddressGroup(new SocketAddress(){}));
  private static class TestSubchannel extends Subchannel {
    }
  }
    @Override
      @Override
  @Test
                + "{\"pick_first\": {\"shuffleAddressList\": true } }"
      return delegate().acceptResolvedAddresses(resolvedAddresses);
    final FakeClock fakeClock = new FakeClock();
    final AtomicInteger calls = new AtomicInteger();

    assertThat(lbConfigCaptor.getValue()).containsExactly("setting1", "low");
        ArgumentCaptor.forClass(ResolvedAddresses.class);
  private static class FakeLoadBalancerProvider extends LoadBalancerProvider {
  }
        eq("Load-balancing config: {0}"),
    assertThat(lb.getDelegateProvider().getClass().getName()).isEqualTo(
    @Override
import org.junit.Before;
            .setAddresses(servers)
    final List<EquivalentAddressGroup> servers =
  @Test

import org.junit.runner.RunWith;
  public void tearDown() {
  @After
    public int getPriority() {
    public void handleNameResolutionError(Status error) {
        parseConfig("{\"loadBalancingConfig\": [ {\"test_lb\": { \"setting1\": \"low\" } } ] }");
    public void shutdown() {
        eq(ChannelLogLevel.INFO),
    public SynchronizationContext getSynchronizationContext() {

import static org.mockito.ArgumentMatchers.same;
        String policyName,
        calls.getAndSet(2);
    verifyNoMoreInteractions(testLbBalancer);
            .setAddresses(servers)
      public Subchannel createSubchannel(CreateSubchannelArgs args) {
  }
    verify(testLbBalancerProvider).parseLoadBalancingPolicyConfig(lbConfigCaptor.capture());
        parseConfig("{\"loadBalancingPolicy\": \"magic_balancer\"}");
    ConfigOrError testLbParsedConfig = ConfigOrError.fromConfig("foo");
    @Override
        ResolvedAddresses.newBuilder()
        Collections.singletonList(new EquivalentAddressGroup(new SocketAddress(){}));
  }
  public void acceptResolvedAddresses_propagateAddrsToDelegate() throws Exception {
            .build());
    addressesAcceptanceStatus = lb.acceptResolvedAddresses(

    testLbParsedConfig = ConfigOrError.fromConfig("bar");
  }
  public void parseLoadBalancingConfig_firstInvalidPolicy() throws Exception {
    verifyNoMoreInteractions(channelLogger);
    }
    };

            .build());

    AutoConfiguredLoadBalancer lb = lbf.newLoadBalancer(helper);
                + "{\"round_robin\": {}},"
    // Service config didn't change policy, thus the delegateLb is not swapped
      return delegate;
  public void acceptResolvedAddresses_shutsDownOldBalancer() throws Exception {
            .build());
        Collections.singletonList(new EquivalentAddressGroup(new SocketAddress(){}));

  @Test
        .thenReturn(ConfigOrError.fromError(Status.UNKNOWN));
                + "{\"test_lb\": {} } ] }");
    assertThat(parsed.getError()).isNull();

            .setAddresses(servers)
import io.grpc.LoadBalancerProvider;
      return balancer;
    assertThat(parsed.getConfig()).isNotNull();
    };
  @SuppressWarnings("unchecked")
    Map<String, ?> serviceConfig =
    Map<String, ?> serviceConfig =

        parseConfig("{\"loadBalancingConfig\": [ {\"test_lb\": { } } ] }");
  public void forwardsCalls() {
        ResolvedAddresses.newBuilder()
        ResolvedAddresses.newBuilder()
import org.junit.After;
      new AutoConfiguredLoadBalancerFactory(GrpcUtil.DEFAULT_LB_POLICY);
    final AtomicBoolean shutdown = new AtomicBoolean();
  public void acceptResolvedAddresses_keepOldBalancer() {
    verifyNoMoreInteractions(channelLogger);
      mock(FakeLoadBalancerProvider.class,

    @Override

import io.grpc.internal.ServiceConfigUtil.PolicySelection;
    verify(channelLogger).log(
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
        parseConfig("{\"loadBalancingConfig\": [ {\"test_lb\": { \"setting1\": \"high\" } } ] }");
  public void setUp() {
    }
      throws Exception {
    Map<String, ?> serviceConfig =
              new FakeLoadBalancerProvider("test_lb", testLbBalancer, nextParsedConfigOrError)));
      assertThat(policySelection.config).isInstanceOf(PickFirstLoadBalancerConfig.class);
  }
    @Override


    Helper helper = new TestHelper() {
      public Subchannel createSubchannel(CreateSubchannelArgs args) {

    assertThat(lbConfigs.getConfig()).isNotNull();
import io.grpc.LoadBalancer;
    Map<String, ?> serviceConfig =

    assertThat(lb.getDelegate()).isSameInstanceAs(oldDelegate);
    verify(testLbBalancer, times(2)).acceptResolvedAddresses(resultCaptor.capture());
    Status addressesAcceptanceStatus = lb.acceptResolvedAddresses(

            .build());
    assertThat(resultCaptor.getValue().getAddresses()).containsExactlyElementsIn(servers).inOrder();
import io.grpc.Attributes;
    verify(testLbBalancerProvider).newLoadBalancer(same(helper));
    AutoConfiguredLoadBalancer lb = lbf.newLoadBalancer(helper);
    assertThat(lb.getDelegate()).isSameInstanceAs(testLbBalancer2);
    TestLoadBalancer testlb = new TestLoadBalancer() {
        eq(pfLbClass.getSimpleName()),
        return new TestSubchannel(args);

  public void newLoadBalancer_isAuto() {
    }
    assertThat(((PolicySelection) lbConfigs.getConfig()).provider.getClass().getName())

import io.grpc.ConnectivityStateInfo;
  private final FakeLoadBalancerProvider testLbBalancerProvider2 =

  public void acceptResolvedAddresses_delegateAcceptsEmptyAddressList()
    final SynchronizationContext syncContext = new SynchronizationContext(

      mock(FakeLoadBalancerProvider.class,
            .setLoadBalancingPolicyConfig(null)
 */
    TestLoadBalancer testlb = new TestLoadBalancer() {
      @Override
        .isEqualTo("None of [magic_balancer] specified by Service Config are available.");
    assertThat(lb).isInstanceOf(AutoConfiguredLoadBalancer.class);
      this.addrs = args.getAddresses();
    Status addressesAcceptanceStatus = lb.acceptResolvedAddresses(
    private final String policyName;
  }


      assertThat(((PickFirstLoadBalancerConfig) policySelection.config).shuffleAddressList)
    assertThat(((PolicySelection) parsed.getConfig()).config).isNotNull();

    @Override
import static org.junit.Assert.assertTrue;
        parseConfig(
 *
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
import java.util.concurrent.atomic.AtomicReference;
    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
  @Test

  }
        parseConfig(
import io.grpc.util.ForwardingLoadBalancerHelper;
    assertThat(parsed.getError()).isNotNull();
                + "{\"round_robin\": {} } ] }");

    final List<EquivalentAddressGroup> servers =
      Preconditions.checkNotNull(addrs, "addrs");
    assertThat(resultCaptor.getValue().getAddresses()).containsExactlyElementsIn(servers).inOrder();


  }
  @Test
  @Test
@SuppressWarnings("deprecation")

    public LoadBalancer newLoadBalancer(Helper helper) {
            .setAddresses(servers)
  }
      }
    assertThat(lb.getDelegate()).isSameInstanceAs(testLbBalancer);
        Status.UNAVAILABLE);
    }
        ResolvedAddresses.newBuilder()
      this.nextParsedLbPolicyConfig = nextParsedLbPolicyConfig;
        parseConfig(
            .setAddresses(servers)
        "io.grpc.util.SecretRoundRobinLoadBalancerProvider$Provider");
 * Unless required by applicable law or agreed to in writing, software
    };
    AutoConfiguredLoadBalancer lb = lbf.newLoadBalancer(helper);
    verify(testLbBalancer).acceptResolvedAddresses(resultCaptor.capture());
          @Override
    assertThat(resultCaptor.getValue().getAddresses()).isEmpty();
            .setLoadBalancingPolicyConfig(lbConfig.getConfig())
    @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
      }
    @Deprecated
        parseConfig("{\"loadBalancingConfig\": [ {\"test_lb2\": { \"setting1\": \"high\" } } ] }");
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
  @Test
        .isEqualTo("None of [magic_balancer] specified by Service Config are available.");
      assertThat(((PickFirstLeafLoadBalancerConfig) policySelection.config).shuffleAddressList)
    resultCaptor =
    assertTrue(shutdown.get());
    lb.setDelegate(testlb);


    public Attributes getAttributes() {
    servers =
  private final AtomicReference<ConfigOrError> nextParsedConfigOrError2 =
import static org.mockito.Mockito.mock;
    public void shutdown() {
  @Test
        parseConfig("{\"loadBalancingConfig\": [ {\"test_lb\": { \"setting1\": \"high\" } } ] }");
    AutoConfiguredLoadBalancer lb =
        Map<String, ?> rawLoadBalancingPolicyConfig) {
import io.grpc.NameResolver.ConfigOrError;
    assertThat(parsed).isNotNull();
    Map<String, ?> serviceConfig =
    lb.handleNameResolutionError(Status.RESOURCE_EXHAUSTED);
        ResolvedAddresses.newBuilder()
    protected LoadBalancer delegate() {
    verify(testLbBalancer, times(2)).acceptResolvedAddresses(resultCaptor.capture());

    FakeLoadBalancerProvider(
  @Test

        .parseLoadBalancingPolicyConfig(lbConfigCaptor.capture());
    private final LoadBalancer delegate;
import org.junit.Test;
        Status.OK);
    ConfigOrError parsed = lbf.parseLoadBalancingPolicyConfig(serviceConfig);
        eq(testLbParsedConfig.getConfig()));

    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
              new FakeLoadBalancerProvider("test_lb2", testLbBalancer2, nextParsedConfigOrError2)));
 * Copyright 2018 The gRPC Authors
                + "\"loadBalancingPolicy\": \"round_robin\" }");
        Collections.singletonList(new EquivalentAddressGroup(new InetSocketAddress(8080){}));
  @Test
    defaultRegistry.register(testLbBalancerProvider);
    assertThat(calls.getAndSet(0)).isEqualTo(3);
    Status addressesAcceptanceStatus = lb.acceptResolvedAddresses(
      return null;
  }
            "{\"loadBalancingConfig\": ["

 * Licensed under the Apache License, Version 2.0 (the "License");
        ResolvedAddresses.newBuilder()
  private static class TestLoadBalancer extends ForwardingLoadBalancer {
  @Test
    Helper helper = new TestHelper();
        LoadBalancer balancer,
    final List<EquivalentAddressGroup> servers =
    Status addressesAcceptanceStatus = lb.acceptResolvedAddresses(
import io.grpc.Status;
      }
    };
      super(null);
            .setLoadBalancingPolicyConfig(lbConfigs.getConfig())

    @Override
    @Override
      }
    @Override
 * limitations under the License.

            .setAddresses(servers)

    when(testLbBalancer.acceptResolvedAddresses(isA(ResolvedAddresses.class))).thenReturn(
import io.grpc.ConnectivityState;

    }
        parseConfig(
                + "{\"test_lb\": {}},"
        parseConfig("{\"loadBalancingConfig\": [ {\"magic_balancer\": {} } ] }");

package io.grpc.internal;
            .setLoadBalancingPolicyConfig(lbConfigs.getConfig())
  public void defaultIsPickFirst() {
  private final FakeLoadBalancerProvider testLbBalancerProvider =
      return fakeClock.getScheduledExecutorService();
    public ChannelLogger getChannelLogger() {
  public void parseLoadBalancingConfig_policyShouldBeIgnoredIfConfigExists() throws Exception {
    List<EquivalentAddressGroup> servers =
        new Thread.UncaughtExceptionHandler() {
    final List<EquivalentAddressGroup> servers =
import io.grpc.internal.PickFirstLoadBalancer.PickFirstLoadBalancerConfig;
      return policyName;

    @Override


        parseConfig("{\"loadBalancingConfig\": [ {\"test_lb\": { \"setting1\": \"high\" } } ] }");
    assertThat(lb.getDelegate().getClass().getName())
    when(testLbBalancerProvider.parseLoadBalancingPolicyConfig(any(Map.class)))
    defaultRegistry.register(testLbBalancerProvider2);
    when(testLbBalancer2.acceptResolvedAddresses(isA(ResolvedAddresses.class))).thenReturn(
    ConfigOrError lbConfigs = lbf.parseLoadBalancingPolicyConfig(rawServiceConfig);
  @Test

    }
// TODO(creamsoup) remove backward compatible check when fully migrated
      public Subchannel createSubchannel(CreateSubchannelArgs args) {
        calls.getAndSet(3);
    assertThat(parsed).isNotNull();

  private final Class<? extends LoadBalancer> pfLbClass =
    assertThat(parsed.getConfig()).isInstanceOf(PolicySelection.class);
  @Test

    }
          : PickFirstLoadBalancer.class;
/*
        AtomicReference<ConfigOrError> nextParsedLbPolicyConfig) {

            .setAddresses(Collections.<EquivalentAddressGroup>emptyList())
    @Override
        parseConfig(
      public void shutdown() {
import static com.google.common.truth.Truth.assertThat;
    Map<String, ?> serviceConfig =
      delegate().acceptResolvedAddresses(resolvedAddresses);
  @SuppressWarnings("unchecked")
    assertThat(lbConfigs.getConfig()).isNotNull();
    ConfigOrError parsed = lbf.parseLoadBalancingPolicyConfig(serviceConfig);
    public ForwardingLoadBalancer(LoadBalancer delegate) {
    nextParsedConfigOrError.set(testLbParsedConfig);
    serviceConfig = parseConfig("{\"loadBalancingConfig\": [ {\"test_lb\": { } } ] }");
    @Override
    assertThat(lbConfigCaptor.getValue()).containsExactly("setting1", "high");
      new AtomicReference<>(ConfigOrError.fromConfig("default2"));


    Status addressAcceptanceStatus = lb.acceptResolvedAddresses(
          delegatesTo(
      return attrs;


    @Override
  public void defaultIsConfigurable() {
    }
    ConfigOrError parsed = lbf.parseLoadBalancingPolicyConfig(serviceConfig);
    assertThat(parsed.getConfig()).isNotNull();
    AutoConfiguredLoadBalancer lb = lbf.newLoadBalancer(helper);
  private final AtomicReference<ConfigOrError> nextParsedConfigOrError =

    }
    lb.handleSubchannelState(null, null);
        calls.getAndSet(1);

    AutoConfiguredLoadBalancer lb = lbf.newLoadBalancer(helper);
import com.google.common.base.Preconditions;
        eq(ChannelLogLevel.DEBUG),
    Helper helper = new TestHelper() {
    assertThat(((PolicySelection) parsed.getConfig()).provider.getClass().getName())
  public static class ForwardingLoadBalancer extends LoadBalancer {
      }
        assertThat(args.getAddresses()).isEqualTo(servers);
            "{\"loadBalancingConfig\": ["
      @Override

  }
    public void handleResolvedAddresses(ResolvedAddresses resolvedAddresses) {

    ConfigOrError parsed = lbf.parseLoadBalancingPolicyConfig(serviceConfig);
  public void parseLoadBalancingPolicy_failedOnUnknown() throws Exception {
    final Attributes attrs;
      }
import java.util.List;
    }
        .newLoadBalancer(new TestHelper());
      @Override
    }
    AutoConfiguredLoadBalancer lb = lbf.newLoadBalancer(new TestHelper());
import java.util.concurrent.atomic.AtomicInteger;
      @Override


            .build());


    public ConfigOrError parseLoadBalancingPolicyConfig(
    assertThat(parsed).isNotNull();
    Helper helper = new TestHelper() {
    LoadBalancer oldDelegate = lb.getDelegate();
        ResolvedAddresses.newBuilder()
  public void acceptResolvedAddresses_noLbPolicySelected_defaultToCustomDefault() {
            .setAddresses(servers)
    Helper helper = new TestHelper();
    private final LoadBalancer balancer;
  private class TestHelper extends ForwardingLoadBalancerHelper {
 * See the License for the specific language governing permissions and
            .setAddresses(servers)
}
      LoadBalancerRegistry.getDefaultRegistry();
        eq("Load balancer changed from {0} to {1}"),
    Map<String, ?> serviceConfig =
            .build());

    public void updateAddresses(List<EquivalentAddressGroup> addrs) {
    lbConfigs = lbf.parseLoadBalancingPolicyConfig(serviceConfig);

        Status.OK);
  public void parseLoadBalancingConfig_policyShouldBeIgnoredEvenIfUnknownPolicyExists()
            + "{\"round_robin\": {}} ] }");

    verifyNoMoreInteractions(channelLogger);

    verify(testLbBalancerProvider).newLoadBalancer(any(Helper.class));
        .isEqualTo("None of [magic_balancer] specified by Service Config are available.");
    assertThat(addressAcceptanceStatus.isOk()).isTrue();

    assertThat(policySelection.provider).isInstanceOf(PickFirstLoadBalancerProvider.class);
    TestLoadBalancer() {
      this.attrs = args.getAttributes();
      public void handleNameResolutionError(Status error) {
    List<EquivalentAddressGroup> servers =
      this.balancer = balancer;
            "{\"loadBalancingConfig\": ["
      @Override
  }
import static org.mockito.AdditionalAnswers.delegatesTo;

    public String getPolicyName() {
    ConfigOrError parsed = lbf.parseLoadBalancingPolicyConfig(serviceConfig);
      throws Exception {
            .build());
  @SuppressWarnings("unchecked")
    }
    assertThat(lb.getDelegate()).isSameInstanceAs(testLbBalancer);
import static org.mockito.ArgumentMatchers.eq;
      this.addrs = addrs;
            throw new AssertionError(e);
    Helper helper = new TestHelper();
  public void parseLoadBalancingConfig_lbConfigPropagated() throws Exception {
            .setAttributes(Attributes.EMPTY)
    @Override
    AutoConfiguredLoadBalancer lb = lbf.newLoadBalancer(new TestHelper());
    @Override

