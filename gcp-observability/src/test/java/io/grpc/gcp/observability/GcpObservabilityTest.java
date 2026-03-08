      when(config.isEnableCloudTracing()).thenReturn(true);
          mock(InternalLoggingServerInterceptor.Factory.class);
import org.junit.runner.RunWith;
        .setRequestMarshaller(mock(MethodDescriptor.Marshaller.class))
        ObservabilityConfigurator configurator = (ObservabilityConfigurator) configurators.get(0);
          observability1.close();
        fail("Encountered exception: " + e);
      InternalLoggingServerInterceptor.Factory serverInterceptorFactory =

      return next.startCall(call, headers);
      verify(sink).close();

import static org.mockito.Mockito.verifyNoInteractions;
        .setFullMethodName("google.monitoring.v3.MetricService/method2")
    clientCall = conditionalClientInterceptor.interceptCall(method, CallOptions.DEFAULT, channel);
      InternalLoggingServerInterceptor.Factory serverInterceptorFactory =
        = GcpObservability.getConditionalInterceptor(
        .setFullMethodName("google.devtools.cloudtrace.v2.TraceService/method3")
    }
/*

      when(channelInterceptorFactory.create()).thenReturn(clientInterceptor);
        }
import io.grpc.CallOptions;

        assertThat(configurator.tracerFactories).isEmpty();
    MethodDescriptor<?, ?> method = MethodDescriptor.newBuilder()
    public void run() {
      ClientInterceptor clientInterceptor =
    ClientInterceptor delegate = mock(ClientInterceptor.class);
      when(config.isEnableCloudLogging()).thenReturn(true);
 * You may obtain a copy of the License at
 * Licensed under the Apache License, Version 2.0 (the "License");
      InternalLoggingChannelInterceptor.Factory channelInterceptorFactory =
    clientCall = conditionalClientInterceptor.interceptCall(method, CallOptions.DEFAULT, channel);
 *

      ObservabilityConfig config = mock(ObservabilityConfig.class);
import java.util.concurrent.TimeUnit;
      return next.newCall(method, callOptions);
        .build();
        GcpObservability observability =
import static org.mockito.Mockito.when;
  private final StaticTestingClassLoader classLoader =
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
 * Copyright 2022 The gRPC Authors
    @Override

      verify(sink).close();
      } catch (Exception e) {
  }
      } catch (Exception e) {
        .build();
      GcpObservability observability1;
      try (GcpObservability unused =
    doReturn(interceptedCall).when(delegate).interceptCall(method, CallOptions.DEFAULT, channel);
  // UsedReflectively
      }
        assertThat(configurators).hasSize(1);
 *     http://www.apache.org/licenses/LICENSE-2.0
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
import org.junit.runners.JUnit4;
import java.io.IOException;

import io.grpc.Metadata;

      InternalLoggingChannelInterceptor.Factory channelInterceptorFactory =
                  + "io\\.grpc\\.gcp\\.observability\\.interceptors\\.[^.]+|"
      Sink sink = mock(Sink.class);
          getClass().getClassLoader(),
        List<?> configurators = InternalConfiguratorRegistry.getConfigurators();
        .build();
  }
      when(config.getSampler()).thenReturn(Samplers.neverSample());
            GcpObservability.grpcInit(
        ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
        observability.close();
        classLoader.loadClass(StaticTestingClassEnableObservability.class.getName());
        CallOptions.DEFAULT, channel);
        .setRequestMarshaller(mock(MethodDescriptor.Marshaller.class))
        verify(sink).close();

import io.grpc.gcp.observability.interceptors.ConditionalClientInterceptor;
  public void enableObservability() throws Exception {
          mock(InternalLoggingChannelInterceptor.Factory.class);
        .setResponseMarshaller(mock(MethodDescriptor.Marshaller.class))
import java.util.regex.Pattern;
    method = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.UNARY)
        assertThat(configurator.clientInterceptors).isEmpty();
        ObservabilityConfigurator configurator = (ObservabilityConfigurator) configurators.get(0);
  private static class NoopServerInterceptor implements ServerInterceptor {
    Class<?> runnable =
        .setFullMethodName("some.other.random.service/method4")
    verifyNoInteractions(delegate);
    public void run() {


        .setResponseMarshaller(mock(MethodDescriptor.Marshaller.class))
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    Channel channel = mock(Channel.class);
        assertThat(observability1).isSameInstanceAs(observability);
    verifyNoInteractions(channel);
          mock(InternalLoggingChannelInterceptor.Factory.class);
  }
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
  public void conditionalInterceptor() {
import io.grpc.InternalConfiguratorRegistry;
    doReturn(returnedCall).when(channel).newCall(method, CallOptions.DEFAULT);
 * limitations under the License.
        assertThat(list).hasSize(3);
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
    public void run() {
    }
      InternalLoggingServerInterceptor.Factory serverInterceptorFactory =
import io.grpc.gcp.observability.logging.Sink;
      ServerInterceptor serverInterceptor =
      try {
    @Override
import io.grpc.ClientCall;
          mock(ServerInterceptor.class, delegatesTo(new NoopServerInterceptor()));
    assertThat(clientCall).isSameInstanceAs(returnedCall);
        List<ClientInterceptor> list = configurator.clientInterceptors;
import io.grpc.gcp.observability.interceptors.InternalLoggingServerInterceptor;
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
  @Test
        assertThat(list.get(2)).isInstanceOf(ConditionalClientInterceptor.class);

        assertThat(configurator.serverInterceptors).isEmpty();
        assertThat(configurators).hasSize(1);
    method = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.UNARY)

 *
      ObservabilityConfig config = mock(ObservabilityConfig.class);

import io.grpc.gcp.observability.GcpObservability.ObservabilityConfigurator;
import io.grpc.ServerInterceptor;

@RunWith(JUnit4.class)
  public void initFinish() throws Exception {
    }
import static org.mockito.Mockito.doReturn;
    verifyNoInteractions(delegate);

    assertThat(clientCall).isSameInstanceAs(returnedCall);
                  + "io\\.grpc\\.gcp\\.observability\\.GcpObservabilityTest\\$.*"));
import io.grpc.ServerCall;
    @Override
        try {

        .setRequestMarshaller(mock(MethodDescriptor.Marshaller.class))
        .setFullMethodName("google.logging.v2.LoggingServiceV2/method")
import static org.mockito.Mockito.verify;
    verifyNoInteractions(delegate);
        delegate);
  }
import io.grpc.Channel;
import org.junit.Test;
    assertThat(clientCall).isSameInstanceAs(interceptedCall);
      when(config.isEnableCloudMonitoring()).thenReturn(true);
        List<?> configurators = InternalConfiguratorRegistry.getConfigurators();
        assertThat(list.get(1)).isInstanceOf(ConditionalClientInterceptor.class);
  }
    method = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.UNARY)
        assertThat(configurator.serverInterceptors).hasSize(1);
        .setResponseMarshaller(mock(MethodDescriptor.Marshaller.class))
        fail("Encountered exception: " + e);
    ConditionalClientInterceptor conditionalClientInterceptor
              sink, config, channelInterceptorFactory, serverInterceptorFactory)) {
public class GcpObservabilityTest {
        .build();
}
      try {

  public static final class StaticTestingClassInitFinish implements Runnable {
        classLoader.loadClass(StaticTestingClassInitFinish.class.getName());
      } catch (IOException e) {
      Sink sink = mock(Sink.class);
      when(serverInterceptorFactory.create()).thenReturn(serverInterceptor);
        observability1 =
      when(config.getSampler()).thenReturn(Samplers.neverSample());
        } catch (IllegalStateException e) {

        fail("Encountered exception: " + e);
import io.grpc.MethodDescriptor;
  }
        gcpObservability.closeWithSleepTime(3000, TimeUnit.MILLISECONDS);
 * you may not use this file except in compliance with the License.
    doReturn(returnedCall).when(channel).newCall(method, CallOptions.DEFAULT);
import io.grpc.gcp.observability.interceptors.InternalLoggingChannelInterceptor;
                sink, config, channelInterceptorFactory, serverInterceptorFactory);
    }
      when(config.isEnableCloudTracing()).thenReturn(false);
  @Test
        .setType(MethodDescriptor.MethodType.UNARY)
import java.util.List;
 * Unless required by applicable law or agreed to in writing, software
  @Test

import io.grpc.ServerCallHandler;
    reset(channel);
        .setRequestMarshaller(mock(MethodDescriptor.Marshaller.class))
    Class<?> runnable =
  }
      new StaticTestingClassLoader(
    ClientCall<?, ?> clientCall = conditionalClientInterceptor.interceptCall(method,

          mock(InternalLoggingServerInterceptor.Factory.class);
    ClientCall<?, ?> interceptedCall = mock(ClientCall.class);
      }
          mock(InternalLoggingServerInterceptor.Factory.class);

            GcpObservability.grpcInit(
    clientCall = conditionalClientInterceptor.interceptCall(method, CallOptions.DEFAULT, channel);
package io.grpc.gcp.observability;
  }
                  + "io\\.grpc\\.InternalConfiguratorRegistry|io\\.grpc\\.ConfiguratorRegistry|"
import static org.mockito.AdditionalAnswers.delegatesTo;
                  + "io\\.grpc\\.gcp\\.observability\\.[^.]+|"
  private static class NoopClientInterceptor implements ClientInterceptor {
    }
            sink, config, channelInterceptorFactory, serverInterceptorFactory);
      ObservabilityConfig config = mock(ObservabilityConfig.class);

  public static final class StaticTestingClassDisableObservability implements Runnable {
        assertThat(configurator.tracerFactories).hasSize(2);
import io.grpc.StaticTestingClassLoader;

          mock(InternalLoggingChannelInterceptor.Factory.class);
 * distributed under the License is distributed on an "AS IS" BASIS,
          mock(ClientInterceptor.class, delegatesTo(new NoopClientInterceptor()));
        GcpObservability gcpObservability = GcpObservability.grpcInit(
      }
import io.grpc.ClientInterceptor;
        .setResponseMarshaller(mock(MethodDescriptor.Marshaller.class))
          fail("should have failed for calling close() second time");
      when(config.isEnableCloudLogging()).thenReturn(false);
          Pattern.compile(
import static org.junit.Assert.fail;
  @Test
      Sink sink = mock(Sink.class);
          assertThat(e).hasMessageThat().contains("GcpObservability already closed!");
  public static final class StaticTestingClassEnableObservability implements Runnable {
    assertThat(clientCall).isSameInstanceAs(returnedCall);
    doReturn(returnedCall).when(channel).newCall(method, CallOptions.DEFAULT);
 *
      InternalLoggingChannelInterceptor.Factory channelInterceptorFactory =
    @Override
    Class<?> runnable =
  }
import static org.mockito.Mockito.reset;
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
  @SuppressWarnings("unchecked")
 * See the License for the specific language governing permissions and
    ClientCall<?, ?> returnedCall = mock(ClientCall.class);
              sink, config, channelInterceptorFactory, serverInterceptorFactory);
    @Override
import static org.mockito.Mockito.mock;
        classLoader.loadClass(StaticTestingClassDisableObservability.class.getName());
 */
              "io\\.grpc\\.InternalConfigurator|io\\.grpc\\.Configurator|"
import static com.google.common.truth.Truth.assertThat;
  public void disableObservability() throws Exception {
          GcpObservability.grpcInit(


      when(config.isEnableCloudMonitoring()).thenReturn(false);
import io.opencensus.trace.samplers.Samplers;
