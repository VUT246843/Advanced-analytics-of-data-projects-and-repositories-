  @Override
    return delegate().isReady();
 * You may obtain a copy of the License at
import io.grpc.Compressor;
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override

  }
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
    delegate().flush();
    return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();

  }

  }
  public void cancel(Status reason) {
    delegate().setMaxInboundMessageSize(maxSize);
  @Override

  @Override
  public void appendTimeoutInsight(InsightBuilder insight) {


import com.google.common.base.MoreObjects;
  }
 * See the License for the specific language governing permissions and
 */
  public void optimizeForDirectExecutor() {
  @Override
/*
  }


    delegate().appendTimeoutInsight(insight);
  @Override
  }
  }


 * Copyright 2018 The gRPC Authors
  public void writeMessage(InputStream message) {

abstract class ForwardingClientStream implements ClientStream {

    delegate().setDeadline(deadline);



import java.io.InputStream;
    delegate().setDecompressorRegistry(decompressorRegistry);

  @Override
  public void flush() {
  }

    delegate().setAuthority(authority);
  }

  }
    delegate().request(numMessages);

  public void halfClose() {
  @Override

  }
  }
    return delegate().getAttributes();
  public void setMaxOutboundMessageSize(int maxSize) {
  public void setMaxInboundMessageSize(int maxSize) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    delegate().halfClose();
  protected abstract ClientStream delegate();
    delegate().cancel(reason);
  public void setDecompressorRegistry(DecompressorRegistry decompressorRegistry) {
  public Attributes getAttributes() {
 *
  }
 * you may not use this file except in compliance with the License.
  public void setDeadline(Deadline deadline) {
    delegate().setFullStreamDecompression(fullStreamDecompression);
  public boolean isReady() {
    delegate().setCompressor(compressor);
  }
}
  }
    delegate().start(listener);
  @Override
  public String toString() {
 * limitations under the License.
  @Override
  @Override
  @Override
 * Unless required by applicable law or agreed to in writing, software
  }
  @Override
  @Override
  public void setFullStreamDecompression(boolean fullStreamDecompression) {
  public void start(ClientStreamListener listener) {
  @Override
import io.grpc.Status;

  }
  @Override
  @Override
import io.grpc.Deadline;
    delegate().writeMessage(message);
    delegate().setMaxOutboundMessageSize(maxSize);
  @Override
  public void setMessageCompression(boolean enable) {
 *
  public void setCompressor(Compressor compressor) {
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.DecompressorRegistry;
    delegate().optimizeForDirectExecutor();
  public void request(int numMessages) {
 *
package io.grpc.internal;

import io.grpc.Attributes;
  public void setAuthority(String authority) {
  @Override
    delegate().setMessageCompression(enable);
