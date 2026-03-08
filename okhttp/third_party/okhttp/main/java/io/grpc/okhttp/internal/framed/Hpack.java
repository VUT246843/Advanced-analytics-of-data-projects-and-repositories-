    // referencedHeaders is relative to nextDynamicTableIndex + 1.
    private final Buffer out;
    /** index == -1 when new. */
      int shift = 0;
  }
        return;
      }
        ByteString value = header.value;
import java.util.LinkedHashMap;
      new io.grpc.okhttp.internal.framed.Header("max-forwards", ""),
          writeByteString(name);
        headerList.add(dynamicTable[dynamicTableIndex]);
      this.headerTableSizeSetting = headerTableSizeSetting;
    int nextDynamicTableIndex = dynamicTable.length - 1;

            nextDynamicTableIndex + 1 + entriesToEvict, dynamicTableHeaderCount);
      new io.grpc.okhttp.internal.framed.Header("expect", ""),
    private void readLiteralHeaderWithoutIndexingNewName() throws IOException {
            throw new IOException("Invalid dynamic table size update " + maxDynamicTableByteCount);
      if (index == -1) { // Adding a value to the dynamic table.
      out.writeByte(value);
    }
    private int evictToRecoverBytes(int bytesToRecover) {
      ByteString name = checkLowercase(readByteString());
      new io.grpc.okhttp.internal.framed.Header("access-control-allow-origin", ""),
    }
 * Unless required by applicable law or agreed to in writing, software
          shift += 7;
        System.arraycopy(dynamicTable, nextDynamicTableIndex + 1, dynamicTable,
   * The decoder has ultimate control of the maximum size of the dynamic table but we can choose
        }
      int entriesEvicted = evictToRecoverBytes(bytesToRecover);

   * to use less. We'll put a cap at 16K. This is arbitrary but should be enough for most purposes.
      }


     */
      new io.grpc.okhttp.internal.framed.Header("accept-charset", ""),
 *

 * Copyright (C) 2013 Square, Inc.
      new io.grpc.okhttp.internal.framed.Header(io.grpc.okhttp.internal.framed.Header.RESPONSE_STATUS, "404"),
package io.grpc.okhttp.internal.framed;
    }

    int dynamicTableHeaderCount = 0;
      this.headerTableSizeSetting = headerTableSizeSetting;
        }
        return STATIC_HEADER_TABLE[index].name;
    int dynamicTableByteCount = 0;
      new io.grpc.okhttp.internal.framed.Header(io.grpc.okhttp.internal.framed.Header.TARGET_AUTHORITY, ""),
          clearDynamicTable();
      new io.grpc.okhttp.internal.framed.Header("vary", ""),
      out.writeByte(bits | prefixMask);

        writeInt(huffmanBytes.size(), PREFIX_7_BITS, 0x80);
  }
      new io.grpc.okhttp.internal.framed.Header(io.grpc.okhttp.internal.framed.Header.TARGET_PATH, "/"),
          entriesToEvict++;
  };
      headerList.add(entry);

    }

        nextDynamicTableIndex = dynamicTable.length - 1;
/*
          writeInt(smallestHeaderTableSizeSetting, PREFIX_5_BITS, 0x20);
        } else if ((b & 0x20) == 0x20) {  // 001NNNNN
            Math.min(smallestHeaderTableSizeSetting, effectiveHeaderTableSize);
      new io.grpc.okhttp.internal.framed.Header("allow", ""),

      new io.grpc.okhttp.internal.framed.Header("strict-transport-security", ""),
      new io.grpc.okhttp.internal.framed.Header("refresh", ""),
    Reader(int headerTableSizeSetting, Source source) {
      ByteString value = readByteString();

          }
    }
      emitDynamicTableSizeUpdate = true;

      }
    // Disable Huffman encoding as for the CPU vs bandwidth trade-off.
    private int readByte() throws IOException {
      if (bytesToRecover > 0) {
    // Visible for testing.
      new io.grpc.okhttp.internal.framed.Header("date", ""),
      value -= prefixMask;
      new io.grpc.okhttp.internal.framed.Header(io.grpc.okhttp.internal.framed.Header.RESPONSE_STATUS, "400"),
    Writer(Buffer out) {
   * be treated as malformed.
 *      http://www.apache.org/licenses/LICENSE-2.0
      }
    }
    ByteString readByteString() throws IOException {
    /** Returns the count of entries evicted. */

        value >>>= 7;
     * Read {@code byteCount} bytes of headers from the source stream. This
        } else if (b == 0x10 || b == 0) { // 000?0000 - Ignore never indexed bit.
      // Write the mask to start a multibyte value.
  static final class Reader {

        new LinkedHashMap<>(STATIC_HEADER_TABLE.length);
      new io.grpc.okhttp.internal.framed.Header("if-unmodified-since", ""),
    Reader(int headerTableSizeSetting, int maxDynamicTableByteCount, Source source) {
        }
    }
    /**
      this.useCompression = useCompression;
    private ByteString getName(int index) throws IOException {
        if (dynamicTableHeaderCount + 1 > dynamicTable.length) { // Need to grow the dynamic table.
          readLiteralHeaderWithIncrementalIndexingNewName();
import java.util.Collections;
      int index = nextDynamicTableIndex--;
      new io.grpc.okhttp.internal.framed.Header("referer", ""),
      return nextDynamicTableIndex + 1 + index;
        return source.readByteString(length);
      new io.grpc.okhttp.internal.framed.Header("range", ""),
      }
      ByteString value = readByteString();
      }
      }
        io.grpc.okhttp.internal.framed.Header[] doubled = new io.grpc.okhttp.internal.framed.Header[dynamicTable.length * 2];

    /** Reads a potentially Huffman encoded byte string. */
      new io.grpc.okhttp.internal.framed.Header(io.grpc.okhttp.internal.framed.Header.TARGET_METHOD, "GET"),
        }

      dynamicTableByteCount = 0;
            // Only search a subset of the static header table. Most entries have an empty value, so
        io.grpc.okhttp.internal.framed.Huffman.get().encode(data.toByteArray(), huffmanBuffer.outputStream());
    void headerTableSizeSetting(int headerTableSizeSetting) {

        } else if ((b & 0x40) == 0x40) {  // 01NNNNNN

     * In the scenario where the dynamic table size changes multiple times between transmission of
      int prefix = firstByte & prefixMask;
      nextDynamicTableIndex = dynamicTable.length - 1;
        ByteString name = header.name.toAsciiLowercase();
    }
      int entriesToEvict = 0;
    }
    return name;
    }
      }
      }
      insertIntoDynamicTable(-1, new io.grpc.okhttp.internal.framed.Header(name, value));
          evictToRecoverBytes(dynamicTableByteCount - maxDynamicTableByteCount);
        int headerNameIndex = -1;
      new io.grpc.okhttp.internal.framed.Header("via", ""),
      this(headerTableSizeSetting, headerTableSizeSetting, source);
      }
import okio.Source;
      new io.grpc.okhttp.internal.framed.Header("proxy-authorization", ""),


      dynamicTableHeaderCount = 0;
      new io.grpc.okhttp.internal.framed.Header("link", ""),
import java.util.Map;

      boolean huffmanDecode = (firstByte & 0x80) == 0x80; // 1NNNNNNN
    private int nextDynamicTableIndex = dynamicTable.length - 1;
      new io.grpc.okhttp.internal.framed.Header("accept-encoding", "gzip, deflate"),

      insertIntoDynamicTable(-1, new io.grpc.okhttp.internal.framed.Header(name, value));
  /**
      while (value >= 0x80) {
   * An HTTP/2 response cannot contain uppercase header characters and must
          dynamicTableByteCount -= dynamicTable[j].hpackSize;
        if (maxDynamicTableByteCount == 0) {
    private void clearDynamicTable() {
    void resizeHeaderTable(int headerTableSizeSetting) {
    int maxDynamicTableByteCount() {
      this(SETTINGS_HEADER_TABLE_SIZE, false, out);
      this.maxDynamicTableByteCount = headerTableSizeSetting;
        writeInt(maxDynamicTableByteCount, PREFIX_5_BITS, 0x20);
      // Write 7 bits at a time 'til we're done.
    }
          readLiteralHeaderWithoutIndexingNewName();

  /**
    }
      new io.grpc.okhttp.internal.framed.Header("accept", ""),
      }
          int index = readInt(b, PREFIX_7_BITS);
 * http://tools.ietf.org/html/draft-ietf-httpbis-header-compression-12
  private static final int SETTINGS_HEADER_TABLE_SIZE = 4_096;
        out.write(data);
        return;
  private static final int PREFIX_5_BITS = 0x1f;
      if (c >= 'A' && c <= 'Z') {
import java.util.ArrayList;
    int maxDynamicTableByteCount() {
      this.maxDynamicTableByteCount = maxDynamicTableByteCount;
        } else {
        clearDynamicTable();

    int dynamicTableHeaderCount;
        } else if (name.startsWith(PSEUDO_PREFIX) && !io.grpc.okhttp.internal.framed.Header.TARGET_AUTHORITY.equals(name)) {
        for (int j = dynamicTable.length - 1; j >= nextDynamicTableIndex && bytesToRecover > 0; j--) {
      new io.grpc.okhttp.internal.framed.Header("set-cookie", ""),
final class Hpack {
    private boolean emitDynamicTableSizeUpdate;
      new io.grpc.okhttp.internal.framed.Header("server", ""),
      headerList.clear();
        if (dynamicTableIndex < 0 || dynamicTableIndex > dynamicTable.length - 1) {
      }
     * <p> Evicts entries or clears the table as needed.
        clearDynamicTable();
 * you may not use this file except in compliance with the License.
  private static final int PREFIX_7_BITS = 0x7f;
      nextDynamicTableIndex = dynamicTable.length - 1;
      }
 *
     * While this establishes the maximum dynamic table size, the
      new io.grpc.okhttp.internal.framed.Header(io.grpc.okhttp.internal.framed.Header.RESPONSE_STATUS, "200"),
    }

        nextDynamicTableIndex += entriesToEvict;
      if (delta > maxDynamicTableByteCount) {
      for (int i = 0, size = headerBlock.size(); i < size; i++) {
          // Follow Chromes lead - only include the :authority pseudo header, but exclude all other
        dynamicTable[index] = entry;
              headerIndex = headerNameIndex;
      new io.grpc.okhttp.internal.framed.Header("authorization", ""),
        int dynamicTableIndex = dynamicTableIndex(index - STATIC_HEADER_TABLE.length);
        for (int j = dynamicTable.length - 1; j >= nextDynamicTableIndex && bytesToRecover > 0; j--) {
      dynamicTableByteCount = 0;
    }
        } else { // 000?NNNN - Ignore never indexed bit.
      }
            }
      new io.grpc.okhttp.internal.framed.Header("accept-language", ""),
          nextDynamicTableIndex = dynamicTable.length - 1;
      } else {
        } else {
      this.source = Okio.buffer(source);
    private int maxDynamicTableByteCount;

          writeInt(headerNameIndex, PREFIX_4_BITS, 0);
      int length = readInt(firstByte, PREFIX_7_BITS);
        emitDynamicTableSizeUpdate = false;

      dynamicTableHeaderCount++;
      new io.grpc.okhttp.internal.framed.Header("content-location", ""),
      return maxDynamicTableByteCount;
            } else if (STATIC_HEADER_TABLE[headerNameIndex].value.equals(value)) {
    // Visible for testing.
      int effectiveHeaderTableSize = Math.min(headerTableSizeSetting, SETTINGS_HEADER_TABLE_SIZE_LIMIT);
                break;
    private void clearDynamicTable() {
  private Hpack() {
          result += (b & 0x7f) << shift;
          evictToRecoverBytes(dynamicTableByteCount - maxDynamicTableByteCount);
 */
        index = nextDynamicTableIndex--;
      dynamicTableByteCount += delta;
      // Evict headers to the required length.
          readIndexedHeader(index - 1);
     * Called by the reader when the peer sent {@link Settings#HEADER_TABLE_SIZE}.
          bytesToRecover -= dynamicTable[j].hpackSize;
              headerIndex = headerNameIndex + 1;
      new io.grpc.okhttp.internal.framed.Header(io.grpc.okhttp.internal.framed.Header.TARGET_METHOD, "POST"),
        System.arraycopy(dynamicTable, nextDynamicTableIndex + 1, dynamicTable,
        Integer staticIndex = NAME_TO_FIRST_INDEX.get(name);
        headerList.add(staticEntry);
          writeByteString(value);
        out.writeByte(bits | value);
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
            if (dynamicTable[j].name.equals(name)) {
          io.grpc.okhttp.internal.framed.Header[] doubled = new io.grpc.okhttp.internal.framed.Header[dynamicTable.length * 2];
    // Array is populated back to front, so new entries always have lowest index.
import okio.Buffer;
}
    private int maxDynamicTableByteCount;
      } else { // Replace value at same position.
        // determine how many headers need to be evicted.
      }
          headerNameIndex = staticIndex + 1;
        if (staticIndex != null) {
      if (maxDynamicTableByteCount < dynamicTableByteCount) {
    }
 *
    }

            // always know the first index of the pair.

import java.io.IOException;
          readLiteralHeaderWithIncrementalIndexingIndexedName(index - 1);
    }
          maxDynamicTableByteCount = readInt(b, PREFIX_5_BITS);
  }
        out.write(huffmanBytes);
      if (dynamicTableHeaderCount + 1 > dynamicTable.length) { // Need to grow the dynamic table.
          writeByteString(value);
      Arrays.fill(dynamicTable, null);

    }
      return maxDynamicTableByteCount;
      new io.grpc.okhttp.internal.framed.Header("retry-after", ""),
    }
          if (headerNameIndex >= 2 && headerNameIndex <= 7) {
        }
      new io.grpc.okhttp.internal.framed.Header(io.grpc.okhttp.internal.framed.Header.RESPONSE_STATUS, "204"),
          dynamicTable = doubled;
        result.put(STATIC_HEADER_TABLE[i].name, i);
      if (isStaticHeader(index)) {
      if (huffmanDecode) {
    private void adjustDynamicTableByteCount() {
    private int evictToRecoverBytes(int bytesToRecover) {
    private int dynamicTableIndex(int index) {
    private void readLiteralHeaderWithIncrementalIndexingNewName() throws IOException {
      new io.grpc.okhttp.internal.framed.Header("expires", ""),
    public List<io.grpc.okhttp.internal.framed.Header> getAndResetHeaderList() {
    /**
      new io.grpc.okhttp.internal.framed.Header("age", ""),

    for (int i = 0; i < STATIC_HEADER_TABLE.length; i++) {

        out.writeByte(b | 0x80);
              if (dynamicTable[j].value.equals(value)) {
        Buffer huffmanBuffer = new Buffer();
          if (maxDynamicTableByteCount < 0
            }
    }
      new io.grpc.okhttp.internal.framed.Header("proxy-authenticate", ""),
          out.writeByte(0x40);

  private static final Map<ByteString, Integer> NAME_TO_FIRST_INDEX = nameToFirstIndex();
 * Licensed under the Apache License, Version 2.0 (the "License");

      return index >= 0 && index <= STATIC_HEADER_TABLE.length - 1;

    private void readIndexedHeader(int index) throws IOException {
      } else {

                headerIndex = j - nextDynamicTableIndex + STATIC_HEADER_TABLE.length;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  static final class Writer {
        return ByteString.of(io.grpc.okhttp.internal.framed.Huffman.get().decode(source.readByteArray(length)));
    private boolean isStaticHeader(int index) {
          entriesToEvict++;
      return result;
    private void readLiteralHeaderWithoutIndexingIndexedName(int index) throws IOException {
      adjustDynamicTableByteCount();
  private static Map<ByteString, Integer> nameToFirstIndex() {
            nextDynamicTableIndex + 1 + entriesToEvict, dynamicTableHeaderCount);
    private final BufferedSource source;
    }
  private static final io.grpc.okhttp.internal.framed.Header[] STATIC_HEADER_TABLE = new io.grpc.okhttp.internal.framed.Header[] {
 * Forked from OkHttp 2.5.0

      if (prefix < prefixMask) {
      return entriesToEvict;
      }
        }

     * {@link #maxDynamicTableByteCount} set during processing may limit the
    void writeInt(int value, int prefixMask, int bits) throws IOException {
    }
    private int smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
      if (effectiveHeaderTableSize < maxDynamicTableByteCount) {
      ByteString name = getName(index);

     */
      int entriesToEvict = 0;
        writeInt(data.size(), PREFIX_7_BITS, 0);

        if (smallestHeaderTableSizeSetting < maxDynamicTableByteCount) {
import java.util.List;
      // Write the raw value for a single byte value.
      int firstByte = readByte();
          insertIntoDynamicTable(header);
        } else if (b == 0x40) { // 01000000

      new io.grpc.okhttp.internal.framed.Header("cookie", ""),
    private boolean useCompression;
        if ((b & 0x80) != 0) { // Equivalent to (b >= 128) since b is in [0..255].
      new io.grpc.okhttp.internal.framed.Header("if-none-match", ""),
      int result = prefixMask;
          dynamicTableHeaderCount--;
      if (bytesToRecover > 0) {
    private int dynamicTableByteCount;
        int headerIndex = -1;
        if (headerIndex != -1) {
    private void insertIntoDynamicTable(io.grpc.okhttp.internal.framed.Header entry) {
      if (index != -1) { // Index -1 == new header.

        return dynamicTable[dynamicTableIndex].name;
    void writeHeaders(List<io.grpc.okhttp.internal.framed.Header> headerBlock) throws IOException {
      new io.grpc.okhttp.internal.framed.Header("if-modified-since", ""),
        smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
      int bytesToRecover = (dynamicTableByteCount + delta) - maxDynamicTableByteCount;


      }

        io.grpc.okhttp.internal.framed.Header header = headerBlock.get(i);
      int delta = entry.hpackSize;
        int b = source.readByte() & 0xff;
        } else {
        System.arraycopy(dynamicTable, 0, doubled, dynamicTable.length, dynamicTable.length);
      int delta = entry.hpackSize;
    }
      new io.grpc.okhttp.internal.framed.Header("user-agent", ""),
    private void adjustDynamicTableByteCount() {
      }
      while (!source.exhausted()) {
  // http://tools.ietf.org/html/draft-ietf-httpbis-header-compression-12#section-3.1

        nextDynamicTableIndex += entriesToEvict;
        return prefix; // This was a single byte value.
          break;
      new io.grpc.okhttp.internal.framed.Header("if-range", ""),
          System.arraycopy(dynamicTable, 0, doubled, dynamicTable.length, dynamicTable.length);
     */
 */
          throw new IOException("index == 0");

 * indexed entries.  Dynamic entries are added to the array, starting in the

     * implementation does not propagate the never indexed flag of a header.
      }
          // Indexed Header Field.
      new io.grpc.okhttp.internal.framed.Header(io.grpc.okhttp.internal.framed.Header.TARGET_SCHEME, "http"),
    Writer(int headerTableSizeSetting, boolean useCompression, Buffer out) {
    Map<ByteString, Integer> result =
    private void readLiteralHeaderWithIncrementalIndexingIndexedName(int nameIndex)
          writeByteString(value);
      maxDynamicTableByteCount = effectiveHeaderTableSize;
import okio.BufferedSource;
      Arrays.fill(dynamicTable, null);

    // Visible for testing.
      new io.grpc.okhttp.internal.framed.Header("last-modified", ""),
      // if the new or replacement header is too big, drop all entries.
      headerList.add(new io.grpc.okhttp.internal.framed.Header(name, value));
        dynamicTable = doubled;
      if (emitDynamicTableSizeUpdate) {
      new io.grpc.okhttp.internal.framed.Header("if-match", ""),
      new io.grpc.okhttp.internal.framed.Header("from", ""),
      new io.grpc.okhttp.internal.framed.Header("content-disposition", ""),
          dynamicTableHeaderCount--;

      }
    // Array is populated back to front, so new entries always have lowest index.
          for (int j = nextDynamicTableIndex + 1; j < dynamicTable.length; j++) {
          bytesToRecover -= dynamicTable[j].hpackSize;
      ByteString value = readByteString();
 * This implementation uses an array for the dynamic table and a list for
        } else {
        }
        }
        if (maxDynamicTableByteCount == 0) {
    // http://tools.ietf.org/html/draft-ietf-httpbis-header-compression-12#section-6.2.3

 * last position moving forward.  When the array fills, it is doubled.
          readLiteralHeaderWithoutIndexingIndexedName(index - 1);
      int bytesToRecover = dynamicTableByteCount + delta - maxDynamicTableByteCount;
      if (value < prefixMask) {
        smallestHeaderTableSizeSetting =
      } else {
      new io.grpc.okhttp.internal.framed.Header(io.grpc.okhttp.internal.framed.Header.RESPONSE_STATUS, "206"),
              }
    void readHeaders() throws IOException {
  }
      evictToRecoverBytes(bytesToRecover);
 * See the License for the specific language governing permissions and
      // if the new or replacement header is too big, drop all entries.
        }

        int b = readByte();
          int index = readInt(b, PREFIX_4_BITS);
    }
          clearDynamicTable();
        ByteString huffmanBytes = huffmanBuffer.readByteString();
  private static final ByteString PSEUDO_PREFIX = ByteString.encodeUtf8(":");
    io.grpc.okhttp.internal.framed.Header[] dynamicTable = new io.grpc.okhttp.internal.framed.Header[8];

   */

        throws IOException {

    // Visible for testing.
 * Read and write HPACK v10.
        throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + name.utf8());
          }
     * header blocks, we need to keep track of the smallest value in that interval.
    }
    private final List<io.grpc.okhttp.internal.framed.Header> headerList = new ArrayList<>();
      this.headerTableSizeSetting = headerTableSizeSetting;
      new io.grpc.okhttp.internal.framed.Header(io.grpc.okhttp.internal.framed.Header.RESPONSE_STATUS, "304"),
    /** Returns the count of entries evicted. */
    }
  private static final int SETTINGS_HEADER_TABLE_SIZE_LIMIT = 16_384;
        dynamicTableHeaderCount++;
      new io.grpc.okhttp.internal.framed.Header("content-type", ""),
        return;
    }
              || maxDynamicTableByteCount > headerTableSizeSetting) {
                headerNameIndex = j - nextDynamicTableIndex + STATIC_HEADER_TABLE.length;
      this.out = out;
import okio.ByteString;
      headerList.add(new io.grpc.okhttp.internal.framed.Header(name, value));
    private void insertIntoDynamicTable(int index, io.grpc.okhttp.internal.framed.Header entry) {
              } else if (headerNameIndex == -1) {
    }
      new io.grpc.okhttp.internal.framed.Header("host", ""),
/*
        io.grpc.okhttp.internal.framed.Header staticEntry = STATIC_HEADER_TABLE[index];
    }
      if (maxDynamicTableByteCount == effectiveHeaderTableSize) { // No change.
      byte c = name.getByte(i);
   */
            // observation that the header entries we care about are in adjacent pairs, and we
          result += b << shift; // Last byte.
      ByteString value = readByteString();
    /**
    }
      // Evict headers to the required length.
          throw new IOException("Header index too large " + (index + 1));
          writeInt(headerIndex, PREFIX_7_BITS, 0x80);
      dynamicTableByteCount += delta;
          int index = readInt(b, PREFIX_6_BITS);


        }
  private static final int PREFIX_4_BITS = 0x0f;

  }
      new io.grpc.okhttp.internal.framed.Header("etag", ""),
      if (!result.containsKey(STATIC_HEADER_TABLE[i].name)) {
 */
      new io.grpc.okhttp.internal.framed.Header("content-length", ""),
      List<io.grpc.okhttp.internal.framed.Header> result = new ArrayList<>(headerList);
 *
 *
      new io.grpc.okhttp.internal.framed.Header("cache-control", ""),
      ByteString name = getName(nameIndex);

          dynamicTableByteCount -= dynamicTable[j].hpackSize;
      new io.grpc.okhttp.internal.framed.Header("transfer-encoding", ""),
      this.headerTableSizeSetting = headerTableSizeSetting;
      }

/**
    int headerTableSizeSetting;
          writeInt(headerNameIndex, PREFIX_6_BITS, 0x40);
          }
  private static ByteString checkLowercase(ByteString name) throws IOException {
        if (dynamicTableIndex < 0 || dynamicTableIndex >= dynamicTable.length) {
    // Visible for testing.
      new io.grpc.okhttp.internal.framed.Header("location", ""),
    }
      return result;
    int readInt(int firstByte, int prefixMask) throws IOException {

    void writeByteString(ByteString data) throws IOException {
      }
        if (b == 0x80) { // 10000000
    // Visible for testing.
      new io.grpc.okhttp.internal.framed.Header(io.grpc.okhttp.internal.framed.Header.TARGET_SCHEME, "https"),
    /** This does not use "never indexed" semantics for sensitive headers. */
        index += dynamicTableIndex(index) + entriesEvicted;
        if (headerIndex == -1) {
        }
      return source.readByte() & 0xff;

      adjustDynamicTableByteCount();
      if (isStaticHeader(index)) {
import okio.Okio;
      this.maxDynamicTableByteCount = headerTableSizeSetting;
      }
      new io.grpc.okhttp.internal.framed.Header("www-authenticate", "")
          // pseudo headers. Literal Header Field without Indexing - Indexed Name.
            if (STATIC_HEADER_TABLE[headerNameIndex - 1].value.equals(value)) {
        int dynamicTableIndex = dynamicTableIndex(index - STATIC_HEADER_TABLE.length);
 * You may obtain a copy of the License at
    }
  private static final int PREFIX_6_BITS = 0x3f;
        return;
      if (useCompression && io.grpc.okhttp.internal.framed.Huffman.get().encodedLength(data.toByteArray()) < data.size()) {
        }
        delta -= dynamicTable[dynamicTableIndex(index)].hpackSize;
      new io.grpc.okhttp.internal.framed.Header("content-encoding", ""),
      ByteString name = checkLowercase(readByteString());
          insertIntoDynamicTable(header);
    return Collections.unmodifiableMap(result);


        }
        int b = value & 0x7f;
        } else if (headerNameIndex == -1) {
      if (maxDynamicTableByteCount < dynamicTableByteCount) {
      new io.grpc.okhttp.internal.framed.Header(io.grpc.okhttp.internal.framed.Header.TARGET_PATH, "/index.html"),
          // Multiple dynamic table size updates!
      // This is a multibyte value. Read 7 bits at a time.
    io.grpc.okhttp.internal.framed.Header[] dynamicTable = new io.grpc.okhttp.internal.framed.Header[8];

    // http://tools.ietf.org/html/draft-ietf-httpbis-header-compression-12#section-4.1.1
      dynamicTable[index] = entry;
      new io.grpc.okhttp.internal.framed.Header(io.grpc.okhttp.internal.framed.Header.RESPONSE_STATUS, "500"),
            // it's unnecessary to waste cycles looking at them. This check is built on the
    }
      if (delta > maxDynamicTableByteCount) {
          adjustDynamicTableByteCount();
      new io.grpc.okhttp.internal.framed.Header("content-range", ""),
      new io.grpc.okhttp.internal.framed.Header("content-language", ""),
     * table size to a smaller amount.
import java.util.Arrays;
        } else if ((b & 0x80) == 0x80) { // 1NNNNNNN
    private int headerTableSizeSetting;
    for (int i = 0, length = name.size(); i < length; i++) {
      dynamicTableHeaderCount = 0;
      while (true) {
      } else {


        // determine how many headers need to be evicted.
      return entriesToEvict;
          // Literal Header Field with Incremental Indexing - New Name.
        dynamicTable[index] = entry;
          throw new IOException("Header index too large " + (index + 1));
          // Literal Header Field with Incremental Indexing - Indexed Name.
      }
      new io.grpc.okhttp.internal.framed.Header("accept-ranges", ""),
    }
