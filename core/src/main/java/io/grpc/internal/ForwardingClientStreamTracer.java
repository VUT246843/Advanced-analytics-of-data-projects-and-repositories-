 *     http://www.apache.org/licenses/LICENSE-2.0
 * limitations under the License.


    delegate().streamClosed(status);
public abstract class ForwardingClientStreamTracer extends ClientStreamTracer {
  }
 * Copyright 2021 The gRPC Authors
  @Override
  @Override
 *
    delegate().inboundHeaders(headers);
  public void createPendingStream() {
  @Override

  public void outboundHeaders() {
  @Override

  }
  /**
  public void inboundMessage(int seqNo) {
    delegate().addOptionalLabel(key, value);

   */
    delegate().inboundMessageRead(seqNo, optionalWireSize, optionalUncompressedSize);
  public void outboundUncompressedSize(long bytes) {
  public void addOptionalLabel(String key, String value) {

  @Override
    delegate().outboundMessageSent(seqNo, optionalWireSize, optionalUncompressedSize);
}
  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,


  @Override
   * Returns the underlying {@code ClientStreamTracer}.
 *

  }
  }
  @Override
    delegate().inboundWireSize(bytes);
package io.grpc.internal;
  }
  public void inboundTrailers(Metadata trailers) {

    delegate().outboundUncompressedSize(bytes);

    delegate().createPendingStream();


  public void inboundMessageRead(int seqNo, long optionalWireSize, long optionalUncompressedSize) {
import com.google.common.base.MoreObjects;
  }
  public void inboundHeaders() {
  @Override
  }
    delegate().inboundMessage(seqNo);
  protected abstract ClientStreamTracer delegate();
  @Override
  @Override

  @Override
  }



  @Override
  }
  public void outboundMessageSent(int seqNo, long optionalWireSize, long optionalUncompressedSize) {
    delegate().outboundHeaders();
    delegate().streamCreated(transportAttrs, headers);

  public void outboundWireSize(long bytes) {
  @Override
  public void streamClosed(Status status) {
  }
 * Unless required by applicable law or agreed to in writing, software
  public void streamCreated(Attributes transportAttrs, Metadata headers) {
    delegate().outboundMessage(seqNo);
    delegate().inboundUncompressedSize(bytes);

  public void inboundUncompressedSize(long bytes) {
    delegate().inboundHeaders();
 * See the License for the specific language governing permissions and

  }
  }
import io.grpc.Metadata;
  @Override
  }

import io.grpc.Attributes;
  public void inboundHeaders(Metadata headers) {
  public void inboundWireSize(long bytes) {
 */
    delegate().inboundTrailers(trailers);
 * Licensed under the Apache License, Version 2.0 (the "License");
  public String toString() {
 * you may not use this file except in compliance with the License.
 *
  }
import io.grpc.Status;
    return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();
  @Override
  }
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/*
  public void outboundMessage(int seqNo) {
  @Override
  }
 * You may obtain a copy of the License at
    delegate().outboundWireSize(bytes);
import io.grpc.ClientStreamTracer;
