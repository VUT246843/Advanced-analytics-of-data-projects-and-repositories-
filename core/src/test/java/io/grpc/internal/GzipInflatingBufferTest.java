    try {
      gzipHeader = Arrays.copyOf(gzippedData, GZIP_HEADER_MIN_SIZE);
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(input, input.length - 1, 1));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));
  @Test

    assertFalse("gzipInflatingBuffer is stalled", gzipInflatingBuffer.isStalled());
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(input, 0, input.length - 1));
  private static final int FNAME = 8;
    } catch (ZipException expectedException) {
    int len = 1025;


        truncatedData.length, gzipInflatingBuffer.inflateBytes(b, 0, truncatedData.length));
    int bytesToWithhold = 1;
  @Test
          expectedException.getMessage().startsWith("Inflater data format exception:"));
    assertEquals(
    int bytesToWithhold = 10;
    gzipTrailer[GZIP_TRAILER_SIZE - 1] = (byte) ~gzipTrailer[GZIP_TRAILER_SIZE - 1];

    ByteArrayOutputStream newHeader = new ByteArrayOutputStream();
  @Test
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedData));
      fail("Expected DataFormatException");
      gzipInflatingBuffer.inflateBytes(b, 0, originalData.length);
    byte[] b = new byte[originalData.length];

    int len = 2 * originalData.length;
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));
    byte[] b = new byte[originalData.length];
  @Test
    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
    assertEquals(gzippedTruncatedData.length, gzipInflatingBuffer.getAndResetBytesConsumed());
      byte[] b = new byte[1];
    } catch (ZipException expectedException) {
    int len = 1025;
      byte[] b = new byte[1];
import org.junit.Test;
    int bytesRemaining = originalData.length - n;
  @Test

  public void hasPartialDataWithoutGzipTrailer() throws Exception {
    assertEquals(
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));
  private static final int GZIP_TRAILER_SIZE = 8;
    newHeader.write(fExtra);

    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
    byte[] b = new byte[originalData.length];
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));
    gzipTrailer[0] = (byte) ~gzipTrailer[0];
    try {
  }
import java.util.zip.DataFormatException;

      assertEquals("GzipInflatingBuffer is closed", expectedException.getMessage());
        truncatedData.length, gzipInflatingBuffer.inflateBytes(b, 0, truncatedData.length));
        gzipInflatingBuffer.getAndResetBytesConsumed());
    assertEquals(gzippedData.length, gzipInflatingBuffer.getAndResetBytesConsumed());
  public void headerFExtraFlagWithMissingExtraBytesFails() throws Exception {
    assertEquals(0, gzipInflatingBuffer.inflateBytes(b, 0, 1));
  public void headerFNameFlagWithMissingBytesFail() throws Exception {
  @Test
      fail("Expected DataFormatException");
  }
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));
    assertEquals(
    byte[] headerCrc16 = getHeaderCrc16Bytes(newHeader.toByteArray());

        gzippedData.length + fExtraLen.length, gzipInflatingBuffer.getAndResetBytesConsumed());
    }
    int len = 1025;
    gzipHeader[GZIP_HEADER_FLAG_INDEX] = (byte) (gzipHeader[GZIP_HEADER_FLAG_INDEX] | FCOMMENT);
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));

    addInTwoChunksAndVerifyIsStalled(headerCrc16);
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(zeroTerminatedBytes));
    assertTrue("gzipInflatingBuffer is not stalled", gzipInflatingBuffer.isStalled());
  @Test

  @Test
    byte[] zeroTerminatedBytes = new byte[len];
  @Test
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));

    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipTrailer));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(zeroTerminatedBytes));
    assertEquals(initialBytes, gzipInflatingBuffer.getAndResetBytesConsumed());
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));

  public void inflateBytesObeysOffsetAndLength() throws Exception {

    assertEquals(
    addInTwoChunksAndVerifyIsStalled(zeroTerminatedBytes);
              gzippedData, GZIP_HEADER_MIN_SIZE, gzippedData.length - GZIP_TRAILER_SIZE);
  }
  }
      byte[] b = new byte[originalData.length];
    for (int i = 0; i < len - 1; i++) {
  public void bytesConsumedForPartiallyInflatedBlock() throws Exception {
  }


      gzippingOutputStream.close();



  private static final int TRUNCATED_DATA_SIZE = 10;
import static org.junit.Assert.assertFalse;
      fail("Expected ZipException");
import java.io.ByteArrayOutputStream;
 *
    } catch (DataFormatException expectedException) {
    }
    byte[] b = new byte[originalData.length];
    byte[] b = new byte[originalData.length];
      assertTrue(
    gzipHeader[GZIP_HEADER_FLAG_INDEX] = (byte) (gzipHeader[GZIP_HEADER_FLAG_INDEX] | FEXTRA);
      truncatedGzippedOutputStream.close();
    } catch (DataFormatException expectedException) {
/*
    assertEquals(0, gzipInflatingBuffer.inflateBytes(b, 0, 1));
    byte[] fExtraLen = new byte[2];
      byte[] b = new byte[1];
  }
  @After
import com.google.common.io.ByteStreams;
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(fExtraLen));
  }
    assertTrue("partial data expected", gzipInflatingBuffer.hasPartialData());


    int len = 5;
          "wrong exception message",
    try {
import org.junit.Before;
    byte[] headerCrc16 = getHeaderCrc16Bytes(gzipHeader);
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedData));
    assertTrue("inflated data does not match", Arrays.equals(truncatedData, b));
  private static final int FHCRC = 2;
    byte[] b = new byte[originalData.length];
    assertTrue(
      byte[] b = new byte[originalData.length];
      zeroTerminatedBytes[i] = 1;

 * you may not use this file except in compliance with the License.

    assertTrue("inflated data does not match", Arrays.equals(originalData, b));


    }
    assertEquals(gzippedData.length + len, gzipInflatingBuffer.getAndResetBytesConsumed());
  }
  }
    byte[] headerCrc16 = getHeaderCrc16Bytes(gzipHeader);
  @Test
  }

    assertEquals(
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));
  }
  @Test
  @Test
    assertEquals(headerCrc16.length, gzipInflatingBuffer.getAndResetBytesConsumed());

    } catch (ZipException expectedException) {
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));
    byte[] fExtraLen = {(byte) len, (byte) (len >> 8)};
  public void wrongHeaderCompressionMethodShouldFail() throws Exception {
    byte[] fExtra = new byte[len];
      OutputStream gzippingOutputStream = new GZIPOutputStream(gzippedOutputStream);
 * distributed under the License is distributed on an "AS IS" BASIS,
    addInTwoChunksAndVerifyIsStalled(gzipTrailer);
        gzipInflatingBuffer.getAndResetDeflatedBytesConsumed());
    try {
        truncatedData.length, gzipInflatingBuffer.inflateBytes(b, 0, truncatedData.length));
    assertEquals(zeroTerminatedBytes.length, gzipInflatingBuffer.getAndResetBytesConsumed());
  public void wrongTrailerCrcShouldFail() throws Exception {

  private GzipInflatingBuffer gzipInflatingBuffer;
        gzipInflatingBuffer.inflateBytes(
  public void setUp() {

    int len = 1025;
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(fExtra));
        gzippedData.length + headerCrc16.length, gzipInflatingBuffer.getAndResetBytesConsumed());
    assertTrue("gzipInflatingBuffer is not stalled", gzipInflatingBuffer.isStalled());
    gzipHeader[GZIP_HEADER_FLAG_INDEX] =

    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));
  private byte[] deflatedBytes;
    assertEquals(
      byte[] b = new byte[originalData.length];
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));
    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
    crc.update(headerBytes);
        truncatedData.length, gzipInflatingBuffer.inflateBytes(b, 0, truncatedData.length));
      gzippedOutputStream.close();
      gzippedTruncatedData = truncatedGzippedOutputStream.toByteArray();
  public void wrongHeaderMagicShouldFail() throws Exception {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      assertTrue(
        Arrays.equals(originalData, Arrays.copyOf(b, originalData.length)));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));
    newHeader.write(headerCrc16);
  public void splitGzipStreamWorks() throws Exception {
    }
    assertTrue("gzipInflatingBuffer is not stalled", gzipInflatingBuffer.isStalled());
        Arrays.equals(
    try {
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));
    assertEquals(bytesRemaining, gzipInflatingBuffer.inflateBytes(b, n, bytesRemaining));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));
  public void getAndResetCompressedBytesConsumedReportsHeaderFlagBytes() throws Exception {
  @Test
    }

      byte[] b = new byte[originalData.length];
public class GzipInflatingBufferTest {
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedData));
 * Copyright 2017 The gRPC Authors
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipTrailer));
    ByteArrayOutputStream newHeader = new ByteArrayOutputStream();
    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
    newHeader.write(zeroTerminatedBytes); // FCOMMENT
    } catch (Exception e) {
    assertEquals(
      ByteArrayOutputStream truncatedGzippedOutputStream = new ByteArrayOutputStream();
  public void headerFExtraFlagWithMissingExtraLenFails() throws Exception {


        "inflated data does not match",

              gzippedData, gzippedData.length - GZIP_TRAILER_SIZE, gzippedData.length);
    byte[] b = new byte[truncatedData.length];


  private byte[] gzippedTruncatedData;
    for (int i = 0; i < len - 1; i++) {
    assertTrue("gzipInflatingBuffer is not stalled", gzipInflatingBuffer.isStalled());
  public void headerFExtraFlagWithZeroLenWorks() throws Exception {
    } catch (IllegalStateException expectedException) {
      assertEquals("Corrupt GZIP header", expectedException.getMessage());
    assertEquals(gzippedData.length, gzipInflatingBuffer.getAndResetBytesConsumed());
  @Test
          Arrays.copyOfRange(
  @Test
    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));
      gzipInflatingBuffer.inflateBytes(b, 0, originalData.length);
  }


    assertFalse("gzipInflatingBuffer is stalled", gzipInflatingBuffer.isStalled());
  }

    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipTrailer));
    assertTrue("inflated data does not match", Arrays.equals(originalData, b));

    }
    byte[] headerCrc16 = getHeaderCrc16Bytes(newHeader.toByteArray());

    assertFalse("gzipInflatingBuffer is stalled", gzipInflatingBuffer.isStalled());


import static org.junit.Assert.assertEquals;
  public void hasPartialData() throws Exception {

    byte[] fExtra = new byte[len];
      assertEquals("Corrupt GZIP trailer", expectedException.getMessage());
      assertEquals("Corrupt GZIP trailer", expectedException.getMessage());
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));

    byte[] b = new byte[originalData.length];
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));
    byte[] b = new byte[1];
    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
    }


    addInTwoChunksAndVerifyIsStalled(zeroTerminatedBytes);
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(new byte[1]));
  public void invalidDeflateBlockShouldFail() throws Exception {
    assertFalse("no partial data expected", gzipInflatingBuffer.hasPartialData());
    assertEquals(gzipTrailer.length, gzipInflatingBuffer.getAndResetBytesConsumed());

    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));
import java.util.zip.GZIPOutputStream;
    assertEquals(0, gzipInflatingBuffer.inflateBytes(b, 0, 1));
import java.io.OutputStream;
    assertEquals(gzippedData.length + len, gzipInflatingBuffer.getAndResetBytesConsumed());
    byte[] headerCrc16 = {(byte) crc.getValue(), (byte) (crc.getValue() >> 8)};

    } catch (DataFormatException expectedException) {
 * See the License for the specific language governing permissions and
  @Test
  @Test
    int n = gzipInflatingBuffer.inflateBytes(b, 0, originalData.length);
          "wrong exception message",
    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
  }
    byte[] b = new byte[originalData.length];
    gzipHeader[GZIP_HEADER_FLAG_INDEX] = (byte) (gzipHeader[GZIP_HEADER_FLAG_INDEX] | FTEXT);
        Arrays.equals(
  @Test
  public void headerInvalidFhcrcFlagFails() throws Exception {
        bytesToWithhold,
    }
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));
    assertEquals(0, gzipInflatingBuffer.inflateBytes(b, 0, 1));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));
        truncatedData.length, gzipInflatingBuffer.inflateBytes(b, 0, truncatedData.length));
    try {
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedTruncatedData));
    byte[] fExtra = new byte[len];
    }
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));

    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(new byte[10]));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipTrailer));
    assertTrue("partial data expected", gzipInflatingBuffer.hasPartialData());

  private byte[] getHeaderCrc16Bytes(byte[] headerBytes) {
    byte[] fExtraLen = {(byte) len, (byte) (len >> 8)};
    }

  @Before

    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(fExtraLen));
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));
  public void getAndResetDeflatedBytesConsumedExcludesGzipMetadata() throws Exception {
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));
    byte[] b = new byte[originalData.length];
    newHeader.write(fExtra);
    gzipHeader[1] = (byte) ~(GZIP_MAGIC >> 8);
    byte[] b = new byte[truncatedData.length];
      gzipInflatingBuffer.inflateBytes(b, 0, 1);
    gzipHeader[GZIP_HEADER_FLAG_INDEX] =
  @Test
      fail("Expected ZipException");
  @Test
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(headerCrc16));
    try {
 *

    assertEquals(gzipHeader.length, gzipInflatingBuffer.getAndResetBytesConsumed());
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedData));
    for (int i = 0; i < len - 1; i++) {
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));
  @Test
  }

    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));

    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipTrailer));
      assertEquals("Unsupported compression method", expectedException.getMessage());
    assertEquals(

      byte[] b = new byte[originalData.length];
          "wrong exception message",
      truncatedData = Arrays.copyOf(originalData, TRUNCATED_DATA_SIZE);
  }
  }
      deflatedBytes =
    for (int i = 0; i < len - 1; i++) {
    byte[] b = new byte[len];
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));
    addInTwoChunksAndVerifyIsStalled(gzipHeader);
    gzipInflatingBuffer.addGzippedBytes(
    assertTrue("partial data expected", gzipInflatingBuffer.hasPartialData());

    }
  public void closeStopsDecompression() throws Exception {
        gzippedTruncatedData.length - bytesToWithhold - GZIP_TRAILER_SIZE,
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedData));
    assertEquals(gzippedTruncatedData.length, gzipInflatingBuffer.getAndResetBytesConsumed());
  private static final int FCOMMENT = 16;
    assertEquals(0, gzipInflatingBuffer.inflateBytes(b, 0, 1));
  public void isStalledReturnsFalseBetweenSmallStreams() throws Exception {
    assertEquals(fExtraLen.length, gzipInflatingBuffer.getAndResetBytesConsumed());
        gzippedData.length + fExtraLen.length + fExtra.length,
    assertEquals(gzippedData.length, gzipInflatingBuffer.getAndResetBytesConsumed());


  private static final int FEXTRA = 4;
    newHeader.write(gzipHeader);
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipTrailer));
    assertFalse("no partial data expected", gzipInflatingBuffer.hasPartialData());
    byte[] b = new byte[offset + length + offset];
        gzippedData.length - GZIP_HEADER_MIN_SIZE - GZIP_TRAILER_SIZE,
    byte[] fExtraLen = {(byte) len, (byte) (len >> 8)};
      smallerGzipCompressingStream.close();
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(zeroTerminatedBytes));
  }
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(new byte[1]));
    newHeader.write(zeroTerminatedBytes); // FNAME
      assertTrue(

    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedTruncatedData));
import org.junit.runner.RunWith;
  }
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedTruncatedData));
  }
    newHeader.write(fExtraLen);
    assertEquals(
      assertEquals("Not in GZIP format", expectedException.getMessage());

    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));
        (byte) (gzipHeader[GZIP_HEADER_FLAG_INDEX] | FTEXT | FHCRC | FEXTRA | FNAME | FCOMMENT);

    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));
      zeroTerminatedBytes[i] = 1;
  }
            new byte[offset], Arrays.copyOfRange(b, offset + length, offset + length + offset)));
      fail("Expected DataFormatException");
          "wrong exception message",
    } catch (ZipException expectedException) {
import java.util.zip.CRC32;
    gzipInflatingBuffer.close();
        (byte) (gzipHeader[GZIP_HEADER_FLAG_INDEX] | FTEXT | FHCRC | FEXTRA | FNAME | FCOMMENT);
    byte[] fExtraLen = {(byte) len, (byte) (len >> 8)};
      assertTrue(
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));
    assertTrue("gzipInflatingBuffer is not stalled", gzipInflatingBuffer.isStalled());
            Arrays.copyOfRange(originalData, 0, length),
  public void wrongTrailerISizeShouldFail() throws Exception {
  public void headerFNameFlagWorks() throws Exception {
  }
            Arrays.copyOfRange(b, offset, offset + length)));
import static org.junit.Assert.assertTrue;
    assertTrue("gzipInflatingBuffer is not stalled", gzipInflatingBuffer.isStalled());


    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedData));
    byte[] b = new byte[originalData.length];
    gzipHeader[GZIP_HEADER_FLAG_INDEX] = (byte) (gzipHeader[GZIP_HEADER_FLAG_INDEX] | FHCRC);
    newHeader.write(gzipHeader);
  public void headerFhcrcFlagWorks() throws Exception {
          expectedException.getMessage().startsWith("Inflater data format exception:"));
  }
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipTrailer));
      fail("Expected DataFormatException");
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipTrailer));
    gzipInflatingBuffer.inflateBytes(b, 0, 1);
    assertEquals(
    assertEquals(length, gzipInflatingBuffer.inflateBytes(b, offset, length));
    try {
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));

    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
/** Unit tests for {@link GzipInflatingBuffer}. */
        truncatedData.length - bytesToWithhold,
    assertEquals(
  private static final int GZIP_HEADER_FLAG_INDEX = 3;
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));

    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipTrailer));
  @Test
    byte[] headerCrc16 = getHeaderCrc16Bytes(newHeader.toByteArray());
 *     http://www.apache.org/licenses/LICENSE-2.0
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedData));
      gzipInflatingBuffer.inflateBytes(b, 0, originalData.length);
    } catch (DataFormatException expectedException) {
      gzipInflatingBuffer.inflateBytes(b, 0, originalData.length);
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(fExtraLen));
      zeroTerminatedBytes[i] = 1;
    assertEquals(gzippedData.length, gzipInflatingBuffer.getAndResetBytesConsumed());
    assertTrue("gzipInflatingBuffer is not stalled", gzipInflatingBuffer.isStalled());

 */
  }

      gzippedData = gzippedOutputStream.toByteArray();
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipTrailer));
    newHeader.write(gzipHeader);
@RunWith(JUnit4.class)
          expectedException.getMessage().startsWith("Inflater data format exception:"));
  }

      throw new RuntimeException("Failed to set up compressed data", e);
    byte[] zeroTerminatedBytes = new byte[len];
  public void isStalledReturnsFalseBetweenStreams() throws Exception {
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedData));

package io.grpc.internal;
  @Test
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedData));

    assertFalse("no partial data expected", gzipInflatingBuffer.hasPartialData());
    } catch (DataFormatException expectedException) {

    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));
    try {
  private byte[] gzippedData;
      gzippingOutputStream.write(originalData);
        gzipInflatingBuffer.getAndResetBytesConsumed());
  public void isStalledReturnsTrueWithPartialNextHeaderAvailable() throws Exception {
    assertTrue("inflated data does not match", Arrays.equals(originalData, b));

    addInTwoChunksAndVerifyIsStalled(fExtraLen);
    }

    gzipHeader[GZIP_HEADER_FLAG_INDEX] = (byte) (gzipHeader[GZIP_HEADER_FLAG_INDEX] | FHCRC);
          Arrays.copyOfRange(
    newHeader.write(fExtra);

      gzipInflatingBuffer.inflateBytes(b, 0, originalData.length);
    }
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));

    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
    assertEquals(0, gzipInflatingBuffer.inflateBytes(b, 0, 1));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(headerCrc16));
    }
      fail("Expected ZipException");
  }
  }
      zeroTerminatedBytes[i] = 1;

      zeroTerminatedBytes[i] = 1;
    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
  private static final int FTEXT = 1;
    byte[] b = new byte[originalData.length];
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(zeroTerminatedBytes));
  @Test

    byte[] b = new byte[originalData.length];
    newHeader.write(zeroTerminatedBytes); // FCOMMENT


  private void addInTwoChunksAndVerifyIsStalled(byte[] input) throws Exception {
  @Test
    newHeader.write(fExtraLen);

  @Test
    byte[] b = new byte[1];
    int len = 1025;
      gzipInflatingBuffer.inflateBytes(b, 0, originalData.length);
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedTruncatedData));
  private byte[] originalData;
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));
    try {
    assertTrue("gzipInflatingBuffer is not stalled", gzipInflatingBuffer.isStalled());
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(newHeader.toByteArray()));
    byte[] fExtra = new byte[len];
import static org.junit.Assert.fail;
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(fExtra));
    byte[] zeroTerminatedBytes = new byte[len];
        ReadableBuffers.wrap(gzippedData, initialBytes, gzippedData.length - initialBytes));



  private byte[] gzipTrailer;
  @Test
  @Test
  private static final String UNCOMPRESSABLE_FILE = "/io/grpc/internal/uncompressable.bin";


    byte[] zeroTerminatedBytes = new byte[len];

    }
import java.util.zip.ZipException;
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(headerCrc16));
  @Test
    assertEquals(fExtra.length, gzipInflatingBuffer.getAndResetBytesConsumed());
      fail("Expected IllegalStateException");

      gzipTrailer =
    gzipHeader[GZIP_HEADER_FLAG_INDEX] = (byte) (gzipHeader[GZIP_HEADER_FLAG_INDEX] | FEXTRA);
    byte[] b = new byte[truncatedData.length];
 * Unless required by applicable law or agreed to in writing, software
    byte[] b = new byte[originalData.length];

  }
  private byte[] gzipHeader;
    assertEquals(0, gzipInflatingBuffer.inflateBytes(b, 0, 1));
    assertEquals(0, gzipInflatingBuffer.inflateBytes(b, 0, 1));
      fail("Expected ZipException");
    assertEquals(
    gzipHeader[GZIP_HEADER_FLAG_INDEX] = (byte) (gzipHeader[GZIP_HEADER_FLAG_INDEX] | FEXTRA);
    byte[] b = new byte[originalData.length];
  @Test
  @Test
  }
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));
    for (int i = 0; i < len - 1; i++) {
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedTruncatedData));
      byte[] b = new byte[originalData.length];
    gzipHeader[GZIP_HEADER_FLAG_INDEX] = (byte) (gzipHeader[GZIP_HEADER_FLAG_INDEX] | FCOMMENT);
            b, truncatedData.length - bytesToWithhold, bytesToWithhold));
        (byte) (gzipHeader[GZIP_HEADER_FLAG_INDEX] | FTEXT | FHCRC | FEXTRA | FNAME | FCOMMENT);
      byte[] b = new byte[originalData.length];
      assertTrue(
  }
    assertEquals(0, gzipInflatingBuffer.inflateBytes(b, 0, 1));
      gzipInflatingBuffer.inflateBytes(b, 0, 1);
      originalData = ByteStreams.toByteArray(getClass().getResourceAsStream(UNCOMPRESSABLE_FILE));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));

    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));
    assertEquals(zeroTerminatedBytes.length, gzipInflatingBuffer.getAndResetBytesConsumed());
    gzipInflatingBuffer.close();
    assertTrue("inflated data does not match", Arrays.equals(truncatedData, b));

  public void allHeaderFlagsWork() throws Exception {
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));
  public void tearDown() {
    gzipInflatingBuffer.inflateBytes(b, 0, originalData.length);
    return headerCrc16;
  public void requestingTooManyBytesStillReturnsEndOfBlock() throws Exception {
    byte[] zeroTerminatedBytes = new byte[len];

    try {
  }
      ByteArrayOutputStream gzippedOutputStream = new ByteArrayOutputStream();
          new GZIPOutputStream(truncatedGzippedOutputStream);
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(fExtraLen));

  public void inflatingCompleteGzipStreamConsumesTrailer() throws Exception {


    byte[] b = new byte[originalData.length];
    gzipHeader[GZIP_HEADER_FLAG_INDEX] = (byte) (gzipHeader[GZIP_HEADER_FLAG_INDEX] | FEXTRA);
  public void concatenatedStreamsWorks() throws Exception {

    CRC32 crc = new CRC32();
}
      gzipInflatingBuffer.inflateBytes(b, 0, 1);

    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipTrailer));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipTrailer));
  @Test

  public void gzipInflateWorks() throws Exception {
    assertTrue(
  public void headerFCommentFlagWithMissingBytesFail() throws Exception {
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(deflatedBytes));
    assertTrue(gzipInflatingBuffer.isStalled());
        gzipInflatingBuffer.inflateBytes(b, 0, truncatedData.length - bytesToWithhold));
    assertTrue("inflated data does not match", Arrays.equals(truncatedData, b));
    }
    newHeader.write(fExtraLen);
      gzipInflatingBuffer.inflateBytes(b, 0, originalData.length);

    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedData));
    } catch (ZipException expectedException) {
    int offset = 10;
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedData));
    assertEquals(gzippedData.length, gzipInflatingBuffer.getAndResetBytesConsumed());
    assertEquals(deflatedBytes.length, gzipInflatingBuffer.getAndResetBytesConsumed());
  }
      fail("Expected DataFormatException");
    newHeader.write(zeroTerminatedBytes); // FNAME
    addInTwoChunksAndVerifyIsStalled(fExtra);
    int length = 100;
  public void isStalledWorksWithAllHeaderFlags() throws Exception {
    headerCrc16[0] = (byte) ~headerCrc16[0];
          expectedException.getMessage().startsWith("Inflater data format exception:"));
    assertEquals(
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));
    assertTrue("inflated data does not match", Arrays.equals(originalData, b));

        "inflated data does not match",
    assertTrue(
      OutputStream smallerGzipCompressingStream =
    assertEquals(0, gzipInflatingBuffer.inflateBytes(b, 0, 1));
  private static final int GZIP_HEADER_MIN_SIZE = 10;
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));
    int initialBytes = 100;
  public static final int GZIP_MAGIC = 0x8b1f;
      smallerGzipCompressingStream.write(truncatedData);

    byte[] b = new byte[originalData.length];
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedData));
  public void headerFExtraFlagWorks() throws Exception {
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipHeader));
 * Licensed under the Apache License, Version 2.0 (the "License");
        "bytes written beyond length",
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, len));
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));
    gzipInflatingBuffer = new GzipInflatingBuffer();
          expectedException.getMessage().startsWith("Inflater data format exception:"));

  public void headerFCommentFlagWorks() throws Exception {
    byte[] b = new byte[originalData.length];
          "wrong exception message",

    }
    assertEquals(0, gzipInflatingBuffer.getAndResetBytesConsumed());


  private byte[] truncatedData;
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));



      fail("Expected ZipException");
    int len = 1025;
  @Test
      gzipInflatingBuffer.inflateBytes(b, 0, 1);
    byte[] b = new byte[originalData.length];
    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipTrailer));
    gzipInflatingBuffer.inflateBytes(b, 0, originalData.length - bytesToWithhold);

    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzipTrailer));

  }
 *
    gzipHeader[GZIP_HEADER_FLAG_INDEX] = (byte) (gzipHeader[GZIP_HEADER_FLAG_INDEX] | FNAME);
    assertFalse("gzipInflatingBuffer is stalled", gzipInflatingBuffer.isStalled());
  }
    assertTrue("inflated data does not match", Arrays.equals(truncatedData, b));
    assertEquals(originalData.length, gzipInflatingBuffer.inflateBytes(b, 0, originalData.length));
    gzipInflatingBuffer.inflateBytes(b, originalData.length - bytesToWithhold, bytesToWithhold);
import java.util.Arrays;
        bytesToWithhold + GZIP_TRAILER_SIZE, gzipInflatingBuffer.getAndResetBytesConsumed());
    newHeader.write(zeroTerminatedBytes); // FCOMMENT
    newHeader.write(zeroTerminatedBytes); // FNAME
    try {
  }
import org.junit.After;
    byte[] fExtraLen = {(byte) len, (byte) (len >> 8)};
  public void isStalledReturnsTrueAtEndOfStream() throws Exception {
    // Use small streams to make sure that they all fit in the inflater buffer
  @Test
  }
        Arrays.equals(new byte[offset], Arrays.copyOfRange(b, 0, offset)));

    gzipHeader[GZIP_HEADER_FLAG_INDEX] = (byte) (gzipHeader[GZIP_HEADER_FLAG_INDEX] | FNAME);

import org.junit.runners.JUnit4;
    assertEquals(gzippedData.length - initialBytes, gzipInflatingBuffer.getAndResetBytesConsumed());
    gzipHeader[2] = 7; // Should be 8
  }
  }
        "bytes written before offset",
 * You may obtain a copy of the License at
    assertFalse("gzipInflatingBuffer is stalled", gzipInflatingBuffer.isStalled());


 * limitations under the License.

    ByteArrayOutputStream newHeader = new ByteArrayOutputStream();
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedTruncatedData));
    gzipHeader[GZIP_HEADER_FLAG_INDEX] =
  public void headerFTextFlagIsIgnored() throws Exception {


    assertTrue("inflated data does not match", Arrays.equals(originalData, b));
    assertTrue(
    gzipInflatingBuffer.addGzippedBytes(ReadableBuffers.wrap(gzippedData, 0, initialBytes));
    assertTrue("inflated bytes expected", n > 0);
