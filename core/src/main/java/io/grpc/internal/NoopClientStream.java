  public void start(ClientStreamListener listener) {}

  @Override
 * An implementation of {@link ClientStream} that silently does nothing for the operations.
  @Override

package io.grpc.internal;
 * Unless required by applicable law or agreed to in writing, software
  public void setFullStreamDecompression(boolean fullStreamDecompression) {}
  public void setCompressor(Compressor compressor) {}

import io.grpc.Status;
  @Override
  public void setMessageCompression(boolean enable) {

import io.grpc.DecompressorRegistry;
 */
  @Override
  @Override
  @Override


  @Override
  @Override
  }
  public boolean isReady() {
  @Override
/**
  public void cancel(Status status) {}
  public void setMaxOutboundMessageSize(int maxSize) {}
  @Override
  public void setAuthority(String authority) {}
  @Override


  public void appendTimeoutInsight(InsightBuilder insight) {
  public Attributes getAttributes() {
public class NoopClientStream implements ClientStream {
import io.grpc.Attributes;
  public void flush() {}
import io.grpc.Deadline;
  public static final NoopClientStream INSTANCE = new NoopClientStream();
  @Override

/*
 * limitations under the License.
  @Override
  @Override
 */


  @Override
    return Attributes.EMPTY;
 *     http://www.apache.org/licenses/LICENSE-2.0

 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
  public void optimizeForDirectExecutor() {}
  }



 * See the License for the specific language governing permissions and
  @Override


import java.io.InputStream;
    // noop
  public void request(int numMessages) {}
  public void halfClose() {}

  public void setMaxInboundMessageSize(int maxSize) {}
  public void writeMessage(InputStream message) {}


 *
    insight.append("noop");
 * You may obtain a copy of the License at
    return false;
  public void setDeadline(@Nonnull Deadline deadline) {}

import javax.annotation.Nonnull;
 * Copyright 2015 The gRPC Authors
  }
 *
  public void setDecompressorRegistry(DecompressorRegistry decompressorRegistry) {}
}
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
  @Override
  @Override
import io.grpc.Compressor;
 * distributed under the License is distributed on an "AS IS" BASIS,
