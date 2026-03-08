      List<EquivalentAddressGroup> servers = ImmutableList.of();
            .setServers(ImmutableList.of(addressGroup))
    assertThat(channel.getState(false)).isNotEqualTo(ConnectivityState.TRANSIENT_FAILURE);
      this.addressAcceptanceStatus = addressAcceptanceStatus;
import static io.grpc.internal.UriWrapper.wrap;
    NameResolverProvider nameResolverProvider =
  private final EquivalentAddressGroup addressGroup = new EquivalentAddressGroup(socketAddress);
    channelBuilder.nameResolverFactory(nameResolverFactory);
    FakeNameResolverFactory nameResolverFactory =
            timer.getStopwatchSupplier(),
    nameResolverFactory.nextRawServiceConfig.set(rawServiceConfig);

  @Test
import java.util.ArrayList;
import org.mockito.ArgumentCaptor;

import io.grpc.LoadBalancer;

import org.junit.runner.RunWith;
  @Mock
    verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));

        .isNotNull();

        @Override

import org.mockito.junit.MockitoJUnit;
    verify(mockLoadBalancer).handleNameResolutionError(statusCaptor.capture());
 *
  public void emptyAddresses_validConfig_2ndResolution_lbNeedsAddress() throws Exception {
    checkState(channel == null);
    FakeNameResolverFactory(
    assertWithMessage("Empty address should schedule NameResolver retry")
        InetSocketAddress.class));
    if (channelBuilder.idleTimeoutMillis != ManagedChannelImpl.IDLE_TIMEOUT_MILLIS_DISABLE) {
        }
    Map<String, Object> rawServiceConfig =
    verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());

        boolean resolvedAtStart) {
  private final FakeClock executor = new FakeClock();
      @Override public void shutdown() {
 * limitations under the License.
import io.grpc.internal.ManagedChannelImplBuilder.FixedPortProvider;
import io.grpc.EquivalentAddressGroup;
    assertEquals(1, timer.numPendingTasks(NAME_RESOLVER_REFRESH_TASK_FILTER));
    reset(mockLoadBalancer);
      }));
            new FakeBackoffPolicyProvider(),
    channelBuilder.executorPool = executorPool;
          return true;
    nameResolverFactory.nextRawServiceConfig.set(null);
import io.grpc.Attributes;
      }

  public void invalidConfig_2ndResolution() throws Exception {
import java.net.URI;


    assertThat(resolvedAddresses.getLoadBalancingPolicyConfig()).isEqualTo("mate");
        parseJson("{\"loadBalancingConfig\": [{\"mock_lb\": {\"check\": \"mate\"}}]}");

    assertThat(resolvedAddresses.getLoadBalancingPolicyConfig()).isEqualTo("1st raw config");
    channelBuilder.nameResolverFactory(nameResolverFactory);
import io.grpc.Status;
    ArgumentCaptor<Status> statusCaptor =
import static org.junit.Assert.assertTrue;
        .isNull();
    channelBuilder = new ManagedChannelImplBuilder(TARGET,

        new FakeNameResolverFactory.Builder(expectedUri)
  @Mock
    // Force-exit the initial idle-mode
import static org.mockito.ArgumentMatchers.any;
import java.util.List;
    createChannel();
      this.expectedUri = expectedUri;
    verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
import com.google.common.collect.ImmutableList;

    verify(mockLoadBalancer, times(2)).acceptResolvedAddresses(resultCaptor.capture());
      };
  }

        return "FakeNameResolver";


    channelBuilder.nameResolverFactory(nameResolverFactory);
    assertThat(resolvedAddresses.getLoadBalancingPolicyConfig()).isEqualTo("1st raw config");

    nameResolverFactory.nextRawServiceConfig.set(
          return RECONNECT_BACKOFF_INTERVAL_NANOS * multiplier++;
  private static final class FakeBackoffPolicyProvider implements BackoffPolicy.Provider {
    nameResolverFactory.nextAttributes.set(
  private static final String USER_AGENT = "userAgent";
            mockTransportFactory,
  public void validConfig_thenNoConfig_withDefaultConfig() throws Exception {
 * you may not use this file except in compliance with the License.
            return ConfigOrError.fromError(nextLbPolicyConfigError.get());
      channel = null;
  private static final String MOCK_POLICY_NAME = "mock_lb";
            .build();
    // 2nd resolution
      }
            }
        parseJson("{\"loadBalancingConfig\": [{\"mock_lb\": {\"check\": \"1st raw config\"}}]}");
    assertThat(resolvedAddresses.getAddresses()).containsExactly(addressGroup);
  private ObjectPool<Executor> balancerRpcExecutorPool;
  @SuppressWarnings("unchecked")
  @Test
import java.util.Arrays;
import com.google.common.collect.Iterables;
 */
  @Test
    channelBuilder.nameResolverFactory(nameResolverFactory);
    return Iterables.getOnlyElement(
          return 999;
        ArgumentCaptor.forClass(ResolvedAddresses.class);
      for (FakeNameResolver resolver : resolvers) {
    createChannel();

          builder
    channelBuilder.binlog = null;
          return ConfigOrError.fromConfig(rawLoadBalancingPolicyConfig.get("check"));
  @After
        listener.onResult(builder.build());
      @Override
    channelBuilder.defaultServiceConfig(defaultServiceConfig);
        return null;
    verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
  @Before

      }
    assertEquals(executor.getPendingTasks() + " should be empty", 0, executor.numPendingTasks());
            timer.getTimeProvider());
    assertEquals(numExpectedTasks, timer.numPendingTasks());
    InternalConfigSelector configSelector = mock(InternalConfigSelector.class);

import io.grpc.NameResolver;
        this.expectedUri = expectedUri;

    nameResolverFactory.nextRawServiceConfig.set(rawServiceConfig);

    // 2nd service config without addresses
            @Override
    ArgumentCaptor<ResolvedAddresses> resultCaptor =
    createChannel();
 * You may obtain a copy of the License at
    channel.syncContext.execute(new Runnable() {
    verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
import org.junit.runners.JUnit4;
import static com.google.common.truth.Truth.assertWithMessage;
    // should use previous service config because new service config is invalid.
        parseJson("{\"loadBalancingConfig\": [{\"mock_lb\": {\"check\": \"val\"}}]}");
        resolved();
        .that(getNameResolverRefresh())

  @Mock
        public long nextBackoffNanos() {
        this.serviceConfigParser = serviceConfigParser;
  }
    LoadBalancerRegistry.getDefaultRegistry().register(mockLoadBalancerProvider);
      }
      if (!expectedUri.equals(targetUri)) {
  private ManagedChannelImpl channel;
            .setServers(ImmutableList.of(addressGroup))
import static org.mockito.Mockito.reset;
        if (resolvedAtStart) {
import static com.google.common.base.Preconditions.checkState;
import io.grpc.ClientInterceptor;

  }
          return mockLoadBalancer;
    assertThat(channel.getConfigSelector()).isSameInstanceAs(configSelector);
        new FakeNameResolverFactory.Builder(expectedUri)
        public int getPriority() {

  }
              .setServiceConfig(serviceConfigParser.parseServiceConfig(rawServiceConfig));
import java.net.InetSocketAddress;
      numExpectedTasks += 1;
    assertThat(channel.getState(true)).isEqualTo(ConnectivityState.CONNECTING);
        }
        public ConfigOrError parseLoadBalancingPolicyConfig(
      }
      public String toString() {
          });
    verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());
        }

    private Helper helper;
    assertTrue(timer.getDueTasks() + " should be empty", timer.getDueTasks().isEmpty());
    if (getNameResolverRefresh() != null) {
    if (channel != null) {
  public void cleanUp() {
  private static class FakeLoadBalancer extends LoadBalancer {

      boolean resolvedAtStart = true;

    Map<String, Object> defaultServiceConfig =
      return "fake";
import io.grpc.LoadBalancer.ResolvedAddresses;
        new FakeNameResolverFactory.Builder(expectedUri)
    Status error = Status.NOT_FOUND.withDescription("service config error");
    @Override
  private static final FakeClock.TaskFilter NAME_RESOLVER_REFRESH_TASK_FILTER =


    nameResolverFactory.servers.clear();
    nameResolverFactory.nextRawServiceConfig.set(rawServiceConfig);
            .setServers(ImmutableList.of(addressGroup))
        @Override

            .build();

        parseJson("{\"loadBalancingConfig\": [{\"round_robin\": {}}]}");
    ResolvedAddresses resolvedAddresses = resultCaptor.getValue();

  private FakeLoadBalancer mockLoadBalancer =
        Attributes.newBuilder()

        @Override

    FakeNameResolverFactory nameResolverFactory =
      public void run() {
    FakeNameResolverFactory nameResolverFactory =
  @After
    nameResolverFactory.allResolved();
  }
  }
      resolvers.add(resolver);

    nameResolverFactory.nextAttributes.set(


import static com.google.common.truth.Truth.assertThat;

        .idleTimeout(ManagedChannelImplBuilder.IDLE_MODE_MAX_TIMEOUT_DAYS, TimeUnit.DAYS)
          mockLoadBalancer.setHelper(helper);
          if (nextLbPolicyConfigError.get() != null) {
    FakeNameResolverFactory nameResolverFactory =
              return PickResult.withError(error);
    mockLoadBalancer.setAddressAcceptanceStatus(Status.OK);
import java.net.SocketAddress;

            .set(InternalConfigSelector.KEY, configSelector)
    final URI expectedUri;
    // 2nd resolution lbConfig is error
    FakeNameResolverFactory nameResolverFactory =
/** Unit tests for ServiceConfig error handling. */
import java.util.Collections;
    assertThat(channel.getState(false)).isNotEqualTo(ConnectivityState.TRANSIENT_FAILURE);
        public String getPolicyName() {
    final List<EquivalentAddressGroup> servers;
}
        }
    ResolvedAddresses resolvedAddresses = resultCaptor.getValue();
    FakeNameResolverFactory nameResolverFactory =
              RetryingNameResolver.DelayedNameResolverRefresh.class.getName());

    @Override
            Map<String, ?> rawLoadBalancingPolicyConfig) {
    FakeNameResolverFactory nameResolverFactory =
import java.util.concurrent.atomic.AtomicReference;
    assertThat(resolvedAddresses.getAddresses()).isEmpty();
        public boolean shouldAccept(Runnable command) {

  private ClientTransportFactory mockTransportFactory;
  private static final long RECONNECT_BACKOFF_INTERVAL_NANOS = 10;
      this.servers = servers;
      new SocketAddress() {
import org.junit.Before;
    }
import io.grpc.NameResolver.ConfigOrError;
        @Override
import static org.mockito.Mockito.mock;
          return MOCK_POLICY_NAME;
    when(executorPool.getObject()).thenReturn(executor.getScheduledExecutorService());
            .build();
    static final class Builder {
      Builder setServers(List<EquivalentAddressGroup> servers) {
import javax.annotation.Nullable;

    verify(mockLoadBalancer).acceptResolvedAddresses(any(ResolvedAddresses.class));

    }
            .setServers(ImmutableList.of(addressGroup))
    channelBuilder.nameResolverFactory(nameResolverFactory);
    assertThat(resolvedAddresses.getAddresses()).containsExactly(addressGroup);
            .build();
        }
    // 2nd resolution lbConfig is no config
import io.grpc.LoadBalancerRegistry;
    Map<String, Object> defaultServiceConfig =
      @Override
        ArgumentCaptor.forClass(ResolvedAddresses.class);
        ArgumentCaptor.forClass(ResolvedAddresses.class);

        ArgumentCaptor.forClass(Status.class);
public class ServiceConfigErrorHandlingTest {

      mock(LoadBalancerProvider.class, delegatesTo(new LoadBalancerProvider() {
  private static final String SERVICE_NAME = "fake.example.com";
  private final InternalChannelz channelz = new InternalChannelz();
    final boolean resolvedAtStart;

    final class FakeNameResolver extends NameResolver {
        @Override
    });
            .build();
import org.mockito.Mock;

      Listener2 listener;
  @Test
      }
        @Override
        parseJson("{\"loadBalancingConfig\": [{\"mock_lb\": {\"check\": \"mate\"}}]}");
        public String toString() {
      final URI expectedUri;

      Builder(URI expectedUri) {
    verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
        ResolutionResult.Builder builder =
import static org.mockito.Mockito.times;
            .build();
 * distributed under the License is distributed on an "AS IS" BASIS,
          return "test-addr";


        ArgumentCaptor.forClass(ResolvedAddresses.class);
        .offloadExecutor(blockingExecutor);
    createChannel();

  }
        Map<String, ?> rawServiceConfig = nextRawServiceConfig.get();
    assertThat(resolvedAddresses.getLoadBalancingPolicyConfig()).isNull();
      channel.shutdownNow();
    ResolvedAddresses resolvedAddresses = resultCaptor.getValue();
    verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
    verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
    assertThat(newResolvedAddress.getLoadBalancingPolicyConfig()).isEqualTo("1st raw config");
        }
    }
        new FakeNameResolverFactory.Builder(expectedUri)
    ArgumentCaptor<ResolvedAddresses> resultCaptor =
    FakeNameResolverFactory nameResolverFactory =
import io.grpc.ConnectivityState;
    assertThat(resolvedAddresses.getAddresses()).containsExactly(addressGroup);
    assertThat(channel.getState(false)).isNotEqualTo(ConnectivityState.TRANSIENT_FAILURE);
    }
    InternalConfigSelector configSelector = mock(InternalConfigSelector.class);
    expectedUri = new URI(TARGET);
        return new FakeNameResolverFactory(expectedUri, servers, resolvedAtStart);
    channelBuilder.nameResolverFactory(nameResolverFactory);
    channel =

      @Override public void start(Listener2 listener) {
        new FakeNameResolverFactory.Builder(expectedUri)
    assertThat(resolvedAddresses.getAddresses()).containsExactly(addressGroup);
    mockLoadBalancer.setAddressAcceptanceStatus(Status.UNAVAILABLE);
      final ServiceConfigParser serviceConfigParser;
    channelBuilder.channelz = channelz;

      }
    int numExpectedTasks = 0;
        new FakeNameResolverFactory.Builder(expectedUri)
    assertThat(channel.getState(false)).isEqualTo(ConnectivityState.CONNECTING);
    nameResolverFactory.nextRawServiceConfig.set(null);

    assertThat(channel.getState(false)).isNotEqualTo(ConnectivityState.TRANSIENT_FAILURE);
  private FakeClock.ScheduledTask getNameResolverRefresh() {



          resolved();

    }

    assertThat(channel.getState(false)).isNotEqualTo(ConnectivityState.TRANSIENT_FAILURE);
    createChannel();
    assertThat(resolvedAddresses.getAddresses()).containsExactly(addressGroup);

    }

    assertThat(resolvedAddresses.getAddresses()).containsExactly(addressGroup);

    createChannel();
      }
        parseJson("{\"loadBalancingConfig\": [{\"mock_lb\": {\"check\": \"foo\"}}]}");
  private final AtomicReference<Status> nextLbPolicyConfigError = new AtomicReference<>();
        List<EquivalentAddressGroup> servers,
            channelBuilder,
    verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
  @Mock
  public void validConfig_lbDoesNotNeedAddress() throws Exception {
  private final LoadBalancerProvider mockLoadBalancerProvider =
    final AtomicReference<Map<String, ?>> nextRawServiceConfig = new AtomicReference<>();
            .setServers(ImmutableList.of(addressGroup))
    ResolvedAddresses newResolvedAddress = resultCaptor.getValue();

    void allResolved() {

import static org.junit.Assert.assertEquals;

        .thenReturn(timer.getScheduledExecutorService());
        @Override
        this.listener = listener;
    ArgumentCaptor<ResolvedAddresses> resultCaptor =
    assertThat(channel.getConfigSelector()).isSameInstanceAs(configSelector);
            .setServers(ImmutableList.of(addressGroup))
    return (Map<String, Object>) JsonParser.parse(json);
  @Test
package io.grpc.internal;
    createChannel();
          return command.toString().contains(
    createChannel();

      return addressAcceptanceStatus;
            .setServers(ImmutableList.of(addressGroup))
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);

      }
            balancerRpcExecutorPool,
        Attributes.newBuilder()
  private static final class FakeNameResolverFactory extends NameResolver.Factory {
    ResolvedAddresses resolvedAddresses = resultCaptor.getValue();
        return expectedUri.getAuthority();
        ArgumentCaptor.forClass(ResolvedAddresses.class);
    nameResolverFactory.nextRawServiceConfig.set(rawServiceConfig);
    assertThat(channel.getState(true)).isEqualTo(ConnectivityState.TRANSIENT_FAILURE);
  private Executor blockingExecutor;
    }

    nameResolverFactory.nextRawServiceConfig.set(rawServiceConfig);
        new FakeNameResolverFactory.Builder(expectedUri)
    ResolvedAddresses resolvedAddresses = resultCaptor.getValue();
        new UnsupportedClientTransportFactoryBuilder(), new FixedPortProvider(DEFAULT_PORT));
  }
    verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
import static org.mockito.Mockito.verify;
    assertThat(channel.getState(true)).isEqualTo(ConnectivityState.TRANSIENT_FAILURE);
        resolver.resolved();

        public LoadBalancer newLoadBalancer(final Helper helper) {
    Map<String, Object> rawServiceConfig =
        this.servers = servers;
        int multiplier = 1;
  private static final int DEFAULT_PORT = 447;
  }
      }

import io.grpc.InternalChannelz;
        }



    @Override
    assertThat(resolvedAddresses.getAddresses()).containsExactly(addressGroup);
    }
    Map<String, Object> defaultServiceConfig =

        }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    Map<String, Object> rawServiceConfig =


import org.mockito.junit.MockitoRule;
        parseJson("{\"loadBalancingConfig\": [{\"mock_lb\": {\"check\": \"12\"}}]}");
    public BackoffPolicy get() {
    @Override
  }
    public String getDefaultScheme() {

    }
  public void allPendingTasksAreRun() throws Exception {
        }
    channelBuilder.nameResolverFactory(nameResolverFactory);
    @Nullable
    assertThat(resolvedAddresses.getLoadBalancingPolicyConfig()).isEqualTo("foo");

    when(mockTransportFactory.getScheduledExecutorService())
    public void shutdown() {}
  private final FakeClock timer = new FakeClock();
  }
    @Override
  public void noConfig_noDefaultConfig() {



        channel.exitIdleMode();
 * Copyright 2019 The gRPC Authors
    }
      };
      this.resolvedAtStart = resolvedAtStart;
  private ManagedChannelImplBuilder channelBuilder;
 * Licensed under the Apache License, Version 2.0 (the "License");
import org.junit.Test;
    createChannel();
        .defaultLoadBalancingPolicy(MOCK_POLICY_NAME)
    // would ignore any time-sensitive tasks, e.g., back-off and the idle timer.

import io.grpc.internal.ManagedChannelImplBuilder.UnsupportedClientTransportFactoryBuilder;
import org.junit.Rule;

    Map<String, Object> rawServiceConfig =
        parseJson("{\"loadBalancingConfig\": [{\"mock_lb\": {\"check\": \"1st raw config\"}}]}");

// TODO(creamsoup) remove backward compatible check when fully migrated
    verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
  @Test
import static org.mockito.Mockito.when;
import org.junit.After;
    nameResolverFactory.nextRawServiceConfig.set(null);
        new FakeNameResolverFactory.Builder(expectedUri)
    assertThat(statusCaptor.getValue()).isEqualTo(error);
      mock(FakeLoadBalancer.class, delegatesTo(new FakeLoadBalancer()));


      @Override public void refresh() {

 *
      FakeNameResolver resolver = new FakeNameResolver(args.getServiceConfigParser());
    nameResolverFactory.nextRawServiceConfig.set(rawServiceConfig);
            wrap(expectedUri),
    verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));

      helper.updateBalancingState(ConnectivityState.TRANSIENT_FAILURE,
    nameResolverFactory.allResolved();
    // any time-related behavior in this test suite, we only care the tasks that are due. This
    public NameResolver newNameResolver(final URI targetUri, NameResolver.Args args) {
  }
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    // should use previous service config because new resolution result is no config.
      assertEquals(DEFAULT_PORT, args.getDefaultPort());
        URI expectedUri,
      }
        parseJson("{\"loadBalancingConfig\": [{\"mock_lb\": {\"check\": \"foo\"}}]}");

  }
        channelBuilder.nameResolverRegistry.getProviderForScheme(expectedUri.getScheme());
        .nameResolverFactory(new FakeNameResolverFactory.Builder(expectedUri).build())
    channelBuilder.nameResolverFactory(nameResolverFactory);
  private ObjectPool<Executor> executorPool;
    public void setHelper(Helper helper) {
      }
    LoadBalancerRegistry.getDefaultRegistry().deregister(mockLoadBalancerProvider);
    assertThat(resolvedAddresses.getLoadBalancingPolicyConfig()).isEqualTo("12");
 * Unless required by applicable law or agreed to in writing, software
    Map<String, Object> rawServiceConfig =
    verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
      FakeNameResolver(ServiceConfigParser serviceConfigParser) {
    }
            .setServers(new ArrayList<>(ImmutableList.of(addressGroup)))
      FakeNameResolverFactory build() {
    nextLbPolicyConfigError.set(error);
            .build();
import java.util.concurrent.TimeUnit;
        parseJson("{\"loadBalancingConfig\": [{\"mock_lb\": {\"no_check\": \"foo\"}}]}"));
        ArgumentCaptor.forClass(ResolvedAddresses.class);
  }

  @Test
  private static Map<String, Object> parseJson(String json) throws Exception {
    final ArrayList<FakeNameResolver> resolvers = new ArrayList<>();
    }
    verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
    channelBuilder.defaultServiceConfig(defaultServiceConfig);

            Arrays.asList(interceptors),
 *     http://www.apache.org/licenses/LICENSE-2.0
    public void handleNameResolutionError(final Status error) {
      void resolved() {
            .build());
    public void setAddressAcceptanceStatus(Status addressAcceptanceStatus) {
    }
  @Test
    assertThat(newResolvedAddress.getLoadBalancingPolicyConfig()).isEqualTo("mate");

  }
import static org.mockito.AdditionalAnswers.delegatesTo;
    private Status addressAcceptanceStatus = Status.OK;
        .userAgent(USER_AGENT)

    ArgumentCaptor<ResolvedAddresses> resultCaptor =
    FakeNameResolverFactory nameResolverFactory =
import java.util.concurrent.Executor;
            nameResolverProvider,
            .build());

      @Override public String getServiceAuthority() {
        new FakeNameResolverFactory.Builder(expectedUri)
        ArgumentCaptor.forClass(ResolvedAddresses.class);
    reset(mockLoadBalancer);

    channelBuilder.nameResolverFactory(nameResolverFactory);
    ResolvedAddresses newResolvedAddress = resultCaptor.getValue();
      numExpectedTasks += 1;
 *
    assertThat(newResolvedAddress.getAttributes().get(InternalConfigSelector.KEY))

    // The "never" verifications in the tests only hold up if all due tasks are done.
  public void invalidConfig_noDefaultConfig() throws Exception {
    channelBuilder
            public PickResult pickSubchannel(PickSubchannelArgs args) {
          }
 * See the License for the specific language governing permissions and
        public boolean isAvailable() {
  public void setUp() throws Exception {
       timer.getPendingTasks(NAME_RESOLVER_REFRESH_TASK_FILTER), null);

    verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
    ResolvedAddresses resolvedAddresses = resultCaptor.getValue();
      return new BackoffPolicy() {

    FakeNameResolverFactory nameResolverFactory =
    channelBuilder.nameResolverFactory(nameResolverFactory);
    nameResolverFactory.allResolved();
            .set(InternalConfigSelector.KEY, configSelector)

  private URI expectedUri;
    verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
    ResolvedAddresses resolvedAddresses = resultCaptor.getValue();
    @Override
import io.grpc.LoadBalancerProvider;
    // As for timer, although there may be scheduled tasks in a future time, since we don't test
    verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
    Map<String, Object> rawServiceConfig =
import io.grpc.LoadBalancer.Helper;

    ArgumentCaptor<ResolvedAddresses> resultCaptor =

    assertThat(resolvedAddresses.getLoadBalancingPolicyConfig()).isEqualTo("foo");
            ResolutionResult.newBuilder().setAddresses(servers).setAttributes(nextAttributes.get());
    verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
@SuppressWarnings("deprecation")

import static org.mockito.Mockito.never;
    ArgumentCaptor<ResolvedAddresses> resultCaptor =
    createChannel();
import io.grpc.NameResolverProvider;
    assertThat(channel.getState(false)).isNotEqualTo(ConnectivityState.TRANSIENT_FAILURE);
  public void emptyAddresses_validConfig_firstResolution_lbNeedsAddress() throws Exception {
@RunWith(JUnit4.class)
  private final SocketAddress socketAddress =
  private static final String TARGET = "fake://" + SERVICE_NAME;

  public void emptyAddresses_validConfig_lbDoesNotNeedAddress() throws Exception {
    when(mockTransportFactory.getSupportedSocketAddressTypes()).thenReturn(Collections.singleton(
    channelBuilder.defaultServiceConfig(defaultServiceConfig);

    // A resolution retry has been scheduled

        new ManagedChannelImpl(


          new SubchannelPicker() {

    ArgumentCaptor<ResolvedAddresses> resultCaptor =
    assertThat(channel.getConfigSelector()).isSameInstanceAs(configSelector);

  }
        if (rawServiceConfig != null) {
      this.helper = helper;
import java.util.Map;
    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    ArgumentCaptor<ResolvedAddresses> resultCaptor =
      }
    ResolvedAddresses resolvedAddresses = resultCaptor.getValue();

        new FakeNameResolverFactory.Builder(expectedUri)
            .build();
    verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
            .build();
      };
        ArgumentCaptor.forClass(ResolvedAddresses.class);
      return resolver;
        return this;
  }
            .setServers(Collections.emptyList())
            .setServers(Collections.emptyList())
        @Override
  }
  @Test
import io.grpc.InternalConfigSelector;
      new FakeClock.TaskFilter() {
        }
    }
  private void createChannel(ClientInterceptor... interceptors) {
    assertThat(resolvedAddresses.getLoadBalancingPolicyConfig()).isEqualTo("val");
  public void invalidConfig_withDefaultConfig() throws Exception {
/*
  public void noConfig_usingDefaultConfig() throws Exception {
  @Test
            .build();
    nextLbPolicyConfigError.set(Status.UNKNOWN);
    final AtomicReference<Attributes> nextAttributes = new AtomicReference<>(Attributes.EMPTY);
  }
