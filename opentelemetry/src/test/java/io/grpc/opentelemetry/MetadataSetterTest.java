    Metadata.Key<byte[]> grpc_trace_bin_key =
  public void setText() {
 *

    Metadata metadata = new Metadata();
    assertNull(metadata.get(other_key));
  public void setTextGrpcTraceBin() {
  @Test

 *
  }
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    String v = "generated";
  @Test
    assertArrayEquals(metadata.get(grpc_trace_bin_key), b);
    Metadata metadata = new Metadata();
 * See the License for the specific language governing permissions and
    metadataSetter.set(metadata, other_key.name(), b);
 * You may obtain a copy of the License at
  }
  }
        Metadata.Key.of("grpc-trace-bin", Metadata.BINARY_BYTE_MARSHALLER);
 *
 * Unless required by applicable law or agreed to in writing, software
    byte[] b = "generated".getBytes(Charset.defaultCharset());

  private final MetadataSetter metadataSetter = MetadataSetter.getInstance();
    Metadata metadata = new Metadata();
    Metadata metadata = new Metadata();
    metadataSetter.set(metadata, other_key.name(), "generated");
import static org.junit.Assert.assertArrayEquals;
    Metadata.Key<String> textKey =

        Metadata.Key.of("text-key", Metadata.ASCII_STRING_MARSHALLER);
    assertArrayEquals(b, metadata.get(grpc_trace_bin_key));
        Metadata.Key.of("for-test-bin", Metadata.BINARY_BYTE_MARSHALLER);
import org.junit.runners.JUnit4;
@RunWith(JUnit4.class)

        Metadata.Key.of("grpc-trace-bin", Metadata.BINARY_BYTE_MARSHALLER);
  @Test
import static org.junit.Assert.assertEquals;
  public void setOtherBinaryKey() {
    Metadata.Key<byte[]> other_key =

    byte[] b = "generated".getBytes(Charset.defaultCharset());
/*


import org.junit.runner.RunWith;
 * distributed under the License is distributed on an "AS IS" BASIS,
        Metadata.Key.of("for-test-bin", Metadata.BINARY_BYTE_MARSHALLER);
package io.grpc.opentelemetry;
    metadataSetter.set(metadata, "grpc-trace-bin", BASE64_ENCODING_OMIT_PADDING.encode(b));
  public void setGrpcTraceBin() {
 *     http://www.apache.org/licenses/LICENSE-2.0
import static org.junit.Assert.assertNull;
  @Test
 * Licensed under the Apache License, Version 2.0 (the "License");
    Metadata.Key<byte[]> other_key =
    Metadata metadata = new Metadata();
    assertNull(metadata.get(other_key));
import org.junit.Test;

    Metadata.Key<byte[]> grpc_trace_bin_key =
    metadataSetter.set(metadata, "grpc-trace-bin", b);
    byte[] b = "generated".getBytes(Charset.defaultCharset());
import io.grpc.Metadata;
 */
import java.nio.charset.Charset;
import static io.grpc.InternalMetadata.BASE64_ENCODING_OMIT_PADDING;
public class MetadataSetterTest {

    metadataSetter.set(metadata, textKey.name(), v);
}
 * limitations under the License.
 * you may not use this file except in compliance with the License.
 * Copyright 2024 The gRPC Authors
  @Test
  }
  public void setTextBin() {
    assertEquals(metadata.get(textKey), v);
