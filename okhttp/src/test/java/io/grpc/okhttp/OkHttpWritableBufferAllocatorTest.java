}
 */
    assertEquals(Segment.SIZE, SEGMENT_SIZE_COPY);
  protected WritableBufferAllocator allocator() {
import io.grpc.internal.WritableBufferAllocator;
  @SuppressWarnings("KotlinInternal")
    WritableBuffer buffer = allocator().allocate(1024 * 1025);

/**

    return allocator;
  }
 * distributed under the License is distributed on an "AS IS" BASIS,

 * Licensed under the Apache License, Version 2.0 (the "License");

import okio.Segment;
 * You may obtain a copy of the License at

  private final OkHttpWritableBufferAllocator allocator = new OkHttpWritableBufferAllocator();
    assertEquals(0, buffer.readableBytes());
    WritableBuffer buffer = allocator().allocate(4096);
    assertEquals(1024 * 1024, buffer.writableBytes());

  }

    assertEquals(SEGMENT_SIZE_COPY, buffer.writableBytes());
 * Unless required by applicable law or agreed to in writing, software
public class OkHttpWritableBufferAllocatorTest extends WritableBufferAllocatorTestBase {

  @Override
  @Test
 */
    assertEquals(0, buffer.readableBytes());
 * limitations under the License.
 * Tests for {@link OkHttpWritableBufferAllocator}.
import static org.junit.Assert.assertEquals;

 *     http://www.apache.org/licenses/LICENSE-2.0
  }
@RunWith(JUnit4.class)
 *
import org.junit.Test;
  public void testCapacity() {
  @Test
    WritableBuffer buffer = allocator().allocate(SEGMENT_SIZE_COPY + 1);
  public void testSegmentSizeMatchesKotlin() {
import io.grpc.internal.WritableBuffer;

    assertEquals(0, buffer.readableBytes());
  @Test
  }
package io.grpc.okhttp;
import io.grpc.internal.WritableBufferAllocatorTestBase;
 * you may not use this file except in compliance with the License.
  @SuppressWarnings("KotlinInternal")
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
/*
  public void testInitialCapacityHasMaximum() {
  }
  @Test
 * See the License for the specific language governing permissions and
import static io.grpc.okhttp.OkHttpWritableBufferAllocator.SEGMENT_SIZE_COPY;
  public void testIsExactBelowMaxCapacity() {
import org.junit.runners.JUnit4;
 *
 * Copyright 2015 The gRPC Authors
import org.junit.runner.RunWith;
    assertEquals(SEGMENT_SIZE_COPY * 2, buffer.writableBytes());
