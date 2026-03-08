    /**
    void headers(boolean outFinished, boolean inFinished, int streamId, int associatedStreamId,
     *     this stream.
     * @param promisedStreamId server-initiated stream ID.  Must be an even
    void ackSettings();
     * @param streamDependency the stream ID this stream is dependent on.
    void pushPromise(int streamId, int promisedStreamId, List<io.grpc.okhttp.internal.framed.Header> requestHeaders)
    void data(boolean inFinished, int streamId, BufferedSource source, int length, int paddedLength)
     * <p>
     * {@code streamId}.

        throws IOException;
     *
     * @param streamId when a client-initiated stream ID (odd number), the
     *  will receive an odd number.

     */
     * @param weight relative proportion of priority in [1..256].
 * Copyright (C) 2011 The Android Open Source Project
     * A push promise contains all the headers that pertain to a server-initiated
     *     processed no frames.
    /** HTTP/2 only. */
     */
import java.io.IOException;
 *      http://www.apache.org/licenses/LICENSE-2.0
     *

     * @param protocol an ALPN protocol, such as {@code h2}.
 * you may not use this file except in compliance with the License.
     * @param maxAge time in seconds that this alternative is considered fresh.
import java.util.List;
     * change the stream's weight from the default (16) to a new value.
  boolean nextFrame(Handler handler) throws IOException;

    void priority(int streamId, int streamDependency, int weight, boolean exclusive);
     * streams with {@code ID > lastGoodStreamId} on a new connection.  In-
    void windowUpdate(int streamId, long windowSizeIncrement);
    void ping(boolean ack, int payload1, int payload2);
    void alternateService(int streamId, String origin, ByteString protocol, String host, int port,
 */
import okio.ByteString;
     * delivered. Push promise frames are sent as a part of the response to
     */
    void settings(boolean clearPrevious, io.grpc.okhttp.internal.framed.Settings settings);
     * SYN_REPLY, and HTTP/2 HEADERS and PUSH_PROMISE.

     * if necessary. Frames that trigger this are SPDY SYN_STREAM, HEADERS, and
    void goAway(int lastGoodStreamId, io.grpc.okhttp.internal.framed.ErrorCode errorCode, ByteString debugData);
     * @param streamId client-initiated stream ID.  Must be an odd number.
    /**
public interface FrameReader extends Closeable {

 * See the License for the specific language governing permissions and
     *  In SPDY/3, only the first {@code payload1} parameter is set.  If the
     *  set. The data is opaque binary, and there are no rules on the content.
     */

     *     {@code streamDependency}.
     * number.
     * @param port the IP port associated with the service.
     * {@code :authority}, and {@code :path}.
     * flight streams with {@code ID <= lastGoodStreamId} can only be replayed
     * <p>See <a href="http://tools.ietf.org/html/draft-ietf-httpbis-alt-svc-01">alt-svc</a>
    void rstStream(int streamId, io.grpc.okhttp.internal.framed.ErrorCode errorCode);
    /**
     */
        List<io.grpc.okhttp.internal.framed.Header> headerBlock, HeadersMode headersMode);
 * distributed under the License is distributed on an "AS IS" BASIS,
     * @param errorCode reason for closing the connection.
     * request, and a {@code promisedStreamId} to which response frames will be
  interface Handler {
     * @param host an IP address or hostname.

     * HTTP/2 only. Expresses that resources for the connection or a client-
     * @param outFinished true if the receiver should not send further frames.
     *     origin of this alternate service is the origin of the stream. When
     * on a new connection if they are idempotent.
     * @param exclusive inserts this stream ID as the sole child of
     *     <a href="http://tools.ietf.org/html/rfc6454">origin</a> is typically
     * Called when reading a headers or priority frame. This may be used to
     */
  }
     *  In HTTP/2, both {@code payload1} and {@code payload2} parameters are
    /**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
     */
     * @param associatedStreamId the stream that triggered the sender to create
 *
     * initiated stream are available from a different network location or
     *  Read a connection-level ping from the peer.  {@code ack} indicates this
    /**
     *     represented as a combination of scheme, host and port. When empty,

import okio.BufferedSource;
     * Create or update incoming headers, creating the corresponding streams

  void readConnectionPreface() throws IOException;
/*
 *
     *
     *  <p>
 *
     * @param debugData only valid for HTTP/2; opaque debug data to send.
     *
 * Licensed under the Apache License, Version 2.0 (the "License");
     * @param origin when present, the
     *
     *     sending this message. If {@code lastGoodStreamId} is zero, the peer
     * The peer tells us to stop creating streams.  It is safe to replay
 * limitations under the License.
        throws IOException;


     *     the origin is that of the {@code streamId}.
 * Forked from OkHttp 2.5.0
     *  reader is a client, it is an unsigned even number.  Likewise, a server
 * Unless required by applicable law or agreed to in writing, software
        long maxAge);
     *  <p>
     * HTTP/2 only. Receive a push promise header block.
     * @param lastGoodStreamId the last stream ID the peer processed before
/*
     *     zero, the origin is specified in the {@code origin} parameter.
    /**
import java.io.Closeable;

     * @param streamId stream which has a priority change.
     * Notifies that an additional {@code windowSizeIncrement} bytes can be
     *  is a reply.  Payload parameters are different between SPDY/3 and HTTP/2.
     * protocol configuration.
     * @param inFinished true if the sender will not send further frames.
     * @param requestHeaders minimally includes {@code :method}, {@code :scheme},
}
     * sent on {@code streamId}, or the connection if {@code streamId} is zero.
package io.grpc.okhttp.internal.framed;
     *
/** Reads transport frames for SPDY/3 or HTTP/2. */
    /**
     * @param streamId the stream owning these headers.
 * You may obtain a copy of the License at
