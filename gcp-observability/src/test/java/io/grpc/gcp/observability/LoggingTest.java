    public void run() {
        assertThat(Mockito.mockingDetails(mockSink).getInvocations().size()).isEqualTo(12);
      LogHelper spyLogHelper = spy(new LogHelper(sink));
   *
import org.mockito.AdditionalMatchers;

 */
    @Override
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
 * distributed under the License is distributed on an "AS IS" BASIS,
        verify(mockSink, times(12)).write(captor.capture(),
    }
  public static final class StaticTestingClassLogNever implements Runnable {
        // message(count:2)
import io.grpc.gcp.observability.logging.GcpLogSink;
   * 2. Assign permissions to service account to write logs to project specified by
}
@RunWith(JUnit4.class)
  /**
            ServerBuilder.forPort(0)
   * <p>Ignoring test, because it calls external Cloud Logging APIs.
      } catch (IOException e) {
          .thenReturn(logAlwaysFilterParams);


    public void run() {
import io.grpc.ManagedChannelBuilder;
        SimpleServiceGrpc.SimpleServiceBlockingStub stub =
  }
        throw new AssertionError("Exception while testing logging using mock sink", e);

 * See the License for the specific language governing permissions and
  }
          new InternalLoggingServerInterceptor.FactoryImpl(spyLogHelper, mockFilterHelper);
import io.grpc.ServerBuilder;
      when(mockFilterHelper.logRpcMethod(anyString(), eq(false)))
  }

  public void clientServer_interceptorCalled_logNever() throws Exception {
      }
      when(config.getCustomTags()).thenReturn(CUSTOM_TAGS);
  private static final String PROJECT_ID = "PROJECT";
      LogHelper spyLogHelper = spy(new LogHelper(mockSink));
      InternalLoggingServerInterceptor.Factory serverInterceptorFactory =
          .thenReturn(logAlwaysFilterParams);
 * You may obtain a copy of the License at
          GcpObservability.grpcInit(
      ObservabilityConfig config = mock(ObservabilityConfig.class);

    Class<?> runnable =
import static org.mockito.ArgumentMatchers.eq;
      }
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
          GcpObservability.grpcInit(
      }
   * 3. Comment @Ignore annotation
/*
            AdditionalMatchers.or(ArgumentMatchers.isNull(),

        throw new AssertionError("Exception while testing logging event filter", e);
      FilterParams logAlwaysFilterParams = FilterParams.create(true, 0, 0);
                    ManagedChannelBuilder.forAddress("localhost", port).usePlaintext().build()));
      when(mockFilterHelper2.logRpcMethod(anyString(), eq(false)))
    @Override
  @Test
        int port = cleanupRule.register(server).getPort();
              mockSink, config, channelInterceptorFactory, serverInterceptorFactory)) {
import io.grpc.gcp.observability.interceptors.ConfigFilterHelper.FilterParams;
  public void clientServer_interceptorCalled_logEvents_usingMockSink() throws Exception {
        ArgumentCaptor<GrpcLogRecord> captor = ArgumentCaptor.forClass(GrpcLogRecord.class);
      Sink mockSink = mock(GcpLogSink.class);
import io.grpc.observabilitylog.v1.GrpcLogRecord;
          new InternalLoggingChannelInterceptor.FactoryImpl(spyLogHelper, mockFilterHelper);
import static org.mockito.ArgumentMatchers.anyString;
 *

          .thenReturn(logAlwaysFilterParams);
  }
      when(config.isEnableCloudLogging()).thenReturn(true);

import static org.mockito.Mockito.mock;
 *
import org.junit.Test;
import io.grpc.gcp.observability.interceptors.ConfigFilterHelper;
      ObservabilityConfig config = mock(ObservabilityConfig.class);
                    ManagedChannelBuilder.forAddress("localhost", port).usePlaintext().build()));
        // Request message(Total count:2 (1 from client and 1 from server) and Response
  // UsedReflectively
            .isEqualTo("Hello buddy");
import java.io.IOException;

   * 4. This test is expected to pass when ran with above setup. This has been verified manually.
      when(config.isEnableCloudLogging()).thenReturn(true);
import static com.google.common.truth.Truth.assertThat;
import static org.mockito.Mockito.times;
  @Test
                .build()
    }
      "KEY2", "VALUE2");

      FilterParams logAlwaysFilterParams = FilterParams.create(true, 1024, 10);
import io.grpc.testing.protobuf.SimpleServiceGrpc;
        // = 8
  public void clientServer_interceptorCalled_logAlways() throws Exception {
      ConfigFilterHelper mockFilterHelper = mock(ConfigFilterHelper.class);
        verifyNoInteractions(mockSink);
      when(mockFilterHelper2.logRpcMethod(anyString(), eq(true)))
import org.junit.runner.RunWith;
        assertThat(ObservabilityTestHelper.makeUnaryRpcViaClientStub("buddy", stub))
          new GcpLogSink(
  private static final ImmutableMap<String, String> CUSTOM_TAGS = ImmutableMap.of(
  public static final class StaticTestingClassLogEventsUsingMockSink implements Runnable {
                    ManagedChannelBuilder.forAddress("localhost", port).usePlaintext().build()));
            ServerBuilder.forPort(0)
            .isEqualTo("Hello buddy");
      } catch (IOException e) {
      ConfigFilterHelper mockFilterHelper2 = mock(ConfigFilterHelper.class);
 * Unless required by applicable law or agreed to in writing, software
import io.opencensus.trace.SpanContext;
  @Ignore
        SimpleServiceGrpc.SimpleServiceBlockingStub stub =
            SimpleServiceGrpc.newBlockingStub(
            SimpleServiceGrpc.newBlockingStub(
            ServerBuilder.forPort(0)
public class LoggingTest {
        verifyNoInteractions(spyLogHelper);
          .thenReturn(logAlwaysFilterParams);
import static org.mockito.Mockito.when;
          assertThat(record.getType()).isInstanceOf(GrpcLogRecord.EventType.class);
import org.junit.Ignore;
 *     http://www.apache.org/licenses/LICENSE-2.0


package io.grpc.gcp.observability;
      new StaticTestingClassLoader(getClass().getClassLoader(), Pattern.compile("io\\.grpc\\..*"));
          new InternalLoggingChannelInterceptor.FactoryImpl(spyLogHelper, mockFilterHelper2);
        for (GrpcLogRecord record : captor.getAllValues()) {
      when(config.isEnableCloudLogging()).thenReturn(true);
            SimpleServiceGrpc.newBlockingStub(
        assertThat(ObservabilityTestHelper.makeUnaryRpcViaClientStub("buddy", stub))
      InternalLoggingChannelInterceptor.Factory channelInterceptorFactory =
        }
        SimpleServiceGrpc.SimpleServiceBlockingStub stub =
                .addService(new ObservabilityTestHelper.SimpleServiceImpl())
          new InternalLoggingServerInterceptor.FactoryImpl(spyLogHelper, mockFilterHelper2);
import com.google.common.collect.ImmutableMap;

      "KEY1", "Value1",
              PROJECT_ID, config, Collections.emptySet(),
      ObservabilityConfig config = mock(ObservabilityConfig.class);

      FilterParams logNeverFilterParams = FilterParams.create(false, 0, 0);
        int port = cleanupRule.register(server).getPort();

      try (GcpObservability observability =
import io.grpc.gcp.observability.logging.Sink;
      Sink sink =
  private final StaticTestingClassLoader classLoader =
          .thenReturn(logNeverFilterParams);
      when(mockFilterHelper.logRpcMethod(anyString(), eq(true)))
      InternalLoggingServerInterceptor.Factory serverInterceptorFactory =
  }
        assertThat(Mockito.mockingDetails(spyLogHelper).getInvocations().size()).isGreaterThan(11);
      try (GcpObservability unused =
import io.grpc.gcp.observability.logging.TraceLoggingHelper;
        // Since cancel is not invoked, it will be 12.
      InternalLoggingServerInterceptor.Factory serverInterceptorFactory =
  }
  public static final class StaticTestingClassEndtoEndLogging implements Runnable {
import org.mockito.ArgumentMatchers;
import java.util.regex.Pattern;
        Server server =

    Class<?> runnable =

import org.mockito.Mockito;
        // events are not in the event_types list, i.e  14 - 2(cancel) - 2(req_msg) - 2(resp_msg)
      Sink mockSink = mock(GcpLogSink.class);
import io.grpc.gcp.observability.interceptors.LogHelper;
   * To test cloud logging setup locally,
    public void run() {
import java.util.Collections;
        classLoader.loadClass(LoggingTest.StaticTestingClassEndtoEndLogging.class.getName());
 * Copyright 2022 The gRPC Authors
          .thenReturn(logNeverFilterParams);
      try (GcpObservability unused =
              mockSink, config, channelInterceptorFactory, serverInterceptorFactory)) {
import io.grpc.testing.GrpcCleanupRule;
import org.junit.ClassRule;
      when(mockFilterHelper.logRpcMethod(anyString(), eq(true)))
   */
                cleanupRule.register(
import static org.mockito.Mockito.verify;
      LogHelper spyLogHelper = spy(new LogHelper(mockSink));

import org.mockito.ArgumentCaptor;
    }
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
   * variable PROJECT_ID

  @ClassRule
   * </p>
                .build()
                cleanupRule.register(
import io.grpc.Server;
                .start();
import io.grpc.gcp.observability.interceptors.InternalLoggingServerInterceptor;
 * limitations under the License.
                .start();
          assertThat(record.getLogger()).isInstanceOf(GrpcLogRecord.EventLogger.class);
                .start();
          GcpObservability.grpcInit(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          new InternalLoggingChannelInterceptor.FactoryImpl(spyLogHelper, mockFilterHelper);
 * you may not use this file except in compliance with the License.
        classLoader.loadClass(StaticTestingClassLogEventsUsingMockSink.class.getName());

                cleanupRule.register(

 *
        int port = cleanupRule.register(server).getPort();
        Server server =
        // Total number of calls should have been 14 (6 from client and 6 from server)
            .isEqualTo("Hello buddy");
        assertThat(ObservabilityTestHelper.makeUnaryRpcViaClientStub("buddy", stub))
import org.junit.runners.JUnit4;
 * Licensed under the Apache License, Version 2.0 (the "License");
        Server server =
      InternalLoggingChannelInterceptor.Factory channelInterceptorFactory =
      ConfigFilterHelper mockFilterHelper = mock(ConfigFilterHelper.class);
import static org.mockito.Mockito.spy;
  @Test
  public static final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();
                .addService(new ObservabilityTestHelper.SimpleServiceImpl())
   * Cloud logging test using global interceptors.
import io.grpc.StaticTestingClassLoader;
      } catch (IOException e) {
      when(mockFilterHelper.logRpcMethod(anyString(), eq(false)))
    @Override
      InternalLoggingChannelInterceptor.Factory channelInterceptorFactory =
   * 1. Set up Cloud auth credentials
                .build()
              mock(TraceLoggingHelper.class));
import io.grpc.gcp.observability.interceptors.InternalLoggingChannelInterceptor;
        throw new AssertionError("Exception while testing logging", e);
        classLoader.loadClass(LoggingTest.StaticTestingClassLogNever.class.getName());
              sink, config, channelInterceptorFactory, serverInterceptorFactory)) {
import static org.mockito.Mockito.verifyNoInteractions;
                .addService(new ObservabilityTestHelper.SimpleServiceImpl())
                ArgumentMatchers.any(SpanContext.class)));
          new InternalLoggingServerInterceptor.FactoryImpl(spyLogHelper, mockFilterHelper);
    Class<?> runnable =
