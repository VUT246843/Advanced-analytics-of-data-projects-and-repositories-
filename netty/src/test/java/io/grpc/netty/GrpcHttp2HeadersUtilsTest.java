  }
import static org.junit.Assert.assertEquals;
        .containsExactly(AsciiString.of("mypath"));
  @Test
    Http2Headers decodedHeaders = decoder.decodeHeaders(3 /* randomly chosen */, encodedHeaders);
    assertThat(http2Headers.contains(AsciiString.of(":scheme"))).isFalse();
    assertThat(http2Headers.contains(AsciiString.of(":status"))).isFalse();
  }
    http2Headers.add(AsciiString.of("notit"), AsciiString.of("val"));

import io.grpc.Metadata.Key;

      Iterator<Map.Entry<CharSequence, CharSequence>> it, CharSequence key, CharSequence value) {
    http2Headers.add(AsciiString.of("multiple"), AsciiString.of("value1"));
    http2Headers.add(AsciiString.of("notit1"), AsciiString.of("val1"));
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
    } catch (Exception ex) {
public class GrpcHttp2HeadersUtilsTest {
 * Unless required by applicable law or agreed to in writing, software

    Http2Headers http2Headers = new GrpcHttp2RequestHeaders(2);
    assertThat(http2Headers.getAll(AsciiString.of("notit2")))
    assertThat(http2Headers.getAll(AsciiString.of("notit1")))
            BaseEncoding.base64().decode("BaS"),

import java.util.Map;

    assertThat(it.hasNext()).isFalse();
    http2Headers.set(AsciiString.of(":method"), AsciiString.of("mymethod"));
    }
    assertThat(http2Headers.getAll(AsciiString.of(":scheme"))).isEmpty();
  }
    encoder.encodeHeaders(1 /* randomly chosen */, new DefaultHttp2Headers(false), encodedHeaders);

    http2Headers.setLong(AsciiString.of("long-header"), 3);
    assertContainsKeyAndValue(toString, "custom", decodedHeaders.get(of("custom")));

    Metadata recoveredHeaders = Utils.convertHeaders(http2Headers);
    Http2Headers http2Headers = new GrpcHttp2RequestHeaders(2);
  }
        new DefaultHttp2HeadersEncoder(NEVER_SENSITIVE);
    assertThat(http2Headers.remove(AsciiString.of(":authority"))).isTrue();

    http2Headers.add(AsciiString.of(":scheme"), AsciiString.of("myscheme"));
    assertThat(http2Headers.size()).isEqualTo(3);
import java.util.Iterator;
    Http2Headers http2Headers = new GrpcHttp2RequestHeaders(2);
    assertThat(http2Headers.size()).isEqualTo(1);
  public void decode_responseHeaders() throws Http2Exception {
    http2Headers.add(AsciiString.of("bytes-bin"), AsciiString.of(""));
    assertContainsKeyAndValue(toString, ":path", decodedHeaders.path());
import com.google.common.collect.Iterables;
    headers.add(of(":scheme"), of("https")).add(of(":method"), of("GET"))
    http2Headers.set(AsciiString.of(":path"), AsciiString.of("mypath"));

    Http2Headers http2Headers = new GrpcHttp2RequestHeaders(2);
}
    http2Headers.add(AsciiString.of(":path"), AsciiString.of("mypath"));
    assertThat(http2Headers.getAll(AsciiString.of(":method")))
  public void headerIterator_empty() {
  };
  }
    if (encodedHeaders != null) {
    http2Headers.add(AsciiString.of(":authority"), AsciiString.of("myauthority"));
 *
 * Tests for {@link GrpcHttp2HeadersUtils}.

    } catch (Exception ex) {
  @Test
    assertThat(http2Headers.get(AsciiString.of(":authority")))
import io.netty.handler.codec.http2.DefaultHttp2Headers;
    Http2HeadersDecoder decoder = new GrpcHttp2ClientHeadersDecoder(8192);
            BaseEncoding.base64().decode("")},

    assertEquals(headers.size(), decodedHeaders.size());
    assertThat(http2Headers.getAll(AsciiString.of("long-header")))
        .isEqualTo(AsciiString.of("myauthority"));
    // setLong is used by Netty 4.1.60+. https://github.com/grpc/grpc-java/issues/7953
  public void headerGetAll_multiplePresent() {
import io.netty.handler.codec.http2.Http2HeadersDecoder;
    assertEquals(headers.get(of(":path")), decodedHeaders.path());
    assertThat(http2Headers.contains(AsciiString.of(":method"))).isFalse();
        .containsExactly(AsciiString.of("mypath2"));
import static com.google.common.truth.Truth.assertThat;

  }
    assertThat(http2Headers.get(AsciiString.of(":path"))).isNull();
    assertThat(http2Headers.remove(AsciiString.of(":scheme"))).isTrue();
        new byte[][] {
    assertThat(http2Headers.remove(AsciiString.of(":path"))).isTrue();
  }
import io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder;
 *     http://www.apache.org/licenses/LICENSE-2.0
    Http2Headers http2Headers = new GrpcHttp2RequestHeaders(2);
    Http2Headers http2Headers = new GrpcHttp2RequestHeaders(2);
  public void grpcHttp2RequestHeaders_pseudoHeaders_present() {
  @After
    Http2Headers headers = new DefaultHttp2Headers(false);
    Http2Headers http2Headers = new GrpcHttp2RequestHeaders(2);

    assertThat(http2Headers.getAll(AsciiString.of(":path")))
    http2Headers.set(AsciiString.of(":scheme"), AsciiString.of("myscheme2"));
    assertThat(http2Headers.size()).isEqualTo(5);
    assertNextEntry(it, "notit2", AsciiString.of("val2"));
    http2Headers.add(AsciiString.of("notit3"), AsciiString.of("val3"));
  }
        .containsExactly(AsciiString.of("val3"));
    assertEquals(headers.get(of(":authority")), decodedHeaders.authority());
import io.netty.handler.codec.http2.Http2Exception;

import io.netty.handler.codec.http2.Http2Headers;
    http2Headers.add(AsciiString.of("notit2"), AsciiString.of("val2"));
  public void headerSetLong() {
    assertThat(http2Headers.getAll(AsciiString.of(":scheme")))
import java.util.Arrays;
    assertThat(http2Headers.get(AsciiString.of(":authority"))).isNull();
  private static void assertContainsKeyAndValue(String str, CharSequence key, CharSequence value) {
        .containsExactly(AsciiString.of("myscheme"));
      return false;
        .containsExactly(AsciiString.of("myscheme"));
  }
  @Test
    http2Headers.add(AsciiString.of("notit1"), AsciiString.of("val1"));
    String toString = decodedHeaders.toString();
        new DefaultHttp2HeadersEncoder(NEVER_SENSITIVE);

  private ByteBuf encodedHeaders;
            BaseEncoding.base64().decode("padding"),

    @Override
        .containsExactly(AsciiString.of("value"));
  @Test
    assertThat(http2Headers.getAll(AsciiString.of(":path")))
    assertThat(http2Headers.contains(AsciiString.of(":path"))).isFalse();
    assertThat(http2Headers.contains(AsciiString.of(":authority"))).isFalse();
    Http2HeadersEncoder encoder =
  // contains() is used by Netty 4.1.75+. https://github.com/grpc/grpc-java/issues/8981
  public void decode_emptyHeaders() throws Http2Exception {

    Http2Headers decodedHeaders = decoder.decodeHeaders(3 /* randomly chosen */, encodedHeaders);
            BaseEncoding.base64().decode("e6"),
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            BaseEncoding.base64().decode("4+"),
    }
    encoder.encodeHeaders(1 /* randomly chosen */, headers, encodedHeaders);
    assertContainsKeyAndValue(toString, ":authority", decodedHeaders.authority());
    assertThat(http2Headers.get(AsciiString.of(":status"))).isNull();
    assertThat(http2Headers.remove(AsciiString.of(":path"))).isFalse();
    http2Headers.add(AsciiString.of("long-header"), AsciiString.of("2"));
    http2Headers.add(AsciiString.of("multiple"), AsciiString.of("value1"));
    assertThat(http2Headers.getAll(AsciiString.of(":scheme")))
import static io.netty.util.AsciiString.of;
import io.grpc.netty.GrpcHttp2HeadersUtils.GrpcHttp2RequestHeaders;
    assertThat(http2Headers.contains(AsciiString.of(":method"))).isFalse();
        .containsExactly(AsciiString.of("myscheme2"));
    Iterator<Map.Entry<CharSequence, CharSequence>> it = http2Headers.iterator();
      fail("Expected exception");
import io.netty.handler.codec.http2.Http2HeadersEncoder;
    assertThat(http2Headers.getAll(AsciiString.of(":path")))
    assertThat(http2Headers.remove(AsciiString.of(":status"))).isFalse();
    assertThat(http2Headers.getAll(AsciiString.of(":status"))).isEmpty();

import com.google.common.io.BaseEncoding;


    http2Headers.set(AsciiString.of(":path"), AsciiString.of("mypath2"));
    assertThat(http2Headers.get(AsciiString.of(":method"))).isEqualTo(AsciiString.of("mymethod"));
  }
  @Test
    Map.Entry<CharSequence, CharSequence> entry = it.next();
    http2Headers.add(AsciiString.of("notit3"), AsciiString.of("val3"));
    assertThat(http2Headers.getAll(AsciiString.of("dont-care")))
  // Just implement everything pseudo headers for all methods; too many recent breakages.
        .containsExactly(AsciiString.of("myauthority"));

        values));
    ByteBuf encodedHeaders = Unpooled.buffer();
    assertThat(http2Headers.remove(AsciiString.of(":method"))).isFalse();
  public void grpcHttp2RequestHeaders_pseudoHeaders_set() {
  }
import io.grpc.Metadata;
  @Test
  private static final SensitivityDetector NEVER_SENSITIVE = new SensitivityDetector() {
    http2Headers.set(AsciiString.of(":authority"), AsciiString.of("myauthority2"));
  private static void assertNextEntry(
import static org.junit.Assert.fail;
import io.grpc.netty.GrpcHttp2HeadersUtils.GrpcHttp2ClientHeadersDecoder;
    assertThat(http2Headers.contains(AsciiString.of(":scheme"))).isTrue();
    assertThat(http2Headers.contains(AsciiString.of(":path"))).isFalse();
    assertThat(str).contains(value.toString());
    assertThat(http2Headers.remove(AsciiString.of("multiple"))).isTrue();
    encodedHeaders = Unpooled.buffer();
    assertThat(http2Headers.getAll(AsciiString.of(":authority")))
    assertThat(http2Headers.size()).isEqualTo(1);
    assertThat(http2Headers.getAll(AsciiString.of(":method"))).isEmpty();
    assertThat(http2Headers.contains(AsciiString.of(":authority"))).isTrue();
 * you may not use this file except in compliance with the License.
        .containsExactly(AsciiString.of("val2"));
  }
    assertEquals(headers.get(of(":scheme")), decodedHeaders.scheme());
  }
        new DefaultHttp2HeadersEncoder(NEVER_SENSITIVE);
    try {

    http2Headers.add(AsciiString.of("multiple"), AsciiString.of("value1"));
    assertThat(http2Headers.contains(AsciiString.of(":authority"))).isFalse();
@SuppressWarnings({ "BadImport", "UndefinedEquals" }) // AsciiString.of and AsciiString.equals
    assertThat(http2Headers.get(AsciiString.of(":scheme"))).isEqualTo(AsciiString.of("myscheme"));
    http2Headers.add(AsciiString.of("multiple"), AsciiString.of("value2"));
    http2Headers.add(AsciiString.of("long-header"), AsciiString.of("1"));
  @Test
      // expected
    assertContainsKeyAndValue(toString, "custom", decodedHeaders.get(of("custom")));
    }
  public void tearDown() {
  public void headerRemove_notPresent() {
    assertThat(http2Headers.getAll(AsciiString.of("notit3")))
    }
      http2Headers.add(AsciiString.of(":path"), AsciiString.of("mypath2"));
        .add(of("custom"), of("header"));
    Http2HeadersDecoder decoder = new GrpcHttp2ServerHeadersDecoder(DEFAULT_MAX_HEADER_LIST_SIZE);
        .add(of(":path"), of("index.html")).add(of(":authority"), of("foo.grpc.io"))
import io.grpc.netty.GrpcHttp2HeadersUtils.GrpcHttp2ServerHeadersDecoder;
  }
    assertThat(http2Headers.getAll(AsciiString.of(":authority")))

    assertThat(http2Headers.getAll(AsciiString.of("multiple")))
    // getAll is used by Netty 4.1.60+. https://github.com/grpc/grpc-java/issues/7953
    try {
        .containsExactly(AsciiString.of("myauthority2"));
 * You may obtain a copy of the License at
 * Licensed under the Apache License, Version 2.0 (the "License");
    Http2HeadersEncoder encoder =
        .containsExactly(AsciiString.of("mypath"));
    assertThat(str).contains(key.toString());

  @Test
    assertTrue(Arrays.deepEquals(
    http2Headers.set(AsciiString.of(":scheme"), AsciiString.of("myscheme"));

    assertThat(http2Headers.getAll(AsciiString.of("dont-care"))).isEmpty();
import org.junit.After;
import static org.junit.Assert.assertTrue;
import io.netty.handler.codec.http2.Http2HeadersEncoder.SensitivityDetector;
 */
    Http2Headers http2Headers = new GrpcHttp2RequestHeaders(2);
    assertThat(http2Headers.get(AsciiString.of(":path"))).isEqualTo(AsciiString.of("mypath"));
    encoder.encodeHeaders(1 /* randomly chosen */, headers, encodedHeaders);
  public void headerGetAll_notPresent() {

  }

    public boolean isSensitive(CharSequence name, CharSequence value) {
import io.netty.buffer.Unpooled;
        .containsExactly(AsciiString.of("myauthority"));
/**
    assertThat(http2Headers.remove(AsciiString.of(":authority"))).isFalse();
  public void headerRemove_multiplePresent() {
    assertThat(http2Headers.getAll(AsciiString.of(":method")))
    assertThat(http2Headers.get(AsciiString.of(":method"))).isNull();
    assertContainsKeyAndValue(toString, ":status", decodedHeaders.get(of(":status")));

import io.netty.buffer.ByteBuf;
    http2Headers.add(AsciiString.of("notit1"), AsciiString.of("val1"));
    http2Headers.add(AsciiString.of("notit3"), AsciiString.of("val3"));
  public void grpcHttp2RequestHeaders_pseudoHeaders_notPresent() {
    Http2Headers decodedHeaders = decoder.decodeHeaders(3 /* randomly chosen */, encodedHeaders);
      // expected
    assertThat(http2Headers.getAll(AsciiString.of(":authority"))).isEmpty();


  public void grpcHttp2RequestHeaders_pseudoHeaders_addWhenPresent_throws() {

  public void decode_requestHeaders() throws Http2Exception {
    assertThat(http2Headers.contains(AsciiString.of(":method"))).isTrue();
  @Test
    Key<byte[]> key = Key.of("bytes-bin", BINARY_BYTE_MARSHALLER);
import org.junit.Test;
            BaseEncoding.base64().decode(""),
  public void dupBinHeadersWithComma() {
    String toString = decodedHeaders.toString();

  @Test
    http2Headers.add(AsciiString.of(":method"), AsciiString.of("mymethod"));
        .containsExactly(AsciiString.of("value1"), AsciiString.of("value2"));
  public void headerIteartor_nonEmpty() {
    http2Headers.add(AsciiString.of("multiple"), AsciiString.of("value2"));
 * Copyright 2016 The gRPC Authors
    assertEquals(headers.get(of(":status")), decodedHeaders.get(of(":status")));
 *
    http2Headers.set(AsciiString.of(":authority"), AsciiString.of("myauthority"));
import static io.grpc.Metadata.BINARY_BYTE_MARSHALLER;
  @Test
    assertThat(http2Headers.remove(AsciiString.of(":scheme"))).isFalse();
    assertThat(http2Headers.getAll(AsciiString.of(":scheme")))

      encodedHeaders.release();

    assertNextEntry(it, "notit3", AsciiString.of("val3"));
        .containsExactly(AsciiString.of("3"));
 * See the License for the specific language governing permissions and
    assertEquals(headers.size(), decodedHeaders.size());
  @Test
 * limitations under the License.

    Http2Headers http2Headers = new GrpcHttp2RequestHeaders(2);
    http2Headers.add(AsciiString.of("notit2"), AsciiString.of("val2"));
    assertThat(it.hasNext()).isFalse();
    http2Headers.add(AsciiString.of("dont-care"), AsciiString.of("value"));
    assertThat(http2Headers.getAll(AsciiString.of(":authority")))
    Http2Headers http2Headers = new GrpcHttp2RequestHeaders(2);
    byte[][] values = Iterables.toArray(recoveredHeaders.getAll(key), byte[].class);
    assertThat(http2Headers.getAll(AsciiString.of(":method")))
    Http2Headers http2Headers = new GrpcHttp2RequestHeaders(2);
    assertThat(entry.getValue()).isEqualTo(value);
      fail("Expected exception");

    assertThat(http2Headers.get(AsciiString.of(":scheme"))).isNull();
    assertContainsKeyAndValue(toString, ":method", decodedHeaders.method());
    assertThat(http2Headers.contains(AsciiString.of(":path"))).isTrue();
        .containsExactly(AsciiString.of("val1"));
  }
    assertThat(decodedHeaders.toString()).contains("[]");
  @Test
    Http2Headers http2Headers = new GrpcHttp2RequestHeaders(2);
        .containsExactly(AsciiString.of("mymethod"));
    assertNextEntry(it, "multiple", AsciiString.of("value2"));

    http2Headers.set(AsciiString.of(":method"), AsciiString.of("mymethod2"));
    http2Headers.add(AsciiString.of("notit2"), AsciiString.of("val2"));
    assertEquals(headers.get(of("custom")), decodedHeaders.get(of("custom")));
  @Test

    Http2HeadersEncoder encoder =
    headers.add(of(":status"), of("200")).add(of("custom"), of("header"));
            BaseEncoding.base64().decode("more"),

 *

import io.netty.util.AsciiString;
  }
    Http2Headers http2Headers = new GrpcHttp2RequestHeaders(2);
    assertNextEntry(it, "multiple", AsciiString.of("value1"));
    http2Headers.add(AsciiString.of("bytes-bin"), AsciiString.of("BaS,e6,,4+,padding=="));
    assertNextEntry(it, "notit1", AsciiString.of("val1"));
      http2Headers.add(AsciiString.of(":status"), AsciiString.of("mystatus"));
    Http2Headers headers = new DefaultHttp2Headers(false);
    assertEquals(headers.get(of(":method")), decodedHeaders.method());

    http2Headers.add(AsciiString.of("multiple"), AsciiString.of("value2"));
    assertThat(http2Headers.contains(AsciiString.of(":scheme"))).isFalse();
package io.grpc.netty;
/*
import org.junit.runners.JUnit4;
import org.junit.runner.RunWith;
    assertThat(http2Headers.getAll(AsciiString.of(":path"))).isEmpty();
    http2Headers.add(AsciiString.of("bytes-bin"), AsciiString.of("more"));

    assertEquals(0, decodedHeaders.size());

        .containsExactly(AsciiString.of("mymethod2"));
    Iterator<Map.Entry<CharSequence, CharSequence>> it = http2Headers.iterator();
    assertThat(http2Headers.remove(AsciiString.of(":method"))).isTrue();
  }
@RunWith(JUnit4.class)
    assertEquals(headers.get(of("custom")), decodedHeaders.get(of("custom")));
import static io.grpc.internal.GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE;
    http2Headers.add(AsciiString.of(":path"), AsciiString.of("mypath"));
        .containsExactly(AsciiString.of("mymethod"));
  @Test
    assertThat(entry.getKey()).isEqualTo(key);
    assertContainsKeyAndValue(toString, ":scheme", decodedHeaders.scheme());
  public void grpcHttp2RequestHeaders_pseudoHeaders_addInvalid_throws() {
    Http2HeadersDecoder decoder = new GrpcHttp2ClientHeadersDecoder(DEFAULT_MAX_HEADER_LIST_SIZE);


 */

  @Test
    encodedHeaders = Unpooled.buffer();
    assertThat(http2Headers.remove(AsciiString.of("not-seen"))).isFalse();
