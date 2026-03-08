    assertNull(stub.getCallOptions().getDeadline());
  }
 * Tests for stub reconfiguration.
  @Test
import org.mockito.Mock;
    SimpleRequest request = SimpleRequest.getDefaultInstance();
  public void testConfigureDeadline() {

import org.junit.runner.RunWith;
import static org.mockito.ArgumentMatchers.any;
import io.grpc.Channel;
    when(channel.newCall(
}
    // New altered config

/*
import static org.junit.Assert.assertEquals;
import io.grpc.ClientCall;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
public class StubConfigTest {

    CallOptions options1 = stub.getCallOptions();

package io.grpc.stub;

  @Mock
    stub.unaryCall(request, responseObserver);
@RunWith(JUnit4.class)
 * See the License for the specific language governing permissions and
 *
import io.grpc.testing.integration.TestServiceGrpc;
   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    stub = stub.withDeadlineAfter(2, NANOSECONDS);
import io.grpc.Deadline;
 *

        new NoopClientCall<>();
            ArgumentMatchers.<MethodDescriptor<SimpleRequest, SimpleResponse>>any(),
    TestServiceGrpc.TestServiceBlockingStub stub = TestServiceGrpc.newBlockingStub(channel);
import static org.mockito.ArgumentMatchers.same;
import io.grpc.NoopClientCall;
  public void testStubCallOptionsPopulatedToNewCall() {
    // Default config unchanged

    assertNull(stub.getCallOptions().getDeadline());
  private StreamObserver<SimpleResponse> responseObserver;
 * Copyright 2014 The gRPC Authors
 *
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
import org.mockito.ArgumentMatchers;
            any(CallOptions.class)))
import org.junit.Before;
  }
    stub.unaryCall(request, responseObserver);
import org.junit.Rule;
    TestServiceGrpc.TestServiceBlockingStub reconfiguredStub = stub.withDeadline(deadline);
 * limitations under the License.
    Deadline deadline = Deadline.after(2, NANOSECONDS);
   * Sets up mocks.
    verify(channel).newCall(same(TestServiceGrpc.getUnaryCallMethod()), same(options2));
import io.grpc.testing.integration.Messages.SimpleRequest;
 * distributed under the License is distributed on an "AS IS" BASIS,
    // Create a default stub
    ClientCall<SimpleRequest, SimpleResponse> call =
 */
 * You may obtain a copy of the License at
    assertEquals(deadline, reconfiguredStub.getCallOptions().getDeadline());
import io.grpc.MethodDescriptor;
    CallOptions options2 = stub.getCallOptions();
 * you may not use this file except in compliance with the License.
import static org.mockito.Mockito.verify;
    TestServiceGrpc.TestServiceStub stub = TestServiceGrpc.newStub(channel);
/**
    assertNotSame(options1, options2);
import org.mockito.junit.MockitoRule;
  @Before public void setUp() {
import org.junit.Test;
  @Test
    // Reconfigure it
  /**
 * Unless required by applicable law or agreed to in writing, software
import static org.junit.Assert.assertNull;

 * Licensed under the Apache License, Version 2.0 (the "License");
    verify(channel).newCall(same(TestServiceGrpc.getUnaryCallMethod()), same(options1));
  }
import static org.junit.Assert.assertNotSame;
import static org.mockito.Mockito.when;
 *     http://www.apache.org/licenses/LICENSE-2.0

  @Mock
import org.junit.runners.JUnit4;
import org.mockito.junit.MockitoJUnit;
 */
import io.grpc.testing.integration.Messages.SimpleResponse;
import io.grpc.CallOptions;
  private Channel channel;
        .thenReturn(call);
