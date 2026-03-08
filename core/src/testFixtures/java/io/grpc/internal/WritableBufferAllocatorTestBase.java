 * Licensed under the Apache License, Version 2.0 (the "License");

  public void testBuffersAreDifferent() {
 *     http://www.apache.org/licenses/LICENSE-2.0
public abstract class WritableBufferAllocatorTestBase {
 * Unless required by applicable law or agreed to in writing, software
    WritableBuffer buffer2 = allocator().allocate(100);
 */
    assertNotSame(buffer1, buffer2);
/**

import org.junit.Test;
    buffer1.release();

 * limitations under the License.
    WritableBuffer buffer1 = allocator().allocate(100);
 * Copyright 2015 The gRPC Authors
package io.grpc.internal;
import static org.junit.Assert.assertNotSame;
import org.junit.runners.JUnit4;
@RunWith(JUnit4.class)
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.runner.RunWith;
 * You may obtain a copy of the License at

    buffer2.release();

 * Abstract base class for tests of {@link WritableBufferAllocator} subclasses.
 * you may not use this file except in compliance with the License.
 *

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test
 */
 *
  }
/*
 *


 * See the License for the specific language governing permissions and
}
  protected abstract WritableBufferAllocator allocator();
