 */
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return buffer;
 * Licensed under the Apache License, Version 2.0 (the "License");
    buffer = new OkHttpWritableBuffer(new Buffer(), 100);
 *
import org.junit.runner.RunWith;

}
package io.grpc.okhttp;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Tests for {@link OkHttpWritableBuffer}.
 * Copyright 2015 The gRPC Authors
  }
  private OkHttpWritableBuffer buffer;

  @Override
import okio.Buffer;
public class OkHttpWritableBufferTest extends WritableBufferTestBase {
  }
 * See the License for the specific language governing permissions and
  protected WritableBuffer buffer() {
 * You may obtain a copy of the License at
  }

 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.internal.WritableBufferTestBase;
@RunWith(JUnit4.class)
    return buffer.buffer().readByteArray();
 * limitations under the License.
/**
/*

 *
import io.grpc.internal.WritableBuffer;
  @Before

import org.junit.Before;
 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.

  protected byte[] writtenBytes() {
 *
 */
import org.junit.runners.JUnit4;
  public void setup() {

