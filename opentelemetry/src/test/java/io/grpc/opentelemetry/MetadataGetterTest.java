import org.junit.runners.JUnit4;

public class MetadataGetterTest {
    byte[] b = "generated".getBytes(Charset.defaultCharset());
    metadata.put(grpc_trace_bin_key, b);
  }
  private final MetadataGetter metadataGetter = MetadataGetter.getInstance();

 * You may obtain a copy of the License at
    Metadata metadata = new Metadata();

  public void getTestGrpcTraceBin() {

 * Copyright 2024 The gRPC Authors
  public void getBinaryNotGrpcTraceBin() {
import static org.junit.Assert.assertEquals;
import org.junit.runner.RunWith;
 *     http://www.apache.org/licenses/LICENSE-2.0
    Metadata.Key<byte[]> grpc_trace_bin_key =

  public void getTextEmptyMetadata() {
import java.nio.charset.Charset;
@RunWith(JUnit4.class)
import io.grpc.Metadata;
 * Unless required by applicable law or agreed to in writing, software
    Metadata.Key<byte[]> grpc_trace_bin_key =
  }
 * Licensed under the Apache License, Version 2.0 (the "License");

import static org.junit.Assert.assertArrayEquals;
        Metadata.Key.of("another-bin", Metadata.BINARY_BYTE_MARSHALLER);
 * you may not use this file except in compliance with the License.
  }
    assertArrayEquals(b, metadataGetter.getBinary(metadata, "grpc-trace-bin"));
    assertNull(metadataGetter.getBinary(new Metadata(), "grpc-trace-bin"));
 *
  }
    Metadata metadata = new Metadata();

  public void getTextBinHeader() {
import java.util.Iterator;
 *
    metadata.put(grpc_trace_bin_key, b);
  @Test

import static io.grpc.InternalMetadata.BASE64_ENCODING_OMIT_PADDING;
 * See the License for the specific language governing permissions and
    assertFalse(iterator.hasNext());
}
import org.junit.Test;
 * distributed under the License is distributed on an "AS IS" BASIS,

        Metadata.Key.of("other", Metadata.ASCII_STRING_MARSHALLER);
  @Test
    Iterator<String> iterator = metadataGetter.keys(metadata).iterator();
    assertNull(metadataGetter.getBinary(metadata, "another-bin"));
  @Test
/*
  public void getText() {

    metadata.put(other_key, "header-value");
  }
    assertNull(metadataGetter.get(new Metadata(), "a-key-bin"));
 *
    Metadata metadata = new Metadata();
  }
        metadataGetter.get(metadata, "grpc-trace-bin"));
        Metadata.Key.of("grpc-trace-bin", Metadata.BINARY_BYTE_MARSHALLER);
  @Test
 * limitations under the License.
    assertTrue(iterator.hasNext());
package io.grpc.opentelemetry;
    Metadata.Key<byte[]> grpc_trace_bin_key =
 */
    Metadata.Key<String> other_key =
    assertEquals("other", iterator.next());
    byte[] b = "generated".getBytes(Charset.defaultCharset());
  @Test

  @Test
  }
    assertEquals(BASE64_ENCODING_OMIT_PADDING.encode(b),
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    byte[] b = "generated".getBytes(Charset.defaultCharset());
import static org.junit.Assert.assertFalse;
        Metadata.Key.of("grpc-trace-bin", Metadata.BINARY_BYTE_MARSHALLER);
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNull;
  @Test
  public void getBinaryEmptyMetadata() {
    Metadata metadata = new Metadata();

    metadata.put(grpc_trace_bin_key, b);
  public void getBinaryGrpcTraceBin() {
    assertEquals("header-value", metadataGetter.get(metadata, "other"));
    assertNull(metadataGetter.get(new Metadata(), "a-key"));
