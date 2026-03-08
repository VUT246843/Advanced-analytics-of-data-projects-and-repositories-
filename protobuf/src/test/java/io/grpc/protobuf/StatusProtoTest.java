
 * distributed under the License is distributed on an "AS IS" BASIS,
    metadata = new Metadata();
  @Test
  public void setup() {
  }
    assertEquals(STATUS_PROTO, extractedStatusProto);
  public void fromThrowable_shouldReturnNullIfNoEmbeddedStatus() {
  }
  }
  public void fromThrowable_runtimeException_shouldReturnDerivedStatusIfTrailersAreNull() {


    assertEquals(METADATA_VALUE, sre.getTrailers().get(METADATA_KEY));
  @Test
    try {
/*
  }
    assertEquals(STATUS_PROTO.getCode(), sre.getStatus().getCode().value());
    try {
import org.junit.runners.JUnit4;
  }

    assertEquals(STATUS_PROTO.getCode(), sre.getStatus().getCode().value());
import org.junit.Test;
    }

    metadata.put(METADATA_KEY, METADATA_VALUE);

  public void toStatusException_shouldThrowIfStatusCodeInvalid() throws Exception {
    com.google.rpc.Status statusFromThrowable =
    assertEquals(STATUS_PROTO, extractedStatusProto);
    StatusException se = StatusProto.toStatusException(STATUS_PROTO, new Metadata(), exc);
import io.grpc.StatusRuntimeException;

      assertEquals("metadata must not be null", npe.getMessage());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
    assertEquals(STATUS_PROTO, extractedStatusProto);
    com.google.rpc.Status extractedStatusProto = StatusProto.fromThrowable(se);

/** Unit tests for {@link StatusProto}. */
    assertEquals(statusFromThrowable.getMessage(), status.getDescription());
    } catch (IllegalArgumentException expectedException) {

  @Test
  @Test
                      .setCode(13)
  @Test
    com.google.rpc.Status extractedStatusProto = StatusProto.fromThrowable(se);
    } catch (NullPointerException npe) {

      fail("IllegalArgumentException expected");
    assertEquals(STATUS_PROTO.getMessage(), se.getStatus().getDescription());

  @Test


    }

package io.grpc.protobuf;
    assertEquals(STATUS_PROTO.getCode(), se.getStatus().getCode().value());
 * you may not use this file except in compliance with the License.
import org.junit.Before;


  }

    Throwable nestedSre = new Throwable(sre);
    assertEquals(STATUS_PROTO.getMessage(), se.getStatus().getDescription());
    StatusRuntimeException sre = StatusProto.toStatusRuntimeException(STATUS_PROTO);
    com.google.rpc.Status statusFromThrowable =
      com.google.rpc.Status.newBuilder()
 * Copyright 2017 The gRPC Authors

              com.google.protobuf.Any.pack(
  }
  }
    assertEquals(STATUS_PROTO, extractedStatusProto);
  }
 * limitations under the License.
    assertEquals(STATUS_PROTO.getCode(), se.getStatus().getCode().value());
                  com.google.rpc.Status.newBuilder()
  @Test
import io.grpc.StatusException;
    assertEquals(extractedStatusProto, extractedStatusProtoFromNestedSe);
  public void toStatusExceptionWithMetadata_shouldIncludeMetadata() throws Exception {
  }
  }
  public void toStatusRuntimeExceptionWithMetadata_shouldIncludeMetadata() throws Exception {
      StatusProto.toStatusException(STATUS_PROTO, null);
 * See the License for the specific language governing permissions and
      StatusProto.toStatusRuntimeException(STATUS_PROTO, null);
  @Test
    try {
          .addDetails(
    com.google.rpc.Status extractedStatusProto = StatusProto.fromThrowable(sre);
    assertEquals(statusFromThrowable.getCode(), status.getCode().value());
  @Test
    } catch (NullPointerException npe) {
    assertNotNull(se.getTrailers());
  public void fromThrowable_exception_shouldReturnDerivedStatusIfTrailersAreNull() {
      StatusProto.toStatusException(INVALID_STATUS_PROTO);
    assertEquals(STATUS_PROTO.getMessage(), sre.getStatus().getDescription());
  @Before
    StatusRuntimeException sre = StatusProto.toStatusRuntimeException(STATUS_PROTO);
import io.grpc.Metadata;
    StatusRuntimeException sre = StatusProto.toStatusRuntimeException(STATUS_PROTO, metadata);

  private static final Metadata.Key<String> METADATA_KEY =

          .build();
    Status status = Status.UNAVAILABLE.withDescription("not available");
      fail("NullPointerException expected");

 *     http://www.apache.org/licenses/LICENSE-2.0
    assertEquals(exc, se.getCause());

 * Licensed under the Apache License, Version 2.0 (the "License");
    com.google.rpc.Status extractedStatusProto = StatusProto.fromThrowable(sre);
  @Test
    }
  public void fromThrowableWithNestedStatusRuntimeException() {
        StatusProto.fromThrowable(status.asRuntimeException());
 * Unless required by applicable law or agreed to in writing, software
 *
    com.google.rpc.Status extractedStatusProto = StatusProto.fromThrowable(sre);
public class StatusProtoTest {
      StatusProto.toStatusRuntimeException(INVALID_STATUS_PROTO);
    com.google.rpc.Status extractedStatusProto = StatusProto.fromThrowable(se);
    Status status = Status.UNAVAILABLE.withDescription("not available");
    try {
  public void toStatusException() throws Exception {
      fail("NullPointerException expected");
                      .build()))

  public void toStatusExceptionWithMetadataAndCause_shouldCaptureCause() {
    assertEquals(STATUS_PROTO.getMessage(), sre.getStatus().getDescription());
      fail("IllegalArgumentException expected");

  @Test
    assertNull(StatusProto.fromThrowable(nestedSe));
  }
          .setMessage("status message")
    RuntimeException exc = new RuntimeException("This is a test exception.");
  public void toStatusRuntimeException_shouldThrowIfStatusCodeInvalid() throws Exception {
  }
    StatusException se = StatusProto.toStatusException(STATUS_PROTO, metadata);
import static org.junit.Assert.assertEquals;
  }
  @Test
  private static final String METADATA_VALUE = "test metadata value";
import static org.junit.Assert.assertNull;
      Metadata.Key.of("test-metadata", Metadata.ASCII_STRING_MARSHALLER);
 */
  public void fromThrowableWithNestedStatusException() {

      assertEquals("invalid status code", expectedException.getMessage());
    StatusException se = StatusProto.toStatusException(STATUS_PROTO);
    StatusException se = StatusProto.toStatusException(STATUS_PROTO);
      com.google.rpc.Status.newBuilder().setCode(-1).build();
    } catch (IllegalArgumentException expectedException) {

                      .setMessage("nested message")
    assertEquals(METADATA_VALUE, se.getTrailers().get(METADATA_KEY));
import static org.junit.Assert.assertNotNull;
    com.google.rpc.Status extractedStatusProtoFromNestedSe = StatusProto.fromThrowable(nestedSe);
    com.google.rpc.Status extractedStatusProtoFromNestedSre = StatusProto.fromThrowable(nestedSre);
        StatusProto.fromThrowable(status.asException());
    assertNotNull(sre.getTrailers());
import org.junit.runner.RunWith;
import io.grpc.Status;
}

  public void toStatusRuntimeExceptionWithMetadata_shouldThrowIfMetadataIsNull() throws Exception {
  private static final com.google.rpc.Status STATUS_PROTO =

@RunWith(JUnit4.class)
  public void toStatusExceptionWithMetadata_shouldThrowIfMetadataIsNull() throws Exception {
    Throwable nestedSe = new Throwable(se);
  private static final com.google.rpc.Status INVALID_STATUS_PROTO =


 *
  @Test
    assertEquals(statusFromThrowable.getMessage(), status.getDescription());
      assertEquals("invalid status code", expectedException.getMessage());

    }
  private Metadata metadata;
      assertEquals("metadata must not be null", npe.getMessage());
 *
  }
          .setCode(2)
import static org.junit.Assert.fail;
  public void toStatusRuntimeException() throws Exception {
    assertEquals(statusFromThrowable.getCode(), status.getCode().value());
    assertEquals(extractedStatusProto, extractedStatusProtoFromNestedSre);
    Throwable nestedSe = new Throwable(new Throwable("no status found"));

  @Test


