
    }
  }
 * you may not use this file except in compliance with the License.

package io.grpc.okhttp;
import okio.Buffer;
      buffer = new OkHttpReadableBuffer(empty.writeUtf8(msg));
    Buffer empty = new Buffer();
/**
  @Override

 */
      empty.close();
 * Copyright 2015 The gRPC Authors
  @Before
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.internal.ReadableBufferTestBase;
    } finally {
    // Not supported.
  @Override
  public void setup() {
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.Test;
import io.grpc.internal.ReadableBuffer;
  @Test
 *
public class OkHttpReadableBufferTest extends ReadableBufferTestBase {
 * Tests for {@link OkHttpReadableBuffer}.
import org.junit.runner.RunWith;
    return buffer;
/*
 *     http://www.apache.org/licenses/LICENSE-2.0

  public void markAndResetWithReadShouldSucceed() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
@RunWith(JUnit4.class)
 */
 *
  @Override
import org.junit.runners.JUnit4;
  }
  }
  }
    try {
  /** Initialize buffer. */
 * limitations under the License.
  public void markAndResetWithReadToReadableBufferShouldSucceed() {
 * You may obtain a copy of the License at


}
    // Not supported.

 * Licensed under the Apache License, Version 2.0 (the "License");
  @SuppressWarnings("resource")
  protected ReadableBuffer buffer() {

import org.junit.Before;

  private OkHttpReadableBuffer buffer;
 *
 * See the License for the specific language governing permissions and
  @Test
