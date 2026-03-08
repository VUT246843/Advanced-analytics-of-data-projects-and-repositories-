 *
import java.io.OutputStream;
 * A {@link Drainable} {@code InputStream} that reads an {@link ByteBuf}.
    implements Drainable, KnownLength {
  @Override
  @Override
    this.buf = buf;
 * See the License for the specific language governing permissions and
      return buf.readableBytes();
    buf.readBytes(target, readableBytes);

 *
import io.netty.buffer.ByteBuf;
import io.grpc.Drainable;
 * you may not use this file except in compliance with the License.
}
  public int drainTo(OutputStream target) throws IOException {


 * Copyright 2016 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
  }
@SuppressWarnings("InputStreamSlowMultibyteRead") // doesn't matter if slow. It'll throw
    return readableBytes;
    throw new UnsupportedOperationException();
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Licensed under the Apache License, Version 2.0 (the "License");

import java.io.IOException;

/*

  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/**

 */
package io.grpc.benchmarks;
  ByteBufInputStream(ByteBuf buf) {
 */
    return 0;
  private ByteBuf buf;
 *
  }
import io.grpc.KnownLength;
 * limitations under the License.
  public int read() throws IOException {
    int readableBytes = buf.readableBytes();

    buf = null;
    if (buf != null) {
  public int available() throws IOException {
 * You may obtain a copy of the License at
import java.io.InputStream;
public class ByteBufInputStream extends InputStream
    }
  @Override
