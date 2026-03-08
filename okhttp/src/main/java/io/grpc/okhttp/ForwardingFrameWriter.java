 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 *
  @Override
import io.grpc.okhttp.internal.framed.Header;
  @Override
  }
  @Override

  public ForwardingFrameWriter(FrameWriter delegate) {


  }
  @Override
import java.util.List;

 *     http://www.apache.org/licenses/LICENSE-2.0
    delegate.synReply(outFinished, streamId, headerBlock);
  @Override
  @Override

    delegate.synStream(outFinished, inFinished, streamId, associatedStreamId, headerBlock);
 *
package io.grpc.okhttp;
  public void rstStream(int streamId, ErrorCode errorCode) throws IOException {
  @Override
    delegate.rstStream(streamId, errorCode);
    delegate.pushPromise(streamId, promisedStreamId, requestHeaders);
      throws IOException {
  public void ping(boolean ack, int payload1, int payload2) throws IOException {

    delegate.goAway(lastGoodStreamId, errorCode, debugData);
  @Override
  @Override
  }
  public void goAway(int lastGoodStreamId, ErrorCode errorCode, byte[] debugData)
 * limitations under the License.
  }


    delegate.connectionPreface();
  }
/*
    delegate.headers(streamId, headerBlock);
}
  public void synStream(boolean outFinished, boolean inFinished, int streamId,
      throws IOException {



  }
  public void pushPromise(int streamId, int promisedStreamId, List<Header> requestHeaders)
  }
 */
import io.grpc.okhttp.internal.framed.Settings;
 * Copyright 2022 The gRPC Authors


  }
  @Override

      throws IOException {
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.okhttp.internal.framed.ErrorCode;
import com.google.common.base.Preconditions;
  }
/** FrameWriter that forwards all calls to a delegate. */
  }

    this.delegate = Preconditions.checkNotNull(delegate, "delegate");
 * Unless required by applicable law or agreed to in writing, software
  }
  public void data(boolean outFinished, int streamId, Buffer source, int byteCount)
import okio.Buffer;
    delegate.data(outFinished, streamId, source, byteCount);
  @Override
import java.io.IOException;
  }
  }

    delegate.ackSettings(peerSettings);
  public int maxDataLength() {

  public void headers(int streamId, List<Header> headerBlock) throws IOException {
  public void flush() throws IOException {

  @Override
    delegate.ping(ack, payload1, payload2);
  public void synReply(boolean outFinished, int streamId, List<Header> headerBlock)

  public void close() throws IOException {
  }
  @Override
    return delegate.maxDataLength();
  }
      int associatedStreamId, List<Header> headerBlock) throws IOException {

  }
  public void ackSettings(Settings peerSettings) throws IOException {
  @Override
    delegate.close();
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void windowUpdate(int streamId, long windowSizeIncrement) throws IOException {
  @Override
  public void connectionPreface() throws IOException {
  private final FrameWriter delegate;
abstract class ForwardingFrameWriter implements FrameWriter {
  public void settings(Settings okHttpSettings) throws IOException {
    delegate.windowUpdate(streamId, windowSizeIncrement);
    delegate.settings(okHttpSettings);
 *
import io.grpc.okhttp.internal.framed.FrameWriter;
 * You may obtain a copy of the License at
    delegate.flush();
      throws IOException {
