        }
        // Non-binary header.
        return false;
  private static final Logger logger = Logger.getLogger(TransportFrameUtil.class.getName());
  }
        if (idx != value.length && value[idx] != (byte) ',') {
        // Non-binary header
        serializedHeaders[k + 1]
import java.util.ArrayList;
            return serializeHeadersWithCommasInBin(http2Headers, i);
  public static byte[][] toRawSerializedHeaders(byte[][] http2Headers) {

 * Unless required by applicable law or agreed to in writing, software
      if (endsWith(key, binaryHeaderSuffixBytes)) {
   * array, but not to modify any of the underlying byte arrays.


      }
    }
   * be used again.
  private static boolean isSpecCompliantAscii(byte[] subject) {
      byte[] value = http2Headers[i + 1];
 */
        return false;
          serializedHeaders[k] = key;
  }
          }
        for (int idx = 0; idx < value.length; idx++) {
  }
    for (int i = start; i < subject.length; i++) {
    return headerList.toArray(new byte[0][]);
          continue;
      headerList.add(http2Headers[i]);
      }
      if (endsWith(key, binaryHeaderSuffixBytes)) {
   * array (but not modifying any single byte), so the input reference {@code http2Headers} can not
   * @return the interleaved keys and values in the raw serialized format
  }
    if (start < 0) {
    return true;

        headerList.add(value);
   * Returns {@code true} if {@code subject} ends with {@code suffix}.
    }
   */
  private static byte[][] serializeHeadersWithCommasInBin(byte[][] http2Headers, int resumeFrom) {

   *
import com.google.errorprone.annotations.CheckReturnValue;
 * you may not use this file except in compliance with the License.
      byte[] value = serializedHeaders[i + 1];
        k += 2;
 * See the License for the specific language governing permissions and
   * Returns {@code true} if {@code subject} contains only bytes that are spec-compliant ASCII
    return true;
  private static boolean endsWith(byte[] subject, byte[] suffix) {
    for (byte b : subject) {
              + " contains invalid ASCII characters");
      byte[] key = http2Headers[i];
   * characters and space.
  /**
    int k = 0;
    // TODO(carl-mastrangelo): eventually remove this once all callers are updated.
      for (int idx = 0; idx <= value.length; idx++) {
 * You may obtain a copy of the License at
        byte[] decodedVal =
    for (int i = 0; i < http2Headers.length; i += 2) {
        }
  /**
        headerList.add(decodedVal);
 */
 * distributed under the License is distributed on an "AS IS" BASIS,
   * <p>Warning: This function may partially modify the headers in place by modifying the input
        headerList.add(key);
import java.util.Arrays;
    }
    int start = subject.length - suffix.length;
    // Fast path, everything worked out fine.
 *
    for (int i = 0; i < resumeFrom; i++) {
    return http2Headers;
      byte[] key = serializedHeaders[i];
    if (serializedHeaders == null) {
  /**
import com.google.common.io.BaseEncoding;
import java.util.logging.Logger;
      } else {
        // Filter out headers that contain non-spec-compliant ASCII characters.
  private static final byte[] binaryHeaderSuffixBytes =
    }
    for (int i = 0; i < serializedHeaders.length; i += 2) {
    if (k == serializedHeaders.length) {
      Metadata.BINARY_HEADER_SUFFIX.getBytes(US_ASCII);
  public static byte[][] toHttp2Headers(Metadata headers) {
    }
            BaseEncoding.base64().decode(new String(value, prevIdx, idx - prevIdx, US_ASCII));

        if (isSpecCompliantAscii(value)) {
        // Binary header
            = InternalMetadata.BASE64_ENCODING_OMIT_PADDING.encode(value).getBytes(US_ASCII);
      byte[] key = http2Headers[i];
          if (value[idx] == (byte) ',') {
        serializedHeaders[k] = key;
   * metadata marshallers. It decodes the Base64-encoded binary headers.
    }
      }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

        byte[] decodedVal = BaseEncoding.base64().decode(new String(value, US_ASCII));
      int prevIdx = 0;
    }
    return Arrays.copyOfRange(serializedHeaders, 0, k);
  @CheckReturnValue
import io.grpc.Metadata;
        // Nothing to do, the value is already in the right place.
   */
   * Transform the given headers to a format where only spec-compliant ASCII characters are allowed.
 *
          k += 2;
        prevIdx = idx + 1;

 * limitations under the License.
 *
    }
 * Utility functions for transport layer framing.

      return serializedHeaders;
      return new byte[][]{};
   */
          logger.warning("Metadata key=" + keyString + ", value=" + Arrays.toString(value)
    }
        }
   * Binary header values are encoded by Base64 in the result.  It is safe to modify the returned
        continue;
      }
  }
        // TODO(zhangkun83): only do such check in development mode since it's expensive
package io.grpc.internal;

          serializedHeaders[k + 1] = value;
        // Binary header.
 * used for the contents of the transport frame.
      // Binary header
 * Copyright 2014 The gRPC Authors
   * @return the interleaved keys and values.
import java.util.List;
      } else {
    for (int i = resumeFrom; i < http2Headers.length; i += 2) {
/**
 *
}
public final class TransportFrameUtil {
      byte[] value = http2Headers[i + 1];
      if (b < 32 || b > 126) {
 * <p>Within a given transport frame we reserve the first byte to indicate the type of compression
   * Transform HTTP/2-compliant headers to the raw serialized format which can be deserialized by
import io.grpc.InternalMetadata;
        } else {

      }
      if (!endsWith(key, binaryHeaderSuffixBytes)) {
  /**
        headerList.add(key);
/*
   *
import static java.nio.charset.StandardCharsets.US_ASCII;
  private TransportFrameUtil() {}
 * Licensed under the Apache License, Version 2.0 (the "License");
    byte[][] serializedHeaders = InternalMetadata.serialize(headers);
      }
   * @param http2Headers the interleaved keys and values of HTTP/2-compliant headers
 *     http://www.apache.org/licenses/LICENSE-2.0
   *
      return false;
      if (subject[i] != suffix[i - start]) {
          String keyString = new String(key, US_ASCII);
   */
        http2Headers[i + 1] = decodedVal;
    List<byte[]> headerList = new ArrayList<>(http2Headers.length + 10);
