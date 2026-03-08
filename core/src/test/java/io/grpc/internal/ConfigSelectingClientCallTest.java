public class ConfigSelectingClientCallTest {
        CallOptions.DEFAULT.withAuthority("bar.authority"));
import io.grpc.NoopClientCall;
    assertThat(call.callOptions.getOption(MethodInfo.KEY)).isEqualTo(methodInfo);
    Map<String, ?> rawMethodConfig = ImmutableMap.of(
import org.junit.runners.JUnit4;
import static com.google.common.truth.Truth.assertThat;
import org.mockito.Mock;
        channel,
        return Result.newBuilder()
  public void selectionErrorPropagatedToListener() {
    configSelectingClientCall.start(callListener, new Metadata());
import io.grpc.CallOptions;


  private final MethodDescriptor<Void, Void> method = TestMethodDescriptors.voidMethod();
      return clientCall;
        MoreExecutors.directExecutor(),
    public String authority() {
import io.grpc.Metadata;
  @Test

      }
        method,
import org.mockito.ArgumentCaptor;
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    configSelectingClientCall.start(callListener, metadata);
                  @Override
 * you may not use this file except in compliance with the License.
    };
 * You may obtain a copy of the License at
 * Copyright 2020 The gRPC Authors

    configSelectingClientCall.request(1);
import io.grpc.InternalConfigSelector;
    }
import static org.mockito.Mockito.verify;
        ));

        channel,
        configSelector,
        method,

import io.grpc.ClientCall;
import io.grpc.LoadBalancer.PickSubchannelArgs;
  private ClientCall.Listener<Void> callListener;
    configSelectingClientCall.start(callListener, new Metadata());
@RunWith(JUnit4.class)
            .setConfig(config)

        CallOptions.DEFAULT);
import io.grpc.internal.ManagedChannelServiceConfig.MethodInfo;
import java.util.Map;

        MoreExecutors.directExecutor(),
  @Rule

 *     http://www.apache.org/licenses/LICENSE-2.0


    TestCall(CallOptions callOptions) {
    assertThat(call.callOptions.getOption(callOptionsKey)).isEqualTo("fooValue");
        // This status code is considered inappropriate to propagate from the control plane...
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            null);
        configSelector,
    // CallOptions actually received from the channel when the call is created.
import org.junit.runner.RunWith;

        Metadata.Key.of("test", Metadata.ASCII_STRING_MARSHALLER);
        MoreExecutors.directExecutor(),
                new ClientInterceptor() {
                // An interceptor that mutates CallOptions based on headers value.
import io.grpc.Channel;
 * See the License for the specific language governing permissions and
  public void selectionErrorPropagatedToListener_inappropriateStatus() {
    ClientCall<Void, Void> configSelectingClientCall = new ConfigSelectingClientCall<>(

    InternalConfigSelector configSelector = new InternalConfigSelector() {
        channel,
        ImmutableMap.of(
      public Result selectConfig(PickSubchannelArgs args) {

            "initialBackoff", "1s",
  @Test
    assertThat(call.callOptions.getAuthority()).isEqualTo("bar.authority");
      call = clientCall;
    InternalConfigSelector configSelector = new InternalConfigSelector() {
  public MockitoRule mockitoRule = MockitoJUnit.rule();
    // The call should not delegate to null and fail methods with NPE.
      }
                  }
    final CallOptions.Key<String> callOptionsKey = CallOptions.Key.create("test");
  public void configSelectorInterceptsCall() {
  private TestChannel channel = new TestChannel();
    public <ReqT, RespT> ClientCall<ReqT, RespT> newCall(

      }
        CallOptions.DEFAULT);
 *
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
      return "foo.authority";
  }
            .setInterceptor(
    assertThat(statusCaptor.getValue().getCode()).isEqualTo(Status.Code.DEADLINE_EXCEEDED);
        method,
    final CallOptions callOptions;
    verify(callListener).onClose(statusCaptor.capture(), any(Metadata.class));
import org.mockito.junit.MockitoRule;
      public Result selectConfig(PickSubchannelArgs args) {
    @Override
import org.junit.Rule;
  // The underlying call directly created by the channel.
import io.grpc.ClientInterceptor;
  @Test
            ImmutableMap.<String, MethodInfo>of(),
 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.internal;
import io.grpc.internal.ManagedChannelImpl.ConfigSelectingClientCall;
        "retryPolicy",
        MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions) {

                })
}
import io.grpc.testing.TestMethodDescriptors;
            methodInfo,
    InternalConfigSelector configSelector = new InternalConfigSelector() {
  private final class TestChannel extends Channel {
      @Override
    };
                  String value = args.getHeaders().get(metadataKey);
  private TestCall<?, ?> call;
  @Mock

            "maxAttempts", 3.0D,
    verify(callListener).onClose(statusCaptor.capture(), any(Metadata.class));
            .build();
import io.grpc.Status;
  }
    final MethodInfo methodInfo = new MethodInfo(rawMethodConfig, true, 4, 4);
        return Result.forError(Status.FAILED_PRECONDITION);
  }
        configSelector,
      public Result selectConfig(final PickSubchannelArgs args) {
    configSelectingClientCall.request(1);
 * limitations under the License.
    // The call should not delegate to null and fail methods with NPE.
      @Override
      this.callOptions = callOptions;
        ManagedChannelServiceConfig config = new ManagedChannelServiceConfig(
import org.mockito.junit.MockitoJUnit;
                    callOptions = callOptions.withOption(callOptionsKey, value);
            ImmutableMap.<String, MethodInfo>of(),
            "retryableStatusCodes", ImmutableList.of("UNAVAILABLE")
  }

            null,
import com.google.common.util.concurrent.MoreExecutors;
                      MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
    ClientCall<Void, Void> configSelectingClientCall = new ConfigSelectingClientCall<>(
import static org.mockito.ArgumentMatchers.any;
                    return next.newCall(method, callOptions);
import com.google.common.collect.ImmutableList;
    @Override
/** Tests for {@link ManagedChannelImpl.ConfigSelectingClientCall}. */
    assertThat(statusCaptor.getValue().getCode()).isEqualTo(Status.Code.INTERNAL);

    metadata.put(metadataKey, "fooValue");
import io.grpc.MethodDescriptor;
  private static final class TestCall<ReqT, RespT> extends NoopClientCall<ReqT, RespT> {
    // ... so it should be represented as an internal error to highlight the control plane bug.
    Metadata metadata = new Metadata();
/*
  }
    }

        return Result.forError(Status.DEADLINE_EXCEEDED);
    final Metadata.Key<String> metadataKey =
    ClientCall<Void, Void> configSelectingClientCall = new ConfigSelectingClientCall<>(
 * distributed under the License is distributed on an "AS IS" BASIS,
            "maxBackoff", "10s",
            null,
                  public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
 *
    }
      @Override
    };
 */
 * Unless required by applicable law or agreed to in writing, software
      TestCall<ReqT, RespT> clientCall = new TestCall<>(callOptions);
import com.google.common.collect.ImmutableMap;
import org.junit.Test;
            "backoffMultiplier", 1.5D,
