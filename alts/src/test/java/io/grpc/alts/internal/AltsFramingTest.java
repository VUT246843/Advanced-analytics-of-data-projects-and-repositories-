    AltsFraming.Parser parser = new AltsFraming.Parser();
 * distributed under the License is distributed on an "AS IS" BASIS,

      parser.readBytes(buffer);
 * You may obtain a copy of the License at
  public void parserFrameLengthMaxOk() throws GeneralSecurityException {
    AltsFraming.Parser parser = new AltsFraming.Parser();
    AltsFraming.Parser parser = new AltsFraming.Parser();
    } catch (IllegalArgumentException ex) {
 * limitations under the License.
  }
import org.junit.runner.RunWith;
 *
  @Test
    buffer.put((byte) 0); // write some byte


    buffer.putInt(dataLength); // write invalid length
 * Copyright 2018 The gRPC Authors

    assertThat(parser.isComplete()).isTrue();
  public void parserFrameLengthZeroOk() throws GeneralSecurityException {
    parser.readBytes(buffer);
        ByteBuffer.allocate(AltsFraming.getFrameLengthHeaderSize() + dataLength + 1);
  }
    AltsFraming.Parser parser = new AltsFraming.Parser();

    try {
import java.security.GeneralSecurityException;
    buffer.order(ByteOrder.LITTLE_ENDIAN);
    ByteBuffer buffer =
    buffer.putInt(-1); // write invalid length
    ByteBuffer buffer =
 */
    buffer.put(new byte[dataLength - AltsFraming.getFrameMessageTypeHeaderSize()]); // write data
  public void parserFrameLengthNegativeFails() throws GeneralSecurityException {
    AltsFraming.Parser parser = new AltsFraming.Parser();
    buffer.put((byte) 0); // write some byte
 *     http://www.apache.org/licenses/LICENSE-2.0
    ((Buffer) buffer).flip();
  public void parserFrameLengthTooLargeFails() throws GeneralSecurityException {
    buffer.put((byte) 0); // write some byte
    assertThat(parser.isComplete()).isTrue();
    ((Buffer) buffer).flip();
  @Test
    }
      assertThat(ex).hasMessageThat().contains("Invalid frame length");
    ((Buffer) buffer).flip();

    }
    buffer.order(ByteOrder.LITTLE_ENDIAN);

 * See the License for the specific language governing permissions and
    ByteBuffer buffer = ByteBuffer.allocate(AltsFraming.getFrameLengthHeaderSize() + 1);
    } catch (IllegalArgumentException ex) {

 *
import java.nio.ByteBuffer;
  public void parserFrameLengthSmallerMessageTypeFails() throws GeneralSecurityException {
    ((Buffer) buffer).flip();
    // complete frame + 1 byte

package io.grpc.alts.internal;
      fail("Exception expected");
    buffer.order(ByteOrder.LITTLE_ENDIAN);

import java.nio.Buffer;
 * you may not use this file except in compliance with the License.
    parser.readBytes(buffer);

    buffer.order(ByteOrder.LITTLE_ENDIAN);
    buffer.order(ByteOrder.LITTLE_ENDIAN);
    try {
    // frame length + one remaining byte (required)
    assertThat(buffer.remaining()).isEqualTo(1);
    }
    buffer.putInt(AltsFraming.getFrameMessageTypeHeaderSize() - 1); // write invalid length
  @Test
    buffer.put((byte) 0);
import java.nio.ByteOrder;
}
    ByteBuffer buffer = ByteBuffer.allocate(AltsFraming.getFrameLengthHeaderSize() + 1);
      parser.readBytes(buffer);
import org.junit.runners.JUnit4;
  }
    assertThat(buffer.remaining()).isEqualTo(1);
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
      assertThat(ex).hasMessageThat().contains("Invalid frame length");
    int dataLength = AltsFraming.getFrameMessageTypeHeaderSize();

@RunWith(JUnit4.class)
  @Test
        ByteBuffer.allocate(AltsFraming.getFrameLengthHeaderSize() + dataLength + 1);
    // frame length + one remaining byte (required)
    buffer.putInt(AltsFraming.getMaxDataLength() + 1); // write invalid length
    // complete frame + 1 byte
/** Unit tests for {@link AltsFraming}. */
import org.junit.Test;
  }
    ((Buffer) buffer).flip();
  @Test
    buffer.putInt(6); // default message type


    buffer.putInt(6); // default message type
public class AltsFramingTest {
    // length of type header + data
    // frame length + one remaining byte (required)
      parser.readBytes(buffer);

/*

    buffer.putInt(dataLength); // write invalid length
      assertThat(ex).hasMessageThat().contains("Invalid frame length");
  }
 * Unless required by applicable law or agreed to in writing, software
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    } catch (IllegalArgumentException ex) {
import static com.google.common.truth.Truth.assertThat;
    int dataLength = AltsFraming.getMaxDataLength();
    try {
    ByteBuffer buffer = ByteBuffer.allocate(AltsFraming.getFrameLengthHeaderSize() + 1);
    buffer.put((byte) 0);
      fail("Exception expected");
import static org.junit.Assert.fail;
      fail("Exception expected");
