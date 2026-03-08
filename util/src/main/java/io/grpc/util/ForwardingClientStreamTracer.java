  public void inboundHeaders() {
import com.google.common.base.MoreObjects;
    delegate().inboundHeaders(headers);
import io.grpc.Attributes;
  }
  public void outboundHeaders() {
  }
  @Override
    delegate().outboundMessageSent(seqNo, optionalWireSize, optionalUncompressedSize);
  @Override
  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");

    delegate().outboundHeaders();
    delegate().outboundWireSize(bytes);

/*
  @Override

  public String toString() {
  }
    delegate().streamCreated(transportAttrs, headers);
  public void outboundMessage(int seqNo) {
  public void inboundMessageRead(int seqNo, long optionalWireSize, long optionalUncompressedSize) {
  public void inboundHeaders(Metadata headers) {
    delegate().inboundMessage(seqNo);
  }
  @Override
  public void streamClosed(Status status) {
    delegate().outboundMessage(seqNo);
  }
  }
import io.grpc.Metadata;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    delegate().createPendingStream();
package io.grpc.util;
}

 */
  public void streamCreated(Attributes transportAttrs, Metadata headers) {
  }
    delegate().inboundMessageRead(seqNo, optionalWireSize, optionalUncompressedSize);
import io.grpc.ExperimentalApi;


 * You may obtain a copy of the License at
    delegate().addOptionalLabel(key, value);
    delegate().inboundHeaders();
  protected abstract ClientStreamTracer delegate();
  @Override
 *
  public void outboundMessageSent(int seqNo, long optionalWireSize, long optionalUncompressedSize) {
  public void inboundWireSize(long bytes) {

public abstract class ForwardingClientStreamTracer extends ClientStreamTracer {
    delegate().inboundWireSize(bytes);


 * Unless required by applicable law or agreed to in writing, software
  @Override
  @Override
  }
  public void createPendingStream() {
import io.grpc.Status;
  }
  @Override
  @Override

  public void outboundUncompressedSize(long bytes) {
  public void inboundMessage(int seqNo) {
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/2861")

  }
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
    return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();
  }
    delegate().inboundTrailers(trailers);
 * limitations under the License.
  }
  public void addOptionalLabel(String key, String value) {
 * Copyright 2019 The gRPC Authors
  }

  }
  @Override
  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Override
import io.grpc.ClientStreamTracer;
 * See the License for the specific language governing permissions and


  @Override
 *
    delegate().outboundUncompressedSize(bytes);


  public void inboundUncompressedSize(long bytes) {
    delegate().inboundUncompressedSize(bytes);

    delegate().streamClosed(status);
 * you may not use this file except in compliance with the License.
  }
 *
  @Override
  /** Returns the underlying {@code ClientStreamTracer}. */
  public void inboundTrailers(Metadata trailers) {
  public void outboundWireSize(long bytes) {

  }
  @Override

  }
