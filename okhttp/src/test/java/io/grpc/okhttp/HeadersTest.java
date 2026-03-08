import io.grpc.Metadata;
 *
    assertThat(headers).contains(Headers.CONTENT_TYPE_HEADER);
import org.junit.runner.RunWith;
import static org.junit.Assert.assertEquals;
    // Check the 3 reserved headers that are non pseudo
    metaData.put(GrpcUtil.USER_AGENT_KEY, "to-be-removed");
    assertThat(headers).contains(new Header(userKey.name(), userValue));
    String authority = "localhost";
}
    assertThat(headers).contains(new Header(GrpcUtil.USER_AGENT_KEY.name(), userAgent));
    metaData.put(GrpcUtil.TE_HEADER, "to-be-removed");

    List<Header> headers = Headers.createRequestHeaders(
    // Intentionally being explicit here rather than relying on any pre-defined lists of headers,

    // Check the user header is in tact
    metaData.put(userKey, userValue);
@RunWith(JUnit4.class)
    assertEquals(7 + 1, headers.size());
        false);
 * You may obtain a copy of the License at

    String userValue = "user-value";

import io.grpc.internal.GrpcUtil;
    // since the goal of this test is to validate the correctness of such lists in the first place.
 * limitations under the License.

public class HeadersTest {
import io.grpc.okhttp.internal.framed.Header;
    Metadata metaData = new Metadata();


    Metadata.Key<String> userKey = Metadata.Key.of("user-key", Metadata.ASCII_STRING_MARSHALLER);
    assertThat(headers).contains(new Header(GrpcUtil.TE_HEADER.name(), GrpcUtil.TE_TRAILERS));
        userAgent,
 * Copyright 2017 The gRPC Authors
import java.util.List;
 *     http://www.apache.org/licenses/LICENSE-2.0
    metaData.put(GrpcUtil.CONTENT_TYPE_KEY, "to-be-removed");
/*
 *
 *
 * you may not use this file except in compliance with the License.
        authority,
        metaData,

    String path = "//testServerice/test";
    // 7 reserved headers, 1 user header
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Unless required by applicable law or agreed to in writing, software
import org.junit.Test;
import static com.google.common.truth.Truth.assertThat;
  }
        false,
    String userAgent = "useragent";
        path,
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.runners.JUnit4;

  @Test
 */
 * See the License for the specific language governing permissions and
    // Users can not create pseudo headers keys so no need to check for them here
package io.grpc.okhttp;

  public void createRequestHeaders_sanitizes() {
