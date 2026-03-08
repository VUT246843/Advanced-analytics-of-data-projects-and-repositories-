  }
    assertEquals(1024 * 1024, buffer.writableBytes());
public class NettyWritableBufferAllocatorTest extends WritableBufferAllocatorTestBase {
 */
 *
    return allocator;
  public void testCapacityIsExactAboveMinimum() {

    assertEquals(9000, buffer.writableBytes());
 * Unless required by applicable law or agreed to in writing, software
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
 *
 * You may obtain a copy of the License at
package io.grpc.netty;
 * Tests for {@link NettyWritableBufferAllocator}.
import org.junit.Test;

          new NettyWritableBufferAllocator(ByteBufAllocator.DEFAULT);

  @Test
}
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  protected WritableBufferAllocator allocator() {
import org.junit.runner.RunWith;
@RunWith(JUnit4.class)
  }

 */

import io.grpc.internal.WritableBuffer;
import io.grpc.internal.WritableBufferAllocatorTestBase;
import org.junit.runners.JUnit4;
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
    WritableBuffer buffer = allocator().allocate(9000);
  @Test
  private final NettyWritableBufferAllocator allocator =
 *
/**
  public void testCapacityIsCappedAtMaximum() {
  @Override
/*
 * See the License for the specific language governing permissions and
    assertEquals(0, buffer.readableBytes());
    WritableBuffer buffer = allocator().allocate(1024 * 1025);
import io.grpc.internal.WritableBufferAllocator;
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.netty.buffer.ByteBufAllocator;
    assertEquals(0, buffer.readableBytes());


 * you may not use this file except in compliance with the License.
    // Current max is 1MB
import static org.junit.Assert.assertEquals;
 * Copyright 2015 The gRPC Authors

