  public static final Header HTTP_SCHEME_HEADER = new Header(Header.TARGET_SCHEME, "http");

   */
    for (int i = 0; i < serializedHeaders.length; i += 2) {
  }
      ByteString key = ByteString.of(serializedHeaders[i]);
 * you may not use this file except in compliance with the License.

 *     http://www.apache.org/licenses/LICENSE-2.0
/*
    }

    okhttpHeaders.add(new Header(Header.RESPONSE_STATUS, "200"));
 *
    stripNonApplicationHeaders(headers);
    }
    List<Header> okhttpHeaders = new ArrayList<>(7 + InternalMetadata.headerCount(headers));
  public static final Header METHOD_GET_HEADER = new Header(Header.TARGET_METHOD, "GET");
    List<Header> okhttpHeaders = new ArrayList<>(2 + InternalMetadata.headerCount(headers));
import com.google.common.base.Preconditions;
      okhttpHeaders.add(new Header(key, value));
 * You may obtain a copy of the License at
    okhttpHeaders.add(CONTENT_TYPE_HEADER);
    okhttpHeaders.add(new Header(Header.TARGET_AUTHORITY, authority));

 * Unless required by applicable law or agreed to in writing, software
import okio.ByteString;

  }
  /**
    return addMetadata(okhttpHeaders, headers);
import io.grpc.internal.GrpcUtil;
      int httpCode, String contentType, Metadata headers) {
    if (usePlaintext) {
   * application thread context.
   * failing with an HTTP response.
   * creating a stream. Since this serializes the headers, this method should be called in the
    return addMetadata(okhttpHeaders, headers);

    okhttpHeaders.add(new Header(GrpcUtil.CONTENT_TYPE_KEY.name(), contentType));
    // Now add any application-provided headers.
    List<Header> okhttpHeaders = new ArrayList<>(2 + InternalMetadata.headerCount(headers));
    }
    if (!headersSent) {
   * Serializes the given headers and creates a list of OkHttp {@link Header}s to be used when
    Preconditions.checkNotNull(defaultPath, "defaultPath");
  private static List<Header> addMetadata(List<Header> okhttpHeaders, Metadata toAdd) {
 *
      ByteString value = ByteString.of(serializedHeaders[i + 1]);
class Headers {
  }
    return okhttpHeaders;
  private static void stripNonApplicationHeaders(Metadata headers) {
    headers.discardAll(GrpcUtil.CONTENT_TYPE_KEY);



      // Don't allow HTTP/2 pseudo headers to be added by the application.
    // All non-pseudo headers must come after pseudo headers.
   */

 * limitations under the License.
    // 2 is the number of explicit add calls below.
    Preconditions.checkNotNull(headers, "headers");
   * Serializes the given headers and creates a list of OkHttp {@link Header}s to be used when
  }
    } else {
   * starting a response. Since this serializes the headers, this method should be called in the
  }


      }
      okhttpHeaders.add(HTTPS_SCHEME_HEADER);
import java.util.ArrayList;
 */
    return addMetadata(okhttpTrailers, trailers);
    byte[][] serializedHeaders = TransportFrameUtil.toHttp2Headers(toAdd);
    okhttpHeaders.add(new Header(Header.TARGET_PATH, path));

    okhttpHeaders.add(new Header(Header.RESPONSE_STATUS, "" + httpCode));
}


      okhttpHeaders.add(METHOD_HEADER);
    // 7 is the number of explicit add calls below.
  public static List<Header> createHttpResponseHeaders(
    }
      okhttpHeaders.add(HTTP_SCHEME_HEADER);
      boolean useGet,
    okhttpHeaders.add(new Header(GrpcUtil.USER_AGENT_KEY.name(), userAgent));
    stripNonApplicationHeaders(trailers);
  /**
 * Copyright 2014 The gRPC Authors
    if (useGet) {
    okhttpHeaders.add(CONTENT_TYPE_HEADER);
    // All non-pseudo headers must come after pseudo headers.
  public static final Header TE_HEADER = new Header("te", GrpcUtil.TE_TRAILERS);
    stripNonApplicationHeaders(headers);
  public static List<Header> createRequestHeaders(
    headers.discardAll(GrpcUtil.TE_HEADER);

   * application thread context.
      okhttpHeaders.add(METHOD_GET_HEADER);
      return createResponseHeaders(trailers);
   * Serializes the given headers and creates a list of OkHttp {@link Header}s to be used when
   */
import io.grpc.internal.TransportFrameUtil;

      Metadata headers,
/**
      new Header(GrpcUtil.CONTENT_TYPE_KEY.name(), GrpcUtil.CONTENT_TYPE_GRPC);
  public static final Header HTTPS_SCHEME_HEADER = new Header(Header.TARGET_SCHEME, "https");
    // 2 is the number of explicit add calls below.
  public static final Header METHOD_HEADER = new Header(Header.TARGET_METHOD, GrpcUtil.HTTP_METHOD);
 *
   * Serializes the given headers and creates a list of OkHttp {@link Header}s to be used when

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.Metadata;
        continue;
  }
   * finishing a response. Since this serializes the headers, this method should be called in the
    List<Header> okhttpTrailers = new ArrayList<>(InternalMetadata.headerCount(trailers));
    String path = defaultPath;
 * See the License for the specific language governing permissions and
      String authority,
      if (key.size() == 0 || key.getByte(0) == ':') {
  public static List<Header> createResponseTrailers(Metadata trailers, boolean headersSent) {
import java.util.List;
  /**
    Preconditions.checkNotNull(authority, "authority");
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.okhttp.internal.framed.Header;
  /** Strips all non-pseudo headers reserved by gRPC, to avoid duplicates and misinterpretation. */
 * Licensed under the Apache License, Version 2.0 (the "License");
    return addMetadata(okhttpHeaders, headers);
import io.grpc.InternalMetadata;
 */
    } else {
    // All non-pseudo headers must come after pseudo headers.
      boolean usePlaintext) {
 * Constants for request/response headers.
  public static List<Header> createResponseHeaders(Metadata headers) {

    // Set GRPC-specific headers.
    okhttpHeaders.add(TE_HEADER);
   * application thread context.
      String userAgent,
package io.grpc.okhttp;
      String defaultPath,
    headers.discardAll(GrpcUtil.USER_AGENT_KEY);
   */
  /**
  public static final Header CONTENT_TYPE_HEADER =
