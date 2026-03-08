  @Test
    CronetWritableBufferAllocator allocator = new CronetWritableBufferAllocator();


    WritableBuffer buffer = allocator.allocate(1024 * 1024 * 1024);
    WritableBuffer buffer = allocator.allocate(1000);

import org.junit.runner.RunWith;
package io.grpc.cronet;
 *
 * You may obtain a copy of the License at
import io.grpc.internal.WritableBuffer;
    assertEquals(1000, buffer.writableBytes());
import org.junit.Test;
public final class CronetWritableBufferAllocatorTest {
 * Copyright 2016 The gRPC Authors
    // Only get 1MB
    CronetWritableBufferAllocator allocator = new CronetWritableBufferAllocator();
  }

 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void testAllocateLargeBuffer() throws Exception {
/*
}
    assertEquals(1024 * 1024, buffer.writableBytes());
  @Test
import static org.junit.Assert.assertEquals;

 *
  public void testAllocate() throws Exception {
import org.junit.runners.JUnit4;
 *
 * Unless required by applicable law or agreed to in writing, software
    // Ask for 1GB
 * limitations under the License.
 */
 * you may not use this file except in compliance with the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
  }

@RunWith(JUnit4.class)
 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0
