  }

  @Test

        ReadableBuffer.class, delegate, buffer, Collections.<Method>emptyList());
  public void hasArray() {
 * Unless required by applicable law or agreed to in writing, software
  @Test
  public void readableBytes() {
  public void readUnsignedByte() {
import java.io.IOException;
    buffer.skipBytes(1);
  }
    assertEquals(1, buffer.readInt());
  @Mock private ReadableBuffer delegate;
  }
@RunWith(JUnit4.class)
 * You may obtain a copy of the License at
import org.junit.Rule;


    buffer = new ForwardingReadableBuffer(delegate) {};


  }
import org.junit.Test;

    OutputStream dest = mock(OutputStream.class);
/*
import org.junit.runners.JUnit4;

    assertEquals(array, buffer.array());
  @Before
}

    assertEquals(1, buffer.readUnsignedByte());
import static org.junit.Assert.assertEquals;
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
  public void array() {

 * See the License for the specific language governing permissions and
import java.lang.reflect.Method;
    verify(delegate).readBytes(dest, 1);
import static org.mockito.Mockito.when;
  public void close() {
    buffer.readBytes(dest, 1);
 *

    when(delegate.hasArray()).thenReturn(true);
    assertEquals(true, buffer.hasArray());
  public void arrayOffset() {
    when(delegate.array()).thenReturn(array);
    when(delegate.readInt()).thenReturn(1);
  @Test
    when(delegate.readableBytes()).thenReturn(1);
  }


 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoRule;
  public void readBytes_overload2() throws IOException {
  public void allMethodsForwarded() throws Exception {
    buffer.close();

 *
  public void readBytes() {
 *

import org.mockito.Mock;
  private ForwardingReadableBuffer buffer;
import org.junit.Before;
import static org.mockito.Mockito.mock;
    assertEquals(1, buffer.readableBytes());
import java.io.OutputStream;

  }
    buffer.readBytes(dest, 1, 2);

  @Test

/** Tests for {@link ForwardingReadableBuffer}. */

  public void skipBytes() {
  }


 * you may not use this file except in compliance with the License.
    ForwardingTestUtil.testMethodsForwarded(
    verify(delegate).readBytes(1);

 */
    byte[] array = new byte[1];
    verify(delegate).skipBytes(1);
 * Licensed under the Apache License, Version 2.0 (the "License");
    verify(delegate).readBytes(dest, 1, 2);
  @Test

import static org.mockito.Mockito.verify;
  public void readInt() {
  }
import io.grpc.ForwardingTestUtil;
  }
import org.mockito.junit.MockitoJUnit;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void setUp() {
    assertEquals(1, buffer.arrayOffset());
  }
 * limitations under the License.
  }

  @Test
  @Test
    when(delegate.readUnsignedByte()).thenReturn(1);
  }
  }

package io.grpc.internal;

    buffer.readBytes(1);
 * distributed under the License is distributed on an "AS IS" BASIS,


  @Test
public class ForwardingReadableBufferTest {

    verify(delegate).close();
 * Copyright 2015 The gRPC Authors
  @Test
  @Test
    byte[] dest = new byte[1];
import java.util.Collections;
  @Test
  public void readBytes_overload3() {
    when(delegate.arrayOffset()).thenReturn(1);
  @Test
