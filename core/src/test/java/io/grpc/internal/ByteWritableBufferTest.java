package io.grpc.internal;
import org.junit.Before;
 *
 * You may obtain a copy of the License at

 * you may not use this file except in compliance with the License.

    return Arrays.copyOf(buffer.data, buffer.readableBytes());

import java.util.Arrays;
  @Override

 * See the License for the specific language governing permissions and
  private MessageFramerTest.ByteWritableBuffer buffer;
 * limitations under the License.
  }
}
 */
 *     http://www.apache.org/licenses/LICENSE-2.0

  protected byte[] writtenBytes() {
 * Copyright 2015 The gRPC Authors
  public void setup() {
public class ByteWritableBufferTest extends WritableBufferTestBase {
 * Unless required by applicable law or agreed to in writing, software
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/*

 * distributed under the License is distributed on an "AS IS" BASIS,
    return buffer;
 *
  }
  @Override
  @Before
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
  protected WritableBuffer buffer() {

    buffer = new MessageFramerTest.ByteWritableBuffer(100);
