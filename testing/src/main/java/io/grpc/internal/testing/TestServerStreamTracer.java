  @Override
 * Copyright 2017 The gRPC Authors
  public ServerCallInfo<?, ?> getServerCallInfo() {
 * See the License for the specific language governing permissions and


  private final TestBaseStreamTracer delegate = new TestBaseStreamTracer();
  public void streamClosed(Status status) {

package io.grpc.internal.testing;
  public long getInboundUncompressedSize() {
  }
    if (!serverCallInfo.compareAndSet(null, callInfo) && delegate.failDuplicateCallbacks.get()) {
  @Override
  @Override
    delegate.streamClosed(status);
  @Override
   */
 *
      new AtomicReference<>();
  public long getOutboundWireSize() {
 */
  }
  }
 *

  }

  }
  public String nextInboundEvent() {

      throw new AssertionError("serverCallStarted called more than once");
  @Override

/*
  public void inboundWireSize(long bytes) {
  @Override
 * Unless required by applicable law or agreed to in writing, software
 * limitations under the License.
    return delegate.getInboundWireSize();


 * distributed under the License is distributed on an "AS IS" BASIS,
    return delegate.nextInboundEvent();
    return delegate.getStatus();
 */
import io.grpc.Status;
    delegate.outboundMessage(seqNo);


  @Override
    delegate.inboundUncompressedSize(bytes);
  @Override
  public void inboundMessageRead(int seqNo, long optionalWireSize, long optionalUncompressedSize) {
  }
  public long getInboundWireSize() {
  }
    return delegate.getOutboundWireSize();
    delegate.inboundMessageRead(seqNo, optionalWireSize, optionalUncompressedSize);
  public void outboundUncompressedSize(long bytes) {
    return delegate.await(timeout, timeUnit);

  @Override

  @Override
    delegate.outboundMessageSent(seqNo, optionalWireSize, optionalUncompressedSize);
  public void await() throws InterruptedException {
  public long getOutboundUncompressedSize() {

  protected final AtomicReference<ServerCallInfo<?, ?>> serverCallInfo =
  public String nextOutboundEvent() {
  }
  @Override
}
  public void setFailDuplicateCallbacks(boolean fail) {
  @Override
  public void outboundWireSize(long bytes) {
  public void outboundMessage(int seqNo) {
  }
    delegate.await();
    delegate.outboundUncompressedSize(bytes);

    delegate.setFailDuplicateCallbacks(fail);
import io.grpc.ServerStreamTracer;
  }
  }
    delegate.outboundWireSize(bytes);
  }
import java.util.concurrent.TimeUnit;
  }

  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
  }

  /**

  @Override
    return delegate.getOutboundUncompressedSize();
  public Status getStatus() {

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
  @Override

    return serverCallInfo.get();
    return delegate.getInboundUncompressedSize();
 *
  @Override

import java.util.concurrent.atomic.AtomicReference;
  public void serverCallStarted(ServerCallInfo<?, ?> callInfo) {
  }

  }
    return delegate.nextOutboundEvent();
  public boolean await(long timeout, TimeUnit timeUnit) throws InterruptedException {
  public void inboundMessage(int seqNo) {
  public void inboundUncompressedSize(long bytes) {

 * A {@link ServerStreamTracer} suitable for testing.
 * You may obtain a copy of the License at
  }
 * you may not use this file except in compliance with the License.
  @Override
  }
  }
/**
  public void outboundMessageSent(int seqNo, long optionalWireSize, long optionalUncompressedSize) {
    delegate.inboundWireSize(bytes);
  @Override
    }
  @Override
  @Override
    delegate.inboundMessage(seqNo);
public class TestServerStreamTracer extends ServerStreamTracer implements TestStreamTracer {
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Returns the ServerCall passed to {@link ServerStreamTracer#serverCallStarted}.

