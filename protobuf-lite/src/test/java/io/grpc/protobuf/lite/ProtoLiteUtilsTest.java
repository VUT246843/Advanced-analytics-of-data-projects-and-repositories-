import static org.junit.Assert.fail;
        () -> ProtoLiteUtils.marshaller(null));
  }

    Marshaller<Enum> enumMarshaller = ProtoLiteUtils.marshaller(Enum.getDefaultInstance());
  public void testPassthrough() {
  @Test
    InputStream is = marshaller.stream(message);
  public void givenZeroLimit_testRecursionLimitExceeded() throws IOException {
    assertThrows(expectedMessage, NullPointerException.class,
    Marshaller<SimpleRecursiveMessage> marshaller = ProtoLiteUtils.marshaller(
    Type expect = Type.newBuilder().setName("expected name").build();
  public void extensionRegistry_notNull() {
  }
        SimpleRecursiveMessage.getDefaultInstance(), 10);

    assertEquals(proto.getSerializedSize() - 1, is.available());
  public void testDrainTo_all() throws Exception {
import io.grpc.Status;
          .setMessage(builder.build());
  private static SimpleRecursiveMessage buildRecursiveMessage(int depth) {
    public int available() {
import io.grpc.Metadata;
  }


  public void givenZeroLimit_testRecursionLimitNotExceeded() throws IOException {
 */
  public void defaultMaxMessageSize() {
    } catch (IllegalArgumentException ex) {
      // expected
  @Test
    SimpleRecursiveMessage message = buildRecursiveMessage(0);
 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.protobuf.lite;
      marshaller.parse(is);
      assertNotNull(((InvalidProtocolBufferException) ex.getCause()).getUnfinishedMessage());
import java.util.Arrays;
    InputStream is = new ByteArrayInputStream(new byte[] {-127});
  @Test

      assertEquals(Status.Code.INTERNAL, ex.getStatus().getCode());
    } catch (StatusRuntimeException ex) {
  public void parseFromKnowLengthInputStream() {
    // Do the same thing again, because the internal state may be different
  public void parseInvalid() {
        SimpleRecursiveMessage.getDefaultInstance(), 0);
    assertThrows(expectedMessage, NullPointerException.class,
 *
 *
    }
  }
      SimpleRecursiveMessage message) throws IOException {

    assertSame(Enum.getDefaultInstance(), prototypeMarshaller.getMessagePrototype());
  public void givenPositiveLimit_testRecursionLimitExceeded() throws IOException {
import org.junit.runners.JUnit4;
    assertEquals(0, is.available());
    try {
        ProtoLiteUtils.metadataMarshaller(Type.getDefaultInstance());
    SimpleRecursiveMessage message = buildRecursiveMessage(12);
  @Test
@RunWith(JUnit4.class)
 * You may obtain a copy of the License at
import com.google.protobuf.Type;

    byte[] b = new byte[10];
    assertEquals(0, is.available());

  @Test
    assertEquals(baos.size(), drained);
  }
  }
      metadataMarshaller.parseBytes(new byte[] {-127});
  }
  private static void assertRecursionLimitExceeded(Marshaller<SimpleRecursiveMessage> marshaller,
    Marshaller<SimpleRecursiveMessage> marshaller = ProtoLiteUtils.marshallerWithRecursionLimit(
      if (position == source.length) {

import io.grpc.testing.protobuf.SimpleRecursiveMessage;
import java.io.IOException;
import java.io.InputStream;
    private final byte[] source;
  @Test
    assertEquals(message, marshaller.parse(bais));

    for (int i = depth; i > 0; i--) {
    SimpleRecursiveMessage.Builder builder = SimpleRecursiveMessage.newBuilder()
import com.google.protobuf.ByteString;

 * Copyright 2015 The gRPC Authors
    assertRecursionLimitNotExceeded(marshaller, message);
  @Test
    assertEquals(0, is.available());
    Drainable d = (Drainable) is;
  @Test
  }
    assertRecursionLimitExceeded(marshaller, message);
    assertEquals(0, is.available());
    InputStream is = marshaller.stream(proto);
  }
        ProtoLiteUtils.metadataMarshaller(Type.getDefaultInstance());
        SimpleRecursiveMessage.getDefaultInstance());
import org.junit.runner.RunWith;
    final byte[] golden;
  }
    InputStream is = marshaller.stream(proto);
    }
    assertArrayEquals(golden, baos.toByteArray());
      fail("Expected exception");
  @Test

 * Unless required by applicable law or agreed to in writing, software
    while (is.read() != -1) {}
import io.grpc.MethodDescriptor.PrototypeMarshaller;
    }
        SimpleRecursiveMessage.getDefaultInstance(), 0);
    Marshaller<Empty> marshaller = ProtoLiteUtils.marshaller(Empty.getDefaultInstance());
  public void testRoundtrip() throws Exception {
    }
  }
    assertEquals(proto, marshaller.parse(enumMarshaller.stream(altProto)));
    assertRecursionLimitNotExceeded(marshaller, message);
  public void testDrainTo_partial() throws Exception {

import io.grpc.Drainable;
import static org.junit.Assert.assertNotNull;
    assertEquals(-1, is.read(b));
  public void marshallerShouldNotLimitProtoSize() throws Exception {
 *     http://www.apache.org/licenses/LICENSE-2.0
  private final Marshaller<Type> marshaller = ProtoLiteUtils.marshaller(Type.getDefaultInstance());
      return source.length - position;
import com.google.common.io.ByteStreams;
    ByteArrayInputStream bais = new ByteArrayInputStream(ByteStreams.toByteArray(is));
    byte[] golden = ByteStreams.toByteArray(marshaller.stream(proto));
  @Test
  private Type proto = Type.newBuilder().setName("name").build();
    assertRecursionLimitNotExceeded(marshaller, message);
    @Override
    }
/** Unit tests for {@link ProtoLiteUtils}. */
 * distributed under the License is distributed on an "AS IS" BASIS,

    Marshaller<SimpleRecursiveMessage> marshaller = ProtoLiteUtils.marshallerWithRecursionLimit(
    is.read();
 * limitations under the License.
import com.google.protobuf.Enum;
    assertThat(e).hasMessageThat().isEqualTo("newRegistry");
  @Test
  @Test
    assertEquals(0, d.drainTo(baos));
    ByteArrayOutputStream baos = new ByteArrayOutputStream();

    testRoundtrip();
import static org.junit.Assert.assertSame;
    byte[] unused = ByteStreams.toByteArray(is);


import static org.junit.Assert.assertArrayEquals;
    assertEquals(-1, is.read(b));
    // Just perform a round trip to verify that it works.

    try {
  }
    Metadata.BinaryMarshaller<Type> metadataMarshaller =
    assertArrayEquals(new byte[10], b);

 *
    PrototypeMarshaller<Enum> prototypeMarshaller = (PrototypeMarshaller<Enum>) enumMarshaller;
  @Test
  public void testAvailable() throws Exception {
    assertSame(proto, marshaller.parse(marshaller.stream(proto)));
      InputStream is = marshaller.stream(proto);
  public void testDefaultRecursionLimit() throws IOException {
  @Test
    // Enum's name and Type's name are both strings with tag 1.
    is = new ByteArrayInputStream(ByteStreams.toByteArray(is));
    InputStream is = marshaller.stream(proto);
import io.grpc.KnownLength;
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  public void testDrainTo_none() throws Exception {
    InputStream is = marshaller.stream(proto);
    assertEquals(GrpcUtil.DEFAULT_MAX_MESSAGE_SIZE, ProtoLiteUtils.DEFAULT_MAX_MESSAGE_SIZE);
    assertEquals(expect, result);
/*
    is.read();
    assertEquals(proto.getSerializedSize(), is.available());
    assertEquals(Type.getDefaultInstance(), marshaller.parse(is));

    Marshaller<Type> marshaller = ProtoLiteUtils.marshaller(Type.getDefaultInstance());
    @Override
  @Test
  }
import static org.junit.Assert.assertEquals;
    int drained = d.drainTo(baos);
    assertThrows(StatusRuntimeException.class, () -> marshaller.parse(bais));
    ByteArrayOutputStream baos = new ByteArrayOutputStream();
    String expectedMessage = "defaultInstance cannot be null";
      golden = ByteStreams.toByteArray(is);
  }
  }
  private static void assertRecursionLimitNotExceeded(Marshaller<SimpleRecursiveMessage> marshaller,


  public void testInvalidatedMessage() throws Exception {

        return -1;
    }
  public void givenPositiveLimit_testRecursionLimitNotExceeded() throws IOException {
      }
      fail("Expected exception");
    } catch (IllegalStateException ex) {
    // The default limit is 64MB. Using a larger proto to verify that the limit is not enforced.
    InputStream is = marshaller.stream(proto);
 * you may not use this file except in compliance with the License.

  }
      fail("Expected exception");
    try {
    ByteArrayInputStream bais = new ByteArrayInputStream(ByteStreams.toByteArray(is));

  private static class CustomKnownLengthInputStream extends InputStream implements KnownLength {
import com.google.protobuf.InvalidProtocolBufferException;
    private CustomKnownLengthInputStream(byte[] source) {


    return builder.build();
import io.grpc.MethodDescriptor.Marshaller;
    byte[] bigName = new byte[70 * 1024 * 1024];
    InputStream is = marshaller.stream(message);
  public void metadataMarshaller_roundtrip() {
    assertArrayEquals(golden, baos.toByteArray());
    assertEquals(0, is.available());

        SimpleRecursiveMessage.getDefaultInstance(), 15);
      ((ProtoInputStream) is).message();
    assertEquals(-1, is.read());
      this.source = source;
    Marshaller<Enum> enumMarshaller = ProtoLiteUtils.marshaller(Enum.getDefaultInstance());
    byte[] unused = ByteStreams.toByteArray(is);
import org.junit.Test;
      return source[position++];
    assertEquals(proto, marshaller.parse(is));
    private int position = 0;
  @Test
    assertEquals(0, is.available());


import java.io.ByteArrayOutputStream;
}
    }
  public void introspection() {
      builder = SimpleRecursiveMessage.newBuilder()


    assertEquals(proto, metadataMarshaller.parseBytes(metadataMarshaller.toBytes(proto)));
    }
  public void testEmpty() throws IOException {
import com.google.protobuf.Empty;

    SimpleRecursiveMessage message = buildRecursiveMessage(100);

  }

  @Test
    NullPointerException e = assertThrows(NullPointerException.class,
import static org.junit.Assert.assertThrows;
    Enum altProto = Enum.newBuilder().setName(proto.getName()).build();
 * See the License for the specific language governing permissions and
    Marshaller<SimpleRecursiveMessage> marshaller = ProtoLiteUtils.marshallerWithRecursionLimit(
  public void testNullDefaultInstance() {
        () -> ProtoLiteUtils.marshallerWithRecursionLimit(null, 10)
      assertNotNull(((InvalidProtocolBufferException) ex.getCause()).getUnfinishedMessage());
  @Test
    Drainable d = (Drainable) is;
  }
    // Zero bytes is the default message
  @Test
  }
    assertRecursionLimitExceeded(marshaller, message);
    InputStream is = marshaller.stream(proto);
    SimpleRecursiveMessage message = buildRecursiveMessage(12);
    int drained = d.drainTo(baos);
  @Test
  }
  }


    assertEquals(-1, is.read());
      SimpleRecursiveMessage message) throws IOException {
import java.io.ByteArrayInputStream;

    Type result = marshaller.parse(new CustomKnownLengthInputStream(expect.toByteArray()));
public class ProtoLiteUtilsTest {

    Arrays.fill(bigName, (byte) 32);
      is.read();
  @Test

  }
    Drainable d = (Drainable) is;
    public int read() {
  }
    proto = Type.newBuilder().setNameBytes(ByteString.copyFrom(bigName)).build();
  @Test
        () -> ProtoLiteUtils.setExtensionRegistry(null));
    Metadata.BinaryMarshaller<Type> metadataMarshaller =
    assertArrayEquals(new byte[0], baos.toByteArray());
  public void metadataMarshaller_invalid() {
    Marshaller<SimpleRecursiveMessage> marshaller = ProtoLiteUtils.marshallerWithRecursionLimit(
  }

        .setValue("depth-" + depth);
    ByteArrayOutputStream baos = new ByteArrayOutputStream();
import static com.google.common.truth.Truth.assertThat;
    assertArrayEquals(new byte[10], b);

    {
    );
    assertSame(Enum.class, prototypeMarshaller.getMessageClass());

          .setValue("depth-" + i)
    InputStream is = marshaller.stream(Empty.getDefaultInstance());
    // Invalidates message, and drains all bytes
import io.grpc.internal.GrpcUtil;
  }

  }

    SimpleRecursiveMessage message = buildRecursiveMessage(1);

  public void testMismatch() {
  @Test

    assertEquals(baos.size(), drained);

import io.grpc.StatusRuntimeException;
