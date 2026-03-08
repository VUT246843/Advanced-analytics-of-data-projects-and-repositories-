package io.grpc.stub;
  /**
  /**
      }
  }


      this.headersCapture = checkNotNull(headersCapture, "headersCapture");
        public void onClose(Status status, Metadata trailers) {
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
      HeaderAttachingClientCall(ClientCall<ReqT, RespT> call) {
        super.sendHeaders(headers);
    }
      this.trailersCapture = checkNotNull(trailersCapture, "trailersCapture");
      }
          trailersCapture.set(trailers);
        super(delegate);
 * limitations under the License.
        extends SimpleForwardingServerCall<ReqT, RespT> {
        extends SimpleForwardingClientCall<ReqT, RespT> {
   * @param extraHeaders the headers to be passed by each call that is processed by the returned
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.ForwardingServerCall.SimpleForwardingServerCall;
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
   * that might add headers.

   * or another.
        trailersCapture.set(null);
        MetadataCapturingClientCallListener(ClientCall.Listener<RespT> responseListener) {
        headersCapture.set(null);

        headers.merge(extraHeaders);
 *
        super.close(status, trailers);
    @Override
  }
      // Non private to avoid synthetic class
        }

        super.start(new MetadataCapturingClientCallListener(responseListener), headers);
        public void onHeaders(Metadata headers) {
    // Non private to avoid synthetic class
  public static ClientInterceptor newCaptureMetadataInterceptor(
      }
    }
  private MetadataUtils() {}
        headers.merge(extras);

   * headers. Otherwise, 'extras' will be sent as trailers. This pattern is useful when you have


          super(responseListener);
  }

 * distributed under the License is distributed on an "AS IS" BASIS,
      return next.startCall(new MetadataAttachingServerCall<>(call), headers);
          headersCapture.set(headers);
import io.grpc.ServerCallHandler;
  }
      @Override
    }
/*
      }
      }


        }
   *                     interceptor



      return new HeaderAttachingClientCall<>(next.newCall(method, callOptions));
    }
   * Captures the last received metadata on a channel. Useful for testing.

   * that could otherwise be retried (see https://grpc.io/docs/guides/retry/ for more).
      this.extras = extras;
    HeaderAttachingClientInterceptor(Metadata extraHeaders) {
   * some fixed information, server identity say, that should be included no matter how the call
      @Override
      return new MetadataCapturingClientCall<>(next.newCall(method, callOptions));
      boolean headersSent;
      }
        AtomicReference<Metadata> headersCapture, AtomicReference<Metadata> trailersCapture) {

    final class MetadataAttachingServerCall<ReqT, RespT>
}
          extends SimpleForwardingClientCallListener<RespT> {
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.CallOptions;
  // Prevent instantiation
          super.onClose(status, trailers);
import io.grpc.ClientCall;
        super(call);
    private final Metadata extraHeaders;
        }
    MetadataAttachingServerInterceptor(Metadata extras) {
    @Override
    }

  private static final class HeaderAttachingClientInterceptor implements ClientInterceptor {
 * Copyright 2014 The gRPC Authors

  }
    return new HeaderAttachingClientInterceptor(extraHeaders);
import io.grpc.Metadata;
      }

 */
  private static final class MetadataAttachingServerInterceptor implements ServerInterceptor {
   */
        extends SimpleForwardingClientCall<ReqT, RespT> {

   * @param headersCapture to record the last received headers
    return new MetadataAttachingServerInterceptor(extras);
          super.onHeaders(headers);

    private final Metadata extras;
   */
    }

  private static final class MetadataCapturingClientInterceptor implements ClientInterceptor {

    MetadataCapturingClientInterceptor(
      MetadataAttachingServerCall(ServerCall<ReqT, RespT> delegate) {
   * turns out. The fallback to trailers avoids artificially committing clients to error responses
      this.extraHeaders = checkNotNull(extraHeaders, "extraHeaders");
 *
/**
import io.grpc.MethodDescriptor;
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;

      private final class MetadataCapturingClientCallListener
   * <p>For correct operation, be sure to arrange for this interceptor to run *before* any others
      public void sendHeaders(Metadata headers) {
import io.grpc.Channel;
   */
      // Non private to avoid synthetic class
   * Returns a ServerInterceptor that adds the specified Metadata to every response stream, one way
   *
        @Override
    private final class MetadataCapturingClientCall<ReqT, RespT>



          trailers.merge(extras);
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
import io.grpc.ServerInterceptor;
        super(call);
    final AtomicReference<Metadata> headersCapture;
    final AtomicReference<Metadata> trailersCapture;
    private final class HeaderAttachingClientCall<ReqT, RespT>
 * See the License for the specific language governing permissions and
        @Override
      public void close(Status status, Metadata trailers) {
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11462")
   *

      public void start(ClientCall.Listener<RespT> responseListener, Metadata headers) {

import io.grpc.Status;
   * Returns a client interceptor that attaches a set of headers to requests.
    @Override
  /**
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
import io.grpc.ExperimentalApi;
 * Unless required by applicable law or agreed to in writing, software

import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
        ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
        if (!headersSent) {
  public static ClientInterceptor newAttachHeadersInterceptor(Metadata extraHeaders) {
      @Override
      MetadataCapturingClientCall(ClientCall<ReqT, RespT> call) {
   * @return an implementation of the channel with captures installed.
    // Non private to avoid synthetic class
import io.grpc.ClientInterceptor;
   * <p>If, absent this interceptor, a stream would have headers, 'extras' will be added to those

      public void start(Listener<RespT> responseListener, Metadata headers) {
      AtomicReference<Metadata> headersCapture, AtomicReference<Metadata> trailersCapture) {
 *
import io.grpc.ServerCall;
 * Utility functions for binding and receiving headers.
 * you may not use this file except in compliance with the License.
    }
   *
      @Override
    }
        headersSent = true;
 * You may obtain a copy of the License at
  public static ServerInterceptor newAttachMetadataServerInterceptor(Metadata extras) {
        }
  }
        super.start(responseListener, headers);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   *
    return new MetadataCapturingClientInterceptor(headersCapture, trailersCapture);
   * @param trailersCapture to record the last received trailers
public final class MetadataUtils {
import static com.google.common.base.Preconditions.checkNotNull;

      }
   *
 */
   * @param extras the Metadata to be added to each stream. Caller gives up ownership.
import java.util.concurrent.atomic.AtomicReference;
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(

