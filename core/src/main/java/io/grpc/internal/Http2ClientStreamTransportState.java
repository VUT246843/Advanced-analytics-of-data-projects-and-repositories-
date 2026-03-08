      inboundDataReceived(frame);
import javax.annotation.Nullable;
    }
      }
    }
  /**
import io.grpc.Metadata;
    }
   *
   * the application layer.
   * @param headers the received headers
        // This is a protocol violation as we expect to receive trailers.
    metadata.discardAll(InternalStatus.CODE_KEY);
      }
      if (headersReceived) {

  private Metadata transportErrorMetadata;
   */
        } else {
        transportError = transportError.augmentDescription("headers: " + headers);
        transportReportStatus(transportError, false, transportErrorMetadata);
   *
   */

   */
      if (httpStatus != null && httpStatus >= 100 && httpStatus < 200) {
  protected abstract void http2ProcessingFailed(
    }
      if (transportError.getDescription().length() > 1000 || endOfStream) {
/*
      // We've already detected a transport error and now we're just accumulating more detail
    }
      transportError = transportError.augmentDescription("DATA-----------------------------\n"

      http2ProcessingFailed(transportError, false, transportErrorMetadata);
  }
  private Charset errorCharset = StandardCharsets.UTF_8;
   * Extract the response status from trailers.
          transportError = Status.INTERNAL
      }
      CallOptions options) {
    }
      };
   * on failure.
    if (httpStatus != null) {
        public byte[] toAsciiString(Integer value) {
  }
        // the stream so we can accumulate more detail into the error before reporting it.
import io.grpc.InternalMetadata;
    if (transportError == null && !headersReceived) {
   * Inspect initial headers to make sure they conform to HTTP and gRPC, returning a {@code Status}

      transportError = transportError.augmentDescription("trailers: " + trailers);

    }
  /**
      TransportTracer transportTracer,
    metadata.discardAll(InternalStatus.MESSAGE_KEY);
        http2ProcessingFailed(
    String contentType = headers.get(GrpcUtil.CONTENT_TYPE_KEY);
        }
 * Base implementation for client streams using HTTP2 as the transport.

        /**
        transportErrorMetadata = trailers;

  protected Http2ClientStreamTransportState(
  /**
      return Status.UNKNOWN.withDescription("missing GRPC status in response");
      if (transportError != null) {
      if (transportError != null) {
    Preconditions.checkNotNull(trailers, "trailers");
              "Malformed status code " + new String(serialized, InternalMetadata.US_ASCII));
  /**

  private Status validateInitialMetadata(Metadata headers) {
  private static Charset extractCharset(Metadata headers) {
/**
      new InternalMetadata.TrustedAsciiMarshaller<Integer>() {
   * Called to process a failure in HTTP/2 processing. It should notify the transport to cancel the
  /**

      if (endOfStream) {
      inboundTrailersReceived(trailers, status);
    if (status != null) {
        return;
      // for it.
    Preconditions.checkNotNull(headers, "headers");
 * Copyright 2014 The gRPC Authors
    } else {
        frame.close();
 * See the License for the specific language governing permissions and
        return;
            false,
            return (serialized[0] - '0') * 100 + (serialized[1] - '0') * 10 + (serialized[2] - '0');
          throw new NumberFormatException(
    Status status = trailers.get(InternalStatus.CODE_KEY);
import java.nio.charset.Charset;
    Integer httpStatus = trailers.get(HTTP2_STATUS);
 *
            Status.INTERNAL.withDescription("headers not received before payload"),
      String[] split = contentType.split("charset=", 2);
  /** When non-{@code null}, {@link #transportErrorMetadata} must also be non-{@code null}. */

      headersReceived = true;
   *
  }
  private static final InternalMetadata.TrustedAsciiMarshaller<Integer> HTTP_STATUS_MARSHALLER =
   *
        transportErrorMetadata = new Metadata();
  /**
    }
  }
        "missing GRPC status, inferred error from HTTP status code");
    } else {
  /**

}
    if (!GrpcUtil.isGrpcContentType(contentType)) {
    String contentType = headers.get(GrpcUtil.CONTENT_TYPE_KEY);
        return;
    return StandardCharsets.UTF_8;
      // Already received a transport error so just augment it. Something is really, really strange.
              .withDescription("Received unexpected EOS on non-empty DATA frame from server");
   * Metadata marshaller for HTTP status lines.
   */
  }
   * Strip HTTP transport implementation details so they don't leak via metadata into
        // Ignore the headers. See RFC 7540 §8.1
   * @param endOfStream {@code true} if there will be no more data received for this stream
        public Integer parseAsciiString(byte[] serialized) {
 */
      Status status = statusFromTrailers(trailers);
    super(maxMessageSize, statsTraceCtx, transportTracer, options);
import io.grpc.InternalStatus;
package io.grpc.internal;
 *     http://www.apache.org/licenses/LICENSE-2.0
   * @param trailers the received terminal trailer metadata
            new Metadata());

   * Inspect the raw metadata and figure out what charset is being used.
   */
        // Note we don't immediately report the transport error, instead we wait for more data on
    // No status; something is broken. Try to provide a resonanable error.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

      status = Status.INTERNAL.withDescription("missing HTTP status code");
public abstract class Http2ClientStreamTransportState extends AbstractClientStream.TransportState {
 * limitations under the License.
      }
    } else {
 * you may not use this file except in compliance with the License.
import io.grpc.Status;
    metadata.discardAll(HTTP2_STATUS);
  protected void transportHeadersReceived(Metadata headers) {
  private Status statusFromTrailers(Metadata trailers) {
      } catch (Exception t) {
      int frameSize = frame.readableBytes();
 * distributed under the License is distributed on an "AS IS" BASIS,
  /**
 * You may obtain a copy of the License at
  @Nullable
  private static void stripTransportDetails(Metadata metadata) {
  }

    if (transportError != null) {
         * RFC 7231 says status codes are 3 digits long.
      }
      int maxMessageSize,
   */
        return;
        }
    if (headersReceived) {
import com.google.common.base.Preconditions;
      Integer httpStatus = headers.get(HTTP2_STATUS);
    if (transportError != null) {
        errorCharset = extractCharset(headers);
         * @see <a href="https://tools.ietf.org/html/rfc7231#section-6">RFC 7231</a>
      }
  /**
    }
          + ReadableBuffers.readAsString(frame, errorCharset));
 * Unless required by applicable law or agreed to in writing, software
      inboundHeadersReceived(headers);
    if (transportError != null) {
         *

      try {
      transportError = validateInitialMetadata(trailers);
    Integer httpStatus = headers.get(HTTP2_STATUS);
      transportError = transportError.augmentDescription("headers: " + headers);
        return Charset.forName(split[split.length - 1].trim());
        @Override
      return GrpcUtil.httpStatusToGrpcStatus(httpStatus)
   */
    } finally {
          }
        // Ignore and assume UTF-8
      StatsTraceContext statsTraceCtx,
 *
    return status.augmentDescription(
      transportError = validateInitialMetadata(headers);
      stripTransportDetails(trailers);
        transportError = Status.INTERNAL.withDescription("Received headers twice");
      return Status.INTERNAL.withDescription("Missing HTTP status code");
   * Called by subclasses whenever {@code Headers} are received from the transport.
      frame.close();
      stripTransportDetails(headers);
   * stream and call {@code transportReportStatus()}.
    if (contentType != null) {
  private boolean headersReceived;
      HTTP_STATUS_MARSHALLER);
 */
    try {
      return;
    return null;
      status = GrpcUtil.httpStatusToGrpcStatus(httpStatus);
              .withDescription("Received unexpected EOS on empty DATA frame from server");
        transportErrorMetadata = headers;
  }
        @Override
 *
        }
    }
  protected void transportTrailersReceived(Metadata trailers) {
          transportError = Status.INTERNAL
      if (transportError != null) {
   * Called by subclasses for the terminal trailer metadata on a stream.

    if (httpStatus == null) {

      }
          .augmentDescription("invalid content-type: " + contentType);
   */
   */
      }
        if (frameSize > 0) {
   * @param frame the received data frame
      }
         */
  private Status transportError;
   * @return status with description of failure, or {@code null} when valid
      Status status, boolean stopDelivery, Metadata trailers);
      if (!headersReceived) {
    }

  protected void transportDataReceived(ReadableBuffer frame, boolean endOfStream) {
import io.grpc.CallOptions;
          throw new UnsupportedOperationException();
          if (serialized.length >= 3) {
 * Licensed under the Apache License, Version 2.0 (the "License");
      return status.withDescription(trailers.get(InternalStatus.MESSAGE_KEY));
import java.nio.charset.StandardCharsets;
        http2ProcessingFailed(transportError, false, transportErrorMetadata);
   * Called by subclasses whenever a data frame is received from the transport.
  private static final Metadata.Key<Integer> HTTP2_STATUS = InternalMetadata.keyOf(":status",
  }
