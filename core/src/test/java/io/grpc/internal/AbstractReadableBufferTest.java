      stub = stub.thenReturn(b);


import org.mockito.stubbing.OngoingStubbing;
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void readNegativeIntShouldSucceed() {
import static org.mockito.Mockito.when;
import org.junit.runner.RunWith;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
    mockBytes(0xFF, 0xEE, 0xDD, 0xCC);
  @Test
 *
 * Unless required by applicable law or agreed to in writing, software
  private void mockBytes(int... bytes) {

 */
  public final MockitoRule mocks = MockitoJUnit.rule();
    when(buffer.readableBytes()).thenReturn(bytes.length);
package io.grpc.internal;
  public void readPositiveIntShouldSucceed() {
import org.mockito.Mock;

  }
 * See the License for the specific language governing permissions and
    assertEquals(0x7FEEDDCC, buffer.readInt());
import org.mockito.junit.MockitoJUnit;
 *     http://www.apache.org/licenses/LICENSE-2.0

 */
/*
  private AbstractReadableBuffer buffer;
  }
}
    for (int b : bytes) {
    OngoingStubbing<Integer> stub = when(buffer.readUnsignedByte());
  @Rule
    assertEquals(0xFFEEDDCC, buffer.readInt());


import static org.junit.Assert.assertEquals;
 *
/**
 * limitations under the License.
@RunWith(JUnit4.class)

  @Mock
import org.junit.runners.JUnit4;
 * Copyright 2014 The gRPC Authors
 *
import org.junit.Rule;
    mockBytes(0x7F, 0xEE, 0xDD, 0xCC);
 * Tests for {@link AbstractReadableBuffer}.
    }
  @Test
import org.mockito.junit.MockitoRule;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * You may obtain a copy of the License at
public class AbstractReadableBufferTest {
import org.junit.Test;
 * you may not use this file except in compliance with the License.

