

 */
import java.io.Closeable;
package io.grpc.okhttp.internal.framed;
  void settings(Settings okHttpSettings) throws IOException;
   */
  /** SPDY/3 only. */
 *
  void data(boolean outFinished, int streamId, Buffer source, int byteCount) throws IOException;
   * A push promise contains all the headers that pertain to a server-initiated
   * {@code :authority}, and {@code :path}.

import java.util.List;

   *  <p>
   * Inform peer that an additional {@code windowSizeIncrement} bytes can be

  /**
   * delivered. Push promise frames are sent as a part of the response to
/*
      List<Header> headerBlock) throws IOException;
  /** HTTP/2 only. */
 * You may obtain a copy of the License at
   */

   *  sent.  The data is opaque binary, and there are no rules on the content.
import java.io.IOException;

  void connectionPreface() throws IOException;

  /**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   *  will send an even number.
  void windowUpdate(int streamId, long windowSizeIncrement) throws IOException;
      throws IOException;
  /**
  /** Write okhttp's settings to the peer. */
  void synStream(boolean outFinished, boolean inFinished, int streamId, int associatedStreamId,
  /** The maximum size of bytes that may be sent in a single call to {@link #data}. */
 *
/*
  /** Informs the peer that we've applied its latest settings. */
   * {@code lastGoodStreamId}, or zero if no streams were processed.
 */
  void headers(int streamId, List<Header> headerBlock) throws IOException;
   * @param debugData only valid for HTTP/2; opaque debug data to send.
}
 *
   * @param byteCount must be between 0 and the minimum of {code source.length}
   *
  void ackSettings(Settings peerSettings) throws IOException;
   * streams were processed.
   * @param source the buffer to draw bytes from. May be null if byteCount is 0.
   */
   * @param promisedStreamId server-initiated stream ID.  Must be an even

 * Unless required by applicable law or agreed to in writing, software
   * request, and a {@code promisedStreamId} to which response frames will be
   *  sender is a client, it is an unsigned odd number.  Likewise, a server
/** Writes transport frames for SPDY/3 or HTTP/2. */
 * Copyright (C) 2011 The Android Open Source Project
   *
  void goAway(int lastGoodStreamId, ErrorCode errorCode, byte[] debugData) throws IOException;
   *  a reply.  Payload parameters are different between SPDY/3 and HTTP/2.
 * you may not use this file except in compliance with the License.
  void rstStream(int streamId, ErrorCode errorCode) throws IOException;
   * {@code streamId}.  The {@code promisedStreamId} has a priority of one

import okio.Buffer;
 * Forked from OkHttp 2.5.0
   * @param streamId client-initiated stream ID.  Must be an odd number.
  int maxDataLength();
   */
   * <p>
  void flush() throws IOException;
 *      http://www.apache.org/licenses/LICENSE-2.0
   *  In HTTP/2, both {@code payload1} and {@code payload2} parameters are
  /**
  void ping(boolean ack, int payload1, int payload2) throws IOException;

 * distributed under the License is distributed on an "AS IS" BASIS,
   * sent on {@code streamId}, or the connection if {@code streamId} is zero.
      throws IOException;
   *  Send a connection-level ping to the peer.  {@code ack} indicates this is
   * number.
   * and {@link #maxDataLength}.
   *  In SPDY/3, only the first {@code payload1} parameter is sent.  If the
  /**
 * See the License for the specific language governing permissions and
   * HTTP/2 only. Send a push promise header block.
 * Licensed under the Apache License, Version 2.0 (the "License");
   *
   * @param requestHeaders minimally includes {@code :method}, {@code :scheme},
 * limitations under the License.
   * @param errorCode reason for closing the connection.
   * greater than {@code streamId}.
   * Tell the peer to stop creating streams and that we last processed
   * {@code source.length} may be longer than the max length of the variant's data frame.
   */
  void pushPromise(int streamId, int promisedStreamId, List<Header> requestHeaders)
   *  <p>
public interface FrameWriter extends Closeable {

  void synReply(boolean outFinished, int streamId, List<Header> headerBlock)
   * Implementations must send multiple frames as necessary.
   * @param lastGoodStreamId the last stream ID processed, or zero if no
