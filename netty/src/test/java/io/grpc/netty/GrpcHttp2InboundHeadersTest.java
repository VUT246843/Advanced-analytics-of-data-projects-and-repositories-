
import static io.grpc.InternalMetadata.BASE64_ENCODING_OMIT_PADDING;

@SuppressWarnings({ "BadImport", "UndefinedEquals" }) // AsciiString.of and AsciiString.equals
    headers.add(of(":method"), of("POST"));
 * See the License for the specific language governing permissions and
package io.grpc.netty;

    assertEquals(of("trailers"), headers.get(of("te")));
 * limitations under the License.
import io.grpc.netty.GrpcHttp2HeadersUtils.GrpcHttp2RequestHeaders;
    assertEquals(of("pubsub.googleapis.com"), headers.authority());
    assertEquals(of("/google.pubsub.v2.PublisherService/CreateTopic"), headers.path());
 * Tests for {@link GrpcHttp2RequestHeaders} and {@link GrpcHttp2ResponseHeaders}.
@RunWith(JUnit4.class)
/**
    new Random().nextBytes(data);
    assertEquals(1, headers.size());
    assertArrayEquals(data, namesAndValues[1]);
    Http2Headers headers = new GrpcHttp2RequestHeaders(1);

 *     http://www.apache.org/licenses/LICENSE-2.0
    assertEquals(of("POST"), headers.method());
    headers.add(of("foo-bin"), of(BASE64_ENCODING_OMIT_PADDING.encode(data)));
    byte[][] namesAndValues = ((GrpcHttp2InboundHeaders)headers).namesAndValues();
 *
  public void binaryHeadersShouldBeBase64Decoded() {
import io.netty.util.AsciiString;

    headers.add(of("te"), of("trailers"));
import io.grpc.netty.GrpcHttp2HeadersUtils.GrpcHttp2InboundHeaders;
    headers.add(of("content-type"), of("application/grpc+proto"));
    assertEquals(of("https"), headers.scheme());
    assertEquals(of("bar"), headers.get(of("foo")));
import static io.netty.util.AsciiString.of;
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertEquals(2, ((GrpcHttp2InboundHeaders)headers).numHeaders());
}
public class GrpcHttp2InboundHeadersTest {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

import static org.junit.Assert.assertArrayEquals;
    assertEquals(of("application/grpc+proto"), headers.get(of("content-type")));
 *
import java.util.Random;
/*


import static junit.framework.TestCase.assertNotSame;
 */
import io.netty.handler.codec.http2.Http2Headers;
  public void basicCorrectness() {
  }
import org.junit.runner.RunWith;

    // Number of headers without the pseudo headers and 'te' header.
    assertNotSame(data, namesAndValues[1]);
 */
    assertEquals(7, headers.size());
 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.
    byte[] data = new byte[100];

  @Test

import org.junit.Test;
import static org.junit.Assert.assertEquals;
    headers.add(of(":path"), of("/google.pubsub.v2.PublisherService/CreateTopic"));
  @Test

 * Copyright 2016 The gRPC Authors
  }
    headers.add(of("foo"), of("bar"));
    headers.add(of(":scheme"), of("https"));
 * You may obtain a copy of the License at
    headers.add(of(":authority"), of("pubsub.googleapis.com"));
    Http2Headers headers = new GrpcHttp2RequestHeaders(1);
import org.junit.runners.JUnit4;
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.netty.GrpcHttp2HeadersUtils.GrpcHttp2ResponseHeaders;
 *

    assertEquals(of("foo-bin"), new AsciiString(namesAndValues[0]));
