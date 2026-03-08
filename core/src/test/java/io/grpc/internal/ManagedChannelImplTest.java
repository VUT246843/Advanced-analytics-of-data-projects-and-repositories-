    ti2.listener.transportReady();
  public void badServiceConfigIsRecoverable() throws Exception {
        new FakeNameResolverFactory.Builder(expectedUri).setServers(servers).build();

    verify(transportInfo.transport).newStream(
      Map<String, Object> defaultServiceConfig =


  @Mock
      channel.shutdown();
        ArgumentMatchers.<ClientStreamTracer[]>any());
        mychannel.newCall(TestMethodDescriptors.voidMethod(), CallOptions.DEFAULT);
  @Test
        InetSocketAddress.class));
  public void callsAndShutdown() {
    // Make the transport available
    List<String> requiredLabelValues = ImmutableList.of("testMethod");
        }
    }
                      + "\"methodConfig\":[{"
  /**
    Metadata headers = new Metadata();

    assertThat(headers.getAll(metadataKey))
    };
    createChannel();
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    timer.forwardNanos(1234);
  @Test
    requestConnection = false;
    // Call listener callbacks are also run in the call executor
        ArgumentMatchers.<ClientStreamTracer[]>any());
    executor.runDueTasks();
            .setServers(ImmutableList.of(addressGroup)).build();
            .setSeverity(ChannelTrace.Event.Severity.CT_INFO)
    verifyNoMoreInteractions(balancerRpcExecutorPool);
  @Mock
    helper.getSynchronizationContext().execute(
        method, CallOptions.DEFAULT.withStreamTracerFactory(tracerFactory));
    Metadata trailers = new Metadata();
    } finally {
import static org.mockito.Mockito.never;
    assertEquals(CONNECTING, getStats(subchannel).state);
    channel.syncContext.execute(() ->
    call2.start(mockCallListener2, new Metadata());
    verifyNoMoreInteractions(mockLoadBalancer);
        eq(optionalLabelValues));
  private static Subchannel createSubchannelSafely(

    // applyRequestMetadata() is called after the transport becomes ready.


 * Unless required by applicable law or agreed to in writing, software
        .setNameResolverArg(TEST_RESOLVER_CUSTOM_ARG_KEY, "test-value");
        getStats((AbstractSubchannel) subchannel).target);
    assertSame(READY, stateInfoCaptor.getAllValues().get(1).getState());

  }
        .nameResolverFactory(new FakeNameResolverFactory.Builder(expectedUri, oobUri).build());

        }
          .setFullMethodName("service/method")
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
                  @Override
    transportInfo.listener.transportTerminated();
        .offloadExecutor(offloadExecutor);

import io.grpc.ServerMethodDefinition;
    when(mockPicker2.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(
                .setServiceConfig(
      @Override
      assertEquals(numExpectedTasks, timer.numPendingTasks());
    MockClientTransportInfo transportInfo = transports.poll();
    ResolutionResult resolutionResult1 = ResolutionResult.newBuilder()
          .setAddresses(addressGroup)
    // No real stream was ever created
  }
      }
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
          @Override
      final Helper helper, final Subchannel subchannel) {
  @Test
        @Override public String toString() {
        public void shutdown() {}
    channelBuilder.maxTraceEvents(10);
    // No more callback should be delivered to LoadBalancer after it's shut down
    // channel stats bumped when the ClientCall.Listener is notified
    assertTrue(stateChanged.get());
                        ConfigOrError.fromError(
    verify(mockCallListener).onClose(same(pickError), any(Metadata.class));

      helper.createSubchannel(CreateSubchannelArgs.newBuilder()
    verify(mockStream).start(any(ClientStreamListener.class));
    ConnectionClientTransport mockTransport = transportInfo.transport;
          @Override
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))
    Subchannel subchannel =
    Metadata headers = new Metadata();
    requestConnectionSafely(helper, subchannel);
  public void subchannelStringableBeforeStart() {
    executor.runDueTasks();

    // simulating request connection and then transport ready after resolved address

    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
    helper = helperCaptor.getValue();
          @Override public void shutdown() {}
    Metadata headers = new Metadata();
  }
  }
    channelBuilder.nameResolverFactory(nameResolverFactory);
    createChannel();
    assertThat(((InternalSubchannel) sub1.getInternalSubchannel()).getAddressGroups())
    assertThat(timer.getPendingTasks()).isEmpty();
        new Runnable() {
    // Which failed to connect
    executor.runDueTasks();

      .setSynchronizationContext(
      createChannel();
    timer.forwardNanos(1234);
    // LoadBalancer receives all sorts of callbacks
    RuntimeException ex = new RuntimeException("simulated");
        .setDescription("Channel for 'fake://fake.example.com' created")
    assertEquals(TRANSIENT_FAILURE, channel.getState(true));
    // LoadBalancer receives all sorts of callbacks
    verify(mockStream).start(streamListenerCaptor.capture());
    // Channel stat bumped when ClientCall.start() called

    assertThat(args.getDefaultPort()).isEqualTo(DEFAULT_PORT);
    long idleTimeoutMillis = 2000L;
  @Test
      @Override

    executor.runDueTasks();
  @Test
    assertThat(transports).hasSize(2);
                      + "\"name\":[{\"service\":\"SimpleService1\"}],"
    // in hedging delay backoff
        new FakeNameResolverFactory.Builder(expectedUri).setResolvedAtStart(false).build());
    helper = helperCaptor.getValue();
      @Override
                      + "\"retryThrottling\":{\"maxTokens\": 1, \"tokenRatio\": 1},"
    final ClientStreamTracer tracer2 = new ClientStreamTracer() {};
    channelBuilder.nameResolverFactory(

  }
    ClientStream mockStream2 = mock(ClientStream.class);
    verify(mockPicker).pickSubchannel(any(PickSubchannelArgs.class));
    assertEquals(0, readyCallbackCalled.get());
  public void updateBalancingState_withWrappedSubchannel() {
    channel.shutdownNow();
      @Override
    }
    transportInfo2.listener.transportReady();

    final class FakeNameResolver extends NameResolver {
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(

    verify(balancerRpcExecutorPool).getObject();
            ArgumentMatchers.<ClientStreamTracer[]>any()))
import io.grpc.StringMarshaller;
      ses.shutdownNow();
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
      @Override public String getDefaultScheme() {
      nameResolverFactory.nextConfigOrError.set(null);
  @Test

  private static void refreshNameResolutionSafely(final Helper helper) {

    URI targetUri = new URI("defaultscheme", "", "/foo.googleapis.com:8080", null);
  @Test
    requestConnectionSafely(helper, subchannel);
      Map<String, Object> rawServiceConfig = Collections.emptyMap();
  }
    ManagedChannelServiceConfig mcsc1 = createManagedChannelServiceConfig(
  }
            same(method), any(Metadata.class), any(CallOptions.class),
              .setAddressesOrError(
            ArgumentMatchers.<ClientStreamTracer[]>any()))
        atomic.set(1);
          }
  public void pickerReturnsStreamTracer_noDelay() {
    final List<EquivalentAddressGroup> servers;
    createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    FakeNameResolverFactory nameResolverFactory =
import org.junit.Rule;
    createChannel();
    ClientStreamTracer.Factory factory1 = new ClientStreamTracer.Factory() {
        parseConfig("{\"methodConfig\":[{"
        null);
    // Verify that resolving oob channel with oob channel creds provides call creds
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
import com.google.common.util.concurrent.MoreExecutors;
    // No task is scheduled to enter idle mode
        createManagedChannelServiceConfig(rawServiceConfig, null);
    subtestPanic(IDLE);
  @Test
    verifyNoMoreInteractions(mockLoadBalancer);
    prevSize = getStats(channel).channelTrace.events.size();
        new FakeNameResolverFactory.Builder(expectedUri).setResolvedAtStart(false).build());
    servers.add(new EquivalentAddressGroup(socketAddress));
    long idleTimeoutMillis = 2000L;
  }
    } catch (IllegalArgumentException e) {
            .setDescription("timer.forwardNanos(1234);")
          }
    Subchannel subchannel1 =
import com.google.common.collect.ImmutableList;
import io.grpc.ConnectivityState;
    createChannel();
    // Subchannel must be READY when creating the RPC.
  private ManagedChannelImpl channel;
    // Start a wait-for-ready call
      verify(mockTransport, never()).shutdownNow(any(Status.class));

    verify(executorPool, never()).returnObject(any());
    MockClientTransportInfo transportInfo = transports.poll();
    assertSame(CONNECTING, stateInfoCaptor.getValue().getState());
import static org.mockito.ArgumentMatchers.same;
          new FakeNameResolverFactory.Builder(expectedUri)
                      + "\"waitForReady\":true"
    ClientCall<String, Integer> call = channel.newCall(method, options);
    transportInfo.listener.transportReady();
            .setDescription("Service config changed")

    } else {
        same(method), same(headers), same(callOptions),
    // This call should be buffered, but will move the channel out of idle
        ArgumentMatchers.<ClientStreamTracer[]>any());
    customBuilder.executorPool = executorPool;
      }
    requestConnectionSafely(helper, sub2);
        PickResult.withSubchannel(subchannel, factory2));
    channelBuilder.nameResolverFactory(nameResolverFactory);
    createChannel();
            .setConfig(ManagedChannelServiceConfig.empty())
    panicExpected = true;
  public void stateIsIdleOnIdleTimeout() {

    executor.runDueTasks();
    ClientCall<Void, Void> call2 = mychannel.newCall(

  private final EquivalentAddressGroup addressGroup = new EquivalentAddressGroup(socketAddress);

    FakeNameResolverFactory.FakeNameResolver resolver = nameResolverFactory.resolvers.remove(0);
  @Test
  @Test
  private ArgumentCaptor<ClientStreamListener> streamListenerCaptor =
      verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
                    .setServiceConfig(
    assertEquals(IDLE, getStats(subchannel).state);
    ResolutionResult resolutionResult3 = ResolutionResult.newBuilder()
    timer.forwardNanos(1);
  private ClientTransportFactory mockTransportFactory;

    ConfigOrError coe = parser.parseServiceConfig(ImmutableMap.<String, Object>of());
    transportInfo.listener.transportShutdown(Status.INTERNAL,
import io.grpc.testing.TestMethodDescriptors;

        channelz.getRootChannel(subchannel.getInstrumentedInternalSubchannel().getLogId().getId()));
      Assert.fail();
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
import org.mockito.InOrder;
      ManagedChannelServiceConfig managedChannelServiceConfig =
        .thenReturn(mockStream2);
        @Override
            same(method), same(headers), any(CallOptions.class),
    final SocketAddress goodAddress = new SocketAddress() {
    channelsAndSubchannels_instrumented0(true);
            .setServers(Collections.singletonList(new EquivalentAddressGroup(socketAddress)))
    verify(creds, times(2)).applyRequestMetadata(infoCaptor.capture(),
                      .setAddressesOrError(StatusOr.fromStatus(error)).build()));
   */

    executor.runDueTasks();
    channel.syncContext.execute(
    // Delay the success of name resolution until allResolved() is called
            .build());
              .setServers(ImmutableList.of(addressGroup)).build();
    assertThat(timer.numPendingTasks()).isEqualTo(0);
    assertEquals(CONNECTING, channel.getState(false));
    updateBalancingStateSafely(helper, READY, mockPicker);
    // A misbehaving balancer that calls updateBalancingState() after it's shut down will not be

    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))
        new FakeNameResolverFactory.Builder(expectedUri)
import static org.junit.Assert.assertNotNull;

    CallOptions capturedCallOption = callOptionsCaptor.getValue();
    verify(mockStream).start(streamListenerCaptor.capture());
import java.util.Random;
    call.start(mockCallListener2, headers);
    ManagedChannelServiceConfig config =
      }

import io.grpc.internal.ManagedChannelServiceConfig.MethodInfo;
    timer.forwardNanos(1234);
    // newStream() is called after apply() is called

    channelBuilder.nameResolverFactory(nameResolverFactory);
    verify(mockCallListener).onClose(
        .setServiceConfig(ConfigOrError.fromConfig(mcsc1))
  }
            same(method), any(Metadata.class), any(CallOptions.class),

    shutdownSafely(helper, sub1);
    verify(mockTransport).newStream(
        ImmutableList.of("grpc.method"), Collections.emptyList(), false);
      Map<String, Object> defaultServiceConfig =
    ti1.listener.transportReady();
    channelBuilder.nameResolverFactory(nameResolverFactory);
        .build();
            same(goodAddress), any(ClientTransportOptions.class), any(ChannelLogger.class));
      // expected
    executor.runDueTasks();
      };
    channel.syncContext.execute(() ->
  @Test
    ClientCall<String, Integer> call = channel.newCall(method, callOptions);


        InetSocketAddress.class));
    ArgumentCaptor<CallOptions> callOptionsCaptor = ArgumentCaptor.forClass(CallOptions.class);
  }
          parseConfig("{\"methodConfig\":[{"
    Channel sChannel = subchannel.asChannel();
        new Runnable() {
    assertEquals(0, getStats(subchannel).callsStarted);
  public void channelStateWhenChannelShutdown() {
  @Test
        .setDescription("CONNECTING as requested")
      };
        new Runnable() {
        @Override
import io.grpc.LoadBalancer.SubchannelPicker;
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
      // Channel shutdownNow() all subchannels after shutting down LoadBalancer
            ArgumentMatchers.<ClientStreamTracer[]>any()))

        .thenReturn(PickResult.withSubchannel(subchannel1));
    assertEquals(CONNECTING, channel.getState(false));
        channel.isTerminated());

import io.grpc.CallCredentials.RequestInfo;
            .build();
import io.grpc.Channel;
  private ClientCall.Listener<Integer> mockCallListener;
  }
            new Runnable() {
    timer.forwardNanos(1234);
        new FakeNameResolverFactory.Builder(expectedUri).setResolvedAtStart(false).build());
    timer.forwardTime(ManagedChannelImpl.SUBCHANNEL_SHUTDOWN_DELAY_SECONDS, TimeUnit.SECONDS);
    assertThat(getStats(channel).channelTrace.events).hasSize(prevSize + 1);

        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);

    requestConnectionSafely(helper, subchannel2);
    timer.forwardTime(1234, TimeUnit.SECONDS);


          public LoadBalancer newLoadBalancer(Helper helper) {
                .build());

    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))

  private static void shutdownSafely(
    streamListenerCaptor.getValue().closed(
        resolver.listener.onResult2(
        .containsExactly(subchannel.getInstrumentedInternalSubchannel());

  }
    createChannel();
    // will be shutdown.
    assertEquals(0, executor.numPendingTasks());
    nsFactory.allResolved();
      FakeNameResolverFactory nameResolverFactory =
    verify(mockLoadBalancerProvider, times(2)).newLoadBalancer(helperCaptor.capture());
    verify(offloadExecutor, never()).execute(any(Runnable.class));
  }
    channel.shutdown();

    // CallOptions may contain StreamTracerFactory for census that is added by default.
  }
      @Override
    } finally {
    requestConnectionSafely(helper, subchannel);
        new FakeNameResolverFactory.Builder(expectedUri)
    ManagedChannel oob = helper.createOobChannel(
              @Override
      channelBuilder.defaultServiceConfig(defaultServiceConfig);
    subchannel =
    requestConnectionSafely(helper, subchannel2);
        Metadata.Key.of("token", Metadata.ASCII_STRING_MARSHALLER);
          @Override
          ArgumentCaptor.forClass(ResolvedAddresses.class);
  @Test

  private void configureBuilder(ManagedChannelImplBuilder channelBuilder) {
    // closing stream listener affects subchannel stats immediately
        channelBuilder.nameResolverRegistry.getProviderForScheme(expectedUri.getScheme());
    methodConfig.put("retryPolicy", retryPolicy);
      @Override public String getDefaultScheme() {
  public void getAuthorityAfterShutdown() throws Exception {
  }
    // This call will be buffered by the channel, thus involve delayed transport
        // noop
        same(method), any(Metadata.class), callOptionsCaptor.capture(),
import java.net.SocketAddress;
        ArgumentMatchers.<ClientStreamTracer[]>any());
import io.grpc.InternalInstrumented;
  }
    verify(mockTransport).newStream(
        .setServiceConfig(ConfigOrError.fromConfig(mcsc1))
        new FakeNameResolverFactory.Builder(expectedUri).setResolvedAtStart(false).build();
    verify(mockCallListener3).onClose(statusCaptor.capture(), any(Metadata.class));
import io.grpc.MethodDescriptor.MethodType;
    shutdownSafely(helper, subchannel);


    channelBuilder.executorPool = executorPool;
            channel.panic(panicReason);
                    .build()));
    when(mockTransport.newStream(
      @Override
    requestConnectionSafely(helper, subchannel);

    final RuntimeException panicReason = new RuntimeException("Simulated NR exception");
      fail("Should fail");

    assertEquals(0, getStats(channel).callsStarted);
    final LinkedList<Context> credsApplyContexts = new LinkedList<>();
import java.util.concurrent.atomic.AtomicLong;
  private ClientCall.Listener<Integer> mockCallListener2;
                Arrays.asList(new SocketAddress() {}, new SocketAddress() {}))))
      public String toString() {
  private static final String TARGET = "fake://" + SERVICE_NAME;
            channel.panic(panicReason);
    updateBalancingStateSafely(helper, READY, mockPicker);
      FakeNameResolver resolver;
    assertEquals(SecurityLevel.NONE, infoCaptor.getValue().getSecurityLevel());
            .setSeverity(ChannelTrace.Event.Severity.CT_INFO)
        new FakeCallCredentials(metadataKey, channelCredValue),
    if (shutdownNow) {
    // Establish a connection
        ArgumentMatchers.<ClientStreamTracer[]>any());
    expectedUri = new URI(TARGET);
import io.grpc.LoadBalancer.CreateSubchannelArgs;
      void resolved() {

    final class FakeNameResolverFactory2 extends NameResolver.Factory {
    assertThat(args.getServiceConfigParser()).isNotNull();
    assertEquals(READY, channel.getState(false));
  @Test
    }
    timer.forwardNanos(1234);
    call.start(mockCallListener, headers);
    // the transport states.
    createChannel();
            .setServers(Collections.singletonList(new EquivalentAddressGroup(socketAddress)))
    ClientStream mockStream = mock(ClientStream.class);
    inOrder.verify(subchannelStateListener).onSubchannelState(stateInfoCaptor.capture());
        any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
    createChannel();
        any(RequestInfo.class), any(Executor.class), any(CallCredentials.MetadataApplier.class));
    assertThat(headers.getAll(metadataKey))

        channel.shutdownNow();
      verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
        new ClientTransportFactoryBuilder() {
          @Override

  }
            .setServers(ImmutableList.of(addressGroup)).build();
import org.mockito.Mock;
        shutdownNow = true;
    }
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
    assertEquals(3, executor.runDueTasks());
          public void run() {
  public void channelsAndSubchannels_instrumented_state() throws Exception {

    verify(mockLoadBalancerProvider).newLoadBalancer(any(Helper.class));
    Metadata headers = new Metadata();
    ClientStreamTracer.Factory factory2 = new ClientStreamTracer.Factory() {
  @Test
    ScParser parser = new ScParser(
        .build());
    verify(mockLoadBalancer).acceptResolvedAddresses(resolvedAddressCaptor.capture());
    ClientStream mockStream = mock(ClientStream.class);

        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    requestConnectionSafely(helper, subchannel);
        // not random
    executor.runDueTasks();
  public void channelTracing_subchannelStateChangeEvent() throws Exception {
    assertThat(timer.getPendingTasks()).hasSize(1);

              public void run() {}
    assertEquals(CONNECTING, channel.getState(true));
    verify(mockTransport, atLeast(0)).getLogId();
        .thenReturn(PickResult.withSubchannel(wrappedSubchannel1));
    Subchannel sub1 =

  @Test
import static org.junit.Assert.fail;
    // Subchannel is still CONNECTING, but not READY yet
        new FakeNameResolverFactory.Builder(expectedUri)
  @Test
    verify(mockLoadBalancerProvider, times(2)).newLoadBalancer(helperCaptor.capture());
    verify(mockStream2).start(streamListenerCaptor.capture());
    verify(transportInfo.transport).newStream(
        maxHedgedAttemptsLimit,
    assertTrue(timer.getDueTasks() + " should be empty", timer.getDueTasks().isEmpty());
  }
      createChannel();
    } catch (IllegalStateException e) {

    executor.runDueTasks();
        .setDescription("Initial Name Resolution error, using default service config")
  private ObjectPool<Executor> balancerRpcExecutorPool;
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    MockClientTransportInfo transportInfo = transports.poll();
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
    channelBuilder = new ManagedChannelImplBuilder(TARGET,
            eq(clientTransportOptions),

      channelBuilder.enableRetry();
  private LoadBalancer mockLoadBalancer;
    int maxHedgedAttemptsLimit = 3;
    Subchannel subchannel =
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))
        Status.UNAVAILABLE, PROCESSED, new Metadata());
import static org.mockito.Mockito.verifyNoMoreInteractions;
    createChannel();
    channel.notifyWhenStateChanged(CONNECTING, onStateChanged);
      updateBalancingStateSafely(helper, initialState, mockPicker);
    Object fakeLbConfig = new Object();


import io.grpc.MetricInstrumentRegistry;
        .thenReturn(PickResult.withSubchannel(subchannel));
    } catch (ExecutionException e) {
    MockClientTransportInfo transportInfo1 = transports.poll();
    nameResolverFactory.allResolved();
        new FakeNameResolverFactory.Builder(expectedUri).build();
    factory.resolver.listener.onResult(
        .newClientTransport(
    verify(mockStream).start(streamListenerCaptor.capture());
    CallOptions callOptions = CallOptions.DEFAULT;
    FakeNameResolverFactory nameResolverFactory =

          }
    Throwable t = new Error("really poor config parser");
    assertEquals("testValue", testKey.get(newStreamContexts.poll()));
        TARGET, InsecureChannelCredentials.create(),
import io.grpc.MetricSink;
        createManagedChannelServiceConfig(rawServiceConfig, null);
    transportListener.transportTerminated();
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);

        .isEqualTo("resolver.override.authority");
    channel.awaitTermination(5, TimeUnit.SECONDS);
    ClientCall<String, Integer> call2 = channel.newCall(method, CallOptions.DEFAULT);
              }
        return tracer2;
      @Override
    ClientStream mockStream2 = mock(ClientStream.class);

                            Status.INTERNAL.withDescription("kaboom is invalid")))
            .setResolvedAtStart(false)
        maxRetryAttemptsLimit,

          return "addr2";
            ArgumentMatchers.<ClientStreamTracer[]>any()))

    SubchannelStateListener listener1 = mock(SubchannelStateListener.class);
        success ? Status.OK : Status.UNKNOWN, PROCESSED, new Metadata());
  private ArgumentCaptor<ConnectivityStateInfo> stateInfoCaptor;
  }
        @Override

    timer.forwardNanos(1234);
  private void createChannel(boolean nameResolutionExpectedToFail,
    verify(mockTransportFactory, never())
  public void getState_withRequestConnect() {

    methodConfig.put("name", Arrays.<Object>asList(name));
    channelBuilder.maxTraceEvents(10);
          @Override
      }
    ClientCall<String, Integer> call = channel.newCall(method, callOptions);
    requestConnectionSafely(helper, subchannel);
    createChannel();
      Map<String, Object> rawServiceConfig = new HashMap<>();
      channelBuilder.defaultServiceConfig(defaultServiceConfig);
        }
    // ... and a fail-fast call
    } else {
  @Test
    Subchannel subchannel =
    ResolutionResult resolutionResult2 = ResolutionResult.newBuilder()
    createChannel();
    // onStateChanged callback should run

    ConnectionClientTransport mockTransport = transportInfo.transport;
    assertEquals(CONNECTING, stateInfoCaptor.getValue().getState());
    ClientStream mockStream = mock(ClientStream.class);

    nameResolverFactory.nextAttributes.set(
  }
        .newClientTransport(
      }
    // As for timer, although there may be scheduled tasks in a future time, since we don't test
    // Simulate name resolution results
@SuppressWarnings({"deprecation"})
  public void shutdownWithNoNameResolution_newCallShouldFail() {

      this.error = error;
                .setAddressesOrError(StatusOr.fromStatus(resolutionError)).build()));
    assertThat(timer.numPendingTasks()).isEqualTo(1);
    static final class Builder {
      FakeNameResolverFactory nameResolverFactory =
import org.junit.Assert;
    Subchannel subchannel =
      @Override
    assertThat(args.getSynchronizationContext())
  private ManagedChannelImplBuilder channelBuilder;

        .defaultLoadBalancingPolicy(MOCK_POLICY_NAME)
    checkState(channel == null);
    verify(mockPicker).pickSubchannel(any(PickSubchannelArgs.class));
            ((ManagedChannelImpl.ExecutorHolder) executorArgumentCaptor.getValue()).getExecutor());
    final ClientStreamTracer tracer1 = new ClientStreamTracer() {};
    shutdownSafely(helper, subchannel);
            return true;
        ImmutableList.of("grpc.method"), Collections.emptyList(), false);
    Subchannel subchannel =
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
    List<String> optionalLabelValues = Collections.emptyList();
        Status.UNAVAILABLE, PROCESSED, new Metadata());
    subtestFailRpcFromBalancer(false, false, true);
  @Test
      when(picker2.pickSubchannel(eqPickSubchannelArgs(method, headers, CallOptions.DEFAULT)))
    when(mockPicker2.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(

    verify(mockLoadBalancer, never()).shutdown();
            resultCapture.set(s);
        this.listener = listener;
  @Test
    ClientStreamTracer.Factory tracerFactory = new ClientStreamTracer.Factory() {
    channel.notifyWhenStateChanged(CONNECTING, onStateChanged);
      channelBuilder.defaultServiceConfig(defaultServiceConfig);
  @Test
    // applyRequestMetadata(), which happens after we detach the context from the thread.

    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))
        new AutoConfiguredLoadBalancerFactory("pick_first");
    retryPolicy.put("initialBackoff", "10s");
    }
      @Override
    channelBuilder.nameResolverFactory(nameResolverFactory);
  private static void updateBalancingStateSafely(
            + "\"waitForReady\":true}]}");
    if (shouldFail) {
  public void failFastRpcFailFromErrorFromBalancer() {
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);

 * Licensed under the Apache License, Version 2.0 (the "License");
        createSubchannelSafely(helper2, addressGroup, Attributes.EMPTY, subchannelStateListener);
  @Test

      }
    Helper helper2 = helperCaptor.getValue();
    int maxHedgedAttemptsLimit = 3;
    verify(mockLoadBalancerProvider, times(2)).newLoadBalancer(helperCaptor.capture());

    // ok the service config is bad, let's fix it.
    Subchannel sub2 =
import io.grpc.ManagedChannel;
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, stateListener1);
        new FakeNameResolverFactory.Builder(expectedUri)
    nameResolverFactory.nextConfigOrError.set(

  }
      timer.forwardNanos(TimeUnit.MILLISECONDS.toNanos(idleTimeoutMillis));
import java.util.concurrent.ScheduledExecutorService;
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
    // The channel will starts with the first address (badAddress)
            .setInterceptor(
    assertThat(args.getProxyDetector()).isSameInstanceAs(neverProxy);
      @Override
      ManagedChannelServiceConfig managedChannelServiceConfig =
          ArgumentMatchers.<ClientStreamTracer[]>any());
        .newClientTransport(
import io.grpc.Metadata;
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);

    ClientCall<String, Integer> call3 = channel.newCall(method, CallOptions.DEFAULT);
          }
        });
        ArgumentMatchers.<ClientStreamTracer[]>any()))
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    assertEquals(READY, channel.getState(false));
        Status.OK);
    verifyNoMoreInteractions(mockTransport);
          return mock(ClientStream.class);
    // ... while the wait-for-ready call stays
    Metadata headers = new Metadata();
    };
      // call should have been aborted by delayed transport
import java.util.Collections;
    channel.shutdownNow().awaitTermination(1, TimeUnit.SECONDS);

    channelBuilder.maxTraceEvents(10);
      }
      public Channel wrapChannel(Channel channel) {
        tracersCaptor.capture());
    // First RPC, will be pending

    subchannel =
    verifyCallListenerClosed(mockCallListener2, Status.Code.INTERNAL, panicReason);
        .build();
    channel.shutdown();
    call.start(mockCallListener, headers);
      assertThat(nameResolverFactory.resolvers).hasSize(1);
        parseConfig("{\"methodConfig\":[{"
        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
  }
    assertThat(tracersCaptor.getValue()).isEqualTo(new ClientStreamTracer[] {tracer1, tracer2});
    assertEquals(CONNECTING, channel.getState(false));


    verify(mockLoadBalancerProvider, never()).newLoadBalancer(any(Helper.class));

    verify(mockLoadBalancerProvider).newLoadBalancer(any(Helper.class));
    ClientCall<String, Integer> call = channel.newCall(method, callOptions);
  @Captor
        .thenReturn(PickResult.withSubchannel(subchannel2));
            .setDescription("Service config changed")
  public void enableServiceConfigLookUp_resolverReturnsNoConfig_noDefaultConfig() {
import static io.grpc.ConnectivityState.READY;

import java.io.IOException;

    verify(mockTransport).newStream(
    // LoadBalancer should shutdown the subchannel

    // Delayed transport uses the app executor to create real streams.
        ArgumentCaptor.forClass(ClientTransportOptions.class);
        .execute(
    assertEquals(code, rpcStatus.getCode());
    assertTrue(nameResolverFactory.resolvers.get(0).shutdown);
          ConfigOrError.fromConfig(managedChannelServiceConfig));
    oob = helper.createResolvingOobChannelBuilder("oobauthority")
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
    PolicySelection lbConfigs =
  }
    String oobChannelCredValue = "oob-channel-provided call cred";
    requestConnectionSafely(helper, subchannel);
      List<EquivalentAddressGroup> servers = ImmutableList.of();
    // ok the service config is bad, let's fix it.
            ArgumentMatchers.<ClientStreamTracer[]>any()))
    } catch (UnsupportedOperationException e) {
        stateChanged.set(true);
    // enterIdle() will shut down the name resolver and lb policy used to get a pick for the delayed
  private ClientCall.Listener<Integer> mockCallListener3;

    channel.shutdown();
  }
    Metadata headers = new Metadata();
        .newClientTransport(
  private CallCredentials creds;
    helper.getSynchronizationContext().execute(new Runnable() {
    verify(mockLoadBalancer).handleNameResolutionError(resolutionError);
      @Override
import static org.junit.Assert.assertSame;
        return new FakeNameResolverFactory(expectedUris, servers, resolvedAtStart, error);
  @Test
          .setAuthority(AUTHORITY)

    timer.forwardNanos(1234);
      verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
    timer.forwardTime(6, TimeUnit.SECONDS);

    // terminate subchannel
      Map<String, Object> rawServiceConfig =
          createManagedChannelServiceConfig(rawServiceConfig, null);
    updateBalancingStateSafely(helper, READY, mockPicker);
        maxHedgedAttemptsLimit,
        @Override public String toString() {
        new FakeNameResolverFactory.Builder(expectedUri).setServers(servers).build();

    subtestPanic(TRANSIENT_FAILURE);
            });
        .newClientTransport(
    createChannel();
    // Second call will not be on delayed transport
    assertThat(timer.getPendingTasks()).isEmpty();
      verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
      nameResolverFactory.nextAttributes.set(
    servers.add(new EquivalentAddressGroup(socketAddress));

  }
    channelBuilder.idleTimeout(idleTimeoutMillis, TimeUnit.MILLISECONDS);
        channelz.containsSubchannel(subchannel.getInstrumentedInternalSubchannel().getLogId()));
        channel.isTerminated());
  @SuppressWarnings("deprecation")
    createChannel();
    assertEquals(READY, getStats(subchannel).state);

      FakeNameResolver(Args args) {
    createChannel();

import org.mockito.ArgumentMatchers;
    ManagedChannelServiceConfig managedChannelServiceConfig =
    LongCounterMetricInstrument counter = metricInstrumentRegistry.registerLongCounter(
    helper = helperCaptor.getValue();

      ArgumentCaptor<ResolvedAddresses> resultCaptor =
      .setProxyDetector(mock(ProxyDetector.class))
    transports = TestUtils.captureTransports(mockTransportFactory);
          .containsExactly("serviceName", "service1");
          ArgumentCaptor.forClass(ResolvedAddresses.class);
    }
    } catch (ExecutionException e) {
        new FakeNameResolverFactory.Builder(expectedUri).setServers(servers).build();

    shutdownSafely(helper, subchannel);
    // Wait-for-ready RPC is not allowed
        "channel.isTerminated() is expected to be true but was false",
    // Check that "lastServiceConfig" variable has been set above: a config resolution with the same
      ClientInterceptor... interceptors) {

  @Test
    createChannel();
        InetSocketAddress.class));
    LoadBalancerRegistry.getDefaultRegistry().register(mockLoadBalancerProvider);
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    final Subchannel sub1 = createSubchannelSafely(helper, addressGroup, attrs1, listener1);

          public void run() {
    } else {
            same(goodAddress), any(ClientTransportOptions.class), any(ChannelLogger.class));

    transportInfo.listener.transportShutdown(Status.CANCELLED,
  public void metricRecorder_recordsToMetricSink() {
    timer.forwardNanos(1234);

  public void failFastRpcFailFromDropFromBalancer() {
    createChannel();
    createChannel();
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
  }
    FakeNameResolverFactory.FakeNameResolver nameResolver = nameResolverFactory.resolvers.get(0);
    verify(mockTransport).newStream(
  public void getState_loadBalancerSupportsChannelState() {

    call.start(mockCallListener, new Metadata());
      }

    call.start(mockCallListener, headers);
    shutdownSafely(helper, subchannel2);
                    ConfigOrError.fromError(
      verify(mockLoadBalancer).shutdown();
    verify(mockLoadBalancerProvider).newLoadBalancer(any(Helper.class));

    verify(mockCallListener2).onClose(statusCaptor.capture(), any(Metadata.class));
      }
    MethodInfo methodConfig = config.getMethodConfig(method);
    int prevSize = getStats(channel).channelTrace.events.size();
        InetSocketAddress.class));
    verify(mockLoadBalancerProvider).newLoadBalancer(any(Helper.class));
    verifyNoMoreInteractions(mockLoadBalancer);
    verify(mockLoadBalancerProvider, times(2)).newLoadBalancer(helperCaptor.capture());
    createChannel();
          .build();
    executor.runDueTasks();
    assertNull(testKey.get());
        retryEnabled,
      assertThat(resultCaptor.getValue().getAddresses()).containsExactly(addressGroup);
    // The "never" verifications in the tests only hold up if all due tasks are done.
        new FakeNameResolverFactory.Builder(expectedUri)
import io.grpc.LoadBalancer.SubchannelStateListener;
    final AtomicReference<ConfigOrError> nextConfigOrError = new AtomicReference<>();
    return instrumented.getStats().get();
  private static Map<String, Object> parseConfig(String json) throws Exception {
    Status pickError = Status.UNAVAILABLE.withDescription("pick result error");
    ManagedChannelImplBuilder customBuilder = new ManagedChannelImplBuilder(TARGET,
          }
  private static final String AUTHORITY = SERVICE_NAME;
        PickResult.withSubchannel(subchannel));
    createChannel(false, interceptors);
import io.grpc.NameResolver.ResolutionResult;
      LoadBalancerRegistry.getDefaultRegistry().deregister(mockLoadBalancerProvider);
  public void oobChannelWithOobChannelCredsHasChannelCallCredentials() {
  private void createChannel(ClientInterceptor... interceptors) {
    nameResolverFactory.allResolved();
            .build());
        .setTimestampNanos(timer.getTicker().read())
        tracersCaptor.capture());
      channelBuilder.nameResolverFactory(nameResolverFactory);

    CallOptions callOptions = CallOptions.DEFAULT.withStreamTracerFactory(factory1);

    assertThat(coe.getError().getCause()).isSameInstanceAs(t);
        .thenReturn(mockStream);

    }
          .setUserAgent(USER_AGENT);
    headers = new Metadata();

                Arrays.asList(new SocketAddress() {}, new SocketAddress() {}))))
    FakeNameResolverFactory2 factory = new FakeNameResolverFactory2();
    updateBalancingStateSafely(helper, TRANSIENT_FAILURE, mockPicker);
        return tracer;
        PickResult.withSubchannel(subchannel));

          return null;
    resolver.resolved();
            same(method), same(headers), any(CallOptions.class),
    boolean retryEnabled = false;
    FakeNameResolverFactory nameResolverFactory =
            isA(TransportLogger.class));
    } finally {
    assertNotNull(channel.newCall(method, CallOptions.DEFAULT));
  public void disableServiceConfigLookUp_noDefaultConfig() throws Exception {
  }

        return tracer1;
                .setAddresses(addressGroup)
          @Override
    MockClientTransportInfo transportInfo = transports.poll();
    requestConnectionSafely(helper, subchannel);

    assertThat(coe.getError().getCode()).isEqualTo(Code.INTERNAL);
    verify(mockTransportFactory, times(0))
                .build());
        new FakeBackoffPolicyProvider(),
    } else {
    assertThat(getStats(channel).channelTrace.events).hasSize(prevSize + 1);
          // getAddresses() must be called from sync context
    oob.shutdownNow();
    FakeNameResolverFactory.FakeNameResolver resolver = nameResolverFactory.resolvers.get(0);
    };
  @Test
    channel.shutdown();
  @After
  private static final long RECONNECT_BACKOFF_INTERVAL_NANOS = 10;
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    }
    createChannel();
  private static final String USER_AGENT = "userAgent";
  @Test


          channel.exitIdleMode();
        .setResolvedAtStart(false).build();
        public String getDefaultScheme() {
    }
        balancerRpcExecutorPool, timer.getStopwatchSupplier(), Arrays.asList(interceptors),
    mychannel.shutdownNow();

    assertThat(getStats(channel).subchannels)
              + "\"waitForReady\":true}]}");
        syncContext = args.getSynchronizationContext();
      @Override public void start(Listener2 listener) {
    ConfigOrError coe =
          public void run() {
              .set(InternalConfigSelector.KEY, mock(InternalConfigSelector.class))
        TimeUnit.SECONDS.toNanos(ManagedChannelImpl.SUBCHANNEL_SHUTDOWN_DELAY_SECONDS));
        @Override
    call = oob.newCall(method, callOptions);
  private static final ClientTransportOptions clientTransportOptions =

        ArgumentMatchers.<ClientStreamTracer[]>any());
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
        same(method), same(headers), any(CallOptions.class),
  @Test
            any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
    ClientCall<String, Integer> call = channel.newCall(method, callOptions);
    // trigger retry
    when(mockTransport.newStream(
    assertThat(resolvedAddresses.getAddresses()).isEqualTo(nameResolverFactory.servers);
      @Nullable
    assertSame(offloadExecutor,
        @Override

import io.grpc.internal.ClientTransportFactory.ClientTransportOptions;
      verify(mockCallListener).onClose(same(ManagedChannelImpl.SHUTDOWN_NOW_STATUS),

    assertTrue(channel.isShutdown());
    ClientCall<String, Integer> call =
    ScParser parser = new ScParser(
  @Test

  @Test
      @Override
      rawServiceConfig =
    assertThat(getStats(channel).channelTrace.events.get(size - 1))
      verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
      }
    channel.shutdown();

        .setServiceConfig(ConfigOrError.fromConfig(mcsc1))
    channel.syncContext.execute(() ->
              Arrays.asList(new SocketAddress() {}, new SocketAddress() {}))))
    // Make channel panic!
  @Test
      // LoadBalancer and NameResolver are still running.
    assertEquals(1, balancerRpcExecutor.runDueTasks());
import static org.mockito.ArgumentMatchers.any;
      @Override public void refresh() {

        .thenReturn(PickResult.withSubchannel(subchannel));
        .thenReturn(PickResult.withError(server2Error));

  public void channelTracing_serviceConfigChange() throws Exception {
    timer.forwardNanos(1234);
            .build();
    ManagedChannel mychannel = customBuilder.nameResolverFactory(factory).build();

        new FakeNameResolverFactory.Builder(expectedUri)
  private static final class FakeBackoffPolicyProvider implements BackoffPolicy.Provider {
        ArgumentMatchers.<ClientStreamTracer[]>any());
    ManagedClientTransport.Listener transportListener = transportInfo.listener;
        throw panicReason;
    headers = new Metadata();
    transportInfo1.listener.transportReady();
        @Override public String toString() {
            .build());
        if (resolvedAtStart) {
    // simulating request connection and then transport ready after resolved address
    Status rpcStatus = captor.getValue();

    ClientStream mockStream2 = mock(ClientStream.class);
    } else {
    timer.forwardNanos(
    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);
        .nameResolverFactory(
      InternalInstrumented<ChannelStats> instrumented) throws Exception {
    assertEquals(CONNECTING, channel.getState(false));
  }
        ArgumentMatchers.<ClientStreamTracer[]>any());
                // An interceptor that mutates CallOptions based on headers value.
  private boolean panicExpected;
    resolver.resolved();
    // This call will be buffered in delayedTransport
import io.grpc.StatusOr;
    assertFalse(channel.isTerminated());
  public void setUp() throws Exception {
  }
    transportInfo.listener.transportTerminated(); // simulating transport terminated
        return this;

  @Test

  public void validAuthorityTarget_overrideAuthority() throws Exception {
        .thenReturn(PickResult.withNoResult());
    return resultCapture.get();
    FakeNameResolverFactory nameResolverFactory =
    // in backoff
    try {
  }

    FakeClock callExecutor = new FakeClock();

    // A typical LoadBalancer will call this once the subchannel becomes READY
        same(method), same(headers), same(CallOptions.DEFAULT),

    verify(mockTransportFactory)
 * limitations under the License.
    try {
    MockClientTransportInfo ti1 = transports.poll();
    channelBuilder.addMetricSink(mockSink1);
    } finally {


        .thenReturn(mockStream);
    boolean retryEnabled = false;
    try {
            .setResolvedAtStart(false)
            .setServers(Collections.singletonList(new EquivalentAddressGroup(socketAddress)))
      ManagedChannelServiceConfig managedChannelServiceConfig =
    createChannel();
    int initialRefreshCount = resolver.refreshCalled;
            new EquivalentAddressGroup(
  }
    // state change from CONNECTING to IDLE
    assertTrue(

            resultCapture.set(s);
    ClientStream mockStream = mock(ClientStream.class);
  }

        .setAddresses(Collections.singletonList(
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    verify(mockTransport).start(any(ManagedClientTransport.Listener.class));
        InsecureChannelCredentials.create(),
      FakeNameResolverFactory.Builder setError(Status error) {
    createChannel();
    channelBuilder.defaultServiceConfig(defaultServiceConfig);
    shutdownSafely(helper, subchannel1);
      channelBuilder.defaultServiceConfig(defaultServiceConfig);
    call.start(mockCallListener, new Metadata());
        maxHedgedAttemptsLimit,
            });
    ClientTransport mockTransport = transportInfo.transport;
    when(balancerRpcExecutorPool.getObject())
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
      FakeNameResolverFactory.Builder setResolvedAtStart(boolean resolvedAtStart) {
      }

    updateBalancingStateSafely(helper, SHUTDOWN, mockPicker);
    assertThat(Iterables.filter(
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
      }
            .setServers(ImmutableList.of(addressGroup)).build();

  @Test

    timer.forwardNanos(1234);
    timer.forwardNanos(1234);
            .build());

      }
    retryPolicy.put("maxAttempts", 3D);

    streamListenerCaptor.getValue().closed(
  }
            same(addr1), any(ClientTransportOptions.class), any(ChannelLogger.class));

    } else {

        .build();
        createManagedChannelServiceConfig(rawServiceConfig, lbConfigs);


    updateBalancingStateSafely(helper, READY, mockPicker);
    verify(transportInfo.transport).newStream(
    call.start(mockCallListener, new Metadata());
    boolean retryEnabled = false;
        wrap(targetUri), null, nameResolverProvider, NAMERESOLVER_ARGS);
import io.grpc.SynchronizationContext;
        .setTimestampNanos(0)
      verify(mockLoadBalancer, never()).shutdown();
    subtestCallsAndShutdown(false, true);
    prevSize = getStats(channel).channelTrace.events.size();
            .setSeverity(ChannelTrace.Event.Severity.CT_INFO)
            + "\"name\":[{\"service\":\"service\"}],"
    assertThat(getStats(channel).channelTrace.events).hasSize(prevSize + 1);
        socketAddress,

  }

      return 9;
    // Connecting to server2, which will fail too
    updateBalancingStateSafely(helper, CONNECTING, mockPicker);
    createChannel();
        createSubchannelSafely(oobHelper, addressGroup, Attributes.EMPTY, subchannelStateListener);

@RunWith(JUnit4.class)
      @Override
    requestConnectionSafely(helper, sub2);
        .proxyDetector(neverProxy)
    transportInfo.listener.transportShutdown(Status.INTERNAL,
  public void resetConnectBackoff_noOpWhenChannelShutdown() {
    FakeNameResolverFactory nameResolverFactory =
    verify(transportInfo2.transport, never()).shutdown(any(Status.class));
  }
      ArgumentCaptor<ResolvedAddresses> resultCaptor =
        .thenReturn(mockStream);
    // LoadBalancer will normally shutdown all subchannels
    assertSame(Status.Code.UNAVAILABLE, statusCaptor.getValue().getCode());
      List<URI> expectedUris;
          createManagedChannelServiceConfig(rawServiceConfig, null);
            ArgumentMatchers.<ClientStreamTracer[]>any()))
    verify(mockTransportFactory)
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    call.start(mockCallListener, headers);
      assertThat(Throwables.getStackTraceAsString(e.getCause())).contains("kaboom");
    final SocketAddress addr2 = new SocketAddress() {
        new ClientTransportFactoryBuilder() {
    timer.forwardTime(6, TimeUnit.SECONDS);
    assertEquals(0, balancerRpcExecutor.numPendingTasks());
    assertThat(resolvedAddressCaptor.getValue().getAddresses()).containsExactly(addressGroup);
        .build();
      LoadBalancerRegistry.getDefaultRegistry().deregister(mockLoadBalancerProvider);
    shutdownSafely(helper, subchannel);
    assertTrue(channelz.containsClientSocket(transportInfo.transport.getLogId()));
  }
        }
                .setAddressesOrError(

              ArgumentCaptor.forClass(ResolvedAddresses.class);
    verify(executorPool).getObject();
  public void notifyWhenStateChanged() {

          createManagedChannelServiceConfig(rawServiceConfig, null);
    verify(stateListener2).onSubchannelState(ConnectivityStateInfo.forNonError(SHUTDOWN));
    // Therefore, channel is terminated without relying on LoadBalancer to shutdown subchannels.
    verify(stateListener2).onSubchannelState(stateInfoCaptor.capture());
    verify(mockLoadBalancer).shutdown();
    }
    verify(mockCallListener).onClose(same(Status.CANCELLED), same(trailers));
    call.start(mockCallListener, headers);
    ClientTransportFilter transportFilter = new ClientTransportFilter() {
  private final MetricInstrumentRegistry metricInstrumentRegistry =

        .addLongCounter(counter, 10, requiredLabelValues, optionalLabelValues);
        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
import com.google.common.collect.ImmutableMap;
    assertEquals(0, balancerRpcExecutor.numPendingTasks());
    assertEquals(1, readyCallbackCalled.get());


    timer.forwardNanos(TimeUnit.MILLISECONDS.toNanos(idleTimeoutMillis));
    executor.runDueTasks();
          }
        .build());
    verify(mockTransportFactory)

  public void informationPropagatedToNewStreamAndCallCredentials() {
        .thenReturn(mockStream).thenReturn(mockStream2);
        .setTimestampNanos(timer.getTicker().read())
    requestConnectionSafely(helper, subchannel);
      public void shutdown() {}
      ArgumentCaptor<ResolvedAddresses> resultCaptor =
    channelBuilder.idleTimeout(idleTimeoutMillis, TimeUnit.MILLISECONDS);
            .setTimestampNanos(timer.getTicker().read())
    assertSame(Status.Code.UNAVAILABLE, statusCaptor.getValue().getCode());

    channelBuilder.addMetricSink(mockSink);
    shutdownSafely(helper, sub1);
  @Test

    // Clean up as much as possible to allow the channel to terminate.
  }
  }
      ArgumentCaptor<ResolvedAddresses> resultCaptor =

import io.grpc.Status;
      @Override
   * Verify that if the first resolved address points to a server that cannot be connected, the call
    assertEquals(CONNECTING, channel.getState(false));
  @Test
    assertThat(timer.getPendingTasks()).isEmpty();
          public void run() {
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    executor.runDueTasks();
        .build();
    channelBuilder.nameResolverFactory(
    createChannel();
            helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
        resolver.resolved();
                      + "\"waitForReady\":true"
            .setServers(Collections.singletonList(new EquivalentAddressGroup(socketAddress)))
    // createSubchannel() always return a new Subchannel

    assertThat(args.getDefaultPort()).isEqualTo(DEFAULT_PORT);
  /** Make sure shutdownNow() after shutdown() has an effect. */
    Subchannel subchannel =
        }
    executor.runDueTasks();
    inOrder.verify(mockLoadBalancer).acceptResolvedAddresses(resolvedAddressCaptor.capture());
              .setServers(ImmutableList.of(addressGroup)).build();
    channelBuilder.executor(MoreExecutors.directExecutor());
    ArgumentCaptor<ClientTransportOptions> transportOptionCaptor =
      verify(mockStream).start(any(ClientStreamListener.class));
    when(mockLoadBalancerProvider.parseLoadBalancingPolicyConfig(any())).thenThrow(t);
          }
    // to LoadBalancer.
        new FakeNameResolverFactory.Builder(expectedUri)
    assertThat(getStats(subchannel).channelTrace.events).contains(new ChannelTrace.Event.Builder()
    verify(mockTransportFactory)
          return "test-addr";

    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(
    assertNotNull(transportInfo);
 * Copyright 2015 The gRPC Authors
            + "\"waitForReady\":true}]}");
    ClientCall<Void, Void> call1 =
  }
      Listener2 listener;
    assertThat(transportOptionCaptor.getValue().getAuthority())
    ClientCall<String, Integer> call =

        return tracer;
    assertThat(resolvedAddressCaptor.getValue().getAddresses()).containsExactly(addressGroup);
import io.grpc.ChannelCredentials;
    channel.notifyWhenStateChanged(CONNECTING, onStateChanged);
    nameResolverFactory.resolvers.get(0).listener.onResult(resolutionResult2);
    assertThat(getStats(channel).channelTrace.events).hasSize(prevSize);

        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
            .setResolvedAtStart(false)
    channel.enterIdle();

    final AtomicReference<NameResolver.Args> capturedArgs = new AtomicReference<>();
    verify(stateListener1).onSubchannelState(ConnectivityStateInfo.forNonError(SHUTDOWN));
    ClientCall<String, Integer> call =

    executor.runDueTasks();
    updateBalancingStateSafely(helper, TRANSIENT_FAILURE, picker2);
  }
    ConnectionClientTransport mockTransport = transportInfo.transport;
        "test_counter", "Time taken by metric recorder", "s",
        autoConfiguredLoadBalancerFactory);

    final AtomicBoolean stateChanged = new AtomicBoolean();
    createChannel();
    assertEquals("testValue", testKey.get(credsApplyContexts.poll()));
    ResolutionResult resolutionResult1 = ResolutionResult.newBuilder()

      createChannel();
      });
    Subchannel sub1 =
        same(method), any(Metadata.class), callOptionsCaptor.capture(),
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);

                Arrays.asList(new SocketAddress() {}, new SocketAddress() {}))))
   * will end up with the second address which works.

    verify(offloadExecutor, times(1)).execute(any(Runnable.class));

  @Test
import static io.grpc.ConnectivityState.SHUTDOWN;
    when(mockTransport.newStream(
import io.grpc.LoadBalancer.PickSubchannelArgs;
        return "also fake";
      FakeNameResolver(URI targetUri, Status error, Args args) {
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))
  private final FakeClock executor = new FakeClock();
  private final FakeClock timer = new FakeClock();
    Runnable onStateChanged = mock(Runnable.class);
    Map<String, Object> hedgingPolicy = new HashMap<>();
    // Make the transport available with subchannel2

        }
          ConfigOrError.fromConfig(managedChannelServiceConfig));
  public void panic_whenConnecting() {
    ConnectionClientTransport mockTransport = transportInfo.transport;
      public String getDefaultScheme() {
  public void createResolvingOobChannel() throws Exception {
  @Mock
        .containsExactly(channelCredValue, callCredValue).inOrder();
        });
        same(method), same(headers), ArgumentMatchers.any(),
    assertThat(getStats(channel).channelTrace.events).hasSize(prevSize + 1);
    transportListener.transportReady();
          ConfigOrError.fromConfig(managedChannelServiceConfig));
            same(method), any(Metadata.class), any(CallOptions.class),
    verifyNoInteractions(mockPicker);
  }
    final AtomicReference<Attributes> nextAttributes = new AtomicReference<>(Attributes.EMPTY);
    requestConnectionSafely(helper, subchannel);

        .setAddresses(Collections.singletonList(
    Subchannel wrappedSubchannel1 = new ForwardingSubchannel() {
    int maxRetryAttemptsLimit = 2;


        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
        .isNotSameInstanceAs(NameResolverRegistry.getDefaultRegistry());
import java.net.InetSocketAddress;
        nameResolverFactory.resolvers.get(0).listener.onResult2(resolutionResult1));
  private static final NameResolver.Args.Key<String> TEST_RESOLVER_CUSTOM_ARG_KEY =

        .thenReturn(PickResult.withSubchannel(subchannel));

    ClientStreamTracer.Factory factory2 = new ClientStreamTracer.Factory() {
      Status error = null;
        .thenReturn(mockStream).thenReturn(mockStream2);
          @Override public String getServiceAuthority() {
            .build();
    }
      verify(mockCallListener2).onClose(same(status), any(Metadata.class));
      final SynchronizationContext syncContext;
            new FakeNameResolverFactory.Builder(URI.create("fake:///oobauthority")).build())
  private void verifyCallListenerClosed(
    // enterIdle() will restart the delayed call by exiting idle. This creates a new helper.
    updateBalancingStateSafely(helper, IDLE, mockPicker);
        new FakeNameResolverFactory.Builder(expectedUri)

    helper.getSynchronizationContext().execute(
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(
    verify(mockStream).start(any(ClientStreamListener.class));


      verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
  }
      assertThat(resultCaptor.getValue().getAddresses()).containsExactly(addressGroup);
    assertFalse(channel.isTerminated());



            return 999;
            helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    verifyNoInteractions(mockCallListener);
import io.grpc.LoadBalancer.Helper;

        return new NameResolver() {
          new FakeNameResolverFactory.Builder(expectedUri)
    createChannel();
        public ProxiedSocketAddress proxyFor(SocketAddress targetAddress) {
    executor.runDueTasks();
    createChannel();
            + "\"name\":[{\"service\":\"SimpleService1\"}],"
    stateChanged.set(false);
        .setAddresses(Collections.singletonList(
    transportInfo.listener.transportReady();

        new Runnable() {
    transportInfo.listener.transportReady();
    void allResolved() {
    channel.shutdownNow();
    assertEquals(TARGET, getStats(channel).target);
    assertEquals(1, callExecutor.runDueTasks());
    assertTrue(
          @Override public void start(final Listener2 listener) {}
    // Move channel to idle
    verify(mockTransportFactory, times(0))
 * See the License for the specific language governing permissions and
      @Override public String getServiceAuthority() {
      verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());

      // Force-exit the initial idle-mode
      verify(mockTransport).shutdown(same(ManagedChannelImpl.SHUTDOWN_STATUS));
    FakeNameResolverFactory2 factory = new FakeNameResolverFactory2();
    verify(mockTransport).newStream(
    return subchannel.getInstrumentedInternalSubchannel().getStats().get();
          assertSame(addressGroup, sub2.getAddresses());
        @Override
              .setServers(Collections.singletonList(new EquivalentAddressGroup(socketAddress)))

            new EquivalentAddressGroup(
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
    MockClientTransportInfo transportInfo = transports.poll();
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
      channelBuilder.nameResolverFactory(nameResolverFactory);
  }
      @Override public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {
        channelz.containsSubchannel(subchannel.getInstrumentedInternalSubchannel().getLogId()));
    name.put("service", "service");
    when(picker2.pickSubchannel(any(PickSubchannelArgs.class)))
    updateBalancingStateSafely(helper, READY, picker);
    channelBuilder.idleTimeout(idleTimeoutMillis, TimeUnit.MILLISECONDS);
        new PolicySelection(
          new FakeNameResolverFactory.Builder(expectedUri)
    ClientStream mockStream = mock(ClientStream.class);
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
    assertNotNull(transportInfo);
    assertEquals(0, timer.numPendingTasks());
  public void channelzMembership() throws Exception {


    List<EquivalentAddressGroup> servers = new ArrayList<>();
    createChannel();
    assertThat(args.getArg(TEST_RESOLVER_CUSTOM_ARG_KEY)).isEqualTo("test-value");
        ConfigOrError.fromConfig(managedChannelServiceConfig));
            + Collections.singletonList(new EquivalentAddressGroup(socketAddress)))
    transportInfo = transports.poll();
    assertTrue(
    transportInfo2.listener.transportReady();

    verify(executorPool).returnObject(executor.getScheduledExecutorService());
    }
    channel.shutdownNow();
      nameResolverFactory.nextAttributes.set(
    createChannel();
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
  public void panic_bufferedCallsWillFail() {
            .build());
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
        new PolicySelection(
  private ObjectPool<Executor> executorPool;
  private final SocketAddress socketAddress2 =
            .setTimestampNanos(timer.getTicker().read())
      FakeNameResolverFactory nameResolverFactory =
    assertEquals(0, getStats(subchannel).callsFailed);
        same(method), same(headers), callOptionsCaptor.capture(),
  }
  public void createSubchannel_resolverOverrideAuthority() {
      verify(mockLoadBalancer, times(2)).acceptResolvedAddresses(resultCaptor.capture());
  public void shutdownWithNoTransportsEverCreated() {
    verify(stateListener1, times(2)).onSubchannelState(stateInfoCaptor.capture());
    assertEquals(TRANSIENT_FAILURE, channel.getState(false));
        ArgumentMatchers.<ClientStreamTracer[]>any());
        PickResult.withNoResult());
    channelBuilder.nameResolverFactory(

        new FakeNameResolverFactory.Builder(expectedUri)
        this.listener = listener;
  @Test
      }

      ManagedChannelServiceConfig managedChannelServiceConfig =
  public void disableServiceConfigLookUp_withDefaultConfig() throws Exception {
        new Runnable() {
          ArgumentCaptor.forClass(ResolvedAddresses.class);
      verify(mockCallListener).onClose(same(status), any(Metadata.class));
            eq(socketAddress), eq(clientTransportOptions), isA(TransportLogger.class));
    transportListener.transportReady();
    call = oob.newCall(method, callOptions);
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
    assertEquals(READY, getStats(channel).state);
    // First call will be on delayed transport.  Only newCall() is run within the expected context,

    // The bad transport was never used.


    }
    nameResolverFactory.resolvers.get(0).listener.onResult(resolutionResult1);
    try {
    assertTrue(channel.isTerminated());

    nameResolver = ManagedChannelImpl.getNameResolver(
        (ClientCall.Listener<Integer>) mock(ClientCall.Listener.class);
  }
    oob.getState(true);
    nameResolverFactory.nextConfigOrError.set(
   * propagated to newStream() and applyRequestMetadata().
    // requestConnection()
    MockClientTransportInfo transportInfo = transports.poll();
    verify(mockTransportFactory)
    timer.forwardTime(ManagedChannelImpl.SUBCHANNEL_SHUTDOWN_DELAY_SECONDS - 1, TimeUnit.SECONDS);
    CallOptions callOptions = CallOptions.DEFAULT.withCallCredentials(creds);
import java.util.LinkedList;

  @Test
    verify(transportInfo.transport).newStream(
    ConnectionClientTransport mockTransport = transportInfo.transport;
        ArgumentCaptor.forClass(ClientStreamListener.class);
    Map<String, Object> name = new HashMap<>();
import org.mockito.invocation.InvocationOnMock;
    transportListener.transportReady();
  }

    final List<EquivalentAddressGroup> addresses =
      assertThat(channel.hasThrottle()).isTrue();
    // Updating on the old helper (whose balancer has been shutdown) does not change the channel
        .setSeverity(ChannelTrace.Event.Severity.CT_INFO)
              + "\"waitForReady\":true}]}");
    ArgumentCaptor<RequestInfo> infoCaptor = ArgumentCaptor.forClass(RequestInfo.class);
  }
    SubchannelStateListener stateListener2 = mock(SubchannelStateListener.class);
          new FakeNameResolverFactory.Builder(expectedUri)
        listener.onResult(
    verify(mockTransportFactory)
  public void nameResolverHelper_emptyConfigSucceeds() {
    executor.runDueTasks();
    assertThat(getStats(channel).channelTrace.events).hasSize(prevSize);
        protected Subchannel delegate() {
  @Test
    channelBuilder
    createChannel();
    verify(mockCallListener, never()).onClose(any(Status.class), any(Metadata.class));
    helper.getSynchronizationContext().execute(

    channelBuilder.nameResolverFactory(
    final Metadata.Key<String> metadataKey =
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
import io.grpc.ChannelLogger;

        if (error != null) {
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
              ArgumentCaptor.forClass(ResolvedAddresses.class);

    balancerRpcExecutor.runDueTasks();
    createChannel(true);
    subtestCallsAndShutdown(false, false);
    call.start(mockCallListener, new Metadata());
    assertThat(subchannel.getChannelLogger()).isNotNull();
  }
    executor.runDueTasks();
      Listener2 listener;
    // Make the transport available
    call.start(mockCallListener, headers);
    NameResolver.Args args = helper.getNameResolverArgs();
        stateChanged.set(true);
    assertNotNull(transportInfo2);
    createChannel();
    ManagedChannelServiceConfig mcsc1 = createManagedChannelServiceConfig(
    verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
          return "fake";
    ClientStreamListener streamListener = streamListenerCaptor.getValue();
            same(badAddress), any(ClientTransportOptions.class), any(ChannelLogger.class));
      callOptions = callOptions.withWaitForReady();
    when(mockPicker.pickSubchannel(
    channelBuilder.maxTraceEvents(10);
  @Test
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(

        .thenReturn(mockStream);
                .setAddressesOrError(StatusOr.fromStatus(resolutionError)).build()));


        .build());
  public void disableServiceConfigLookUp_withDefaultConfig_withRetryThrottle() throws Exception {
    AutoConfiguredLoadBalancerFactory autoConfiguredLoadBalancerFactory =
    // Verify that resolving oob channel does not

    Subchannel subchannel =
    ClientStream mockStream = mock(ClientStream.class);
                      + "\"name\":[{\"service\":\"SimpleService1\"}],"
    int maxRetryAttemptsLimit = 2;
  @Test
      if (shutdownNowAfterShutdown) {

      public String getServiceAuthority() {
      // A new resolver is created
    verify(mockTransport, never()).newStream(
    final Subchannel subchannel =
            .build());
            .setServers(Collections.singletonList(addressGroup))
  }
        .withCallCredentials(new FakeCallCredentials(metadataKey, callCredValue));
    when(mockTransport.newStream(
      }
    verify(mockTransport).newStream(
        .thenReturn(PickResult.withSubchannel(subchannel));
    ClientCall<String, Integer> call2 = channel.newCall(method, CallOptions.DEFAULT);
    Channel sChannel = subchannel.asChannel();
        return "fake";
    ManagedClientTransport.Listener transportListener = transportInfo.listener;
                return next.newCall(method, callOptions);

    ClientStream mockStream = mock(ClientStream.class);
    assertThat(realDelay).isNotNull();
  public void healthCheckingConfigPropagated() throws Exception {
        channel.isTerminated());
        .newClientTransport(
            same(method), same(headers), same(CallOptions.DEFAULT),
            .setTimestampNanos(timer.getTicker().read())
      }


    call.start(mockListener, new Metadata());
    updateBalancingStateSafely(helper, IDLE, mockPicker);
    ConfigOrError coe = parser.parseServiceConfig(ImmutableMap.of());
            any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
        return true;
      channelBuilder.disableServiceConfigLookUp();
    requestConnectionSafely(helper, subchannel);
    assertNull(
    ConnectionClientTransport mockTransport = transportInfo.transport;
    assertThat(callOptionsCaptor.getValue().getOption(callOptionsKey)).isEqualTo("fooValue");
  private static Subchannel createUnstartedSubchannel(
    assertThat(nameResolver.getServiceAuthority()).isEqualTo(overrideAuthority);
    SubchannelStateListener stateListener1 = mock(SubchannelStateListener.class);
import javax.annotation.Nullable;
    when(mockTransport.newStream(
  @Test
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
    ManagedChannelServiceConfig managedChannelServiceConfig =
    }
    nameResolverFactory.resolvers.get(0).listener.onResult(resolutionResult1);
    nameResolverFactory.nextConfigOrError.set(
  public void enableServiceConfigLookUp_noDefaultConfig() throws Exception {
    ConfigOrError coe =
      }
    assertThat(getStats(subchannel).channelTrace.events).contains(new ChannelTrace.Event.Builder()
  public void waitForReadyRpcFailFromDropFromBalancer() {
    assertThat(cfg.getLoadBalancingConfig()).isNull();
    return resultCapture.get();
      // IDLE mode will shutdown resolver and balancer
            s.start(stateListener);
        .setSeverity(ChannelTrace.Event.Severity.CT_INFO)
    // CallOptions may contain StreamTracerFactory for census that is added by default.
    updateBalancingStateSafely(helper, TRANSIENT_FAILURE, mockPicker);
      public String getDefaultScheme() {

    String channelCredValue = "channel-provided call cred";
        return (resolver = new FakeNameResolver());
          createManagedChannelServiceConfig(rawServiceConfig, null);
    createChannel();
  private static ChannelStats getStats(
            .setTimestampNanos(timer.getTicker().read())
    ConnectionClientTransport mockTransport = transportInfo.transport;
            ResolutionResult.newBuilder()
  @Test
        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
  private BlockingQueue<MockClientTransportInfo> transports;
    assertThat(timer.numPendingTasks()).isEqualTo(1);
    assertThat(headers.getAll(metadataKey)).containsExactly(callCredValue);
  @Test
        });
      channelBuilder.disableServiceConfigLookUp();
            .setSeverity(ChannelTrace.Event.Severity.CT_INFO)
import static org.mockito.ArgumentMatchers.eq;
    timer.forwardNanos(1234);
import com.google.common.util.concurrent.ListenableFuture;
            .build());
    verify(transport, times(2)).newStream(
    updateBalancingStateSafely(oobHelper, READY, mockPicker2);
    channel.shutdown();
        .newClientTransport(
    };
  }
            + "\"waitForReady\":true}]}");
      channelBuilder.defaultServiceConfig(defaultServiceConfig);
    configureBuilder(channelBuilder);
            "fake://oobauthority/", oobChannelCreds)

import io.grpc.ClientStreamTracer.StreamInfo;
    updateBalancingStateSafely(helper, READY, mockPicker);

import io.grpc.internal.ManagedChannelImplBuilder.FixedPortProvider;
  }
        .build();
    verifyNoMoreInteractions(listener);
    hedgingPolicy.put("hedgingDelay", "10s");
import io.grpc.NameResolver;
    MockClientTransportInfo transportInfo = transports.poll();
    assertNull(testKey.get());
        .thenReturn(PickResult.withSubchannel(subchannel));

    transportInfo.listener.transportReady();
      Listener2 listener;
    ScParser parser = new ScParser(
    assertTrue(channel.isShutdown());
    transportListener.transportReady();
          }
  public void channelsAndSubChannels_instrumented_success() throws Exception {
      @Override
        public long nextBackoffNanos() {
    verify(creds, never()).applyRequestMetadata(
      }
        .containsExactly(oobChannelCredValue, callCredValue).inOrder();
    verify(task, never()).run();
    NameResolver.Args args = helper.getNameResolverArgs();
        }
    assertFalse(channelz.containsSubchannel(channel.getLogId()));
            eq(socketAddress),
      fail("Should throw");
      final Helper helper, final EquivalentAddressGroup addressGroup, final Attributes attrs) {
    assertEquals(IDLE, channel.getState(false));
    executor.runDueTasks();
      }).when(transport).newStream(
      MethodDescriptor.<String, Integer>newBuilder()

      channelBuilder.nameResolverFactory(nameResolverFactory);
    } finally {
          return "addr1";
import org.mockito.Captor;
        resolver.listener.onResult2(
    channel = new ManagedChannelImpl(
  }
        channelBuilder, mockTransportFactory, wrap(expectedUri), nameResolverFactory,
          }
    verify(mockLoadBalancer).requestConnection();
          public void run() {
        channel.isTerminated());


    };
            .setServers(ImmutableList.of(addressGroup)).build();
    } finally {

    createChannel();
      Assert.fail();
            .build());


    // Buffered RPCs fail immediately
    if (success) {
    verify(mockCallListener).onClose(statusCaptor.capture(), any(Metadata.class));

    String channelCredValue = "channel-provided call cred";
    long idleTimeoutMillis = 1000L;
    int size = getStats(channel).channelTrace.events.size();
        return failingResolver;
        .newClientTransport(
      NameResolver.Args.Key.create("test-key");

        ConfigOrError.fromConfig(managedChannelServiceConfig));

    ResolutionResult resolutionResult3 = ResolutionResult.newBuilder()
    // Verify that the oob channel does not
    assertEquals(IDLE, channel.getState(false));
            ResolutionResult.newBuilder()
        new Runnable() {
import io.grpc.util.ForwardingSubchannel;
        new FakeCallCredentials(metadataKey, channelCredValue),

import io.grpc.NameResolverProvider;
        @Override
    ManagedChannel oob = helper.createResolvingOobChannelBuilder(

    FakeNameResolverFactory nameResolverFactory =
  public void lbHelper_getScheduledExecutorService() {
  private void verifyPanicMode(Throwable cause) {
    assertEquals(TRANSIENT_FAILURE, channel.getState(false));
    servers.add(new EquivalentAddressGroup(socketAddress));
    Metadata.Key<String> metadataKey =
    final SettableFuture<Boolean> intercepted = SettableFuture.create();
      assertThat(Throwables.getStackTraceAsString(e.getCause())).contains("deadline");
  @Captor
      }
    prevSize = getStats(channel).channelTrace.events.size();
    assertTrue(channel.isTerminated());
        PickResult.withSubchannel(subchannel));
      createChannel();
    call.start(mockCallListener2, headers);

        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
      public void start(Listener2 listener) {
    assertEquals(SHUTDOWN, channel.getState(false));
        ConfigOrError.fromConfig(managedChannelServiceConfig));
import static org.junit.Assert.assertTrue;
    ClientCall<String, Integer> call1 = channel.newCall(method, callOptions);
    if (shutdownNow) {
    verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());
    assertThat(resolvedAddressCaptor.getValue().getAddresses()).containsExactly(addressGroup);
          }
    channelBuilder.nameResolverFactory(nameResolverFactory);
    // Killing the remaining real transport will terminate the channel
        .thenReturn(PickResult.withSubchannel(subchannel));
    assertThat(tracersCaptor.getValue()).isEqualTo(new ClientStreamTracer[] {tracer1, tracer2});
    assertEquals(1, getStats(subchannel).callsStarted);
      }
    createChannel();
    oob.getState(true);
    assertEquals(CONNECTING, channel.getState(false));
        mockLoadBalancerProvider);
          ArgumentCaptor.forClass(ResolvedAddresses.class);
          MethodDescriptor<RequestT, ResponseT> method, CallOptions callOptions,
      }
        return tracer2;
      channelBuilder.nameResolverFactory(nameResolverFactory);
        PickResult.withSubchannel(subchannel));
    createChannel();
        Status.INTERNAL, PROCESSED, new Metadata());
                  }
      }
    executor.runDueTasks();
      assertWithMessage("resolving oob channel should have same authority")
  @Test
        }
    // Move channel into TRANSIENT_FAILURE, which will fail the pending call
    LoadBalancerRegistry.getDefaultRegistry().register(mockLoadBalancerProvider);
    // The channel then try the second address (goodAddress)

  }
import io.grpc.NameResolver.ConfigOrError;
    // ... which fails the fail-fast call
            ArgumentMatchers.<ClientStreamTracer[]>any()))
    transportInfo.listener.transportTerminated();
        assertFalse(channel.isInPanicMode());
    FakeNameResolverFactory nameResolverFactory =
    channel.notifyWhenStateChanged(SHUTDOWN, onStateChanged);
        .setAddresses(Collections.singletonList(
    verify(mockTransport).newStream(

    transportListener.transportTerminated();
    createChannel();
    verify(executorPool).getObject();
    channelBuilder.defaultServiceConfig(defaultServiceConfig);
  public void allServersFailedToConnect() throws Exception {
import java.net.URI;
    ManagedClientTransport.Listener transportListener = transportInfo.listener;
        args.getPickDetailsConsumer().addOptionalLabel("routed", "perfectly");

    shutdownSafely(helper, sub2);
      }

    Subchannel subchannel =
        "channel.isTerminated() is expected to be false but was true",
        Collections.singletonList(addressGroup), "oobauthority");
    EquivalentAddressGroup addressGroup = new EquivalentAddressGroup(resolvedAddrs);


      this.servers = servers;
    ti2.listener.transportShutdown(Status.UNAVAILABLE.withDescription("shutdown now"),
            same(method), same(headers2), same(CallOptions.DEFAULT),

import static org.junit.Assert.assertFalse;
      Map<String, Object> rawServiceConfig, PolicySelection policySelection) {


    verifyPanicMode(panicReason);
    assertEquals(READY, channel.getState(false));

  @Mock

    verify(mockTransport).newStream(
  private ArgumentCaptor<ResolvedAddresses> resolvedAddressCaptor;
import static org.junit.Assert.assertEquals;
    configureBuilder(channelBuilder);
    Map<String, Object> rawServiceConfig =
      if (channelBuilder.idleTimeoutMillis != ManagedChannelImpl.IDLE_TIMEOUT_MILLIS_DISABLE) {
  @Test
    verify(mockLoadBalancer, never()).shutdown();
    call = channel.newCall(method, callOptions);
  }

      verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
        InetSocketAddress.class));
    resolver.listener.onError(resolutionError);
  public void nameResolverHelper_badParser_failsGracefully() {
          snippetPassed.set(true);
  }
  @Test
      assertEquals(0, getStats(subchannel).callsFailed);
          }
    requestConnectionSafely(helper, subchannel);
    Status resolutionError = Status.UNAVAILABLE.withDescription("Resolution failed");
    FakeNameResolverFactory nameResolverFactory =
        new FakeNameResolverFactory.Builder(expectedUri).setServers(servers).build();

      }
  @Test

          capturedArgs.set(args);
  public void updateBalancingStateWithShutdownShouldBeIgnored() {


        same(method), same(headers), callOptionsCaptor.capture(),
            .setSeverity(ChannelTrace.Event.Severity.CT_INFO)
    // NameResolver returns addresses.
        .fromServiceConfig(rawServiceConfig, true, 3, 4, policySelection);
    assertEquals(SHUTDOWN, channel.getState(false));
    // Real streams are started in the call executor if they were previously buffered.

        ArgumentMatchers.<ClientStreamTracer[]>any());
    hedgingPolicy.put("maxAttempts", 3D);
  public void enterIdle_exitsIdleIfDelayedStreamPending() {
                Arrays.asList(new SocketAddress() {}, new SocketAddress() {}))))
            .setServers(Collections.singletonList(new EquivalentAddressGroup(socketAddress)))
      protected boolean isAvailable() {

    assertEquals(READY, stateInfoCaptor.getValue().getState());
    channelBuilder.nameResolverFactory(nameResolverFactory);
        Attributes.newBuilder()
import io.grpc.LongCounterMetricInstrument;

      protected int priority() {
        .thenReturn(mockStream);
        public String getServiceAuthority() {
  @Test
    shutdownSafely(helper, sub1);
              .setServers(ImmutableList.of(addressGroup)).build();

    assertThat(getStats(channel).channelTrace.events.get(prevSize))

        .setDescription("Failed to resolve name: " + error)

  public void noMoreCallbackAfterLoadBalancerShutdown() {
    return ManagedChannelServiceConfig
      }
      public String getServiceAuthority() {
    requestConnectionSafely(helper, subchannel1);

      assertThat(resultCaptor.getValue().getAttributes().get(InternalConfigSelector.KEY)).isNull();
    ManagedChannelImplBuilder customBuilder = new ManagedChannelImplBuilder(TARGET,
    call2.start(mockCallListener2, headers2);
    if (initialState == IDLE) {
    CallOptions options =
          public void run() {
      Builder(URI... expectedUris) {
        executorArgumentCaptor.capture(), applierCaptor.capture());
      verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
    updateBalancingStateSafely(helper, READY, mockPicker);
      @Override
        maxRetryAttemptsLimit,
        createSubchannelSafely(oobHelper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    verify(transportInfo1.transport, never()).shutdown(any(Status.class));

    assertThat(coe.getError()).isNotNull();
  private Helper helper;

    Metadata.Key<String> metadataKey =
    updateAddressesSafely(helper, sub1, Collections.singletonList(addressGroup2));
        new Runnable() {
        }
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
      // LoadBalancer and NameResolver are shut down as soon as delayed transport is terminated.
    Map<String, Object> defaultServiceConfig =
  }

        CallOptions.DEFAULT.withDeadlineAfter(5, TimeUnit.SECONDS));
    final Subchannel subchannel =

        int multiplier = 1;
import static io.grpc.ConnectivityState.CONNECTING;
    assertEquals(1, executor.runDueTasks());
  @Test
    MockClientTransportInfo transportInfo = transports.poll();
        }));
        mychannel.newCall(TestMethodDescriptors.voidMethod(), CallOptions.DEFAULT);

    MockClientTransportInfo transportInfo = transports.poll();
    customBuilder.executorPool = executorPool;
    }
  @Test
        });
            ResolutionResult.newBuilder()
    // Since subchannels are shutdown, SubchannelStateListeners will only get SHUTDOWN regardless of
  @Test
                .setServiceConfig(ConfigOrError.fromConfig(managedChannelServiceConfig))
        PickResult.withSubchannel(subchannel));
  }

  public void idleMode_resetsDelayedTransportPicker() {
        .newClientTransport(
          any(RequestInfo.class), any(Executor.class), any(CallCredentials.MetadataApplier.class));
            new EquivalentAddressGroup(
    panicExpected = true;
        .setServiceConfig(ConfigOrError.fromConfig(ManagedChannelServiceConfig.empty()))
        this.syncContext = args.getSynchronizationContext();
    requestConnectionSafely(helper, subchannel);
    FakeNameResolverFactory nsFactory = new FakeNameResolverFactory.Builder(expectedUri)
        (AbstractSubchannel) createSubchannelSafely(
    ClientCall<String, Integer> call = channel.newCall(method, callOptions);
                  String value = args.getHeaders().get(metadataKey);
        Collections.<ClientInterceptor>emptyList(), timer.getTimeProvider());
        new FakeNameResolverFactory.Builder(expectedUri)
        .isEqualTo(new ChannelTrace.Event.Builder()
    // Clean up as much as possible to allow the channel to terminate.
    transportListener.transportReady();
    try {
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
    assertThat(args.getMetricRecorder()).isNotNull();
        return "also fake";
        .setTimestampNanos(timer.getTicker().read())

            return mockTransportFactory;
    transportInfo2.listener.transportShutdown(Status.UNAVAILABLE,
    ConnectionClientTransport mockTransport = transportInfo.transport;
    // Resolver and balancer are shutdown
        .newClientTransport(
    createChannel();

    // Clean up as much as possible to allow the channel to terminate.
      verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
    ti2.listener.transportTerminated();
    ClientStream mockStream = mock(ClientStream.class);
  public void createSubchannel_outsideSynchronizationContextShouldThrow() {
        }
      verifyNoInteractions(mockCallListener);
            return MOCK_POLICY_NAME;
    ClientStream mockStream = mock(ClientStream.class);

                intercepted.set(true);
    String oobTarget = "fake://second.example.com";
    }
    createChannel();
  }


    ListenableFuture<Void> future2 = ClientCalls.futureUnaryCall(call2, null);
    channelBuilder = new ManagedChannelImplBuilder(
    createChannel();
  public void badServiceConfigIsRecoverable_usesListener2OnResult2() throws Exception {
  @Test
    timer.forwardNanos(


    ClientStream mockStream = mock(ClientStream.class);


        return "fake";
    // Name resolved after the channel is shut down, which is possible if the name resolution takes
    channel.syncContext.execute(
        eqPickSubchannelArgs(method, headers, CallOptions.DEFAULT))).thenReturn(

            ArgumentMatchers.<ClientStreamTracer[]>any()))
        return next.newCall(method, callOptions);
    channelBuilder.idleTimeout(idleTimeoutMillis, TimeUnit.MILLISECONDS);
        .setTimestampNanos(timer.getTicker().read())
      }
    timer.forwardNanos(1234);
              + "\"waitForReady\":false}]}");
    ManagedClientTransport.Listener transportListener = transportInfo.listener;
    when(transport.getAttributes()).thenReturn(Attributes.EMPTY);
    timer.forwardNanos(TimeUnit.MILLISECONDS.toNanos(idleTimeoutMillis));

  }
    @SuppressWarnings("unchecked")

    timer.forwardNanos(1234);
    when(mockTransport.newStream(
        resolvedOobChannel.shutdownNow();
    verify(executorPool).returnObject(executor.getScheduledExecutorService());
    ClientCall<String, Integer> call2 =
          }
    int maxHedgedAttemptsLimit = 3;
    // Two times of requesting connection will create loadBalancer twice.
import io.grpc.LoadBalancer.ResolvedAddresses;
    assertEquals(CONNECTING, getStats(channel).state);
    transportListener.transportShutdown(Status.UNAVAILABLE,
      @Override public void shutdown() {}
    } else {
    ClientStream mockStream = mock(ClientStream.class);
    methodConfig.put("hedgingPolicy", hedgingPolicy);
    final List<URI> expectedUris;
      mock(LoadBalancerProvider.class, delegatesTo(new LoadBalancerProvider() {
  public void panic_whenReady() {

    @Override
        (ManagedChannelServiceConfig) configSelector.selectConfig(null).getConfig();
    ManagedClientTransport.Listener transportListener = transportInfo.listener;

    assertEquals(TRANSIENT_FAILURE, channel.getState(false));

        .isSameInstanceAs(helper.getSynchronizationContext());
    channelBuilder.binlog = null;
    when(mockTransportFactory.getSupportedSocketAddressTypes()).thenReturn(Collections.singleton(
    channelBuilder.nameResolverFactory(
          public boolean isAvailable() {
        PickResult.withSubchannel(subchannel, factory2));


 */
    ManagedClientTransport.Listener transportListener = transportInfo.listener;
    // onStateChanged callback should run immediately

    FakeNameResolverFactory nameResolverFactory =

    boolean retryEnabled = false;
import static io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED;

        same(method), any(Metadata.class), any(CallOptions.class),
  @Test

    String serviceAuthority = "fakeauthority";


            Subchannel s = helper.createSubchannel(CreateSubchannelArgs.newBuilder()
  private void subtestCallsAndShutdown(boolean shutdownNow, boolean shutdownNowAfterShutdown) {
          @Override
          }
    channelBuilder.nameResolverFactory(new NameResolver.Factory() {
    });
    try {


  public void channelTracing_subchannelCreationEvents() throws Exception {
            subchannel.updateAddresses(addrs);
    Subchannel subchannel =
        PickResult.withSubchannel(subchannel, factory));
  public void retryBackoffThenChannelShutdown_retryShouldStillHappen_newCallShouldFail() {
        .withCallCredentials(new FakeCallCredentials(metadataKey, callCredValue));
    servers.add(new EquivalentAddressGroup(socketAddress));
        .setSeverity(ChannelTrace.Event.Severity.CT_WARNING)
    transportInfo.listener.transportReady();
                .setAttributes(nextAttributes.get());

      }

    // config simply gets ignored and not gets reassigned.
    verify(mockPicker).pickSubchannel(any(PickSubchannelArgs.class));
    } catch (ExecutionException e) {

                Arrays.asList(new SocketAddress() {}, new SocketAddress() {}))))
    ConnectionClientTransport mockTransport = transportInfo.transport;
        same(method), same(headers), any(CallOptions.class),

    verify(mockLoadBalancer).handleNameResolutionError(resolutionError);
    assertEquals(0, callExecutor.numPendingTasks());


    ResolvedAddresses resolvedAddresses = resolvedAddressCaptor.getValue();
            .build();
    updateBalancingStateSafely(helper, READY, mockPicker);
        .containsExactly(channelCredValue, callCredValue).inOrder();
      public void start(Listener2 listener) {
  @Test
    args.getMetricRecorder()
        same(SubchannelChannel.NOT_READY_ERROR), any(Metadata.class));
import static org.mockito.Mockito.atLeast;
    assertTrue(intercepted.get());
    verifyNoMoreInteractions(stateListener1, stateListener2);
    assertThat(getStats(channel).channelTrace.events).contains(new ChannelTrace.Event.Builder()
    call.start(mockCallListener, new Metadata());
          new SynchronizationContext(mock(Thread.UncaughtExceptionHandler.class)))
import static com.google.common.base.Preconditions.checkState;
    transportListener.transportShutdown(Status.UNAVAILABLE,
  @Test

    Map<String, Object> defaultServiceConfig =
    }
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));

        new FakeNameResolverFactory.Builder(expectedUri).build();

    assertTrue(stateChanged.get());


    call.start(mockCallListener, new Metadata());
    assertEquals(SERVICE_NAME, channel.authority());
    createChannel();
          }
    final AtomicReference<Subchannel> resultCapture = new AtomicReference<>();

        (AbstractSubchannel) createSubchannelSafely(
import static org.mockito.AdditionalAnswers.delegatesTo;
        .newClientTransport(
    // able to revive it.

  public void channelTracing_channelCreationEvent() throws Exception {
   * wait-for-ready call will still be buffered.
    assertThat(getStats(channel).channelTrace.events.get(prevSize))
    MockClientTransportInfo transportInfo1 = transports.poll();
    assertThat(getStats(channel).channelTrace.events).hasSize(prevSize);

        }
        .newClientTransport(
    requestConnectionSafely(helper, sub1);
      public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {
      }
  private static ChannelStats getStats(AbstractSubchannel subchannel) throws Exception {
    assertThat(nameResolver.getServiceAuthority()).isEqualTo(serviceAuthority);
  }
                      + "\"methodConfig\":[{"
    channel.shutdownNow();
        eq(optionalLabelValues));

    } finally {
    final AtomicInteger readyCallbackCalled = new AtomicInteger(0);

    channelBuilder.nameResolverFactory(
    inOrder.verify(mockLoadBalancer).acceptResolvedAddresses(resolvedAddressCaptor.capture());


      @Override protected int priority() {
      }
  @Test

    verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());
  }
    channel.syncContext.execute(() ->
      channelBuilder.nameResolverFactory(nameResolverFactory);
    // subchannels are not root channels

        balancerRpcExecutorPool, timer.getStopwatchSupplier(),
    final Status error;
    transportInfo.listener.transportReady();
        this.targetUri = targetUri;
        wrap(targetUri), overrideAuthority, nameResolverProvider, NAMERESOLVER_ARGS);
    requestConnectionSafely(helper, subchannel);
    streamListenerCaptor.getValue().closed(

        ArgumentMatchers.<ClientStreamTracer[]>any());
      verify(mockTransport).shutdown(same(ManagedChannelImpl.SHUTDOWN_NOW_STATUS));
              parseConfig("{"
import io.grpc.NameResolverRegistry;
    final Throwable panicReason = new Exception("Simulated uncaught exception");
          return "test-addr";
    createChannel();
    createChannel();
    channelBuilder.maxTraceEvents(10);
              + "\"name\":[{\"service\":\"SimpleService1\"}],"
    helper.getSynchronizationContext().execute(
        .setServiceConfig(ConfigOrError.fromConfig(ManagedChannelServiceConfig.empty()))
    updateBalancingStateSafely(helper, READY, mockPicker);
    createChannel();
      assertThat(resultCaptor.getValue().getAddresses()).containsExactly(addressGroup);
    assertNotNull(transportInfo1);
        ArgumentCaptor.forClass(CallCredentials.MetadataApplier.class);
  public void enterIdleAfterIdleTimerIsNoOp() {
    if (shutdownNow) {
    verify(transport).newStream(
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    executor.runDueTasks();
  }
    requestConnectionSafely(helper, subchannel1);
    requestConnectionSafely(oobHelper, subchannel);
    verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());
            executorArgumentCaptor.capture(), applierCaptor.capture());

    assertEquals(initialState, channel.getState(false));
    channelBuilder.maxTraceEvents(10);
    assertEquals(1, executor.runDueTasks());
    // Verify the original call was drained

          public int getPriority() {

                  ResolutionResult.newBuilder()
          .setResponseMarshaller(new IntegerMarshaller())
    channelBuilder.binlog = new BinaryLog() {
    assertThat(getStats(channel).channelTrace.events).contains(new ChannelTrace.Event.Builder()
    } else {
          event -> event.description.equals("Service config changed")))
    verify(mockCallListener).onClose(statusCaptor.capture(), any(Metadata.class));
    PolicySelection lbConfigs =
      FakeNameResolverFactory nameResolverFactory =
                new ClientInterceptor() {
        ArgumentMatchers.<ClientStreamTracer[]>any());
      FakeNameResolverFactory.Builder setServers(List<EquivalentAddressGroup> servers) {
      // expected

    if (shouldFail) {
        this.error = error;
      LoadBalancerRegistry.getDefaultRegistry().deregister(mockLoadBalancerProvider);
          ArgumentMatchers.<ClientStreamTracer[]>any());
                Arrays.asList(new SocketAddress() {}, new SocketAddress() {}))))
    transportInfo.listener.transportReady();
      ArgumentCaptor<ResolvedAddresses> resultCaptor =
  }
    MockClientTransportInfo goodTransportInfo = transports.poll();
    Attributes attrs2 = Attributes.newBuilder().set(SUBCHANNEL_ATTR_KEY, "attr2").build();

    channelBuilder.disableRetry();
    call.start(mockCallListener, new Metadata());
        ArgumentMatchers.<ClientStreamTracer[]>any());
    createChannel();
    createChannel();
      assertThat(Throwables.getStackTraceAsString(e.getCause())).contains("kaboom");
      Map<String, Object> defaultServiceConfig =
  }
    createChannel();

      private final SynchronizationContext syncContext;
  }
    assertThat(nameResolverFactory.resolvers).isEmpty();
      FakeNameResolverFactory nameResolverFactory =
        .setSeverity(ChannelTrace.Event.Severity.CT_INFO)
  /**
  @Test
    verify(listener).onClose(captor.capture(), any(Metadata.class));
    verify(task).run();
    oob.shutdownNow();
    LoadBalancerRegistry.getDefaultRegistry().register(mockLoadBalancerProvider);
    when(mockTransportFactory.getScheduledExecutorService())
    FakeNameResolverFactory.FakeNameResolver nameResolver = nameResolverFactory.resolvers.get(0);
        same(SubchannelChannel.WAIT_FOR_READY_ERROR), any(Metadata.class));
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
    FakeNameResolverFactory nameResolverFactory =
          resolved();
    assertEquals(0, balancerRpcExecutor.numPendingTasks());
      verifyNoInteractions(mockCallListener2);

import io.grpc.MethodDescriptor;
        ArgumentCaptor.forClass(ClientStreamListener.class);
      channelBuilder.nameResolverFactory(nameResolverFactory);
    assertNotSame(sub1, sub2);
    verify(mockTransportFactory, never())
      }
    updateBalancingStateSafely(helper, CONNECTING, mockPicker);
        null);
  @Test
      }
        return 5;
    rawServiceConfig.put("methodConfig", Arrays.<Object>asList(methodConfig));
      assertThat(resultCaptor.getValue().getAddresses()).containsExactly(addressGroup);
          return;
    SubchannelStateListener listener2 = mock(SubchannelStateListener.class);
  @Test
    verify(mockCallListener2).onClose(same(server2Error), any(Metadata.class));
    requestConnectionSafely(helper, sub2);

    };
        Metadata.Key.of("token", Metadata.ASCII_STRING_MARSHALLER);
      createChannel();
  @Test
        ImmutableList.of(new EquivalentAddressGroup(new SocketAddress() {}));
    requestConnectionSafely(helper, subchannel1);
    FakeNameResolverFactory nameResolverFactory =
      };
    Attributes attrs1 = Attributes.newBuilder().set(SUBCHANNEL_ATTR_KEY, "attr1").build();
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))
    }
        .newClientTransport(
import static org.mockito.ArgumentMatchers.isA;
          any(Metadata.class));
    createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
          ConfigOrError.fromConfig(managedChannelServiceConfig));
      }
          @Override

        return transportAttrs;
    LoadBalancerRegistry.getDefaultRegistry().register(mockLoadBalancerProvider);
  }
            .setServers(Collections.singletonList(new EquivalentAddressGroup(socketAddress)))

    resolver.resolved();
  }
import org.junit.runners.JUnit4;
    LoadBalancerRegistry.getDefaultRegistry().register(mockLoadBalancerProvider);
        same(method), any(Metadata.class), any(CallOptions.class),
    verify(goodTransportInfo.transport).newStream(
    }
    assertThat(getStats(channel).channelTrace.events).hasSize(prevSize);
    int prevSize = getStats(channel).channelTrace.events.size();
        ArgumentMatchers.<ClientStreamTracer[]>any());
          new FakeNameResolverFactory.Builder(expectedUri)
    call.start(mockCallListener, new Metadata());
    verify(mockLoadBalancer).shutdown();
  public void nameResolverArgsPropagation() {
    // Start RPCs that will be buffered in delayedTransport
    // Since subchannels are shutdown, SubchannelStateListeners will only get SHUTDOWN regardless of
    };
        eq(optionalLabelValues));
  @Test
    transportInfo.listener.transportReady();
    channel.syncContext.execute(() ->
      ArgumentCaptor<ResolvedAddresses> resultCaptor =
    assertThat(getStats(channel).channelTrace.events.get(prevSize))

    verify(mockCallListener, never()).onClose(same(Status.CANCELLED), same(trailers));
  public void idleModeDisabled() {
    verify(mockLoadBalancer).shutdown();
            ArgumentMatchers.<ClientStreamTracer[]>any()))
          .setType(MethodType.UNKNOWN)
          public ClientTransportFactory buildClientTransportFactory() {
      if (!expectedUris.contains(targetUri)) {
    updateBalancingStateSafely(helper, READY, mockPicker);
      public Result selectConfig(final PickSubchannelArgs args) {
    verifyPanicMode(panicReason);
          ServerMethodDefinition<ReqT, RespT> oMethodDef) {
    assertThat(getStats(channel).channelTrace.events.get(size - 1))

import java.util.concurrent.ExecutionException;
    customBuilder.channelz = channelz;
      }
    transportInfo.listener.transportReady();
    call.start(mockCallListener, new Metadata());
    channelBuilder.nameResolverFactory(nameResolverFactory);
          parseConfig("{\"methodConfig\":[{"
    retryPolicy.put("backoffMultiplier", 2D);
      if (!panicExpected) {
    timer.forwardTime(1, TimeUnit.SECONDS);
        }

import io.grpc.ClientCall;
        public ClientStream answer(InvocationOnMock in) throws Throwable {
  @Test
        public void run() {
  }
  public void nameResolverHelper_badConfigFails() {
    EquivalentAddressGroup addressGroup = new EquivalentAddressGroup(
    // Shutdown
    verify(mockLoadBalancer).shutdown();
            same(method), any(Metadata.class), any(CallOptions.class),
    badTransportInfo.listener.transportShutdown(Status.UNAVAILABLE,
import static com.google.common.truth.Truth.assertWithMessage;
    MockClientTransportInfo transportInfo = transports.poll();
        .setDescription("Child Subchannel started")

      assertEquals(1, getStats(channel).callsSucceeded);
    executor.runDueTasks();
    long idleTimeoutMillis = 2000L;
    MockClientTransportInfo transportInfo = transports.poll();
    updateBalancingStateSafely(helper, CONNECTING, mockPicker);
    try {
  @Test
      managedChannelServiceConfig =
    // In this test suite, the channel is always created with idle mode disabled.
    int maxHedgedAttemptsLimit = 3;
      throws Exception {
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
  private ArgumentCaptor<CallOptions> callOptionsCaptor;
    Context origCtx = ctx.attach();
  @Test
    LoadBalancerRegistry.getDefaultRegistry().register(mockLoadBalancerProvider);
            .setServers(Collections.singletonList(addressGroup))
    verifyNoInteractions(mockCallListener, mockCallListener2);
    assertThat(headers.getAll(metadataKey)).containsExactly(callCredValue);
      };
   */
  public void notUseDefaultImmediatelyIfEnableLookUp() throws Exception {

    transportListener.transportReady();
          public SwapChannelCredentialsResult answer(InvocationOnMock invocation) {
    channelBuilder.enableRetry();
    Status server2Error = Status.UNAVAILABLE.withDescription("Server2 failed to connect");

            channel.exitIdleMode();
  @Test

        autoConfiguredLoadBalancerFactory);
  @Test
            + "\"name\":[{\"service\":\"service\"}],"


    nameResolverFactory.resolvers.get(0).listener.onResult(resolutionResult2);
    Subchannel subchannel =
    assertEquals(IDLE, channel.getState(true));
    Status resolutionError = Status.UNAVAILABLE.withDescription("Resolution failed");
  @Test
  public void addressResolutionError_noPriorNameResolution_usesDefaultServiceConfig()
    channel.resetConnectBackoff();

    assertThat(getStats(channel).channelTrace.events).contains(new ChannelTrace.Event.Builder()
    Subchannel subchannel =
    channelBuilder.nameResolverFactory(nameResolverFactory);
        }
    assertThat(coe.getError().getCode()).isEqualTo(Code.UNKNOWN);
  }
              listener.onResult2(
  public void channelTracing_serviceConfigChange_usesListener2OnResult2() throws Exception {
      this.resolvedAtStart = resolvedAtStart;
              .setServers(ImmutableList.of(addressGroup)).build();
  @Mock
    updateBalancingStateSafely(helper, READY, mockPicker);
    updateBalancingStateSafely(helper, READY, mockPicker);
        .idleTimeout(ManagedChannelImplBuilder.IDLE_MODE_MAX_TIMEOUT_DAYS, TimeUnit.DAYS)
  }

    public String getDefaultScheme() {
    // Make the transport available
      verify(mockLoadBalancer).shutdown();
                })
        .setAddresses(Collections.singletonList(
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    // Configure the picker so that first RPC goes to delayed transport, and second RPC goes to
        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
    };
    assertSame(Status.Code.UNAVAILABLE, statusCaptor.getValue().getCode());
  }

    createChannel();
        new FakeCallCredentials(metadataKey, oobChannelCredValue));
  @Test
    verify(badTransportInfo.transport, times(0)).newStream(
        .setDescription("Entering CONNECTING state with picker: mockPicker")
  }
    // shutdown() has a delay
    shutdownSafely(helper, subchannel1);
              + "\"name\":[{\"service\":\"SimpleService1\"}],"
    subtestFailRpcFromBalancer(true, true, true);
    Map<String, Object> rawServiceConfig = new HashMap<>();

            any(TransportLogger.class));
    channelBuilder.nameResolverFactory(nameResolverFactory);

    }

import io.grpc.ClientTransportFilter;
    call.start(mockCallListener, headers);
      ClientCall.Listener<Integer> listener, Status.Code code, Throwable cause) {
    // Second RPC, will be assigned to the real transport
      Status error;
    // ... which makes the subchannel enter TRANSIENT_FAILURE. The last error Status is propagated
            Subchannel s = helper.createSubchannel(CreateSubchannelArgs.newBuilder()
            + "\"name\":[{\"service\":\"service\"}],"
    verifyNoMoreInteractions(mockCallListener2);
    assertEquals(0, timer.numPendingTasks());


                .setAddresses(addresses)
    try {
        return 5;
          @Override
    assertThat(getStats(channel).channelTrace.events).hasSize(prevSize + 1);

    }
    transportInfo.listener.transportReady();
            new ClientInterceptor() {
    transportListener.transportShutdown(Status.OK, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);

                    return next.newCall(method, callOptions);
        Collections.singletonList(
                  CallOptions callOptions,
        channel.newCall(method, CallOptions.DEFAULT.withoutWaitForReady());
    prevSize = getStats(channel).channelTrace.events.size();
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, stateListener2);
        autoConfiguredLoadBalancerFactory);
    assertNull(channelz.getRootChannel(channel.getLogId().getId()));
        ArgumentMatchers.<ClientStreamTracer[]>any());
    // This call doesn't involve delayed transport
      channelBuilder.nameResolverFactory(nameResolverFactory);
    channelBuilder.nameResolverFactory(


        .thenReturn(PickResult.withError(pickError));
    // so that we can verify that the context is explicitly attached before calling newStream() and

    transportInfo1.listener.transportShutdown(Status.UNAVAILABLE,
    ClientCall<String, Integer> call = channel.newCall(method, callOptions);
          }
                .setAddresses(servers)
  private boolean requestConnection = true;
              new FakeNameResolverFactory.Builder(expectedUri)
    verifyNoMoreInteractions(stateListener1, stateListener2);
    Subchannel subchannel1 =
        public Void answer(InvocationOnMock in) throws Throwable {
        same(method), any(Metadata.class), same(callOptions),

    // Get the helper created on exiting idle
        same(method), same(headers), callOptionsCaptor.capture(),
  private void channelsAndSubchannels_instrumented0(boolean success) throws Exception {
        ArgumentMatchers.<ClientStreamTracer[]>any());
    assertThat(headers.getAll(metadataKey))
          credsApplyContexts.add(Context.current());
        .setAddresses(Collections.singletonList(
  public void channelTracing_nameResolvedEvent_zeorAndNonzeroBackends_usesListener2onResult2()
        ArgumentMatchers.<ClientStreamTracer[]>any());
  private ArgumentCaptor<Status> statusCaptor;
      LoadBalancerRegistry.getDefaultRegistry().deregister(mockLoadBalancerProvider);
    final NameResolver noopResolver = new NameResolver() {
  }
    timer.forwardNanos(TimeUnit.MILLISECONDS.toNanos(idleTimeoutMillis));
    ClientTransport mockTransport = transportInfo.transport;
    // channel still appears
      future2.get();
    Subchannel subchannel =

    assertFalse(stateChanged.get());
    when(mockLoadBalancer.acceptResolvedAddresses(isA(ResolvedAddresses.class))).thenReturn(
    List<EquivalentAddressGroup> servers = new ArrayList<>();
      nameResolverFactory.nextConfigOrError.set(

        ConfigOrError.fromConfig(managedChannelServiceConfig));
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    createChannel();
    assertNotSame(attrs1, attrs2);
  }
    channelBuilder.directExecutor();
  @Test
      };
import static junit.framework.TestCase.assertNotSame;

    transportInfo.listener.transportReady();
  public void transportFilters() {
    Subchannel subchannel =
    assertEquals(0, executor.numPendingTasks());
                Arrays.asList(new SocketAddress() {}, new SocketAddress() {}))))
  @Test
    if (channel != null) {
    verifyNoInteractions(mockCallListener);
        .build());

    nameResolverFactory.nextConfigOrError.set(
    // state.
            any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
  }
      verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    verify(mockTransportFactory)
        .setTimestampNanos(timer.getTicker().read())
    prevSize = getStats(channel).channelTrace.events.size();
      SynchronizationContext syncContext;
import io.grpc.ProxyDetector;
  }
      LoadBalancerRegistry.getDefaultRegistry().deregister(mockLoadBalancerProvider);
    final ClientStreamTracer tracer1 = new ClientStreamTracer() {};

    call.start(mockCallListener, headers);

    Subchannel subchannel2 =
  @After
    ArgumentCaptor<ClientStreamListener> streamListenerCaptor =
        TARGET, InsecureChannelCredentials.create(),
      ManagedChannelImpl managedChannel;
    final class FakeNameResolver extends NameResolver {
    channelBuilder.disableServiceConfigLookUp();
    channelBuilder.maxTraceEvents(10);
    verify(ti2.transport).shutdownNow(any(Status.class));
      @Override
    assertThat(snippetPassed.get()).isTrue();
    transportInfo = transports.poll();
    streamListener.closed(Status.CANCELLED, PROCESSED, trailers);
                      .setServers(ImmutableList.of(addressGroup)).build();

      channelBuilder.nameResolverFactory(nameResolverFactory);
    ManagedChannel resolvedOobChannel = null;

      public PickResult pickSubchannel(PickSubchannelArgs args) {
  @Test

    call.start(mockCallListener, new Metadata());
      assertEquals(0, getStats(subchannel).callsSucceeded);
            .build());
        parseConfig("{\"loadBalancingConfig\": [{\"round_robin\": {}}]}");
import org.junit.runner.RunWith;
          .get(LoadBalancer.ATTR_HEALTH_CHECKING_CONFIG))
    assertEquals(initialRefreshCount + 1, resolver.refreshCalled);
    assertEquals(1, callExecutor.runDueTasks());
  }
    assertTrue(channel.isTerminated());
        return (resolver = new FakeNameResolver(args));
      nameResolverFactory.nextConfigOrError.set(

            listener.onResult2(
    Runnable onStateChanged = new Runnable() {
  public void loadBalancerThrowsInHandleResolvedAddresses() {
      nameResolverFactory.nextConfigOrError.set(
          new FakeNameResolverFactory.FakeNameResolver(targetUri, error, args);
    Map<String, Object> rawServiceConfig =
        .build();
  @Test
  @Test
    ClientCall<String, Integer> call2 = channel.newCall(method, CallOptions.DEFAULT);
      throws Exception {
        TimeUnit.MILLISECONDS.toNanos(400));//sleep not precise
  private final FakeClock balancerRpcExecutor = new FakeClock();
    Metadata headers = new Metadata();
    call2.start(mockCallListener2, new Metadata());
      assertThat(resultCaptor.getValue().getAddresses()).containsExactly(addressGroup);
    requestConnectionSafely(helper, subchannel);
    verify(mockTransport, never()).newStream(
    }
      nameResolverFactory.allResolved();
    return (Map<String, Object>) JsonParser.parse(json);
    timer.forwardTime(ManagedChannelImpl.SUBCHANNEL_SHUTDOWN_DELAY_SECONDS, TimeUnit.SECONDS);
      }
                      + "}]}");
        @Override

    verify(stateListener2).onSubchannelState(ConnectivityStateInfo.forNonError(SHUTDOWN));
  private Executor offloadExecutor;
  public void idleTimeoutAndReconnect() {
  @Test
        maxRetryAttemptsLimit,
  }
    verify(mockTransport).newStream(
            helper, addressGroup, Attributes.EMPTY, subchannelStateListener);

        .setSeverity(Severity.CT_ERROR)
        .nameResolverFactory(
    int maxRetryAttemptsLimit = 2;
    ProxyDetector neverProxy = new ProxyDetector() {
    // Simulate name resolution results
  }
      };
        @Override
    createChannel();

  public void panic_whenIdle() {
    assertFalse(stateChanged.get());

    helper = helperCaptor.getValue();
                .build()));
    assertSame(server2Error, stateInfoCaptor.getValue().getStatus());
    ManagedChannelServiceConfig cfg = (ManagedChannelServiceConfig) coe.getConfig();
    assertEquals(CONNECTING, getStats(subchannel).state);
    Object fakeLbConfig = new Object();
      ManagedChannelServiceConfig managedChannelServiceConfig =
      assertThat(resultCaptor.getValue().getAttributes()

import static io.grpc.PickSubchannelArgsMatcher.eqPickSubchannelArgs;
      assertThat(channel.hasThrottle()).isTrue();
        this.servers = servers;


      }
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    createChannel();
              .set(InternalConfigSelector.KEY, mock(InternalConfigSelector.class))
    channelBuilder.nameResolverFactory(nameResolverFactory);
    requestConnectionSafely(helper, subchannel);
        return null;
        }
  public void subchannels() {

      boolean resolvedAtStart = true;
        balancerRpcExecutorPool, timer.getStopwatchSupplier(),
  private static final MethodDescriptor<String, Integer> method =
      assertFalse(resolver.shutdown);

      });

        resolved();
        channel.newCall(method, CallOptions.DEFAULT.withWaitForReady());
        new AutoConfiguredLoadBalancerFactory(registry, MOCK_POLICY_NAME);
      }

    // This is from the first call
  @Mock
    // A typical LoadBalancer would create a picker with error
    }

    verify(mockSink2).addLongCounter(eq(counter), eq(10L), eq(requiredLabelValues),

    verify(mockTransport).newStream(

    assertThat(callOptionsCaptor.getValue().isWaitForReady()).isTrue();

        return "fake";
    // Verify that the normal channel has call creds, to validate configuration
          @Override
        .newClientTransport(
          assertSame(addressGroup, sub1.getAddresses());
    verify(mockTransportFactory, never())
  @SuppressWarnings("unchecked")
    channel.syncContext.execute(
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
      public void transportTerminated(Attributes transportAttrs) {
    verify(mockTransportFactory)
import static org.mockito.Mockito.when;
  }

import java.util.concurrent.BlockingQueue;
        ArgumentMatchers.<ClientStreamTracer[]>any());
    assertThat(subchannelEags).isEqualTo(ImmutableList.of(addressGroup));
    channelBuilder.nameResolverFactory(nameResolverFactory);

import io.grpc.internal.ManagedChannelImplBuilder.ClientTransportFactoryBuilder;

    timer.forwardNanos(TimeUnit.MILLISECONDS.toNanos(idleTimeoutMillis));
    channelsAndSubchannels_instrumented0(false);
    Subchannel subchannel =
      Map<String, Object> rawServiceConfig =
    Helper oobHelper = helperCaptor.getValue();
              .setServers(ImmutableList.of(addressGroup)).build();
          .thenReturn(PickResult.withSubchannel(subchannel));
    verify(mockLoadBalancerProvider).newLoadBalancer(any(Helper.class));
    transportListener.transportReady();
      final URI targetUri;
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    assertTrue(channel.isTerminated());
    FakeNameResolverFactory nameResolverFactory =
  }
    inOrder.verify(subchannelStateListener).onSubchannelState(stateInfoCaptor.capture());
 * distributed under the License is distributed on an "AS IS" BASIS,
        new Runnable() {
    ClientCall<String, Integer> call2 = channel.newCall(method, callOptions);
    @Override
    when(mockTransport.newStream(

        factory.resolver.listener.onResult2(
          ArgumentCaptor.forClass(ResolvedAddresses.class);
        refreshCalled++;
    call.start(mockCallListener, new Metadata());
  }
      .setDefaultPort(447)
import io.grpc.CallCredentials;
    createChannel();
              + "\"name\":[{\"service\":\"SimpleService2\"}],"
                    .setAddresses(addresses)
  @Test
              .build());
    when(mockTransport.newStream(
    assertEquals(IDLE, channel.getState(true));
    channel.syncContext.execute(() ->
    doThrow(ex).when(mockLoadBalancer).acceptResolvedAddresses(any(ResolvedAddresses.class));
      public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {

            .setServers(Collections.singletonList(new EquivalentAddressGroup(socketAddress)))
    channelBuilder.nameResolverFactory(nameResolverFactory);

    updateBalancingStateSafely(helper, READY, mockPicker);

      return new BackoffPolicy() {
    assertEquals(0, getStats(channel).callsFailed);
    registry.register(mockLoadBalancerProvider);
    verify(mockStream2).start(streamListenerCaptor.capture());
import io.grpc.internal.TestUtils.MockClientTransportInfo;
      createChannel();
    channelBuilder.maxTraceEvents(10);
  }
    createChannel();
        ArgumentMatchers.<ClientStreamTracer[]>any());
  public void panic_atStart() {
    ClientCall<String, Integer> call = sChannel.newCall(method, CallOptions.DEFAULT);
    call1.start(mockCallListener, new Metadata());
    // RPCs fail immediately
      @Override
    channel.shutdown();

    List<SocketAddress> resolvedAddrs = Arrays.asList(badAddress, goodAddress);
    ManagedChannelServiceConfig cfg = (ManagedChannelServiceConfig) coe.getConfig();
        this.error = error;
            .build();


  public void oobChannelHasNoChannelCallCredentials() {
        this.listener = listener;
      assertThat(resultCaptor.getValue().getAddresses()).containsExactly(addressGroup);
      boolean shutdown;
    verify(mockTransportFactory)
    executor.runDueTasks();

    timer.forwardTime(5, TimeUnit.SECONDS);
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
  }
    createChannel();
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
    createChannel();
  public void startCallBeforeNameResolution() throws Exception {
      @Override
    assertSame(CONNECTING, stateInfoCaptor.getAllValues().get(0).getState());
  @Mock
    assertTrue(channel.isTerminated());
    final AtomicBoolean snippetPassed = new AtomicBoolean(false);
      assertFalse(nameResolverFactory.resolvers.get(0).shutdown);
    channelBuilder.nameResolverFactory(nameResolverFactory);
  @Test
    final class FakeNameResolver extends NameResolver {
    ResolutionResult resolutionResult2 = ResolutionResult.newBuilder().setAddresses(
    final List<EquivalentAddressGroup> subchannelEags = new ArrayList<>();
      public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {
    assertFalse(channelz.containsSubchannel(channel.getLogId()));
      for (FakeNameResolverFactory.FakeNameResolver resolver : resolvers) {
    createChannel();
    MockClientTransportInfo transportInfo = transports.poll();
    MockClientTransportInfo transportInfo = transports.poll();
import static io.grpc.internal.UriWrapper.wrap;
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
      if (resolvedOobChannel != null) {
    nameResolverFactory.resolvers.get(0).listener.onError(Status.INTERNAL);
    if (success) {
    assertThat(resolvedAddressCaptor.getValue().getAddresses()).containsExactly(addressGroup);
                .setAddresses(addressGroup)
    Channel sChannel = subchannel.asChannel();
    ResolutionResult resolutionResult2 = ResolutionResult.newBuilder()
            .setDescription("Service config changed")

  @Test
      public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> interceptCall(
      };
  public void delayedNameResolution() throws Exception {
  }

    assertThat(coe.getError()).isNotNull();
        parser.parseServiceConfig(ImmutableMap.of("loadBalancingConfig", ImmutableList.of()));
  }
    // Subchannel must be READY when creating the RPC.
        return ClientInterceptors.intercept(channel,
    LoadBalancerRegistry.getDefaultRegistry().deregister(mockLoadBalancerProvider);
    final boolean resolvedAtStart;
      }
        .isEmpty();
        @Override public String toString() {
  @Test

import io.grpc.CallOptions;
    rawServiceConfig.put("methodConfig", Arrays.<Object>asList(methodConfig));
        Attributes.newBuilder().set(InternalConfigSelector.KEY, configSelector).build());
      final Helper helper, final ConnectivityState state, final SubchannelPicker picker) {

      verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
  @Test
    channelBuilder.nameResolverFactory(
    URI oobUri = new URI(oobTarget);
    updateBalancingStateSafely(helper, CONNECTING, mockPicker);
    Subchannel subchannel =
  @Mock
    verify(mockSink1).addLongCounter(eq(counter), eq(10L), eq(requiredLabelValues),
  public void nameResolverHelper_noConfigChosen() {
    LoadBalancerRegistry.getDefaultRegistry().register(mockLoadBalancerProvider);
    FakeNameResolverFactory(
    configureBuilder(channelBuilder);
    List<String> requiredLabelValues = ImmutableList.of("testMethod");
    verify(mockLoadBalancerProvider).newLoadBalancer(any(Helper.class));
  private final SocketAddress socketAddress =
            .setServers(Collections.singletonList(new EquivalentAddressGroup(resolvedAddrs)))
    LoadBalancerRegistry registry = new LoadBalancerRegistry();

        .disableRetry() // irrelevant to what we test, disable retry to make verification easy
        }
      future2.get();
    }
    assertEquals(IDLE, channel.getState(false));
    verify(mockLoadBalancer).shutdown();
      @Override
    subtestCallsAndShutdown(true, false);
    AutoConfiguredLoadBalancerFactory autoConfiguredLoadBalancerFactory =
      SubchannelPicker picker2 = mock(SubchannelPicker.class);
    when(mockTransportFactory.getSupportedSocketAddressTypes()).thenReturn(Collections.singleton(
    ti1.listener.transportShutdown(Status.UNAVAILABLE.withDescription("shutdown now"),
      ManagedChannelImpl.getNameResolver(

    });
import io.grpc.InternalChannelz.ChannelTrace.Event.Severity;
import java.util.HashMap;
    channel.enterIdle();
    createChannel();
    assertEquals(SHUTDOWN, getStats(subchannel).state);
      }

    assertTrue(resolver.shutdown);
    createChannel();
      verify(mockTransport).newStream(
        new FakeBackoffPolicyProvider(),

              .setServers(ImmutableList.of(addressGroup)).build();
    SubchannelPicker picker2 = mock(SubchannelPicker.class);
  @Test
        @Override
        .build());
    final List<EquivalentAddressGroup> addresses =
  @Test
      assertThat(e).hasMessageThat().isEqualTo("Not called from the SynchronizationContext");
import io.grpc.LoadBalancer.PickResult;
            eq(clientTransportOptions),


    InternalConfigSelector configSelector = new InternalConfigSelector() {
    resolver.listener.onError(resolutionError);
        (AbstractSubchannel) createSubchannelSafely(
        same(method), same(headers), same(callOptions),
    verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());
  private URI expectedUri;
        .setAddresses(Collections.singletonList(
    verify(mockTransportFactory)
    channelBuilder.disableRetry();
    NameResolverProvider nameResolverProvider =
    ti1.listener.transportTerminated();
          }
    assertThat(args).isNotNull();
import static com.google.common.truth.Truth.assertThat;
    };
    createChannel();
import com.google.common.util.concurrent.SettableFuture;
    verify(mockTransport).newStream(
            .build());
    executor.runDueTasks();
          .setRequestMarshaller(new StringMarshaller())
        CallOptions.DEFAULT.withDeadlineAfter(5, TimeUnit.SECONDS));
    List<EquivalentAddressGroup> servers = new ArrayList<>();
    ClientStreamTracer tracer = mock(ClientStreamTracer.class);
  public void metricRecorder_fromNameResolverArgs_recordsToMetricSink() {
    Metadata headers = new Metadata();
            + "\"waitForReady\":true}]}");
    ClientStream mockStream = mock(ClientStream.class);
    requestConnectionSafely(helper, subchannel);
    // backoff ends
        new FakeNameResolverFactory.Builder(expectedUri).setResolvedAtStart(false).build());
            .setDescription("Service config look-up disabled, using default service config")
      nameResolverFactory.nextConfigOrError.set(
    try {
    assertEquals(TRANSIENT_FAILURE, stateInfoCaptor.getValue().getState());
    assertThat(subchannel.toString()).isNotNull();
                .setAttributes(attrs)

    try {

      LoadBalancerRegistry.getDefaultRegistry().deregister(mockLoadBalancerProvider);
    MockClientTransportInfo transportInfo = transports.poll();
      assertThat(resultCaptor.getValue().getAddresses()).containsExactly(addressGroup);
    verify(stateListener1).onSubchannelState(ConnectivityStateInfo.forNonError(SHUTDOWN));

        new AutoConfiguredLoadBalancerFactory("pick_first");
    ctx.detach(origCtx);
    // No more callback should be delivered to LoadBalancer after it's shut down

                      + "}]}");

    Map<String, Object> methodConfig = new HashMap<>();

          parseConfig("{\"methodConfig\":[{"
              + "\"name\":[{\"service\":\"SimpleService1\"}],"
    Map<String, Object> methodConfig = new HashMap<>();
      assertThat(Throwables.getStackTraceAsString(e.getCause())).contains("deadline");
      public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {
    verify(mockTransportFactory, times(2))
        return "FakeNameResolver";
  }
    FakeNameResolverFactory nameResolverFactory =
    LoadBalancerRegistry.getDefaultRegistry().register(mockLoadBalancerProvider);
    verify(mockTransportFactory)
      assertEquals(1, getStats(subchannel).callsFailed);

    AbstractSubchannel subchannel =
    FakeNameResolverFactory nameResolverFactory =
        ImmutableMap.<String, Object>of(),
    // Channel will stay in TRANSIENT_FAILURE. getState(true) will not revive it.
        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
    } finally {
    createChannel();
  }
      @Override
    try {

      fail("Should throw");
          .build());
    Metadata headers = new Metadata();
    @Override
          @Override

        ResolutionResult.Builder builder =
    verify(mockLoadBalancerProvider).newLoadBalancer(any(Helper.class));
    ClientStreamTracer.Factory factory = mock(ClientStreamTracer.Factory.class);
    // Start the call
    CallOptions callOptions = CallOptions.DEFAULT.withStreamTracerFactory(factory1);
    }
    transportInfo.listener.transportReady();
    AbstractSubchannel subchannel =
    List<SocketAddress> resolvedAddrs = Arrays.asList(addr1, addr2);
    executor.runDueTasks();
    assertSame(READY, stateInfoCaptor.getAllValues().get(1).getState());
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, stateListener1);
    };
    call3.start(mockCallListener3, headers2);
    executor.runDueTasks();
          return noopResolver;
        () -> nameResolverFactory.resolvers.get(0).listener.onResult2(resolutionResult2));
          ArgumentCaptor.forClass(ResolvedAddresses.class);
    verify(mockTransportFactory, times(2))
        }
  public void pickSubchannelAddOptionalLabel_callsTracer() {
    verifyNoMoreInteractions(stateListener1, stateListener2);
        return "fake-authority";
        public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {
        .thenReturn(mockStream);
    // updateAddresses()
      nameResolverFactory.nextConfigOrError.set(
    hedgingPolicy.put("nonFatalStatusCodes", Arrays.<Object>asList("UNAVAILABLE"));

    // The subchannel doesn't matter since this isn't called
    channelBuilder = new ManagedChannelImplBuilder(
    NameResolverProvider nameResolverProvider = new NameResolverProvider() {

        .build();
            ArgumentMatchers.<ClientStreamTracer[]>any()))
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
            subchannelEags.addAll(subchannel.getAllAddresses());
        new FakeNameResolverFactory.Builder(expectedUri)
            .set(ATTR_AUTHORITY_OVERRIDE, "resolver.override.authority")
      // expected
    assertThat(coe.getError()).isNull();
  }
            return serviceAuthority;
        this.expectedUris = Collections.unmodifiableList(Arrays.asList(expectedUris));
            same(method), any(Metadata.class), any(CallOptions.class),
    channelBuilder

      assertThat(resultCaptor.getValue().getAttributes().get(InternalConfigSelector.KEY)).isNull();
        createManagedChannelServiceConfig(rawServiceConfig, lbConfigs);
            .build();
      FakeNameResolverFactory nameResolverFactory =
      Map<String, Object> rawServiceConfig =
        .newClientTransport(


    ClientStreamTracer.Factory factory1 = new ClientStreamTracer.Factory() {

  public void subchannelChannel_failWaitForReady() {
  }


  public void panic_whenTransientFailure() {
      new SocketAddress() {
    transportInfo1.listener.transportShutdown(Status.UNAVAILABLE,
    }
          return "fake-authority";

          same(method), same(headers), same(CallOptions.DEFAULT),
  public void balancerRefreshNameResolution() {
        "channel.isTerminated() is expected to be true but was false",
    updateBalancingStateSafely(oobHelper, READY, mockPicker2);
        });
      assertThat(resultCaptor.getValue().getAttributes().get(InternalConfigSelector.KEY)).isNull();
      createChannel();
    // After call is moved out of delayed transport, LoadBalancer, NameResolver and the transports
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))
            new EquivalentAddressGroup(
    verify(mockTransportFactory)
      ArgumentCaptor<ResolvedAddresses> resultCaptor =

                Arrays.asList(new SocketAddress() {}, new SocketAddress() {}))))
  @Test
  }

    requestConnectionSafely(oobHelper, subchannel);

    } finally {

    requestConnectionSafely(helper, subchannel);
import io.grpc.IntegerMarshaller;
    requestConnectionSafely(helper, subchannel);
  public void cleanUp() {
            ArgumentMatchers.<ClientStreamTracer[]>any()))
        nameResolverFactory.resolvers.get(0).listener.onResult2(
  @Captor
    channelBuilder.executor(MoreExecutors.directExecutor());
    SubchannelPicker mockPicker2 = mock(SubchannelPicker.class);
        tracersCaptor.capture());
    requestConnectionSafely(helper, subchannel2);
  public void enableServiceConfigLookUp_resolverReturnsNoConfig_withDefaultConfig()
                .setAttributes(attrs)
  public void newCallWithConfigSelector() {
        }
  public void channelStat_callStarted() throws Exception {
    updateBalancingStateSafely(helper, READY, mockPicker);
public class ManagedChannelImplTest {
  }

                      .setServers(ImmutableList.of(addressGroup)).build();
    assertFalse(channel.isTerminated());

    try {
    Subchannel subchannel2 =
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(
  public void subchannelChannel_normalUsage() {
    assertTrue(channel.isShutdown());
    public NameResolver newNameResolver(final URI targetUri, NameResolver.Args args) {
    FakeNameResolverFactory.FakeNameResolver resolver = nameResolverFactory.resolvers.get(0);
    assertThat(getStats(channel).channelTrace.events.get(prevSize))
    final SocketAddress badAddress = new SocketAddress() {
    SubchannelStateListener stateListener2 = mock(SubchannelStateListener.class);
      final Helper helper, final EquivalentAddressGroup addressGroup, final Attributes attrs,

  }
    MockClientTransportInfo transportInfo = transports.poll();
        PickResult.withSubchannel(subchannel));
      .setScheduledExecutorService(new FakeClock().getScheduledExecutorService())
        new FakeNameResolverFactory.Builder(expectedUri).build();
    ManagedClientTransport.Listener transportListener = transportInfo.listener;

    assertEquals(executor.getTicker().read(), getStats(channel).lastCallStartedNanos);
    channel.shutdown();
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
        .thenReturn(drop ? PickResult.withDrop(status) : PickResult.withError(status));
        .setTimestampNanos(timer.getTicker().read())
            mockLoadBalancerProvider, fakeLbConfig);
    nameResolverFactory.resolvers.get(0).listener.onResult(resolutionResult3);

    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))
import io.grpc.Attributes;
            .build());
    call2.start(mockCallListener2, new Metadata());
          Channel next) {
    updateBalancingStateSafely(helper, READY, mockPicker);
            ArgumentMatchers.<ClientStreamTracer[]>any()))
            .build();
import io.grpc.stub.ClientCalls;
                .build());
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
            helper.refreshNameResolution();
        .thenReturn(PickResult.withSubchannel(subchannel));
        channelBuilder, mockTransportFactory, wrap(expectedUri), nameResolverFactory,
    streamListenerCaptor.getValue().closed(
  @Mock
    // Establish a connection
      }
    final Subchannel sub2 = createSubchannelSafely(helper, addressGroup, attrs2, listener2);

    channelBuilder.disableRetry();

import io.grpc.internal.ServiceConfigUtil.PolicySelection;
          @Override
    ConnectionClientTransport mockTransport = transportInfo.transport;
    verify(executorPool, never()).returnObject(any());
    NameResolver nameResolver = ManagedChannelImpl.getNameResolver(
    verifyCallListenerClosed(mockCallListener, Status.Code.INTERNAL, panicReason);
    createChannel();
        .thenReturn(timer.getScheduledExecutorService());


      verify(mockTransport).shutdownNow(ManagedChannelImpl.SHUTDOWN_NOW_STATUS);
      LoadBalancerRegistry.getDefaultRegistry().deregister(mockLoadBalancerProvider);

      public void close() throws IOException {

    List<EquivalentAddressGroup> servers = new ArrayList<>();
            .build());


    };
    call2.start(mockCallListener2, new Metadata());
    assertEquals(0, terminationCallbackCalled.get());
    assertEquals(CONNECTING, getStats(channel).state);
    verify(mockStream).start(any(ClientStreamListener.class));
    channelBuilder.enableRetry();
      int numExpectedTasks = nameResolutionExpectedToFail ? 1 : 0;
    nameResolverFactory.resolvers.get(0).listener.onError(Status.INTERNAL);
        new FakeBackoffPolicyProvider(),
  }
        .newClientTransport(
        new FakeNameResolverFactory.Builder(expectedUri)
  }
        .newClientTransport(
      new ClientTransportOptions()
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, stateListener2);
    channel.shutdown();
    MockClientTransportInfo transportInfo2 = transports.poll();

        channel.newCall(method, CallOptions.DEFAULT.withoutWaitForReady());
            new FakeNameResolverFactory.Builder(URI.create("fake://oobauthority/")).build())
  }

    final LinkedList<Context> newStreamContexts = new LinkedList<>();
    public boolean isAvailable() {
        });

    assertEquals(0, nameResolver.refreshCalled);
    assertEquals(IDLE, channel.getState(false));
    transportListener.transportReady();
  @Test
            .build());
import static org.mockito.Mockito.verifyNoInteractions;
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))
      public <ReqT, RespT> ServerMethodDefinition<?, ?> wrapMethodDefinition(
            .build();
    verify(mockTransportFactory)
              .build());
        });
    requestConnectionSafely(helper, subchannel);

import org.junit.Before;
            ResolutionResult.newBuilder()
import io.grpc.ClientStreamTracer;
    try {
    assertFalse(channelz.containsClientSocket(transportInfo.transport.getLogId()));
      @Override
      updateBalancingStateSafely(helper, READY, picker2);
    requestConnectionSafely(helper, sub1);
  }
    final class FakeNameResolverFactory2 extends NameResolver.Factory {
  @Test
  }
            mockLoadBalancerProvider, null));
    ClientStream mockStream = mock(ClientStream.class);
    }
import io.grpc.LoadBalancerProvider;
    ListenableFuture<Void> future1 = ClientCalls.futureUnaryCall(call1, null);
      assertEquals(DEFAULT_PORT, args.getDefaultPort());
    assertThat(cfg.getMethodConfig(method)).isEqualTo(

      }


    }
    createChannel(interceptor);
    channelBuilder.maxTraceEvents(10);
            .build());
    when(mockTransport.newStream(


  public void waitForReadyRpcImmuneFromErrorFromBalancer() {
        syncContext.execute(() -> listener.onResult(builder.build()));
        .newClientTransport(
    channelBuilder.addMetricSink(mockSink2);
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    // the transport states.
    call.start(mockCallListener, headers);
      ArgumentCaptor<ResolvedAddresses> resultCaptor =
    ScParser parser = new ScParser(
        new FakeNameResolverFactory.Builder(expectedUri).setResolvedAtStart(false).build());
    assertThat(coe.getError().getDescription()).contains("failed to parse service config");
        nameResolverFactory.resolvers.get(0).listener.onResult(resolutionResult2));

        channelBuilder, mockTransportFactory, wrap(expectedUri), nameResolverProvider,
              new FakeNameResolverFactory.Builder(expectedUri)
  public void updateBalancingStateDoesUpdatePicker() {
        .isEqualTo(new ChannelTrace.Event.Builder()
import static org.junit.Assert.assertNotEquals;
      Attributes.Key.create("subchannel-attr-key");
    assertThat(realDelay).isAtLeast(
    updateBalancingStateSafely(helper2, READY, mockPicker);
      Map<String, Object> defaultServiceConfig =
      assertThat(resultCaptor.getValue().getAddresses()).containsExactly(addressGroup);
        new UnsupportedClientTransportFactoryBuilder(), new FixedPortProvider(DEFAULT_PORT));
    call2.start(mockCallListener2, headers);
    ClientCall<String, Integer> call = channel.newCall(
  }

    channelBuilder
      callOptions = callOptions.withoutWaitForReady();
    verify(ti1.transport).shutdownNow(any(Status.class));

    createChannel();
        TimeUnit.SECONDS.toNanos(ManagedChannelImpl.SUBCHANNEL_SHUTDOWN_DELAY_SECONDS));
            Collections.singletonList(
  }
    assertThat(getStats(channel).channelTrace.events).hasSize(prevSize + 1);
    requestConnection = false;
    prevSize = getStats(channel).channelTrace.events.size();
        parseConfig("{\"methodConfig\":[{"
    channelBuilder.channelz = channelz;
    channelBuilder.nameResolverFactory(nameResolverFactory);

    Subchannel sub2 =
  }
      public void run() {
import java.util.concurrent.Executor;

            subchannel.requestConnection();
        CallOptions.DEFAULT.withExecutor(callExecutor.getScheduledExecutorService());

    methodConfig.put("name", Arrays.<Object>asList(name));

      nameResolverFactory.nextConfigOrError.set(

  @Test
    AbstractSubchannel subchannel =
      assertEquals(0, getStats(channel).callsSucceeded);
        .setDescription("Subchannel for [[[test-addr]/{}]] created")
    ArgumentCaptor<ClientStreamListener> streamListenerCaptor =
        parseConfig("{\"methodConfig\":[{"
    Status resolutionError = Status.UNAVAILABLE.withDescription("Resolution failed");
        createManagedChannelServiceConfig(rawServiceConfig, null);
    verifyPanicMode(ex);

            .setDescription("Service config changed")
    requestConnectionSafely(helper, subchannel);
    FakeNameResolverFactory nameResolverFactory =

          parseConfig("{\"methodConfig\":[{"
    // call
        },
      @Override
    Long realDelay = callOptionsCaptor.getValue().getOption(NAME_RESOLUTION_DELAYED);
    assertThat(getStats(channel).channelTrace.events).contains(new ChannelTrace.Event.Builder()
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    assertEquals("testValue", testKey.get());
      .build();
    ManagedChannelServiceConfig managedChannelServiceConfig =
        public String toString() {
    }
        readyCallbackCalled.incrementAndGet();
    call.halfClose();
    @Override
    channel.syncContext.execute(new Runnable() {
    ((TransportProvider) subchannel.getInternalSubchannel()).obtainActiveTransport();
    stateChanged.set(false);

    channelBuilder.nameResolverFactory(nameResolverFactory);
    } catch (UnsupportedOperationException e) {
    assertEquals("testValue", testKey.get(newStreamContexts.poll()));
    channelBuilder.nameResolverFactory(
      int refreshCalled;
    // Connecting to server1, which will fail
    final AtomicInteger terminationCallbackCalled = new AtomicInteger(0);
      public String getDefaultScheme() {
        ArgumentMatchers.<ClientStreamTracer[]>any());

    ManagedClientTransport.Listener transportListener = transportInfo.listener;
import java.util.Map;
        syncContext.execute(() ->


        new Random() {
  @Captor
              .build();
    ClientStream mockStream = mock(ClientStream.class);
        .isEqualTo(new ChannelTrace.Event.Builder()
    }
          @Override
          public void run() {
    verify(mockLoadBalancer).acceptResolvedAddresses(resolvedAddressCaptor.capture());
    channelBuilder.overrideAuthority("channel-builder.override.authority");
    verify(mockTransportFactory)
    if (requestConnection) {
    helper.getSynchronizationContext().execute(

    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(


    assertNotNull(channelz.getRootChannel(channel.getLogId().getId()));
import java.util.concurrent.atomic.AtomicInteger;
    Map<String, Object> name = new HashMap<>();
      }
  @Test
    MockClientTransportInfo transportInfo = transports.poll();
          parseConfig("{\"methodConfig\":[{"
    timer.forwardTime(5, TimeUnit.SECONDS);
      Map<String, Object> rawServiceConfig =
                invocation.getArgument(0, CompositeChannelCredentials.class);
    // We didn't stub mockPicker, because it should have never been called in this test.
import io.grpc.InsecureChannelCredentials;

        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
      future1.get(1, TimeUnit.SECONDS);
      Assert.fail();
    assertThat(coe.getError().getDescription()).contains("Unexpected error parsing service config");
          @Override
  }
  private void subtestPanic(ConnectivityState initialState) {
            any(SocketAddress.class), transportOptionCaptor.capture(), any(ChannelLogger.class));
  @Test
    prevSize = getStats(channel).channelTrace.events.size();
        .build();
        new FakeNameResolverFactory.Builder(expectedUri)
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
    transportListener.transportTerminated();
        syncContext = args.getSynchronizationContext();

    }
    assertThat(transportOptionCaptor.getValue().getAuthority())
        return "defaultscheme";
  }

              + "\"name\":[{\"service\":\"SimpleService1\"}],"
          public void run() {
 * you may not use this file except in compliance with the License.
  }
    assertEquals(Collections.singletonList(addressGroup).toString(),
    assertThat(capturedCallOption.getDeadline()).isSameInstanceAs(callOptions.getDeadline());
            same(addr2), any(ClientTransportOptions.class), any(ChannelLogger.class));
    // Calls buffered in delayedTransport will fail


    headers.put(metadataKey, "fooValue");
      channel.shutdownNow();
import io.grpc.SecurityLevel;
    requestConnectionSafely(helper, subchannel);
      verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());


    panicExpected = true;
    transportInfo2.listener.transportShutdown(server2Error,
    // Further calls should fail without going to the transport
        shutdown = true;

    executor.runDueTasks();

            ArgumentMatchers.<ClientStreamTracer[]>any()))
        .build();
        .newClientTransport(

            CompositeChannelCredentials c =
  }

    channel.getState(true);
      public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {
    } finally {
    verify(mockCallListener).onClose(statusCaptor.capture(), any(Metadata.class));
      }
    Helper helper2 = helperCaptor.getValue();
    // Cleanup
    InOrder inOrder = inOrder(mockLoadBalancer, subchannelStateListener);
    subtestFailRpcFromBalancer(true, false, false);
            same(method), any(Metadata.class), any(CallOptions.class),
        .thenReturn(mock(ClientStream.class));
    verify(mockLoadBalancerProvider, times(2)).newLoadBalancer(helperCaptor.capture());
    factory.syncContext.execute(() ->

        .thenReturn(mockStream);
    channel.syncContext.execute(
    createChannel();
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
    ManagedClientTransport.Listener transportListener = transportInfo.listener;
            .set(ATTR_AUTHORITY_OVERRIDE, "resolver.override.authority")
    ClientCall<String, Integer> call2 = channel.newCall(method, CallOptions.DEFAULT);
    Metadata headers = new Metadata();
        nameResolverFactory.resolvers.get(0).listener.onResult(resolutionResult3));
    ResolutionResult resolutionResult1 = ResolutionResult.newBuilder()
    assertNotNull(transportInfo);
        });

    assertNull(testKey.get());
      verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
    final SocketAddress addr1 = new SocketAddress() {
    // Enter panic
        }
    MockClientTransportInfo transportInfo1 = transports.poll();

    Runnable task = mock(Runnable.class);
          @Override
    }
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))
import io.grpc.ConnectivityStateInfo;
          return subchannel1;
      verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
    updateBalancingStateSafely(helper, READY, mockPicker);
    assertThat(statusCaptor.getValue().getCode()).isEqualTo(Code.CANCELLED);
  @Test  


  private final EquivalentAddressGroup addressGroup2 =
    assertEquals(CONNECTING, channel.getState(false));
      LoadBalancerRegistry.getDefaultRegistry().deregister(mockLoadBalancerProvider);
      resolvedOobChannel = helper.createResolvingOobChannel(oobTarget);

import io.grpc.Context;

    // simulating the shutdown of load balancer triggers the shutdown of subchannel
    shutdownSafely(helper, subchannel);

    ResolutionResult resolutionResult1 = ResolutionResult.newBuilder()

    Subchannel subchannel = createUnstartedSubchannel(helper, addressGroup, Attributes.EMPTY);
        return "defaultscheme";
          @Override
    verify(mockCallListener, never()).onClose(any(Status.class), any(Metadata.class));
        ArgumentMatchers.<ClientStreamTracer[]>any());
      public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {
        eqPickSubchannelArgs(method, headers2, CallOptions.DEFAULT))).thenReturn(
import io.grpc.internal.InternalSubchannel.TransportLogger;
    updateBalancingStateSafely(helper, READY, mockPicker);
          createManagedChannelServiceConfig(rawServiceConfig, null);
  public void channelTracing_stateChangeEvent() throws Exception {
  }
    final ClientStreamTracer tracer = new ClientStreamTracer() {};
    createChannel();
    ManagedChannelServiceConfig managedChannelServiceConfig =
    verify(mockStream2, never()).start(any(ClientStreamListener.class));
        .newClientTransport(

          builder.setServiceConfig(configOrError);
    createChannel();
    createChannel();
    // Provides dummy variable for retry related params (not used in this test class)
    transportInfo1.listener.transportTerminated();
    int prevSize = getStats(channel).channelTrace.events.size();
    CallOptions callOptions = CallOptions.DEFAULT
        ArgumentMatchers.<ClientStreamTracer[]>any());

            .setServers(Collections.singletonList(new EquivalentAddressGroup(socketAddress)))
    MockClientTransportInfo transportInfo2 = transports.poll();
        return tracer1;
   * Test that information such as the Call's context, MethodDescriptor, authority, executor are
    ConnectionClientTransport mockTransport = transportInfo.transport;
  private static final class FakeNameResolverFactory extends NameResolverProvider {
      // call and call2 are still alive, and can still be assigned to a real transport

    assertTrue(stateChanged.get());
    assertNotNull(channelz.getRootChannel(channel.getLogId().getId()));
  @Test
      FakeNameResolverFactory nameResolverFactory =
  public void channelTracing_nameResolvedEvent() throws Exception {
      // new config
        Status error) {
    assertThat(statusCaptor.getValue().getCode()).isEqualTo(Code.UNAVAILABLE);
    ArgumentCaptor<Executor> executorArgumentCaptor = ArgumentCaptor.forClass(Executor.class);
    assertFalse(

    helper.getMetricRecorder()
          return "badAddress";
    assertSame(CONNECTING, stateInfoCaptor.getValue().getState());
    name.put("service", "service");
    verify(mockLoadBalancer).acceptResolvedAddresses(resolvedAddressCaptor.capture());
            mockLoadBalancerProvider, null));
    channelBuilder.nameResolverFactory(
  @Test
  private static final int DEFAULT_PORT = 447;
        same(method), same(headers2), same(CallOptions.DEFAULT),
    updateBalancingStateSafely(helper, READY, mockPicker);
    }
    verify(balancerRpcExecutorPool, never()).getObject();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(Arrays.asList(tracersCaptor.getValue()).contains(tracer)).isTrue();
    }
              parseConfig("{"
    };
    retryPolicy.put("retryableStatusCodes", Arrays.<Object>asList("UNAVAILABLE"));
    assertEquals(1, getStats(channel).callsStarted);

    createChannel();
          createManagedChannelServiceConfig(rawServiceConfig, null);
    createChannel();
          parseConfig("{\"methodConfig\":[{"
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
  @Test
    createChannel();
      }
        retryEnabled,
 * You may obtain a copy of the License at
import static org.mockito.Mockito.verify;
    channelBuilder.nameResolverFactory(
    assertEquals(1, balancerRpcExecutor.runDueTasks());
    channel.syncContext.execute(() ->
    MockClientTransportInfo transportInfo2 = transports.poll();

    executor.runDueTasks();
    assertThat(capturedCallOption.getOption(GrpcUtil.CALL_OPTIONS_RPC_OWNED_BY_BALANCER)).isTrue();

      public void run() {
  public void enterIdleEntersIdle() {
import java.util.concurrent.atomic.AtomicReference;
   */

      FakeNameResolverFactory build() {
    String overrideAuthority = "override.authority";
    executor.runDueTasks();
        .build();
    channelBuilder.nameResolverFactory(nameResolverFactory);
    prevSize = getStats(channel).channelTrace.events.size();
        same(method), any(Metadata.class), callOptionsCaptor.capture(),
      @Override public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {
    requestConnectionSafely(helper, sub1);
    final ConnectionClientTransport transport = transportInfo.transport;
            ResolutionResult.newBuilder()
      LoadBalancerRegistry.getDefaultRegistry().deregister(mockLoadBalancerProvider);
    shutdownSafely(helper, subchannel);
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))
    assertEquals(0, callExecutor.numPendingTasks());
  }
  }
      assertFalse(resolver.shutdown);

    when(mockTransportFactory.getSupportedSocketAddressTypes()).thenReturn(Collections.singleton(
      };
    ClientCall<Void, Void> call1 =
      }
    channel.enterIdle();
    SubchannelPicker mockPicker2 = mock(SubchannelPicker.class);


    helper.getSynchronizationContext().execute(

    ArgumentCaptor<CallOptions> callOptionsCaptor = ArgumentCaptor.forClass(CallOptions.class);
      @Override
    when(picker.pickSubchannel(any(PickSubchannelArgs.class)))
import java.util.ArrayList;
        new FakeNameResolverFactory.Builder(expectedUri)
    MockClientTransportInfo transportInfo2 = transports.poll();
        @Override
    ClientCall<String, Integer> call = sChannel.newCall(method, callOptions);
          public ClientTransportFactory buildClientTransportFactory() {
      ArgumentCaptor<ResolvedAddresses> resultCaptor =
      verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
    final CallOptions.Key<String> callOptionsKey = CallOptions.Key.create("test");
          }
      assertTrue(resolver.shutdown);
import static org.mockito.Mockito.doThrow;

            isA(TransportLogger.class));
        new FakeNameResolverFactory.Builder(expectedUri)
    channel = new ManagedChannelImpl(
      @Override
    channel.shutdown();
  @Mock
        maxRetryAttemptsLimit,
    prevSize = getStats(channel).channelTrace.events.size();
        same(method), any(Metadata.class), any(CallOptions.class),
      Map<String, Object> defaultServiceConfig =

    // Channel is dead.  No more pending task to possibly revive it.
    assertSame(Status.DEADLINE_EXCEEDED.getCode(), status.getCode());
  public void callsAndShutdownAndShutdownNow() {
    assertEquals(SecurityLevel.NONE, infoCaptor.getValue().getSecurityLevel());
        .defaultLoadBalancingPolicy(MOCK_POLICY_NAME)
    assertSame(offloadExecutor,

              + "\"waitForReady\":true}]}");
    ClientInterceptor interceptor = new ClientInterceptor() {
  }
            any(SocketAddress.class),
    @Override
    MockClientTransportInfo transportInfo = transports.poll();
  public void getState_withRequestConnect_IdleWithLbRunning() {
    CallOptions callOptions = CallOptions.DEFAULT.withDeadlineAfter(5, TimeUnit.SECONDS);
  private static final NameResolver.Args NAMERESOLVER_ARGS = NameResolver.Args.newBuilder()
    shutdownSafely(helper, sub2);
import io.grpc.CompositeChannelCredentials;
      FakeNameResolverFactory nameResolverFactory =

    Subchannel subchannel = createUnstartedSubchannel(helper, addressGroup, Attributes.EMPTY);
      ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);

    transportListener.filterTransport(Attributes.EMPTY);


  @Test
        ArgumentMatchers.<ClientStreamTracer[]>any());
    // Exception thrown from balancer is caught by ChannelExecutor, making channel enter panic mode.
    channelBuilder.nameResolverFactory(nameResolverFactory);
  private SubchannelPicker mockPicker;
    assertSame(cause, rpcStatus.getCause());
  /**
    Metadata headers2 = new Metadata();
  private static ManagedChannelServiceConfig createManagedChannelServiceConfig(
        .newClientTransport(
              + "\"waitForReady\":false}]}");
    try {
    MockClientTransportInfo transportInfo = transports.poll();
          @Override
    helper = helperCaptor.getValue();
    call.start(mockCallListener, new Metadata());
    verify(mockStream, never()).start(any(ClientStreamListener.class));
    updateBalancingStateSafely(helper2, READY, mockPicker);
          return "goodAddress";
        .build());
  @Test
    assertEquals(0, getStats(channel).callsSucceeded);
            return new SwapChannelCredentialsResult(mockTransportFactory, c.getCallCredentials());

          parseConfig("{\"healthCheckConfig\": {\"serviceName\": \"service1\"}}");
    public BackoffPolicy get() {
    timer.forwardNanos(
    ClientCall.Listener<Integer> mockListener =

    assertThat(timer.getPendingTasks()).hasSize(1);
              + "\"waitForReady\":true}]}");
import org.mockito.junit.MockitoJUnit;
    // terminate transport
    assertThat(resolvedAddresses.getAddresses()).isEqualTo(nameResolverFactory.servers);
    assertEquals("Channel shutdown invoked", statusCaptor.getValue().getDescription());
              + "\"name\":[{\"service\":\"SimpleService1\"}],"
        channel.newCall(method, CallOptions.DEFAULT.withDeadlineAfter(0, TimeUnit.NANOSECONDS));
    shutdownSafely(helper, subchannel);
        Status.INTERNAL, PROCESSED, new Metadata());
            .build());
      public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {
      executor.runDueTasks();
  @Test
        .newClientTransport(
    createChannel();
    createChannel();
    }
    mockLoadBalancerProvider.parseLoadBalancingPolicyConfig(rawServiceConfig);
          public String getPolicyName() {
        () -> nameResolverFactory.resolvers.get(0).listener.onResult2(resolutionResult1));
  public void interceptor() throws Exception {
    createChannel();

    channel.shutdownNow();
            same(socketAddress), eq(clientTransportOptions), any(ChannelLogger.class));
      }
    } catch (ExecutionException e) {
    createChannel();
    verify(creds).applyRequestMetadata(infoCaptor.capture(),
    assertEquals("Channel shutdown invoked", statusCaptor.getValue().getDescription());
  private final InternalChannelz channelz = new InternalChannelz();
      @Override

      }
  public void nameResolvedAfterChannelShutdown() {
    // time and is not cancellable. The resolved address will be dropped.
      @Override protected boolean isAvailable() {
    subtestPanic(CONNECTING);
    // Start a call with a call executor
  @Test


  }
      public Attributes transportReady(Attributes transportAttrs) {
    assertEquals(IDLE, channel.getState(true /* request connection */));
    RetriableStream.setRandom(
                ResolutionResult.newBuilder()
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))

    when(mockPicker.pickSubchannel(
    EquivalentAddressGroup addressGroup = new EquivalentAddressGroup(
  private static void updateAddressesSafely(
    channelBuilder.nameResolverFactory(nameResolverFactory);
    }
    // clear and test form IDLE
    inOrder.verifyNoMoreInteractions();
        same(method), same(headers), same(CallOptions.DEFAULT),
    verify(mockTransportFactory)
        channel.newCall(method, CallOptions.DEFAULT.withWaitForReady());
    verify(mockTransport).newStream(
            return mockTransportFactory;
    ScheduledExecutorService ses = helper.getScheduledExecutorService();


      channel.shutdownNow();
    transportInfo.listener.transportReady();


      throws Exception {
      return resolver;
                  MethodDescriptor<ReqT, RespT> method,
        new FakeNameResolverFactory.Builder(expectedUri).build();
    Metadata headers = new Metadata();
    streamListener.closed(
    // Still, newStream() is called after apply() is called
    verify(tracer).addOptionalLabel("routed", "perfectly");
      @Override public String getServiceAuthority() {
        ArgumentMatchers.<ClientStreamTracer[]>any());
                new EquivalentAddressGroup(
                  public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
  public void allPendingTasksAreRun() throws Exception {
    verify(mockStream2).start(any(ClientStreamListener.class));

    };
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    assertEquals(1, getStats(channel).callsStarted);
    final AtomicLong atomic = new AtomicLong();
    channel.notifyWhenStateChanged(CONNECTING, onStateChanged);
    transportListener.transportReady();
                      + "\"retryThrottling\":{\"maxTokens\": 1, \"tokenRatio\": 1},"
    channelBuilder.maxTraceEvents(10);
        new FakeNameResolverFactory.Builder(expectedUri)
  }
  public void enableServiceConfigLookUp_withDefaultConfig() throws Exception {
      @Nullable

  private void subtestFailRpcFromBalancer(boolean waitForReady, boolean drop, boolean shouldFail) {
    // shutdown during backoff period
      assertThat(resultCaptor.getValue().getAddresses()).containsExactly(addressGroup);
    assertEquals(1, terminationCallbackCalled.get());
            ArgumentMatchers.<ClientStreamTracer[]>any()))
        "recorder_duration", "Time taken by metric recorder", "s",
        });
              + "\"name\":[{\"service\":\"SimpleService1\"}],"
import org.mockito.junit.MockitoRule;
    // simulating the shutdown of load balancer triggers the shutdown of subchannel

        new FakeNameResolverFactory.Builder(expectedUri).build();
      Helper helper, final Subchannel subchannel, final List<EquivalentAddressGroup> addrs) {
    verify(mockTransportFactory).close();
        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
    } else {
      createChannel();
        new FakeNameResolverFactory.Builder(expectedUri)
      ses.shutdown();
    assertEquals(0, getStats(subchannel).callsSucceeded);
    assertThat(nameResolverFactory.resolvers).hasSize(1);
    createChannel();
    ClientTransport mockTransport = transportInfo.transport;

          getStats(channel).channelTrace.events,
  }
        });
    // The context should not live beyond the scope of newStream() and applyRequestMetadata()
    int maxRetryAttemptsLimit = 2;

    createChannel();

    ManagedChannelServiceConfig managedChannelServiceConfig =
    int prevSize = getStats(channel).channelTrace.events.size();
    verifyNoMoreInteractions(mockCallListener);
  public void firstResolvedServerFailedToConnect() throws Exception {
    applierCaptor.getValue().apply(new Metadata());
  @Test
                    StatusOr.fromStatus(Status.INTERNAL)).build()));

    EquivalentAddressGroup addressGroup = new EquivalentAddressGroup(socketAddress);
    when(mockTransport.newStream(
        "channel.isTerminated() is expected to be false but was true",

        boolean resolvedAtStart,
        return true;
  @Test
    channelBuilder.nameResolverFactory(nsFactory);
      channelBuilder.enableRetry();
      verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));

                  StatusOr.fromStatus(Status.INTERNAL)).build()));
    assertThat(args.getProxyDetector()).isSameInstanceAs(GrpcUtil.DEFAULT_PROXY_DETECTOR);
  @Captor
import io.grpc.internal.ClientTransportFactory.SwapChannelCredentialsResult;
    when(executorPool.getObject()).thenReturn(executor.getScheduledExecutorService());
  }
          return RECONNECT_BACKOFF_INTERVAL_NANOS * multiplier++;
        TestMethodDescriptors.voidMethod(),
    verify(transportInfo1.transport).shutdown(same(ManagedChannelImpl.SUBCHANNEL_SHUTDOWN_STATUS));
        ArgumentMatchers.<ClientStreamTracer[]>any());
          public void run() {

    Runnable onStateChanged = new Runnable() {
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))

    call.start(mockCallListener, new Metadata());

    assertThat(getStats(channel).subchannels).isEmpty();
                      MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
    }
import static io.grpc.ConnectivityState.IDLE;
            new EquivalentAddressGroup(

    updateBalancingStateSafely(helper, READY, mockPicker);
        .setSeverity(ChannelTrace.Event.Severity.CT_INFO)


            new EquivalentAddressGroup(
              public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
          public void run() {
    // Verify that the normal channel has call creds, to validate configuration
    verify(transportInfo2.transport).shutdown(same(ManagedChannelImpl.SHUTDOWN_STATUS));
    Subchannel subchannel =
  }
        terminationCallbackCalled.incrementAndGet();
    assertThat(methodConfig.waitForReady).isTrue();
    call = oob.newCall(method, callOptions);
          @Override
    ChannelCredentials oobChannelCreds = CompositeChannelCredentials.create(
    verify(mockCallListener2).onClose(statusCaptor.capture(), any(Metadata.class));
    applierCaptor.getValue().apply(new Metadata());
    FakeNameResolverFactory.FakeNameResolver resolver = nameResolverFactory.resolvers.get(0);
import java.util.Arrays;
    FakeNameResolverFactory nameResolverFactory =
          public void run() {
  @Test
    inOrder.verify(subchannelStateListener).onSubchannelState(stateInfoCaptor.capture());
    verify(transport, never()).newStream(
  }
  @Test
    channel = new ManagedChannelImpl(
      };
      @Override
    call.start(mockCallListener, new Metadata());
import static org.mockito.Mockito.times;

        .thenAnswer(new Answer<SwapChannelCredentialsResult>() {
    updateBalancingStateSafely(helper, READY, mockPicker);
        },
    verify(mockCallListener).onClose(
    assertThat(getStats(channel).channelTrace.events).hasSize(prevSize);
          }
      }
    channelBuilder.nameResolverFactory(nameResolverFactory);
        .isEqualTo(new ChannelTrace.Event.Builder()
        .nameResolverFactory(factory)
        new FakeNameResolverFactory.Builder(expectedUri)
        return null;
    transportInfo1.listener.transportShutdown(Status.UNAVAILABLE,

  public void subchannelsNoConnectionShutdown() {
    requestConnection = false;
      FakeNameResolverFactory nameResolverFactory =
  public void callOptionsExecutor() {

    ResolvedAddresses resolvedAddresses = resolvedAddressCaptor.getValue();
    requestConnectionSafely(helper, subchannel);
    // Cannot be revived by exitIdleMode()
    // any time-related behavior in this test suite, we only care the tasks that are due. This

  }
    inOrder.verify(subchannelStateListener).onSubchannelState(stateInfoCaptor.capture());
            subchannel.shutdown();

    ClientCall<String, Integer> call =
    // simulating transport shutdown & terminated
    CallOptions callOptions = CallOptions.DEFAULT.withStreamTracerFactory(factory);
import static org.mockito.Mockito.doAnswer;
    timer.runDueTasks();
        .newClientTransport(
        new FakeNameResolverFactory.Builder(expectedUri)
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    MockClientTransportInfo transportInfo = transports.poll();
    verify(mockTransportFactory, times(2))
    assertEquals(IDLE, channel.getState(false));
    // backoff ends
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
            .setServers(Collections.singletonList(new EquivalentAddressGroup(socketAddress)))
            eq(socketAddress),
      executor.runDueTasks();
    verify(mockStream).start(streamListenerCaptor.capture());

    when(mockTransportFactory.getSupportedSocketAddressTypes()).thenReturn(Collections.singleton(
    MockClientTransportInfo transportInfo = transports.poll();
  private final LoadBalancerProvider mockLoadBalancerProvider =
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
      }
    final ArrayList<FakeNameResolverFactory.FakeNameResolver> resolvers = new ArrayList<>();
        .thenReturn(mockStream);
        .thenReturn(mockStream);
        public String toString() {
    assertSame(CONNECTING, stateInfoCaptor.getAllValues().get(0).getState());
    ListenableFuture<Void> future1 = ClientCalls.futureUnaryCall(call1, null);
    executor.runDueTasks();
    verifyNoMoreInteractions(mockLoadBalancer);
    assertTrue(channel.isShutdown());
    ResolutionResult resolutionResult2 = ResolutionResult.newBuilder().setAddresses(
import org.junit.After;
          Attributes.newBuilder()

    final Subchannel subchannel1 =
    NameResolver.Factory factory = new NameResolver.Factory() {
            .build());
            .setResolvedAtStart(false)
  public void useDefaultImmediatelyIfDisableLookUp() throws Exception {
        .setTimestampNanos(timer.getTicker().read())

        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
            new EquivalentAddressGroup(
  @Before
  public void callsAndShutdownNow() {
    NameResolver.Args args = capturedArgs.get();
        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
    AbstractSubchannel subchannel =
            .setServiceConfig(ConfigOrError.fromConfig(managedChannelServiceConfig))
    try {

    Subchannel subchannel =
    oob.shutdownNow();
          @Override

    assertEquals(CONNECTING, channel.getState(false));
      final SubchannelStateListener stateListener) {
import com.google.common.base.Throwables;
    Status error = Status.UNAVAILABLE.withDescription("simulated error");
                    callOptions = callOptions.withOption(callOptionsKey, value);
  @Test
        createSubchannelSafely(helper2, addressGroup, Attributes.EMPTY, subchannelStateListener);
    transportInfo = transports.poll();
  @Test
    Subchannel subchannel =
    createChannel();

            ResolutionResult.newBuilder()


            .setSeverity(ChannelTrace.Event.Severity.CT_INFO)
    }
    final AtomicReference<Subchannel> resultCapture = new AtomicReference<>();
          createManagedChannelServiceConfig(rawServiceConfig, null);
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))

    when(goodTransportInfo.transport.newStream(
  }
    requestConnection = false;
    final ClientStreamTracer tracer2 = new ClientStreamTracer() {};
          ConfigOrError.fromConfig(managedChannelServiceConfig));
    }
          return null;
        new Runnable() {
    customBuilder.channelz = channelz;
      helper = helperCaptor.getValue();
  public void subchannelLoggerCreatedBeforeSubchannelStarted() {
  }

    channelBuilder.maxTraceEvents(10);
    MockClientTransportInfo ti2 = transports.poll();
  public void subchannelsWhenChannelShutdownNow() {
        .setSeverity(ChannelTrace.Event.Severity.CT_INFO)
  public void subchannelsNoConnectionShutdownNow() {
    helper.getSynchronizationContext().execute(
  public void channelTracing_nameResolvingErrorEvent() throws Exception {
        new PolicySelection(
  private static final String SERVICE_NAME = "fake.example.com";
    assertThat(coe.getError()).isNull();
  public void createSubchannel_channelBuilderOverrideAuthority() {
    Map<String, Object> rawServiceConfig =
        new FakeNameResolverFactory.Builder(expectedUri).setResolvedAtStart(false).build());
    verify(mockStream).start(streamListenerCaptor.capture());
      verify(mockLoadBalancer).acceptResolvedAddresses(resultCaptor.capture());
        ResolutionResult.newBuilder()
    verify(stateListener2).onSubchannelState(stateInfoCaptor.capture());
    ConnectionClientTransport mockTransport = transportInfo.transport;
            .build();
    ClientCall<Void, Void> call2 = mychannel.newCall(

    verify(mockTransportFactory, times(2))
        .newClientTransport(
    Map<String, Object> rawServiceConfig = new HashMap<>();
        timer.getTimeProvider());
    assertThat(getStats(channel).channelTrace.events).contains(new ChannelTrace.Event.Builder()
  }
    assertTrue(channel.isShutdown());

    verify(mockLoadBalancer).shutdown();
  }

        new UnsupportedClientTransportFactoryBuilder(), new FixedPortProvider(DEFAULT_PORT));
    assertEquals(AUTHORITY, infoCaptor.getValue().getAuthority());
import io.grpc.EquivalentAddressGroup;
    ClientStreamTracer.Factory factory = new ClientStreamTracer.Factory() {
    shutdownSafely(helper, sub1);
          }
    assertEquals(CONNECTING, channel.getState(false));
    createChannel();
    channel.resetConnectBackoff();
  private static final String MOCK_POLICY_NAME = "mock_lb";
    // LoadBalancer will normally shutdown all subchannels
  @Test
  public void lbHelper_getNonDefaultNameResolverRegistry() {
            .setServers(Collections.singletonList(new EquivalentAddressGroup(socketAddress)))
    when(mockTransport.newStream(
          new FakeNameResolverFactory.Builder(expectedUri)
  }
    verify(mockLoadBalancer).shutdown();
  public void resetConnectBackoff_noOpWhenNameResolverNotStarted() {
import static org.mockito.Mockito.inOrder;
            same(method), same(headers), any(CallOptions.class),
      public void shutdown() {}
            ArgumentMatchers.<ClientStreamTracer[]>any()))
    transportListener.transportReady();

    origCtx = ctx.attach();
    assertTrue(channel.isTerminated());
        });
    // Simulate name resolution results

    transportInfo.listener.transportReady();

import io.grpc.ClientInterceptor;
    assertFalse(channel.isTerminated());

    refreshNameResolutionSafely(helper);
  private ArgumentCaptor<ClientStreamTracer[]> tracersCaptor;
    SubchannelPicker picker = mock(SubchannelPicker.class);
        ArgumentMatchers.<ClientStreamTracer[]>any());
    LoadBalancerRegistry.getDefaultRegistry().register(mockLoadBalancerProvider);

    verify(mockLoadBalancer).shutdown();
    channelBuilder.nameResolverFactory(nameResolverFactory);
    // first hedge fails
        return targetUri.getAuthority();
  // Helper methods to call methods from SynchronizationContext
    try {
    verifyCallListenerClosed(mockCallListener, Status.Code.INTERNAL, panicReason);
    // shutdown during backoff period
            any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
          null, nameResolverProvider, NAMERESOLVER_ARGS);
    // Besides the resolver created initially, no new resolver or balancer are created.
    helper = helperCaptor.getValue();
    assertFalse(
    verify(mockTransportFactory)
}

  @Test
        public void run() {
        same(method), any(Metadata.class), any(CallOptions.class),
        });

        .build();
        same(method), same(headers), same(options), ArgumentMatchers.<ClientStreamTracer[]>any());
        socketAddress,
            .setTimestampNanos(timer.getTicker().read())
        nameResolverFactory.resolvers.get(0).listener.onResult2(
    channelBuilder.nameResolverFactory(nameResolverFactory);
    goodTransportInfo.listener.transportReady();
        .newClientTransport(
            + "\"waitForReady\":true}]}");
      };
        .newClientTransport(
        @Override
      channel = null;
import io.grpc.InternalChannelz.ChannelTrace;
      resolvers.add(resolver);
    FakeNameResolverFactory nameResolverFactory =
      }

        }

      assertTrue(nameResolverFactory.resolvers.get(0).shutdown);
              + "\"waitForReady\":true}]}");
    verify(transportInfo2.transport, times(0)).newStream(
  }
    ArgumentCaptor<ClientTransportOptions> transportOptionCaptor =
    assertEquals(CONNECTING, channel.getState(false));
      ManagedChannelServiceConfig managedChannelServiceConfig =
            + "\"name\":[{\"service\":\"SimpleService1\"}],"
    } else {
        ImmutableList.of(new EquivalentAddressGroup(new SocketAddress() {}));
        createManagedChannelServiceConfig(rawServiceConfig, null);
    requestConnectionSafely(helper, subchannel);
    EquivalentAddressGroup addressGroup = new EquivalentAddressGroup(resolvedAddrs);

    assertEquals(0, nameResolver.refreshCalled);
            .setServers(Collections.singletonList(new EquivalentAddressGroup(socketAddress)))
        .newClientTransport(
    try {
    Helper helper2 = helperCaptor.getValue();
        .isEqualTo(Collections.singletonList(addressGroup2));
    subtestPanic(READY);

import com.google.common.collect.Iterables;
    call.start(mockCallListener, new Metadata());
    assertNotNull(transportInfo);
    MockClientTransportInfo badTransportInfo = transports.poll();
      @Override
    // Can still shutdown normally
  private SubchannelStateListener subchannelStateListener;
    FakeNameResolverFactory nameResolverFactory =
    Subchannel sub1 =
      }
  public void channelTracing_nameResolvedEvent_zeorAndNonzeroBackends() throws Exception {
        .setDescription("Address resolved: "

    // Verify the buffered call was drained
        new Runnable() {
    ManagedClientTransport.Listener transportListener = transportInfo.listener;
    public int priority() {
    assertNotEquals("We don't test panic mode if it's already SHUTDOWN", SHUTDOWN, initialState);
        .userAgent(USER_AGENT)

    timer.runDueTasks();
    verify(mockLoadBalancer).shutdown();
    String callCredValue = "per-RPC call cred";
        new UnsupportedClientTransportFactoryBuilder(), new FixedPortProvider(DEFAULT_PORT));
            any(ClientTransportOptions.class),

  }
        return this;
          syncContext.execute(() ->
   * Verify that if all resolved addresses failed to connect, a fail-fast call will fail, while a
    assertSame(attrs1, sub1.getAttributes());
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
        channel.newCall(method, CallOptions.DEFAULT.withoutWaitForReady());
    Status status = statusCaptor.getValue();
    createChannel();
    createChannel();
    assertEquals("testValue", testKey.get(credsApplyContexts.poll()));
    verify(mockLoadBalancer).acceptResolvedAddresses(resolvedAddressCaptor.capture());
    verify(mockStream).start(streamListenerCaptor.capture());
import io.grpc.ProxiedSocketAddress;
        .idleTimeout(ManagedChannelImplBuilder.IDLE_MODE_MAX_TIMEOUT_DAYS, TimeUnit.DAYS)
      @Override public void start(Listener2 listener) {
    executor.runDueTasks();
  @Test
    call.start(mockCallListener2, headers);
    Subchannel subchannel =

  public void immediateDeadlineExceeded() {
    final Throwable panicReason = new Exception("Simulated uncaught exception");
    Context ctx = Context.current().withValue(testKey, "testValue");
        .idleTimeout(ManagedChannelImplBuilder.IDLE_MODE_MAX_TIMEOUT_DAYS, TimeUnit.DAYS)
    requestConnection = false;
            ((ManagedChannelImpl.ExecutorHolder) executorArgumentCaptor.getValue()).getExecutor());
    verify(mockTransportFactory, never())
        .addLongCounter(counter, 32, requiredLabelValues, optionalLabelValues);

import io.grpc.ClientInterceptors;
    ClientTransport mockTransport = transportInfo.transport;
        new PolicySelection(
      }
    verifyNoMoreInteractions(stateListener1, stateListener2);
    assertFalse(stateChanged.get());
  public void binaryLogInstalled() throws Exception {
    channel.shutdown();
        retryEnabled,
import io.grpc.InternalConfigSelector;
            new EquivalentAddressGroup(
    resolver.listener.onError(resolutionError);
    verifyPanicMode(panicReason);

    verify(mockSink).addLongCounter(eq(counter), eq(32L), eq(requiredLabelValues),
  @Test
    FakeNameResolverFactory nameResolverFactory =
  @Test
    Thread.sleep(500);

    final AtomicBoolean stateChanged = new AtomicBoolean();
        parseConfig("{\"loadBalancingConfig\": [{\"round_robin\": {}}]}");
    verify(mockTransportFactory)

    verify(mockStream2, never()).start(any(ClientStreamListener.class));
        .isEqualTo(new ChannelTrace.Event.Builder()
      }
    call.start(mockCallListener, new Metadata());
      verify(mockLoadBalancer, never()).shutdown();
    verify(stateListener1, times(2)).onSubchannelState(stateInfoCaptor.capture());
        .defaultLoadBalancingPolicy(MOCK_POLICY_NAME)
        .setSubchannelRef(subchannel.getInstrumentedInternalSubchannel())
          wrap(URI.create("defaultscheme:///foo.gogoleapis.com:8080")),
    call.start(mockCallListener, headers);
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
        if (configOrError != null) {
      assertEquals(0, getStats(channel).callsFailed);
      fail("Should throw");
    MockClientTransportInfo transportInfo = transports.poll();
    assertEquals(0, getStats(channel).callsStarted);
    };
    LongCounterMetricInstrument counter = metricInstrumentRegistry.registerLongCounter(
      this.expectedUris = expectedUris;
        (AbstractSubchannel) createSubchannelSafely(
      }).when(creds).applyRequestMetadata(
        ManagedChannelServiceConfig.empty().getMethodConfig(method));
  public void subchannelsRequestConnectionNoopAfterShutdown() {
          newStreamContexts.add(Context.current());
    timer.forwardNanos(109);
        ImmutableMap.<String, Object>of(),
    assertThat(getStats(channel).channelTrace.events).contains(new ChannelTrace.Event.Builder()
    verify(mockLoadBalancer, never()).shutdown();
    String callCredValue = "per-RPC call cred";
      future1.get(1, TimeUnit.SECONDS);
        }
    requestConnection = false;

    Helper oobHelper = helperCaptor.getValue();
    executor.runDueTasks();
    updateBalancingStateSafely(helper, READY, mockPicker);
import org.mockito.stubbing.Answer;
    assertThat(timer.numPendingTasks()).isEqualTo(1);


    }
import java.util.concurrent.atomic.AtomicBoolean;
      FakeNameResolverFactory.FakeNameResolver resolver =
    helper.getSynchronizationContext().execute(
      new SocketAddress() {
        parseConfig("{\"methodConfig\":[{"
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    doAnswer(new Answer<ClientStream>() {
    updateBalancingStateSafely(helper2, IDLE, mockPicker);
          public double nextDouble() {
      @Override
    // subchannel stat bumped when call gets assigned to it
    verify(transport).newStream(
    assertThat(coe.getError().getCause()).isInstanceOf(ClassCastException.class);
    if (shutdownNow) {
  @Test
    verify(mockLoadBalancer).shutdown();
        channelz.containsSubchannel(subchannel.getInstrumentedInternalSubchannel().getLogId()));
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    // ... but not after Channel is terminating
    assertEquals(SHUTDOWN, getStats(channel).state);

          Attributes.newBuilder()
          new FakeNameResolverFactory.Builder(expectedUri)
  public void shutdownNow_pendingCallShouldFail() {
import static org.mockito.Mockito.mock;
      MetricInstrumentRegistry.getDefaultRegistry();
    when(mockTransportFactory.getSupportedSocketAddressTypes()).thenReturn(Collections.singleton(
import io.grpc.InternalChannelz;
    channelBuilder.idleTimeout(idleTimeoutMillis, TimeUnit.MILLISECONDS);
  @Test
      @Override public void shutdown() {
    // real transport.
        ConfigOrError configOrError = nextConfigOrError.get();

  }
        .thenReturn(mockStream);
      channelBuilder.disableServiceConfigLookUp();

    call.start(mockCallListener, new Metadata());
    mockLoadBalancerProvider.parseLoadBalancingPolicyConfig(rawServiceConfig);
    transportInfo1.listener.transportReady();
                  Channel next) {
  }
    createChannel();
    assertEquals(CONNECTING, stateInfoCaptor.getValue().getState());


    mychannel.shutdownNow();

        TimeUnit.SECONDS.toNanos(ManagedChannelImpl.SUBCHANNEL_SHUTDOWN_DELAY_SECONDS));

    assertSame(attrs2, sub2.getAttributes());
    verify(mockLoadBalancerProvider).newLoadBalancer(any(Helper.class));
        .disableRetry() // irrelevant to what we test, disable retry to make verification easy

        new FakeNameResolverFactory.Builder(expectedUri).setError(error).build();
            any(SocketAddress.class), any(ClientTransportOptions.class), any(ChannelLogger.class));
    NameResolverProvider nameResolverProvider = new NameResolverProvider() {
      assertEquals(1, getStats(channel).callsFailed);
        same(method), same(headers2), same(CallOptions.DEFAULT),
    executor.runDueTasks();
    createChannel();
    ManagedChannel mychannel = customBuilder.nameResolverFactory(factory).build();
    requestConnectionSafely(helper, sub1);
      nameResolverFactory.nextConfigOrError.set(
    channel.shutdown();
    try {
  @Test
        .thenReturn(mockStream);
    verify(mockTransport, never()).newStream(
      assertThat(resultCaptor.getValue().getAttributes().get(InternalConfigSelector.KEY)).isNull();
    verify(mockLoadBalancerProvider).newLoadBalancer(any(Helper.class));
    AutoConfiguredLoadBalancerFactory autoConfiguredLoadBalancerFactory =
    when(mockTransport.newStream(
    channelBuilder.addTransportFilter(transportFilter);
  }
  }
    Map<String, Object> rawServiceConfig =
                    Arrays.asList(new SocketAddress() {}, new SocketAddress() {}))))
import io.grpc.InternalChannelz.ChannelStats;
    when(mockTransport.newStream(

      ArgumentCaptor.forClass(ClientStreamListener.class);
      Assert.fail();
  private static void requestConnectionSafely(Helper helper, final Subchannel subchannel) {
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
  }
        Collections.<ClientInterceptor>emptyList(), timer.getTimeProvider());
        .nameResolverFactory(new FakeNameResolverFactory.Builder(expectedUri).build())

    when(mockTransport.newStream(
    channelBuilder.nameResolverFactory(
    verify(mockTransportFactory, never())

  @Test
  }
            return 1D; // fake random
import io.grpc.Status.Code;
                        Status.INTERNAL.withDescription("kaboom is invalid")))
      channel.syncContext.execute(new Runnable() {
          ArgumentCaptor.forClass(ResolvedAddresses.class);

    createChannel();

      resultCaptor = ArgumentCaptor.forClass(ResolvedAddresses.class);
    verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());
import static io.grpc.internal.ClientStreamListener.RpcProgress.PROCESSED;
    requestConnectionSafely(helper, subchannel);
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
            same(addr2), any(ClientTransportOptions.class), any(ChannelLogger.class));
        .thenReturn(PickResult.withSubchannel(subchannel));
            mockLoadBalancerProvider, fakeLbConfig);
        return this;
    if (initialState == IDLE) {
        retryEnabled,
    ClientCall<String, Integer> call =
import java.util.concurrent.TimeUnit;
  @Test
    ConnectionClientTransport mockTransport = transportInfo.transport;
import io.grpc.LoadBalancer.Subchannel;
    Subchannel subchannel =
// TODO(creamsoup) remove backward compatible check when fully migrated
    channelBuilder.maxTraceEvents(10);
        parser.parseServiceConfig(ImmutableMap.<String, Object>of("methodConfig", "bogus"));
    transportInfo1.listener.transportShutdown(Status.UNAVAILABLE,
import io.grpc.internal.ManagedChannelImplBuilder.UnsupportedClientTransportFactoryBuilder;
  public void validTargetNoResolver_throws() {
    ListenableFuture<Void> future2 = ClientCalls.futureUnaryCall(call2, null);
      }
    }
/** Unit tests for {@link ManagedChannelImpl}. */
          .that(resolvedOobChannel.authority())
            helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
            .setAddresses(addresses)
    assertEquals(AUTHORITY, infoCaptor.getValue().getAuthority());
  }
    MetricSink mockSink1 = mock(MetricSink.class);
package io.grpc.internal;
  public void lbHelper_getNameResolverArgs() {
    when(mockTransportFactory.swapChannelCredentials(any(CompositeChannelCredentials.class)))
 *

import io.grpc.BinaryLog;
    executor.runDueTasks();

        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
import static io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE;

    ArgumentCaptor<CallCredentials.MetadataApplier> applierCaptor =
  public void hedgingScheduledThenChannelShutdown_hedgeShouldStillHappen_newCallShouldFail() {
    call.start(mockCallListener, new Metadata());
    when(mockTransport.newStream(
    FakeNameResolverFactory nameResolverFactory =
    assertThat(getStats(channel).channelTrace.events).hasSize(prevSize + 1);
        .thenReturn(balancerRpcExecutor.getScheduledExecutorService());
            ResolutionResult.newBuilder()
        new FakeNameResolverFactory.Builder(expectedUri)
    transportListener.transportReady();
    executor.runDueTasks();
    verify(mockTransport, never()).newStream(
            .setServers(Collections.singletonList(new EquivalentAddressGroup(resolvedAddrs)))
    InternalConfigSelector configSelector = channel.getConfigSelector();
    assertFalse(
    verify(mockTransportFactory, never())

      channelBuilder.nameResolverFactory(nameResolverFactory);
        this.resolvedAtStart = resolvedAtStart;

  public void enableServiceConfigLookUp_usingDefaultConfig_withRetryThrottling() throws Exception {
            .setServers(Collections.singletonList(new EquivalentAddressGroup(socketAddress)))
    assertThat(nameResolverFactory.resolvers).hasSize(1);

    assertEquals(IDLE, channel.getState(false));
        List<EquivalentAddressGroup> servers,
  @Mock
    int size = getStats(channel).channelTrace.events.size();
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
        .setAddresses(Collections.singletonList(
    channelBuilder.nameResolverFactory(nameResolverFactory);
        TestMethodDescriptors.voidMethod(),
        .newClientTransport(
      public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {

      };
    channelBuilder.nameResolverFactory(nameResolverFactory);
/*
    executor.runDueTasks();


        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    }
          parseConfig("{\"methodConfig\":[{"
        .newClientTransport(

        .thenReturn(PickResult.withSubchannel(subchannel));
  }
import io.grpc.LoadBalancer;
    call2.start(mockCallListener2, new Metadata());
    final NameResolver failingResolver = new NameResolver() {
      @Override
      .setServiceConfigParser(mock(NameResolver.ServiceConfigParser.class))
  }
 *
import static org.junit.Assert.assertNull;
  public void channelsAndSubChannels_instrumented_fail() throws Exception {


    verifyNoMoreInteractions(mockLoadBalancer);
    prevSize = getStats(channel).channelTrace.events.size();
    createChannel();

    MockClientTransportInfo transportInfo1 = transports.poll();
      public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {
        public void start(Listener2 listener) {
        sChannel.newCall(method, CallOptions.DEFAULT.withWaitForReady());
          .isEqualTo(channel.authority());
  public void subchannelChannel_failWhenNotReady() {
      return true;
import io.grpc.LoadBalancerRegistry;
      verify(mockLoadBalancer, never()).handleNameResolutionError(any(Status.class));
    helper.getSynchronizationContext().schedule(task, 110, TimeUnit.NANOSECONDS, ses);
    FakeNameResolverFactory nameResolverFactory =
    assertEquals(SERVICE_NAME, channel.authority());



            helper.updateBalancingState(state, picker);

    assertTrue(
    Map<String, Object> defaultServiceConfig =
    MetricSink mockSink = mock(MetricSink.class);
            new EquivalentAddressGroup(
    updateBalancingStateSafely(helper, TRANSIENT_FAILURE, new SubchannelPicker() {
    AbstractSubchannel subchannel =
            .build();
    assertEquals(SHUTDOWN, channel.getState(false));
  }
    verify(onStateChanged, never()).run();
  public void noMoreCallbackAfterLoadBalancerShutdown_configError() throws InterruptedException {
        return oMethodDef;
        .newClientTransport(

    channelBuilder.defaultServiceConfig(defaultServiceConfig);
    headers = new Metadata();
    verify(mockCallListener, never()).onClose(any(Status.class), any(Metadata.class));
    shutdownSafely(helper, subchannel2);
    } else {
    ClientCall<String, Integer> call2 =
    };

    assertThat(args.getMetricRecorder()).isNotNull();
    nameResolverFactory.nextConfigOrError.set(
    // Start a call that will be buffered in delayedTransport
        .build());
        .thenReturn(PickResult.withSubchannel(subchannel));
    verify(mockStream).start(any(ClientStreamListener.class));
 *
            helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
        Metadata.Key.of("test", Metadata.ASCII_STRING_MARSHALLER);
      return "fake";
  public void pickerReturnsStreamTracer_delayed() {
    channelBuilder.maxTraceEvents(10);
    Map<String, Object> retryPolicy = new HashMap<>();
        new FakeNameResolverFactory.Builder(expectedUri)

    executor.runDueTasks();
      assertEquals(1, getStats(subchannel).callsSucceeded);
    assertNotNull(channelz.getRootChannel(channel.getLogId().getId()));
    timer.forwardTime(1234, TimeUnit.SECONDS);
          }
      }
    verify(transportInfo1.transport, times(0)).newStream(
    channelBuilder.nameResolverFactory(nameResolverFactory);
        List<URI> expectedUris,
    }
    assertThat(getStats(channel).channelTrace.events).hasSize(prevSize + 1);
          ConfigOrError.fromConfig(managedChannelServiceConfig));
        @Override
              @Override
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
    if (waitForReady) {
        return PickResult.withError(Status.UNAVAILABLE.withDescription("expected"));
      new EquivalentAddressGroup(Arrays.asList(socketAddress, socketAddress2));
            .setServers(Collections.singletonList(new EquivalentAddressGroup(socketAddress)))
    call.start(mockCallListener, headers);
    FakeNameResolverFactory nameResolverFactory =
    transportInfo2.listener.transportTerminated();
  }
    channelBuilder.nameResolverFactory(
        same(method), any(Metadata.class), same(callOptions),
        (AbstractSubchannel) createSubchannelSafely(

import org.mockito.ArgumentCaptor;
    // Channel's shutdownNow() will call shutdownNow() on all subchannels.
        .isNotEqualTo(new ChannelTrace.Event.Builder()

    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
    retryPolicy.put("maxBackoff", "30s");
        });
        };
    Subchannel subchannel =
      @Override
  public void channelzMembership_subchannel() throws Exception {
    verify(mockTransport).newStream(
    Subchannel subchannel2 =
    args.getOffloadExecutor()

        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);

    assertThat(getStats(channel).channelTrace.events).hasSize(prevSize);
    long idleTimeoutMillis = 2000L;
    verifyCallListenerClosed(mockListener, Status.Code.INTERNAL, cause);
    // call getState() with requestConnection = true
      FakeNameResolver resolver;
    createChannel();
  private static final Attributes.Key<String> SUBCHANNEL_ATTR_KEY =
    createChannel();
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
  }

    verify(mockTransportFactory)
      createChannel();
  @Test
    assertThat(helper.getNameResolverRegistry())
    List<String> optionalLabelValues = Collections.emptyList();
    ClientStreamListener streamListener = streamListenerCaptor.getValue();
    FakeNameResolverFactory nameResolverFactory =

        ConfigOrError.fromConfig(ManagedChannelServiceConfig.empty()));
    ManagedClientTransport.Listener transportListener = transportInfo.listener;
        .setServiceConfig(ConfigOrError.fromConfig(mcsc1))
      }
    Subchannel subchannel1 =
    assertEquals(executor.getPendingTasks() + " should be empty", 0, executor.numPendingTasks());
    ManagedChannelServiceConfig managedChannelServiceConfig =
  public void channelsAndSubchannels_instrumented_name() throws Exception {
        createSubchannelSafely(helper, addressGroup, Attributes.EMPTY, subchannelStateListener);
    assertEquals(1, executor.runDueTasks());



    MockClientTransportInfo transportInfo = transports.poll();
import org.junit.Test;
    MetricSink mockSink2 = mock(MetricSink.class);

    assertEquals(TRANSIENT_FAILURE, channel.getState(true));
          ConfigOrError.fromConfig(managedChannelServiceConfig));
    final Context.Key<String> testKey = Context.key("testing");
    FakeNameResolverFactory.FakeNameResolver resolver = nameResolverFactory.resolvers.get(0);
        maxHedgedAttemptsLimit,

            .build();
        .setSeverity(ChannelTrace.Event.Severity.CT_INFO)
    doAnswer(new Answer<Void>() {
    CallOptions callOptions = CallOptions.DEFAULT


        numExpectedTasks += 1;

        Attributes.newBuilder()

    assertEquals(IDLE, channel.getState(false));
        @Override
    Status status = Status.UNAVAILABLE.withDescription("for test");
  }
    MockClientTransportInfo transportInfo = transports.poll();
  }
            return mockLoadBalancer;
    createChannel();
            .setTimestampNanos(timer.getTicker().read())
    // Delay the success of name resolution until allResolved() is called.
    InOrder inOrder = inOrder(mockLoadBalancer, subchannelStateListener);
    assertTrue(channel.isTerminated());
    FakeNameResolverFactory nameResolverFactory =
  @Test
    assertEquals(1, atomic.get());
    ctx.detach(origCtx);

    FakeNameResolverFactory nameResolverFactory =

    LoadBalancerRegistry.getDefaultRegistry().register(mockLoadBalancerProvider);
    channel.shutdown();

    call.start(mockCallListener, new Metadata());
        .build());
    SubchannelStateListener stateListener1 = mock(SubchannelStateListener.class);
                .setAddresses(addresses)
    updateBalancingStateSafely(helper, IDLE, mockPicker);
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
    call.start(mockCallListener, new Metadata());

        .isEqualTo("channel-builder.override.authority");
    verify(transportInfo.transport).newStream(
    }
    // would ignore any time-sensitive tasks, e.g., back-off and the idle timer.
        .thenReturn(mockStream);

        ArgumentCaptor.forClass(ClientTransportOptions.class);
          any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
    subtestFailRpcFromBalancer(false, true, true);
  }
import java.util.List;
        return Result.newBuilder()
      resolver = nameResolverFactory.resolvers.remove(0);
            any(SocketAddress.class), transportOptionCaptor.capture(), any(ChannelLogger.class));
  }
