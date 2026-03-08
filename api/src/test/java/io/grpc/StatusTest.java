    assertEquals("H%6", s);
  public void metadataDecode_surrogate() {

  }

    byte[] b = Status.MESSAGE_KEY.toBytes("my favorite character is " + ((char) 0xD801));
import static org.junit.Assert.assertSame;
import io.grpc.Status.Code;
        Status.CANCELLED.withDescription("This is a test").asRuntimeException().getMessage());
    assertEquals(Status.CANCELLED.hashCode(), System.identityHashCode(Status.CANCELLED));
 *

  private final Charset ascii = Charset.forName("US-ASCII");
    byte[] b = Status.MESSAGE_KEY.toBytes("my favorite character is " + ((char)0xDC37));
  }
    byte[] b = Status.MESSAGE_KEY.toBytes("my favorite character is 𐀁");
  public void metadataDecode_ascii() {
    String s = Status.MESSAGE_KEY.parseBytes(new byte[]{'H', 'e', 'l', 'l', 'o'});
  public void metadataDecode_badEncoding() {

  @Test
    String s = Status.MESSAGE_KEY.parseBytes(
  public void useObjectHashCode() {
    assertEquals("my favorite character is %F0%90%80%81", new String(b, ascii));
    assertSame(Status.CANCELLED, Status.CANCELLED.augmentDescription(null));
  @Test
  public void metadataEncode_unmatchedLowSurrogate() {
  public void metadataEncode_lowAscii() {
 * distributed under the License is distributed on an "AS IS" BASIS,

    byte[] b = Status.MESSAGE_KEY.toBytes("my favorite character is \u0000");
  @Test
    byte[] b = Status.MESSAGE_KEY.toBytes("my favorite character is %");
  public void sameCauseReturnsSelf() {


    assertEquals("my favorite character is %00", new String(b, ascii));
        new byte[]{'%', 'F', '0', '%', '9', '0', '%', '8', '0', '%', '8', '1'});
 * limitations under the License.
    assertEquals("my favorite character is %25", new String(b, ascii));
  }

  }
    assertSame(Status.CANCELLED, Status.CANCELLED.withDescription(null));
  }
    assertEquals("my favorite character is ?", new String(b, ascii));
  @Test
    String s = Status.MESSAGE_KEY.parseBytes(new byte[]{'H', '%', '6', '1', 'o'});
  public void metadataEncode_surrogatePair() {
 *

  @Test
import org.junit.Test;
    assertEquals("UNKNOWN", Status.UNKNOWN.asException().getMessage());
  @Test
  public void metadataEncode_percent() {
 * you may not use this file except in compliance with the License.
  public void verifyExceptionMessage() {
 * You may obtain a copy of the License at
@RunWith(JUnit4.class)

  @Test
  @Test

 *
 * See the License for the specific language governing permissions and
  public void metadataDecode_percentUnderflow() {
 * Copyright 2014 The gRPC Authors
  }

 * Licensed under the Apache License, Version 2.0 (the "License");
import org.junit.runner.RunWith;
 *     http://www.apache.org/licenses/LICENSE-2.0
 */

  }
  @Test
    assertEquals("my favorite character is %F4%8F%BF%BF", new String(b, ascii));
  @Test
    assertEquals("Hello", s);
  }
public class StatusTest {
import java.nio.charset.Charset;
/*

  @Test
        "my favorite character is " + ((char)0xDBFF) + ((char)0xDFFF));
  public void metadataEncode_unmatchedHighSurrogate() {
 * Unless required by applicable law or agreed to in writing, software
  @Test
}
  }

  @Test
import static org.junit.Assert.assertEquals;
  }
    assertEquals(Code.UNKNOWN, Status.fromCodeValue(17).getCode());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertEquals("Hao", s);
    assertEquals("%G0", s);
  }
    assertSame(Status.CANCELLED, Status.CANCELLED.withCause(null));
  public void impossibleCodeValue() {
    assertEquals(Code.UNKNOWN, Status.fromCodeValue(-1).getCode());
    byte[] b = Status.MESSAGE_KEY.toBytes(
  public void metadataEncode_maxSurrogatePair() {
  }
  }

import org.junit.runners.JUnit4;
    assertEquals("CANCELLED: This is a test",
    String s = Status.MESSAGE_KEY.parseBytes(new byte[]{'H', '%', '6'});
  }
  }
  }
    assertEquals("UNKNOWN", Status.UNKNOWN.asRuntimeException().getMessage());
  @Test
  public void metadataDecode_percent() {

    assertEquals("CANCELLED: This is a test",
    assertEquals("my favorite character is ?", new String(b, ascii));

        Status.CANCELLED.withDescription("This is a test").asException().getMessage());
  public void sameDescriptionReturnsSelf() {
    String s = Status.MESSAGE_KEY.parseBytes(new byte[]{'%', 'G', '0'});
/** Unit tests for {@link Status}. */
  @Test
  @Test
    assertEquals("𐀁", s);


package io.grpc;
