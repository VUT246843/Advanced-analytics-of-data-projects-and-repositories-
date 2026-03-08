      message = null;

    }
  @Override
  // Once there has been a read operation on this stream, *message* is serialized to *partial* and

  }
package io.grpc.protobuf.lite;
  }

 * You may obtain a copy of the License at
import java.io.InputStream;
  public int available() {
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
      return partial.read(b, off, len);
    return parser;
final class ProtoInputStream extends InputStream implements Drainable, KnownLength {
  // ProtoInputStream is first initialized with a *message*. *partial* is initially null.

 */
      written = 0;
    if (partial != null) {

    }
  private final Parser<?> parser;
  @Override


  public int read() {
    int written;
import java.io.OutputStream;
 *
    } else if (partial != null) {
    return -1;
import javax.annotation.Nullable;
    }

    } else {
 * An {@link InputStream} backed by a protobuf.
  }
  }
 * Unless required by applicable law or agreed to in writing, software
      partial = new ByteArrayInputStream(message.toByteArray());
 *
    }
    }
    this.message = message;
      partial = new ByteArrayInputStream(message.toByteArray());
 * Copyright 2014 The gRPC Authors
}
      partial = null;
        stream.checkNoSpaceLeft();
        partial = null;
    return -1;
  public int drainTo(OutputStream target) throws IOException {
 * See the License for the specific language governing permissions and
      if (size == 0) {
    if (message != null) {
      }
  }
        message.writeTo(stream);
    if (partial != null) {
        return -1;
  @Nullable private ByteArrayInputStream partial;
  ProtoInputStream(MessageLite message, Parser<?> parser) {
  public int read(byte[] b, int off, int len) throws IOException {
        stream.flush();
    return 0;
      int size = message.getSerializedSize();
    return written;
import com.google.protobuf.CodedOutputStream;

  @Nullable private MessageLite message;
        partial = null;
        CodedOutputStream stream = CodedOutputStream.newInstance(b, off, size);
      message = null;
  @Override
    }
 */
import com.google.protobuf.MessageLite;
    } else if (partial != null) {
/**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        return size;
 *

      if (len >= size) {
      return partial.read();
  }

/*

      return message.getSerializedSize();
  }
        // This is the only case that is zero-copy.
import java.io.ByteArrayInputStream;
  Parser<?> parser() {

import io.grpc.KnownLength;
      written = (int) ProtoLiteUtils.copy(partial, target);
 * limitations under the License.
        message = null;
      written = message.getSerializedSize();
  MessageLite message() {
  @Override
    }
      message = null;
    return message;
import java.io.IOException;
      message.writeTo(target);
import io.grpc.Drainable;
    if (message != null) {
  // set to null.
    this.parser = parser;
    if (message == null) {
    if (message != null) {
        message = null;
      throw new IllegalStateException("message not available");
import com.google.protobuf.Parser;
 * distributed under the License is distributed on an "AS IS" BASIS,
      }
    if (message != null) {
      return partial.available();
 * you may not use this file except in compliance with the License.
