      }
      ServerServiceDefinition.builder(new ServiceDescriptor("service_foo", flowMethod))
    assertEquals(1, call.numCloses);
    final Metadata expectedMetadata;
/**
  @Test

 * confused with the unit tests that validate gRPC's usage of interceptors.

import io.grpc.MethodDescriptor;
  }
      throw new AssertionError("Not exactly one method present");
package io.grpc.util;
    FakeServerCall<Void, Void> call =
 * limitations under the License.



    int numCloses;

  private MethodDescriptor<Void, Void> flowMethod = TestMethodDescriptors.voidMethod();

      }
    // and the exception should not propagate to the method's caller
    // The interceptor should have handled the error by directly closing the ServerCall
import io.grpc.testing.TestMethodDescriptors;
  private static class VoidCallListener extends ServerCall.Listener<Void> {
    ServerCall.Listener<Void> callDoubleSreListener =
      @Override
    final StatusRuntimeException exception =
      @Override
import io.grpc.StatusRuntimeException;

      public void onHalfClose() {
    final Metadata expectedMetadata = new Metadata();

import io.grpc.ServerInterceptors;

        throw exception;

import io.grpc.ServerCall;
        throw exception;
import io.grpc.ServerServiceDefinition;
  private ServerCallHandler<Void, Void> handler = new ServerCallHandler<Void, Void>() {
    return (ServerMethodDefinition<Void, Void>) getOnlyElement(serviceDef.getMethods());
      if (status == expectedStatus && trailers == expectedMetadata) {

  };
      @Override
 *
 */
        getSoleMethod(intercepted).getServerCallHandler().startCall(call, headers);
      public void onCall(ServerCall<Void, Void> call, Metadata headers) {
    final Status expectedStatus = Status.UNAVAILABLE;

      @Override
}
          ServerCall<Void, Void> call, Metadata headers) {
    callClosedListener.onHalfClose(); // should not trigger a close
import static org.junit.Assert.assertEquals;
      public void onReady() {
        numCloses++;
  }
  private static ServerMethodDefinition<Void, Void> getSoleMethod(

 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.runners.JUnit4;
      @Override
        throw exception;
        throw exception;
    FakeServerCall<Void, Void> call =
 * Licensed under the Apache License, Version 2.0 (the "License");
    final Status unexpectedStatus = Status.CANCELLED;
    getSoleMethod(intercepted).getServerCallHandler().startCall(call, headers).onCancel();
import io.grpc.Metadata;
        serviceDefinition,
        new StatusRuntimeException(expectedStatus, expectedMetadata);
      public void onHalfClose() {
import io.grpc.ServerCallHandler;
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
      public ServerCall.Listener<Void> startCall(
      }
      }
      }
      ServerServiceDefinition serviceDef) {
    callDoubleSreListener.onMessage(null); // the only close with our exception
 */
      @Override
      }
      this.expectedMetadata = expectedMetadata;
      }
    callDoubleSreListener.onHalfClose(); // should not trigger a close

        throw exception;
  }
    if (serviceDef.getMethods().size() != 1) {
      public void onHalfClose() {
    }
    final StatusRuntimeException exception =
  public void statusRuntimeExceptionTransmitter() {
    }

  @SuppressWarnings("unchecked")
import io.grpc.ServerMethodDefinition;
    assertEquals(5, call.numCloses);
 * You may obtain a copy of the License at
    ServerServiceDefinition intercepted = ServerInterceptors.intercept(
    @SuppressWarnings("ReferenceEquality")
        return listener;
    // this listener closes the call when it is initialized with startCall
        throw exception;
    public void close(Status status, Metadata trailers) {
      public void onComplete() {
  private static class FakeServerCall<ReqT, RespT> extends NoopServerCall<ReqT, RespT> {
      }
    };
    ServerServiceDefinition intercepted = ServerInterceptors.intercept(
/*
    };
      }

      this.expectedStatus = expectedStatus;
@RunWith(JUnit4.class)
        Arrays.asList(TransmitStatusRuntimeExceptionInterceptor.instance()));
    getSoleMethod(intercepted).getServerCallHandler().startCall(call, headers).onReady();
import org.junit.runner.RunWith;
    listener = new VoidCallListener() {
    getSoleMethod(intercepted).getServerCallHandler().startCall(call, headers).onHalfClose();
 * Unless required by applicable law or agreed to in writing, software

    };
    ServerCall.Listener<Void> callClosedListener =
        new StatusRuntimeException(expectedStatus, expectedMetadata);
      public void onMessage(Void message) {
    final Status expectedStatus = Status.UNAVAILABLE;
    @Override
        new FakeServerCall<>(expectedStatus, expectedMetadata);
 * See the License for the specific language governing permissions and
    // call is already closed, does not match exception
import java.util.Arrays;
        call.close(unexpectedStatus, headers);
  @Test
import io.grpc.Status;

        serviceDefinition,
 *
  private final Metadata headers = new Metadata();
  private VoidCallListener listener;
      }
      }
  public void statusRuntimeExceptionTransmitterIgnoresClosedCalls() {
        throw exception;
          .build();
  }
    final Metadata expectedMetadata = new Metadata();
 *

      @Override
public class UtilServerInterceptorsTest {
    public void onCall(ServerCall<Void, Void> unused, Metadata unused2) { }
 * Copyright 2017 The gRPC Authors
    getSoleMethod(intercepted).getServerCallHandler().startCall(call, headers).onComplete();
        new FakeServerCall<>(expectedStatus, expectedMetadata);
import static com.google.common.collect.Iterables.getOnlyElement;
        throw exception;

import org.junit.Test;
    getSoleMethod(intercepted).getServerCallHandler().startCall(call, headers).onMessage(null);
      public void onCancel() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.ServiceDescriptor;
    FakeServerCall(Status expectedStatus, Metadata expectedMetadata) {
        listener.onCall(call, headers);
          .addMethod(flowMethod, handler)
      @Override

    listener = new VoidCallListener() {
      @Override
  private ServerServiceDefinition serviceDefinition =

      @Override
    listener = new VoidCallListener() {
 * you may not use this file except in compliance with the License.

 * Unit test for {@link io.grpc.ServerInterceptor} implementations that come with gRPC. Not to be
        getSoleMethod(intercepted).getServerCallHandler().startCall(call, headers);
        Arrays.asList(TransmitStatusRuntimeExceptionInterceptor.instance()));
      public void onMessage(Void message) {
    }
import io.grpc.NoopServerCall;
    final Status expectedStatus;
