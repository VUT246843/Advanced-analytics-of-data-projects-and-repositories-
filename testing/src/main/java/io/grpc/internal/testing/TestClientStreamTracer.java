  public Metadata getInboundTrailers() {
      new AtomicReference<>();

  }
   * {@code null}.
import io.grpc.Status;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  @Override
  public void inboundUncompressedSize(long bytes) {
    return delegate.getInboundUncompressedSize();
  public boolean await(long timeout, TimeUnit timeUnit) throws InterruptedException {

  }
  @Override

   */
import javax.annotation.Nullable;


    return outboundHeadersLatch.await(timeout, unit);
  @Override
import java.util.concurrent.atomic.AtomicReference;
  }
        && delegate.failDuplicateCallbacks.get()) {
  protected final AtomicReference<Metadata> inboundTrailers = new AtomicReference<>();
 *
 * You may obtain a copy of the License at
  public void outboundHeaders() {

  @Override
 */
   */
  @Override
  }
   */
 * distributed under the License is distributed on an "AS IS" BASIS,
    if (!inboundHeadersCalled.compareAndSet(null, new Exception("first stack"))
  @Nullable

  public long getOutboundUncompressedSize() {
import io.grpc.Metadata;

    outboundHeadersLatch.countDown();
  public long getOutboundWireSize() {
    delegate.outboundMessage(seqNo);
  public void outboundMessage(int seqNo) {
    return delegate.nextInboundEvent();
    delegate.streamClosed(status);
package io.grpc.internal.testing;
          new Exception("second stack", inboundHeadersCalled.get()));
  }
  public String nextInboundEvent() {
    delegate.await();

    return inboundHeadersCalled.get() != null;
}
   * Returns the inbound trailers if {@link ClientStreamTracer#inboundTrailers} has been called, or
  /**
          new Exception("second stack", outboundHeadersCalled.get()));
  }
  @Override
   * executes).
  }
    return delegate.nextOutboundEvent();
    return outboundHeadersCalled.get() != null;
 * Copyright 2017 The gRPC Authors
  @Override
  }
  @Override
  }
  @Override


import io.grpc.ClientStreamTracer;
  }
    if (!inboundTrailers.compareAndSet(null, trailers) && delegate.failDuplicateCallbacks.get()) {
  protected final AtomicReference<Throwable> outboundHeadersCalled =
  @Override

/**
          "stream has already been closed with " + delegate.getStatus(),
  @Override
  /**
 * Unless required by applicable law or agreed to in writing, software
  }
 * limitations under the License.

  @Override
    }
  }
  public long getInboundWireSize() {
  }
  }
  @Override
  }
  public void streamClosed(Status status) {
 *     http://www.apache.org/licenses/LICENSE-2.0
  protected final CountDownLatch outboundHeadersLatch = new CountDownLatch(1);
  public void inboundTrailers(Metadata trailers) {
  }
  @Override
  public void await() throws InterruptedException {
    delegate.inboundWireSize(bytes);
  @Override
    return delegate.getOutboundWireSize();
 */
  @Override
  @Override
  /**
  @Override
    }
    delegate.setFailDuplicateCallbacks(fail);
  public void inboundMessageRead(int seqNo, long optionalWireSize, long optionalUncompressedSize) {
  private final TestBaseStreamTracer delegate = new TestBaseStreamTracer();
   * Returns if {@link ClientStreamTracer#inboundHeaders} has been called.
  }
    delegate.inboundUncompressedSize(bytes);
  public void outboundUncompressedSize(long bytes) {
    delegate.inboundMessageRead(seqNo, optionalWireSize, optionalUncompressedSize);
      throw new AssertionError(
  public void inboundMessage(int seqNo) {
 * A {@link ClientStreamTracer} suitable for testing.
    delegate.inboundMessage(seqNo);

  }
  public boolean getOutboundHeaders() {
  }
  public void outboundMessageSent(int seqNo, long optionalWireSize, long optionalUncompressedSize) {
  @Override
    return inboundTrailers.get();

/*
  public void setFailDuplicateCallbacks(boolean fail) {
 *


  protected final AtomicReference<Throwable> inboundHeadersCalled =
  }
    if (delegate.getStatus() != null) {
        && delegate.failDuplicateCallbacks.get()) {
    return delegate.getOutboundUncompressedSize();
    delegate.outboundWireSize(bytes);

 *
    }
      throw new AssertionError(
  }
    return delegate.getInboundWireSize();
  public long getInboundUncompressedSize() {
 * Licensed under the Apache License, Version 2.0 (the "License");
   * necessary (e.g., if we test for a Netty client's outbound headers upon receiving the start of
public class TestClientStreamTracer extends ClientStreamTracer implements TestStreamTracer {
      throw new AssertionError("inboundTrailers called more than once");
  }
  @Override
    delegate.outboundUncompressedSize(bytes);
  public Status getStatus() {
  /**



   * stream on the server side, the tracer won't know that headers were sent until a channel future


   * Allow tests to await the outbound header event, which depending on the test case may be
  @Override
  public boolean awaitOutboundHeaders(int timeout, TimeUnit unit) throws Exception {
  public boolean getInboundHeaders() {
  }
import java.util.concurrent.CountDownLatch;
 * See the License for the specific language governing permissions and
  public void inboundWireSize(long bytes) {
  public void inboundHeaders() {
   * Returns if {@link ClientStreamTracer#outboundHeaders} has been called.

  }
  public void outboundWireSize(long bytes) {


    }
    return delegate.await(timeout, timeUnit);
    if (!outboundHeadersCalled.compareAndSet(null, new Exception("first stack"))
    return delegate.getStatus();
          "inboundHeaders called more than once",
import java.util.concurrent.TimeUnit;
          "outboundHeaders called more than once",

   */
  public String nextOutboundEvent() {
      new AtomicReference<>();
  }
    delegate.outboundMessageSent(seqNo, optionalWireSize, optionalUncompressedSize);
      throw new AssertionError(
  }
 * you may not use this file except in compliance with the License.
  @Override
          delegate.streamClosedStack.get());
