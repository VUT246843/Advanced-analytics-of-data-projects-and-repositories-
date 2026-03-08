 * Copyright 2015 The gRPC Authors
import io.netty.buffer.Unpooled;
package io.grpc.netty;
@RunWith(JUnit4.class)
    return Arrays.copyOfRange(b, fromIdx, buffer.readableBytes());
  }

 *
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.runners.JUnit4;

  @Override
public class NettyWritableBufferTest extends WritableBufferTestBase {

    return buffer;
  @Before
    int fromIdx = buffer.bytebuf().arrayOffset();
 * Unless required by applicable law or agreed to in writing, software
import org.junit.Before;
    byte[] b = buffer.bytebuf().array();

  protected byte[] writtenBytes() {
 */
 * you may not use this file except in compliance with the License.
/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    buffer.release();
 *
    buffer = new NettyWritableBuffer(Unpooled.buffer(100));
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
  public void setup() {
  protected WritableBuffer buffer() {
import org.junit.After;
  public void teardown() {
import io.grpc.internal.WritableBuffer;

 * See the License for the specific language governing permissions and
 *
  }

import io.grpc.internal.WritableBufferTestBase;
  }
  @After
import org.junit.runner.RunWith;
 */

 * distributed under the License is distributed on an "AS IS" BASIS,
/**
 * Tests for {@link NettyWritableBuffer}.
import java.util.Arrays;
  @Override

 * You may obtain a copy of the License at
}
  private NettyWritableBuffer buffer;
