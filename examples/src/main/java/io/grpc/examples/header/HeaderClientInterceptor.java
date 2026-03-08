import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
        headers.put(CUSTOM_HEADER_KEY, "customRequestValue");

 * Copyright 2015 The gRPC Authors
          @Override
  static final Metadata.Key<String> CUSTOM_HEADER_KEY =
 * A interceptor to handle client header.
          }
             * if you don't need receive header from server,
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
}
  private static final Logger logger = Logger.getLogger(HeaderClientInterceptor.class.getName());

        }, headers);
 * you may not use this file except in compliance with the License.

      Metadata.Key.of("custom_client_header_key", Metadata.ASCII_STRING_MARSHALLER);
        super.start(new SimpleForwardingClientCallListener<RespT>(responseListener) {
import com.google.common.annotations.VisibleForTesting;

/**
 * Unless required by applicable law or agreed to in writing, software
      CallOptions callOptions, Channel next) {
 *
import io.grpc.MethodDescriptor;
    };
 * See the License for the specific language governing permissions and
  }
import io.grpc.Metadata;
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.CallOptions;
          public void onHeaders(Metadata headers) {
/*
    return new SimpleForwardingClientCall<ReqT, RespT>(next.newCall(method, callOptions)) {
      @Override
             */
            super.onHeaders(headers);
  @Override
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
            logger.info("header received from server:" + headers);
  @VisibleForTesting
public class HeaderClientInterceptor implements ClientInterceptor {
      }
 * limitations under the License.
import java.util.logging.Logger;
            /**

import io.grpc.ClientInterceptor;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 */
  public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(MethodDescriptor<ReqT, RespT> method,

      public void start(Listener<RespT> responseListener, Metadata headers) {
             * you can use {@link io.grpc.stub.MetadataUtils#newAttachHeadersInterceptor}
import io.grpc.ClientCall;
             * directly to send header
package io.grpc.examples.header;
 *
        /* put custom header */
 */
import io.grpc.Channel;
