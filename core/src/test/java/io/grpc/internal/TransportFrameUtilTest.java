      Metadata.Key.of("string", ASCII_STRING_MARSHALLER);
        public String parseBytes(byte[] serialized) {
  public void testToAndFromHttp2Headers() {
  private static final BinaryMarshaller<String> UTF8_STRING_MARSHALLER =
/** Unit tests for {@link TransportFrameUtil}. */
    Metadata headers = new Metadata();
    assertEquals(COMPLIANT_ASCII_STRING, recoveredHeaders.get(PLAIN_STRING));
  private static byte[] base64Encode(byte[] input) {
import static io.grpc.Metadata.ASCII_STRING_MARSHALLER;
 * Unless required by applicable law or agreed to in writing, software
          return value.getBytes(UTF_8);
import com.google.common.collect.Iterables;
  private static final Metadata.Key<byte[]> BINARY_BYTES =
        "".getBytes(US_ASCII)};

    }
        "string-bin".getBytes(US_ASCII),
  private static void assertContains(byte[][] headers, byte[] key, byte[] value) {
        }
import static java.nio.charset.StandardCharsets.US_ASCII;
 *
import static org.junit.Assert.assertEquals;
    headers.put(BINARY_STRING, NONCOMPLIANT_ASCII_STRING);
 * Licensed under the Apache License, Version 2.0 (the "License");
import static org.junit.Assert.fail;
    byte[][] http2Headers = new byte[][] {
    for (int i = 0; i < answer.length; i += 2) {
  public void binaryHeaderWithoutSuffix() {
  @Test(expected = IllegalArgumentException.class)
            BaseEncoding.base64().decode("")},

  }
            BaseEncoding.base64().decode("e6"),
    byte[][] http2Headers = TransportFrameUtil.toHttp2Headers(headers);
import io.grpc.Metadata;
    assertTrue(Arrays.deepEquals(
        assertArrayEquals("value for key=" + keyString, value, headers[i + 1]);
        }
        base64Encode(NONCOMPLIANT_ASCII_STRING.getBytes(US_ASCII))};
    String keyString = new String(key, US_ASCII);
import io.grpc.Metadata.BinaryMarshaller;
 * you may not use this file except in compliance with the License.
          return new String(serialized, UTF_8);
      new BinaryMarshaller<String>() {

  private static final String COMPLIANT_ASCII_STRING = "Kyle";


      if (Arrays.equals(headers[i], key)) {
    Metadata headers = new Metadata();
    headers.put(BINARY_STRING_WITHOUT_SUFFIX, NONCOMPLIANT_ASCII_STRING);
    Metadata.Key.of("plainstring", UTF8_STRING_MARSHALLER);
        "plainstring".getBytes(US_ASCII), COMPLIANT_ASCII_STRING.getBytes(US_ASCII),
    assertEquals(NONCOMPLIANT_ASCII_STRING, recoveredHeaders.get(BINARY_STRING));
public class TransportFrameUtilTest {
 * Copyright 2014 The gRPC Authors



        BINARY_BYTES.name().getBytes(US_ASCII),
    byte[][] rawSerialized = TransportFrameUtil.toRawSerializedHeaders(http2Headers);
      }
import static io.grpc.Metadata.BINARY_BYTE_MARSHALLER;
 * You may obtain a copy of the License at
package io.grpc.internal;
/*
  }

    Metadata recoveredHeaders = InternalMetadata.newMetadata(rawSerialized);
  }
import org.junit.runners.JUnit4;
  public void dupBinHeadersWithComma() {
  private static final String NONCOMPLIANT_ASCII_STRING = new String(new char[]{1, 2, 3});
    byte[][] values = Iterables.toArray(recoveredHeaders.getAll(BINARY_BYTES), byte[].class);
    headers.put(BINARY_STRING, NONCOMPLIANT_ASCII_STRING);
  private static final Metadata.Key<String> BINARY_STRING_WITHOUT_SUFFIX =
      assertContains(http2Headers, answer[i], answer[i + 1]);
      };
  @Test
    headers.put(BINARY_STRING_WITHOUT_SUFFIX, NONCOMPLIANT_ASCII_STRING);
 * See the License for the specific language governing permissions and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
        @Override

        "more".getBytes(US_ASCII),

    // http2Headers may re-sort the keys, so we cannot compare it with the answer side-by-side.
    return InternalMetadata.BASE64_ENCODING_OMIT_PADDING.encode(input).getBytes(US_ASCII);
    fail("key=" + keyString + " not found");
    // BINARY_STRING_WITHOUT_SUFFIX should not get in because it contains non-compliant ASCII
import com.google.common.io.BaseEncoding;
  }
import java.util.Arrays;
import static java.nio.charset.StandardCharsets.UTF_8;
  @Test
import io.grpc.InternalMetadata;
            BaseEncoding.base64().decode("more"),
        BINARY_BYTES.name().getBytes(US_ASCII),
 * distributed under the License is distributed on an "AS IS" BASIS,
            BaseEncoding.base64().decode(""),
import org.junit.Test;
import static org.junit.Assert.assertTrue;
  private static final Metadata.Key<String> PLAIN_STRING =

            BaseEncoding.base64().decode("padding"),
    }
    headers.put(PLAIN_STRING, COMPLIANT_ASCII_STRING);
    assertNull(recoveredHeaders.get(BINARY_STRING_WITHOUT_SUFFIX));
import org.junit.runner.RunWith;

        values));

        @Override
    byte[][] rawSerialized = TransportFrameUtil.toRawSerializedHeaders(http2Headers);
      Metadata.Key.of("plainstring", ASCII_STRING_MARSHALLER);
}
        return;
    Metadata recoveredHeaders = InternalMetadata.newMetadata(rawSerialized);

  public void testToHttp2Headers() {
  @Test
        "BaS,e6,,4+,padding==".getBytes(US_ASCII),
      Metadata.Key.of("string-bin", UTF8_STRING_MARSHALLER);
  }

    assertEquals(answer.length, http2Headers.length);
        public byte[] toBytes(String value) {
 */
    headers.put(PLAIN_STRING, COMPLIANT_ASCII_STRING);
            BaseEncoding.base64().decode("4+"),
@RunWith(JUnit4.class)
    byte[][] http2Headers = TransportFrameUtil.toHttp2Headers(headers);
    for (int i = 0; i < headers.length; i += 2) {
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertArrayEquals;

            BaseEncoding.base64().decode("BaS"),
  private static final Metadata.Key<String> BINARY_STRING =
 *     http://www.apache.org/licenses/LICENSE-2.0
    byte[][] answer = new byte[][] {
        BINARY_BYTES.name().getBytes(US_ASCII),
        new byte[][] {
 *
      Metadata.Key.of("bytes-bin", BINARY_BYTE_MARSHALLER);
 *
 * limitations under the License.
    // characters but doesn't have "-bin" in the name.
