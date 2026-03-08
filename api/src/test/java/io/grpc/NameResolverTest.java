    assertThat(resolutionResult[0].getAddressesOrError().getValue()).isEqualTo(ADDRESSES);
          List<EquivalentAddressGroup> servers,
    assertThat(resolutionResult.hashCode()).isEqualTo(
  @SuppressWarnings("deprecation")
import io.grpc.NameResolver.Listener2;
  private final ProxyDetector proxyDetector = mock(ProxyDetector.class);
      }

    NameResolver.Listener2 listener2 = new Listener2() {
    nameResolver.start(mockListener);
  private final SynchronizationContext syncContext =
    assertThat(receivedError[0].getCode()).isEqualTo(Status.Code.UNAVAILABLE);
        "DNS resolution failed with UNAVAILABLE");
        .setAddressesOrError(StatusOr.fromValue(ADDRESSES))

    assertThat(args.getArg(FOO_ARG_KEY)).isEqualTo(customArgValue);
import java.lang.Thread.UncaughtExceptionHandler;
        .setMetricRecorder(metricRecorder)
    };
}

import org.junit.runners.JUnit4;
  }
      }
      public void start(Listener2 listener2) {
  public void resolutionResult_toString_addressesAttributesAndConfig() {
      public void onError(Status error) {}
import java.net.SocketAddress;
    NameResolver resolver = new NameResolver() {
import org.mockito.junit.MockitoRule;

import org.junit.runner.RunWith;
        listener2.onResult(errorResult);
    assertThat(args2.getSynchronizationContext()).isSameInstanceAs(syncContext);
      public String getServiceAuthority() {
 *

  }
import org.junit.Rule;
        .build();

    NameResolver.Args args2 = args.toBuilder().build();
      }
      }
    ResolutionResult resolutionResult = ResolutionResult.newBuilder()
/** Unit tests for the inner classes in {@link NameResolver}. */
 * limitations under the License.
  @SuppressWarnings({"deprecation", "InlineMeInliner"})
    assertThat(args.getDefaultPort()).isEqualTo(defaultPort);
        .setOverrideAuthority(overrideAuthority)
import java.util.concurrent.Executors;
        .setArg(FOO_ARG_KEY, customArgValue)
        return "example.com";
    };
 * Copyright 2017 The gRPC Authors

        .setSynchronizationContext(syncContext)
    public String toString() {
  private static final List<EquivalentAddressGroup> ADDRESSES =
  public void resolutionResult_hashCode() {
  }
      Attributes.newBuilder().set(YOLO_ATTR_KEY, "To be, or not to be?").build();
import java.util.Collections;
import java.util.List;

    final String name;
  @Test
                    .withDescription("DNS resolution failed with UNAVAILABLE")))
  private static final NameResolver.Args.Key<Integer> BAR_ARG_KEY =
          Attributes attributes) {


    NameResolver.Listener listener = new NameResolver.Listener() {
    assertThat(args2.getDefaultPort()).isEqualTo(defaultPort);
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
      NameResolver.Args.Key.create("foo");
  private static final NameResolver.Args.Key<Integer> FOO_ARG_KEY =
 *

            + "serviceConfigOrError=ConfigOrError{config=foo}}");
    listener2.onAddresses(ADDRESSES, ATTRIBUTES);
  public void listener2AddressesToListener2ResolutionResultConversion() {
        throw new AssertionError("Called onAddresses on error");
  @Test
          new EquivalentAddressGroup(new FakeSocketAddress("fake-address-1"), Attributes.EMPTY));
      @Override
      mock(ScheduledExecutorService.class);
    }

    assertThat(args.getProxyDetector()).isSameInstanceAs(proxyDetector);

    final Listener2[] listener2 = new Listener2[1];
 */
  private static final Attributes.Key<String> YOLO_ATTR_KEY = Attributes.Key.create("yolo");

import io.grpc.NameResolver.ServiceConfigParser;
    assertThat(resolutionResult.toString()).isEqualTo(
    };
        .build();
  private static ConfigOrError CONFIG = ConfigOrError.fromConfig("foo");
    assertThat(args.getOverrideAuthority()).isSameInstanceAs(overrideAuthority);
import com.google.common.base.Objects;
      @Override
      return "FakeSocketAddress-" + name;

  @Mock NameResolver.Listener mockListener;
      }
  @Test
      @Override
  private final ChannelLogger channelLogger = mock(ChannelLogger.class);
  public void startOnOldListener_resolverReportsError() {
 * You may obtain a copy of the License at
    assertThat(args.getServiceConfigParser()).isSameInstanceAs(parser);
  @Test
      @Override
    return NameResolver.Args.newBuilder()
      @Override
  public void startOnOldListener_wrapperListener2UsedToStart() {
        "ResolutionResult{addressesOrError=StatusOr{value="

    assertThat(args2.getOffloadExecutor()).isSameInstanceAs(executor);
    assertThat(args2.getServiceConfigParser()).isSameInstanceAs(parser);
        .setOffloadExecutor(executor)
  private final int defaultPort = 293;
    assertThat(args.getArg(BAR_ARG_KEY)).isNull();
          NameResolver.Args.Key.create("bar");
    assertThat(args.getScheduledExecutorService()).isSameInstanceAs(scheduledExecutorService);
package io.grpc;
      new SynchronizationContext(mock(UncaughtExceptionHandler.class));
  private final int customArgValue = 42;
        onErrorCalled[0] = true;

  }
  @Rule
      Collections.singletonList(
import io.grpc.NameResolver.ResolutionResult;
  }
    assertThat(onErrorCalled[0]).isTrue();



        .setAttributes(ATTRIBUTES)
      }
import static com.google.common.truth.Truth.assertThat;
    NameResolver nameResolver = new NameResolver() {
      public void shutdown() {
import io.grpc.NameResolver.ConfigOrError;
  @Test

      }
        .setServiceConfigParser(parser)
      @Override
  private final ServiceConfigParser parser = mock(ServiceConfigParser.class);
    assertThat(args2).isNotEqualTo(args);
      @Override
    assertThat(args.getArg(BAR_ARG_KEY)).isNull();
    };
        return null;

        .setScheduledExecutorService(scheduledExecutorService)
  public void args() {
        .setServiceConfig(CONFIG)
      public void onError(Status error) {
 *     http://www.apache.org/licenses/LICENSE-2.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(args2).isNotSameInstanceAs(args);
            + "[[[FakeSocketAddress-fake-address-1]/{}]]}, attributes={yolo=To be, or not to be?}, "
      @Override
import java.util.concurrent.ScheduledExecutorService;
    resolver.start(listener);

    @Override
  }
  private final Executor executor = Executors.newSingleThreadExecutor();
    FakeSocketAddress(String name) {
        receivedError[0] = error;
        .setAttributes(ATTRIBUTES).build());
  public final MockitoRule mocks = MockitoJUnit.rule();
  private NameResolver.Args createArgs() {

  private static Attributes ATTRIBUTES =
      @Override
        .setDefaultPort(defaultPort)
      public void onAddresses(
        Objects.hashCode(StatusOr.fromValue(ADDRESSES), ATTRIBUTES, CONFIG));
    assertThat(args.getMetricRecorder()).isSameInstanceAs(metricRecorder);
import static org.mockito.Mockito.mock;


    assertThat(args2.getOverrideAuthority()).isSameInstanceAs(overrideAuthority);
        ResolutionResult errorResult = ResolutionResult.newBuilder()

import org.mockito.junit.MockitoJUnit;
        .setAddressesOrError(StatusOr.fromValue(ADDRESSES))
      }

    assertThat(resolutionResult[0].getAttributes()).isEqualTo(ATTRIBUTES);
    listener2[0].onResult(ResolutionResult.newBuilder().setAddresses(ADDRESSES)
        resolutionResult[0] = resolutionResultArg;

import java.util.concurrent.Executor;
  }
      public String getServiceAuthority() {
            .build();
    NameResolver.Args args = createArgs();
      this.name = name;
    assertThat(args.getArg(FOO_ARG_KEY)).isEqualTo(customArgValue);
    assertThat(args2.getProxyDetector()).isSameInstanceAs(proxyDetector);
  private final ScheduledExecutorService scheduledExecutorService =
  private final MetricRecorder metricRecorder = new MetricRecorder() {};

    verify(mockListener).onError(Status.CANCELLED);
    listener2[0].onError(Status.CANCELLED);
 * Licensed under the Apache License, Version 2.0 (the "License");
    final ResolutionResult[] resolutionResult = new ResolutionResult[1];
                Status.UNAVAILABLE
@RunWith(JUnit4.class)
import org.mockito.Mock;

        listener2[0] = listener2Arg;
import org.junit.Test;
 * you may not use this file except in compliance with the License.
        .setServiceConfig(CONFIG)

      public void onResult(ResolutionResult resolutionResultArg) {
        .setProxyDetector(proxyDetector)
      @Override
      public void start(Listener2 listener2Arg) {
    assertThat(args.getOffloadExecutor()).isSameInstanceAs(executor);
    verify(mockListener).onAddresses(eq(ADDRESSES), eq(ATTRIBUTES));
  private final String overrideAuthority = "grpc.io";
      public void shutdown() {}
    assertThat(args2.getScheduledExecutorService()).isSameInstanceAs(scheduledExecutorService);
import static org.mockito.Mockito.verify;
    final Status[] receivedError = new Status[1];
/*
    final boolean[] onErrorCalled = new boolean[1];
    assertThat(args.getSynchronizationContext()).isSameInstanceAs(syncContext);
    assertThat(receivedError[0].getDescription()).isEqualTo(
  @Test
    assertThat(args2.getChannelLogger()).isSameInstanceAs(channelLogger);

    assertThat(args.getChannelLogger()).isSameInstanceAs(channelLogger);
            .setAddressesOrError(StatusOr.fromStatus(
        .setChannelLogger(channelLogger)
 * See the License for the specific language governing permissions and
    }
import static org.mockito.ArgumentMatchers.eq;
public class NameResolverTest {
    assertThat(args.getMetricRecorder()).isSameInstanceAs(metricRecorder);
  private static class FakeSocketAddress extends SocketAddress {
    ResolutionResult resolutionResult = ResolutionResult.newBuilder()
        .build();
        .setAttributes(ATTRIBUTES)
  }
 * Unless required by applicable law or agreed to in writing, software
