 * limitations under the License.

      @Override
  private static final Logger logger = Logger.getLogger(HeaderServerInterceptor.class.getName());
        responseHeaders.put(CUSTOM_HEADER_KEY, "customRespondValue");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *

 *
 * you may not use this file except in compliance with the License.
      public void sendHeaders(Metadata responseHeaders) {
import io.grpc.ForwardingServerCall.SimpleForwardingServerCall;
      ServerCall<ReqT, RespT> call,
import io.grpc.ServerCallHandler;
      final Metadata requestHeaders,
import io.grpc.ServerCall;

 */
}
      }
 * See the License for the specific language governing permissions and
    }, requestHeaders);

import java.util.logging.Logger;
  static final Metadata.Key<String> CUSTOM_HEADER_KEY =

import io.grpc.ServerInterceptor;
 *
/*
  }
public class HeaderServerInterceptor implements ServerInterceptor {
/**
      ServerCallHandler<ReqT, RespT> next) {

      Metadata.Key.of("custom_server_header_key", Metadata.ASCII_STRING_MARSHALLER);
 * Unless required by applicable law or agreed to in writing, software
    return next.startCall(new SimpleForwardingServerCall<ReqT, RespT>(call) {
 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.examples.header;
  @VisibleForTesting
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
  @Override
 * Copyright 2015 The gRPC Authors
        super.sendHeaders(responseHeaders);
 * You may obtain a copy of the License at

    logger.info("header received from client:" + requestHeaders);
  public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
 *     http://www.apache.org/licenses/LICENSE-2.0
 * A interceptor to handle server header.
import io.grpc.Metadata;
import com.google.common.annotations.VisibleForTesting;
