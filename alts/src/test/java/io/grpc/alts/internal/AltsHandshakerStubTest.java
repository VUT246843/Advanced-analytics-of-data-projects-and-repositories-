    stub.close();
    }
  }
    writer.setServiceStatus(Status.OK);

import org.junit.runners.JUnit4;
    try {
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
  }
      fail("Exception expected");
import static org.junit.Assert.assertEquals;
package io.grpc.alts.internal;
      }
  private void sendSuccessfulMessage() throws Exception {
 *     http://www.apache.org/licenses/LICENSE-2.0
      fail("Exception expected");
    stub.close();
  /** Send a message as in_bytes and expect same message as out_frames echo back. */
  }

    /** Send a handshaker response to reader. */
      assertThat(ex).hasMessageThat().contains("Response stream closed");
  public void closeEarlyTest() throws InterruptedException {
    sendAndExpectUnexpectedMessage();
import java.io.IOException;
  /** Send a message and expect an IOException on unexpected message. */
          break;
  private MockWriter writer;
    /** Mock writer onComplete. */

  private void sendAndExpectComplete() throws InterruptedException {
  private void sendAndExpectError() throws InterruptedException {
                NextHandshakeMessageReq.newBuilder()
  }

  /** Mock status of handshaker service. */
  @Test

        case COMPLETE:
 * You may obtain a copy of the License at
 * distributed under the License is distributed on an "AS IS" BASIS,
          reader.onCompleted();
    }
    assertEquals(resp.getOutFrames().toStringUtf8(), message);
    } catch (IOException ex) {


      fail("Exception expected");
    /** Mock writer onNext. Will respond based on the server status. */
  public void sendSuccessfulMessageTest() throws Exception {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    sendAndExpectComplete();

      reader.onNext(HandshakerResp.newBuilder().build());

      this.status = status;

    sendAndExpectComplete();
    public void onNext(final HandshakerReq req) {
  public void getServiceErrorTest() throws InterruptedException {

    writer.setServiceStatus(Status.ERROR);

          reader.onError(new RuntimeException("Root cause message"));
    writer = new MockWriter();
    private void setReader(StreamObserver<HandshakerResp> reader) {
    try {
    sendAndExpectError();
    private Status status = Status.OK;
  }
    stub = new AltsHandshakerStub(writer);
    }
    ERROR,
      stub.send(HandshakerReq.newBuilder().build());

        HandshakerReq.newBuilder()
  public void getUnexpectedMessageTest() throws Exception {
 * Copyright 2018 The gRPC Authors
  /** Send a message and expect an IOException on error. */
    stub.close();
      switch (status) {

      assertThat(ex).hasMessageThat().contains("Received a terminating error");
    OK,

        case OK:
import org.junit.runner.RunWith;
import org.junit.Before;
    sendSuccessfulMessage();
import static org.junit.Assert.fail;
        default:
    public void onCompleted() {

    String message = "hello world";
    @Override
  }
          break;
    @Override
@RunWith(JUnit4.class)
    private void sendUnexpectedResponse() {
import static com.google.common.truth.Truth.assertThat;
    }
 * limitations under the License.
import com.google.protobuf.ByteString;
  public void getServiceCompleteTest() throws Exception {
    } catch (IOException ex) {
    }
    writer.setServiceStatus(Status.COMPLETE);
    private void setServiceStatus(Status status) {


    stub.close();
  @Test
  @Test
 *

          reader.onNext(resp.setOutFrames(req.getNext().getInBytes()).build());
import org.junit.Test;
  }
}
      this.reader = reader;
    }
  }
      assertThat(ex.getCause()).hasMessageThat().contains("Root cause message");
  @Test

      stub.send(HandshakerReq.newBuilder().build());
 * See the License for the specific language governing permissions and
  private AltsHandshakerStub stub;
    @Override

    HandshakerReq.Builder req =
 * Unless required by applicable law or agreed to in writing, software
    try {
          HandshakerResp.Builder resp = HandshakerResp.newBuilder();
 * you may not use this file except in compliance with the License.
      reader.onCompleted();
    stub.close();
  }
  public void setUp() {
      stub.send(HandshakerReq.newBuilder().build());
    } catch (IOException ex) {
                    .setInBytes(ByteString.copyFromUtf8(message))
    writer.setServiceStatus(Status.OK);
    }
    writer.sendUnexpectedResponse();
    public void onError(Throwable t) {}
          break;
  private static class MockWriter implements StreamObserver<HandshakerReq> {
  @Before
  }
  private enum Status {
 */
import io.grpc.stub.StreamObserver;
  }
/** Unit tests for {@link AltsHandshakerStub}. */
  private void sendAndExpectUnexpectedMessage() throws InterruptedException {

 *
  /** Send a message and expect an IOException on closing. */
    writer.setReader(stub.getReaderForTest());
    COMPLETE
 *
    HandshakerResp resp = stub.send(req.build());
/*
          return;
public class AltsHandshakerStubTest {
  }
        case ERROR:
                    .build());
    private StreamObserver<HandshakerResp> reader;
            .setNext(
      assertThat(ex).hasMessageThat().contains("Received an unexpected response");
  @Test
