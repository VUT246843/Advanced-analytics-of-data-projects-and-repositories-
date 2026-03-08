
    checkState(inflater != null, "inflater is null");
      state = State.HEADER_CRC;
  /** Tracks deflated bytes (excluding gzip metadata) consumed by the inflater. */
    private long readUnsignedInt() {
    if (!gzipMetadataReader.readBytesUntilZero()) {
  private final byte[] inflaterInput = new byte[INFLATE_BUFFER_SIZE];
            // INFLATER_NEEDS_INPUT
          if (state == State.TRAILER) {
      int inflaterTotalIn = inflater.getTotalIn();
  /**
    inflaterInputStart = 0;
      } else if (inflater.needsInput()) {
   * @param offset the starting offset in the destination array.
     * caching the current CRC value when necessary before invoking this method.
      closed = true;

    if ((gzipHeaderFlag & HEADER_NAME_FLAG) != HEADER_NAME_FLAG) {
            || (state == State.HEADER && gzipMetadataReader.readableBytes() < GZIP_HEADER_MIN_SIZE);
   * method, then resets the count to zero.
      throw new ZipException("Unsupported compression method");
        state = State.INFLATER_NEEDS_INPUT;
      return false;

      // We don't have enough bytes to begin inflating a concatenated gzip stream, drop context
   * Adds more gzipped data, which will be consumed only when needed to fulfill requests made via
        case HEADER_EXTRA:
 * See the License for the specific language governing permissions and
     * <p>It is the responsibility of the caller to verify and reset the CRC as needed, as well as
  /**
    HEADER_COMMENT,
        b = gzippedData.readUnsignedByte();
        case INFLATING:
  private static final int UNSIGNED_SHORT_SIZE = 2;
          break;
          break;
  private boolean isStalled = true;
      int b;
  int getAndResetBytesConsumed() {
        && gzipMetadataReader.readableBytes() <= GZIP_HEADER_MIN_SIZE + GZIP_TRAILER_SIZE) {
      return b;
 *

      bytesConsumed += 1;
    /** Reads unsigned short in Little-Endian byte order. */
  private boolean fill() {
        bytesToSkip -= bytesToGetFromInflaterInput;
    if (gzipMetadataReader.readableBytes() < headerExtraToRead) {
    } else {
     *
 * Processes gzip streams, delegating to {@link Inflater} to perform on-demand inflation of the


    private void skipBytes(int length) {
  private boolean processHeaderName() {
  }
      int n = inflater.inflate(b, off, len);
  private long expectedGzipTrailerIsize;
        case HEADER_CRC:
      inflater = null;
 * streams. Unlike {@link java.util.zip.GZIPInputStream}, this allows for incremental processing of

        state = State.TRAILER;
   * has not consumed all of its input, or all data has been consumed but we are at not at the
          madeProgress = processHeaderName();
          madeProgress = processHeaderComment();

    return savedDeflatedBytesConsumed;
   * the inflater on an earlier call consumed the bytes necessary to produce output).
          throw new AssertionError("Invalid state: " + state);
  private int inflaterInputEnd;
        case INITIALIZE_INFLATER:

   * #inflateBytes} calls.
          madeProgress = processHeader();
/**
  boolean hasPartialData() {
  private static final int HEADER_CRC_FLAG = 2;
import static com.google.common.base.Preconditions.checkState;

   * This buffer holds all input gzipped data, consisting of blocks of deflated data and the
   * #getAndResetBytesConsumed()}. This method may consume gzipped bytes without writing any data to
  }
          return true;
 * gzip streams, allowing data to be inflated as it arrives over the wire.
      }

  }
    inflater.setInput(inflaterInput, inflaterInputStart, bytesToAdd);

        // Save bytes written to check against the trailer ISIZE
      state = State.HEADER_NAME;
          total += toRead;
    state = State.HEADER_COMMENT;
      state = State.HEADER_COMMENT;
  }
 * Unless required by applicable law or agreed to in writing, software
    }
   * Returns true when there is gzippedData that has not been input to the inflater or the inflater
   * calls to {@link #inflateBytes} to make progress.
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
   */
      gzippedData.close();
        case HEADER_COMMENT:
    int bytesRead = 0;
  private final GzipMetadataReader gzipMetadataReader = new GzipMetadataReader();
    return true;
    return isStalled;
import java.util.zip.DataFormatException;
          madeProgress = processHeaderExtra();
          break;
 * concatenated stream available to inflate.
      int bytesRemainingInInflaterInput = inflaterInputEnd - inflaterInputStart;
          gzippedData.readBytes(buf, 0, toRead);
    }
    }
    inflaterInputEnd = bytesToAdd;

    int bytesRemainingInInflaterInput = inflaterInputEnd - inflaterInputStart;
    }
      if (bytesToSkip > 0) {
    }

    TRAILER
    gzipMetadataReader.skipBytes(6 /* remaining header bytes */);


  private int inflaterInputStart;
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
        }
          } else {
    } else {
 * deflated blocks. Like {@link java.util.zip.GZIPInputStream}, this handles concatenated gzip
          break;
    }
    }
    if (gzipMetadataReader.readableBytes() < UNSIGNED_SHORT_SIZE) {
        int total = 0;
      throw new ZipException("Corrupt GZIP header");
    return true;
      return true;
 *
}
    crc.reset();
    }
    gzipMetadataReader.skipBytes(headerExtraToRead);
     */
    }
      switch (state) {
    }
   * Attempts to inflate {@code length} bytes of data into {@code b}.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          madeProgress = initializeInflater();
        while (total < bytesToSkip) {
      return false;

   * {@code b}, and may also write data to {@code b} without consuming additional gzipped bytes (if
import java.util.zip.CRC32;
     * Returns the next unsigned byte, adding it the CRC and incrementing {@code bytesConsumed}.
    gzipHeaderFlag = gzipMetadataReader.readUnsignedByte();

        case INFLATER_NEEDS_INPUT:
        case HEADER:
    int missingBytes;
        }
          }
   */
  }
      inflater.reset();


      bytesConsumed += length;
    state = State.HEADER_CRC;
    }
      inflaterInputStart += bytesConsumedDelta;
      throw new DataFormatException("Inflater data format exception: " + e.getMessage());
            // Continue in INFLATING until we have the required bytes or we transition to
package io.grpc.internal;
  private static final int HEADER_COMMENT_FLAG = 16;

    boolean madeProgress = true;
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.util.zip.ZipException;
    if (!gzipMetadataReader.readBytesUntilZero()) {
@NotThreadSafe
        byte[] buf = new byte[512];
     * Skips {@code length} bytes, adding them to the CRC and adding {@code length} to {@code
        || expectedGzipTrailerIsize != gzipMetadataReader.readUnsignedInt()) {

  }
    if (desiredCrc16 != gzipMetadataReader.readUnsignedShort()) {
  private boolean processHeaderCrc() throws ZipException {
      throw new ZipException("Corrupt GZIP trailer");
      }
      return true;
  private boolean closed = false;
  /**
      } else {
      deflatedBytesConsumed += bytesConsumedDelta;
          break;
  private boolean processTrailer() throws ZipException {
    if ((gzipHeaderFlag & HEADER_COMMENT_FLAG) != HEADER_COMMENT_FLAG) {
    }
      if (inflater.finished()) {
   * Tracks gzipped bytes (including gzip metadata and deflated blocks) consumed during {@link
    bytesConsumed = 0;
    isStalled = false;
     *
 * You may obtain a copy of the License at
        inflater = null;
    state = State.HEADER_EXTRA_LEN;
    }
      long s = readUnsignedShort();
    return true;
import java.util.zip.Inflater;
    }
      state = State.INFLATER_NEEDS_INPUT;
     * bytesConsumed}.
        expectedGzipTrailerIsize = (inflater.getBytesWritten() & 0xffffffffL);
        int bytesToGetFromInflaterInput = Math.min(bytesRemainingInInflaterInput, bytesToSkip);
  }
    return true;
  private static final int GZIP_TRAILER_SIZE = 8;
   * CRC and the count of gzipped bytes consumed.
   */
  private boolean processHeaderExtra() {
    checkState(inflaterInputStart == inflaterInputEnd, "inflaterInput has unconsumed bytes");
  private static final int INFLATE_BUFFER_SIZE = 512;
   *
  private final CompositeReadableBuffer gzippedData = new CompositeReadableBuffer();
    }
    }
          break;
    if (inflater == null) {
    if (gzipMetadataReader.readUnsignedByte() != 8) {
  /**
  private boolean processHeader() throws ZipException {
  /* Number of inflated bytes per gzip stream, used to validate the gzip trailer. */

      crc.update(b, off, n);
    while (madeProgress && (missingBytes = length - bytesRead) > 0) {
    // If we finished a gzip block, check if we have enough bytes to read another header
   * @param length the number of bytes to be copied.
    crc.reset();
  int getAndResetDeflatedBytesConsumed() {
  /**
    /**
        case HEADER_NAME:
  public void close() {
      return false;
    if (bytesRemainingInInflaterInput > 0) {
   * boundary between gzip streams.
    checkState(!closed, "GzipInflatingBuffer is closed");
 * limitations under the License.
          break;
  }
    if (crc.getValue() != gzipMetadataReader.readUnsignedInt()
    private int readableBytes() {
class GzipInflatingBuffer implements Closeable {
   *
    return gzipMetadataReader.readableBytes() != 0 || state != State.HEADER;
   * <p>Any gzipped bytes consumed by this method will be added to the counter returned by {@link
  private State state = State.HEADER;
   * surrounding gzip headers and trailers. All access to the Gzip headers and trailers must be made
  }

  }
   */

            // Eagerly process trailer, if available, to validate CRC.
    deflatedBytesConsumed = 0;
      return false;
 *
 *
    checkState(inflater != null, "inflater is null");

    HEADER_NAME,
          madeProgress = fill();
        inflater.end();
  private static final int GZIP_MAGIC = 0x8b1f;
  }
      return true;
  private int inflate(byte[] b, int off, int len) throws DataFormatException, ZipException {

    return true;
      int bytesConsumedDelta = inflater.getTotalIn() - inflaterTotalIn;
      return n;
    checkState(!closed, "GzipInflatingBuffer is closed");
        !madeProgress
  private int headerExtraToRead;



    if (gzipMetadataReader.readUnsignedShort() != GZIP_MAGIC) {
      return false;
      inflater.end();
    }
  private enum State {
    if ((gzipHeaderFlag & HEADER_EXTRA_FLAG) != HEADER_EXTRA_FLAG) {
     */
      state = State.INITIALIZE_INFLATER;
          crc.update(buf, 0, toRead);
     * <p>It is the responsibility of the caller to verify and reset the CRC as needed, as well as
      return false;
  private int deflatedBytesConsumed = 0;
  boolean isStalled() {

      return false;

      bytesConsumed += bytesConsumedDelta;
   * the count to zero.
      }
  private static final int HEADER_EXTRA_FLAG = 4;
  private static final int GZIP_HEADER_MIN_SIZE = 10;

   * Returns true when more bytes must be added via {@link #addGzippedBytes} to enable additional
     * caching the current CRC value when necessary before invoking this method.
    /**
    try {
    if (gzipMetadataReader.readableBytes() < GZIP_TRAILER_SIZE) {
  private boolean processHeaderComment() {
  private final CRC32 crc = new CRC32();
        if (readUnsignedByte() == 0) {
      inflater.setInput(inflaterInput, inflaterInputStart, bytesRemainingInInflaterInput);

        case TRAILER:
        crc.update(inflaterInput, inflaterInputStart, bytesToGetFromInflaterInput);
    checkState(!closed, "GzipInflatingBuffer is closed");
    if (gzipMetadataReader.readableBytes() < GZIP_HEADER_MIN_SIZE) {
    }
      while (readableBytes() > 0) {
          break;
      return (inflaterInputEnd - inflaterInputStart) + gzippedData.readableBytes();
    }

      return false;
    return bytesRead;
          madeProgress = processHeaderCrc();
  }
        case HEADER_EXTRA_LEN:
    headerExtraToRead = gzipMetadataReader.readUnsignedShort();
      return readUnsignedByte() | (readUnsignedByte() << 8);
    gzippedData.addBuffer(buffer);
    int desiredCrc16 = (int) crc.getValue() & 0xffff;
    HEADER_CRC,
    }
      return false;
    INITIALIZE_INFLATER,
      // Wrap the exception so tests can check for a specific prefix
/*
    private boolean readBytesUntilZero() {


   * Reads gzip header and trailer bytes from the inflater's buffer (if bytes beyond the inflate
          bytesRead += inflate(b, offset + bytesRead, missingBytes);
    }
      }
 */
    if ((gzipHeaderFlag & HEADER_CRC_FLAG) != HEADER_CRC_FLAG) {
    /** Reads unsigned integer in Little-Endian byte order. */
    private int readUnsignedShort() {
   */

          break;
   */
      }
    }
  }
        default:
    if (inflater != null
    state = State.HEADER_EXTRA;
        b = inflaterInput[inflaterInputStart] & 0xFF;
   * via {@link GzipMetadataReader}.

          madeProgress = processTrailer();
  void addGzippedBytes(ReadableBuffer buffer) {
  }
    if (!closed) {

    }
    int savedDeflatedBytesConsumed = deflatedBytesConsumed;
        inflaterInputStart += bytesToGetFromInflaterInput;
 */
    if (bytesToAdd == 0) {

      throw new ZipException("Not in GZIP format");
    }
   * {@link #inflateBytes}.
      crc.update(b);
    int bytesToAdd = Math.min(gzippedData.readableBytes(), INFLATE_BUFFER_SIZE);
  private class GzipMetadataReader {


  @Override

      return ((long) readUnsignedShort() << 16) | s;
          break;
 * <p>This also frees the inflate context when the end of a gzip stream is reached without another
  }
      if (bytesRemainingInInflaterInput > 0) {
    return true;
 * you may not use this file except in compliance with the License.
    } catch (DataFormatException e) {
            madeProgress = processTrailer();
   * @throws IndexOutOfBoundsException if {@code b} is too small to hold the requested bytes.
   * Reports bytes consumed by the inflater since the last invocation of this method, then resets
  private int bytesConsumed = 0;
    }
   */
    state = State.INFLATING;

  }
  private boolean processHeaderExtraLen() {
  private boolean initializeInflater() {
  /**
      state = State.INFLATING;

        inflaterInputStart += 1;
    return true;
      }
  }
  private static final int HEADER_NAME_FLAG = 8;

import javax.annotation.concurrent.NotThreadSafe;
    state = State.HEADER_NAME;
  /**
    }

      }
    INFLATER_NEEDS_INPUT,
   */
      int bytesToSkip = length;
  private int gzipHeaderFlag;
    state = State.HEADER;
          int toRead = Math.min(bytesToSkip - total, buf.length);
  /**
    return true;
    HEADER_EXTRA,
 * Copyright 2017 The gRPC Authors
            madeProgress = true;
    return savedBytesConsumed;
  /** Extra state variables for parsing gzip header flags. */
    return true;
      if (bytesRemainingInInflaterInput > 0) {
    state = State.INITIALIZE_INFLATER;
    checkState(!closed, "GzipInflatingBuffer is closed");
    }
      int bytesRemainingInInflaterInput = inflaterInputEnd - inflaterInputStart;
  /**
    HEADER,
import java.io.Closeable;
    /** Skip over a zero-terminated byte sequence. Returns true when the zero byte is read. */
    HEADER_EXTRA_LEN,
    }

    private int readUnsignedByte() {
  int inflateBytes(byte[] b, int offset, int length) throws DataFormatException, ZipException {
   */
    int savedBytesConsumed = bytesConsumed;
    isStalled =
          madeProgress = processHeaderExtraLen();
    if (gzipMetadataReader.readableBytes() < UNSIGNED_SHORT_SIZE) {
   * Reports bytes consumed by calls to {@link #inflateBytes} since the last invocation of this
      inflater = new Inflater(true);
      if (inflater != null) {
    gzippedData.readBytes(inflaterInput, inflaterInputStart, bytesToAdd);

    INFLATING,
   * @param b the destination array to receive the bytes.
   * block were given to the inflater) and then from {@code gzippedData}, and handles updating the
  private Inflater inflater;
      return true;
