  }
        .writeByte('r')

    hpackWriter.writeHeaders(headerEntries(":method", "GET"));
    hpackWriter.resizeHeaderTable(2048);
  public void staticTableIndexedHeaders() throws IOException {


    assertEquals(1, hpackReader.dynamicTableHeaderCount);



    Header entry = hpackReader.dynamicTable[readerHeaderTableLength() - 1];
    }
    hpackWriter.writeHeaders(Arrays.asList(new Header("FoO", "BaR")));
      result.add(new Header(elements[i], elements[i + 1]));

        ":method", "GET",
    checkReadFirstRequestWithHuffman();
  }
  @Test
    // Indexed name (idx = 60) -> "www-authenticate"
    hpackWriter.resizeHeaderTable(56);
  // Example taken from twitter/hpack DecoderTest.testIllegalHeaderTableSizeUpdate
  }
    bytesIn.writeByte(0x44); // == Literal indexed ==
    List<Header> result = new ArrayList<>(elements.length / 2);
    assertBytes(0x40, 3, 'f', 'o', 'o', 3, 'B', 'a', 'R');

    bytesIn.writeUtf8("custom-key");
    writer.writeHeaders(headerBlock);
    bytesIn.writeUtf8("custom-foo");
    assertBytes(0x83);
    assertEquals(headerBlock, hpackReader.getAndResetHeaderList());
            "custom-bar", "custom-header",

  }

    assertEquals(bytesIn, bytesOut);
  }
        ":authority", "www.example.com"), hpackReader.getAndResetHeaderList());
  }
    bytesIn.writeUtf8("Basic2");
    assertEquals(31, newReader(byteStream(0)).readInt(31, 31));
    Hpack.Writer writer = new Hpack.Writer(110, false, bytesOut);
    } catch (IOException e) {
    }
    for (int i = 0; i < elements.length; i += 2) {
   */
  @Test public void mixedCaseHeaderNameIsMalformed() throws IOException {
    hpackWriter.writeHeaders(Arrays.asList(new Header("foo", "bar")));
    bytesIn.writeByte(0x40); // Literal indexed
    try {
    Header entry2 = hpackReader.dynamicTable[readerHeaderTableLength() - 2];
   * bytes.  Values such as cookies can be 4KiB, and should be possible to send.
  }
    assertEquals(headerEntries("custom-key", "custom-header"), hpackReader.getAndResetHeaderList());
    bytesIn.writeByte(0x84); // == Indexed - Add ==
    hpackWriter.writeHeaders(headerEntries("accept-encoding", "gzip"));
    bytesIn.writeUtf8("custom-key");
    assertEquals(1, hpackWriter.dynamicTableHeaderCount);
  @Test public void literalHeaderFieldNeverIndexedIndexedName() throws IOException {
    bytesIn.writeByte(0x0f); // Literal value (len = 15)

    assertEquals(31, newReader(byteStream(0)).readInt(31, 31));
  @Test
    assertBytes(0x86);
    // Decoded header list:
    // decodes to custom-key which is length 10
      hpackReader.readHeaders();
  @Test
  // Example taken from twitter/hpack DecoderTest.testHeaderTableSizeUpdate
    bytesIn.writeUtf8("custom-header");
    assertBytes(0x50, 4, 'g', 'z', 'i', 'p');
    }
  }
    bytesIn.write(decodeHex("25a849e95ba97d7f"));


    bytesIn.writeUtf8("custom-header");
  private final Buffer bytesIn = new Buffer();


        "custom-key", "custom-value"), hpackReader.getAndResetHeaderList());

  @Test public void readRequestExamplesWithHuffman() throws IOException {
  @Test public void minMaxHeaderTableSize() throws IOException {
    // [  2] (s =  57) :authority: www.example.com
    checkEntry(entry, "cache-control", "no-cache", 53);
    bytesIn.writeByte(0x89); // Literal value Huffman encoded 9 bytes
    // Table size: 57
    // [  2] (s =  57) :authority: www.example.com
    assertEquals(name, entry.name.utf8());
      assertEquals("Invalid dynamic table size update 4097", e.getMessage());
      fail();
    assertBytes(0x7e, 4, 'b', 'a', 'r', '1');

    hpackWriter.resizeHeaderTable(2048);
    bytesIn.writeByte(0x8c); // Literal value Huffman encoded 12 bytes
    bytesIn.writeByte(0x87); // == Indexed - Add ==
  @Test
    // Table size: 110


    bytesIn.writeUtf8("Basic");
import static org.junit.Assert.fail;
  private Buffer bytesOut = new Buffer();
        newReader(byteStream(224, 255, 255, 255, 7)).readInt(31, 31));



  private Hpack.Writer hpackWriter;
    assertEquals(256, hpackReader.dynamicTableHeaderCount);
  /** Oldest entries are evicted to support newer ones. */
    assertEquals(size, entry.hpackSize);
    bytesIn.writeByte(0x82); // == Indexed - Add ==
  @Test

    bytesIn.writeByte(0x0d); // Literal value (len = 13)
  @Test
    assertBytes(31, 0);
  @Test

  public void growDynamicTableSize() throws IOException {
    hpackWriter.writeHeaders(headerEntries(":scheme", "https"));

    bytesIn.writeByte(0xff); // == Indexed - Add ==

    bytesIn.writeUtf8("custom-header");
  }

        ":authority", "www.example.com",

  public void emitsDynamicTableSizeUpdate() throws IOException {
    assertBytes(
    // Indexed name (idx = 24) -> cache-control

  private int readerHeaderTableLength() {
   * http://tools.ietf.org/html/draft-ietf-httpbis-header-compression-12#appendix-C.2
    firstRequestWithoutHuffman();
  @Before public void reset() {
    bytesIn.writeUtf8("custom-key");
    assertEquals(55, hpackReader.dynamicTableByteCount);
    // Set to only support 110 bytes (enough for 2 headers).
    // Decoded header list:
    Header entry1 = hpackReader.dynamicTable[readerHeaderTableLength() - 1];
  @Test
  public void theSameHeaderAfterOneIncrementalIndexed() throws IOException {
  @Test public void literalHeaderFieldWithoutIndexingNewName() throws IOException {

import java.io.IOException;
    checkReadSecondRequestWithHuffman();
        0x20, // Dynamic size update (size = 0).

  @Test
  @Test public void readLiteralHeaderFieldWithIndexing() throws IOException {
    firstRequestWithHuffman();
        headerEntries(

  /**
  }
   */
    assertBytes(0x41, 7, 'f', 'o', 'o', '.', 'c', 'o', 'm');
  @Test public void readRequestExamplesWithoutHuffman() throws IOException {
  @Test
    hpackReader.readHeaders();
    bytesIn.write(decodeHex("f1e3c2e5f23a6ba0ab90f4ff"));



    assertBytes(0x40, 3, 'f', 'o', 'o', 3, 'b', 'a', 'r');
  public void dynamicTableSizeHasAnUpperBound() {
    bytesIn.writeByte(0x0c); // Literal value (len = 12)
    checkEntry(entry, "custom-key", "custom-value", 54);
    assertEquals(2, hpackReader.dynamicTableHeaderCount);
    bytesIn.writeUtf8("custom-header");
    hpackReader.readHeaders();
    bytesIn.writeByte(0x3f);
    hpackWriter.writeHeaders(headerBlock);
  /**
    assertEquals(1337, newReader(byteStream(154, 10)).readInt(31, 31));

    assertEquals(headerEntries(":method", "GET"), hpackReader.getAndResetHeaderList());
    bytesIn.writeByte(0x40); // Literal indexed
    bytesIn.writeByte(0x80); // == Indexed - Add idx = 0
  }
  }


    assertEquals(16384, hpackWriter.maxDynamicTableByteCount());
    bytesIn.writeUtf8("custom-baz");
    hpackWriter.writeHeaders(headerEntries(":path", "/okhttp"));
    // decodes to www.example.com which is length 15
      bytesIn.writeUtf8("custom-foo");
    entry = hpackReader.dynamicTable[readerHeaderTableLength() - 1];
  }
        headerEntries(

    hpackReader = newReader(bytesIn);
    List<Header> headerBlock = headerEntries(":path", "/sample/path");
    // [  3] (s =  57) :authority: www.example.com
    checkReadFirstRequestWithoutHuffman();
    bytesIn.write(decodeHex("a8eb10649cbf"));


 *      http://www.apache.org/licenses/LICENSE-2.0
    bytesIn.writeByte(0x4F);
    assertEquals(headerBlock, hpackReader.getAndResetHeaderList());
import org.junit.Test;
  @Test public void cannotSetTableSizeLargerThanSettingsValue() throws IOException {

        0x3F, 0xE1, 0x7F, // Dynamic table size update (size = 16384).
    }
    assertBytes(0xbe);
    // If the :authority header somehow changes, it should be re-added to the dynamic table.
    byte[] data = new byte[bytes.length];
  }

    bytesIn.writeByte(0x0d); // Literal value (len = 13)

    bytesIn.writeByte(0x0a); // Literal name (len = 10)

    assertEquals(0, hpackReader.dynamicTableHeaderCount);
    checkEntry(entry, "custom-key", "custom-value", 54);
    hpackReader.readHeaders();

    bytesIn.writeByte(0x3f); // encode size 4097
    bytesIn.writeByte(0xe1);
    bytesIn.writeByte(0x41); // == Literal indexed ==
        ":scheme", "https",
    assertEquals(1, hpackReader.dynamicTableHeaderCount);
   * <p> http://tools.ietf.org/html/draft-ietf-httpbis-header-compression-12#section-5.2
   */
  public void literalHeaderFieldWithIncrementalIndexingIndexedName() throws IOException {
    checkEntry(entry2, "custom-baz", "custom-header", 55);
    bytesIn.writeByte(0x0a); // Literal name (len = 10)
    assertEquals(headerEntries(":method", "GET"), hpackReader.getAndResetHeaderList());

  @Test
    bytesIn.writeByte(0x0d); // Literal value (len = 13)
import java.util.Arrays;
    entry = hpackReader.dynamicTable[readerHeaderTableLength() - 1];
      data[i] = (byte) bytes[i];
            "custom-foo", "custom-header",

    // idx = 5 -> :path: /index.html

    assertEquals(headerEntries("custom-foo", "Basic", "custom-foo", "Basic2"),
    assertBytes(0x04, 7, '/', 'o', 'k', 'h', 't', 't', 'p');
    assertEquals(1, hpackWriter.dynamicTableHeaderCount);
        0x3F, 0xE1, 0xF, // Dynamic size update (size = 2048).
        ":path", "/",
  private void assertBytes(int... bytes) throws IOException {
    } catch (IOException e) {
 * you may not use this file except in compliance with the License.
  }
        0x40, 3, 'f', 'o', 'o', 3, 'b', 'a', 'r');
  // Example taken from twitter/hpack DecoderTest.testInsidiousMaxHeaderSize
    checkEntry(entry, ":authority", "www.example.com", 57);
    List<Header> headerBlock = headerEntries("custom-key", "custom-header");
            "custom-key2", "custom-header");
    bytesIn.writeByte(0x40); // Literal indexed

    bytesIn.writeUtf8("custom-bar");
    } catch (IOException e) {

import static org.junit.Assert.assertEquals;
    bytesIn.writeByte(0x41); // == Literal indexed ==

    // [  1] (s =  54) custom-key: custom-value
        "cache-control", "no-cache"), hpackReader.getAndResetHeaderList());
        0x40, 3, 'f', 'o', 'o', 3, 'b', 'a', 'r');
    bytesIn.writeByte(0xbe); // == Indexed - Add ==
    List<Header> headerBlock =
    bytesIn.writeByte(0x86); // == Indexed - Add ==
    assertEquals(1, hpackReader.dynamicTableHeaderCount);
    bytesIn.writeByte(0x0d); // Literal value (len = 13)
    // [  1] (s =  57) :authority: www.example.com
    hpackWriter.writeHeaders(headerEntries(":authority", "bar.com"));
    hpackWriter.writeInt(31, 31, 0);
    assertEquals(headerEntries(


    // Table size: 164
   * http://tools.ietf.org/html/draft-ietf-httpbis-header-compression-12#appendix-C.2.4
    assertEquals(0, hpackWriter.dynamicTableHeaderCount);
    hpackWriter.resizeHeaderTable(8096);
    char[] value = new char[4096];
  public void readFailingRequestExample() throws IOException {
 * Licensed under the Apache License, Version 2.0 (the "License");
    hpackReader.readHeaders();

    hpackReader.readHeaders();

  }
    // idx = 62 -> :authority: www.example.com

    bytesIn.writeByte(0x0a); // Literal name (len = 10)
    assertBytes(31, 224, 255, 255, 255, 7);
      assertEquals("index == 0", e.getMessage());
  }
    assertEquals(2, hpackWriter.dynamicTableHeaderCount);
    bytesIn.writeByte(0x0d); // Literal value (len = 13)
  }
    assertEquals(1, hpackReader.dynamicTableHeaderCount);
  /**

import org.junit.runner.RunWith;
    // idx = 2 -> :method: GET
      hpackReader.readHeaders();

    bytesIn.write(decodeHex("8080808008")); // idx = -2147483521
    hpackWriter.writeHeaders(Arrays.asList(new Header("bar", "foo")));
import org.junit.runners.JUnit4;
    checkEntry(entry, "custom-baz", "custom-header", 55);

  }

    assertBytes(
    } catch (IOException e) {
    bytesIn.writeUtf8("custom-header");

  }


        .writeByte(0x40) // Literal header, new name.


    assertEquals(expected, actual);
  }
  }
    // decodes to custom-value which is length 12
    assertEquals(164, hpackReader.dynamicTableByteCount);
    assertEquals(0, hpackWriter.dynamicTableHeaderCount);
  }
    assertEquals(1, hpackWriter.dynamicTableHeaderCount);
    hpackWriter.resizeHeaderTable(8192);
    // Indexed name (idx = 63) -> :authority: www.example.com

    bytesIn.writeByte(0x86); // == Indexed - Add ==
    assertEquals(2, hpackWriter.dynamicTableHeaderCount);
    assertEquals(0x7fffffff,
    bytesIn.writeByte(0x82); // == Indexed - Add ==
    assertEquals(110, hpackReader.dynamicTableByteCount);
        ":method", "GET",
        0x40, 3, 'b', 'a', 'r', 3, 'f', 'o', 'o');
    } catch (IOException e) {
  public void incrementalIndexingWithStaticTableIndexedName() throws IOException {

        .writeByte(3) // String literal not Huffman encoded (len = 3).
    checkEntry(entry, ":authority", "www.example.com", 57);
    bytesIn.writeUtf8("/sample/path");
   */

    // idx = 6 -> :scheme: http
  private void checkReadSecondRequestWithHuffman() {
  }
    List<Header> headerBlock =

    hpackReader = new Hpack.Reader(16384, 4096, bytesIn);
    assertBytes(0);
    // size after Writer constructed.

    hpackReader.readHeaders();
  public void readLiteralHeaderWithIncrementalIndexingDynamicName() throws IOException {




    Header entry = hpackWriter.dynamicTable[hpackWriter.dynamicTable.length - 1];

    // idx = 2 -> :method: GET
    bytesIn.writeByte(0x20); // Set max table size to 0
    bytesIn.write(decodeHex("25a849e95bb8e8b4bf"));
  }
    hpackWriter.writeHeaders(headerBlock);
      assertEquals("Header index too large 127", e.getMessage());

    bytesIn.writeByte(0x0a); // Literal name (len = 10)
    hpackWriter.writeHeaders(headerEntries("custom-key", "custom-header"));

        headerEntries(
    hpackReader.readHeaders();
    hpackWriter.resizeHeaderTable(0);
    assertBytes(0x87);
  /**

 * Unless required by applicable law or agreed to in writing, software
    assertEquals(headerBlock, hpackReader.getAndResetHeaderList());
  }
    assertEquals(0, hpackReader.dynamicTableHeaderCount);

    assertEquals(value, entry.value.utf8());
    checkEntry(entry, ":authority", "www.example.com", 57);
    bytesIn.writeByte(0x0c); // Literal value (len = 12)
    }
    return ByteString.of(data);
    int currentSize = hpackWriter.headerTableSizeSetting;
    hpackWriter.writeHeaders(headerBlock);
    assertEquals(headerEntries(":path", "/sample/path"), hpackReader.getAndResetHeaderList());
   */
    // Simulate receiving a small dynamic table size update, that implies eviction.

  @Test public void dynamicallyGrowsBeyond64Entries() throws IOException {
    assertEquals(164, hpackReader.dynamicTableByteCount);
    bytesIn.writeUtf8("custom-header");
    bytesIn.writeByte(0x0c); // Literal value (len = 12)

    hpackWriter.writeHeaders(headerEntries("foo", "bar1"));
    bytesIn.writeUtf8("custom-header");
  }
    hpackWriter.writeHeaders(headerBlock);
    hpackWriter.writeInt(0x7fffffff, 31, 0);


    hpackWriter.writeHeaders(headerBlock);
    bytesIn.writeByte(0x86); // == Indexed - Add ==


    assertBytes(
    assertBytes(0x02, 3, 'P', 'U', 'T');
        ":method", "GET",
    bytesIn.writeByte(0x40); // Literal indexed
 *
    // decodes to no-cache which is length 8

    hpackReader.readHeaders();
    hpackWriter.resizeHeaderTable(0);

    hpackWriter.writeHeaders(headerBlock);
 * distributed under the License is distributed on an "AS IS" BASIS,
    int tableLength = writer.dynamicTable.length;
    bytesIn.writeUtf8("custom-header");

    } catch (IOException e) {

   * Ensure the larger header content is not lost.
    assertEquals(0, hpackReader.dynamicTableHeaderCount);
    bytesIn.writeByte(0x05); // Literal value (len = 5)
    }

    hpackReader.readHeaders();
    assertEquals(headerEntries("www-authenticate", "Basic"),
    bytesIn.writeByte(0x3F); // Dynamic table size update (size = 16384).
  }
    bytesIn.writeByte(0x84); // == Indexed - Add ==
  @Test public void readIndexedHeaderFieldIndex0() throws IOException {
        ":path", "/",
    ByteString expected = intArrayToByteArray(bytes);
  }
    hpackWriter.writeHeaders(headerEntries("accept-encoding", "gzip"));
    hpackWriter.writeHeaders(headerEntries("foo", "bar"));
  }
  // Example taken from twitter/hpack DecoderTest.testInsidiousIndex
    Header entry = hpackReader.dynamicTable[readerHeaderTableLength() - 3];
public class HpackTest {
    hpackWriter.writeHeaders(Arrays.asList(new Header("foo", "bar")));
    ByteString actual = bytesOut.readByteString();
 */
  }

      assertEquals("Header index too large -2147483521", e.getMessage());

  @Test public void lowercaseHeaderNameBeforeEmit() throws IOException {
  }
  private void checkReadThirdRequestWithoutHuffman() {

  @Test public void readIndexedHeaderFieldInsidiousIndex() throws IOException {
    bytesIn.writeUtf8("www.example.com");
    bytesIn.writeByte(0x58); // == Literal indexed ==
  }
    assertEquals(2, hpackWriter.dynamicTableHeaderCount);
  }

  private void checkReadThirdRequestWithHuffman() {
  }
    // Indexed name (idx = 4) -> :path
      hpackReader.readHeaders();

    hpackReader.readHeaders();
    Header entry = hpackReader.dynamicTable[readerHeaderTableLength() - 2];
    bytesIn.writeByte(0x7f); // == Bad index! ==
  public void noEvictionOnDynamicTableSizeIncrease() throws IOException {
    assertBytes(10);
        ":scheme", "http",
        ":method", "GET",
    hpackReader.readHeaders();
  public void huffmanEncode() throws IOException {

package io.grpc.okhttp.internal.framed;
    hpackReader.readHeaders();
    return new Hpack.Reader(4096, source);


    entry = hpackReader.dynamicTable[readerHeaderTableLength() - 2];
    assertEquals(4096, hpackReader.maxDynamicTableByteCount());
    // decodes to www.example.com which is length 15

    checkReadSecondRequestWithoutHuffman();
    checkEntry(entry, "custom-key", "custom-header", 55);
  @Test
            "custom-foo", "custom-header",
    bytesIn.writeByte(0x08); // Literal value (len = 8)

  }
      bytesIn.writeByte(0x0d); // Literal value (len = 13)
        headerEntries(
    List<Header> headerBlock = headerEntries("custom-key", "custom-header");

    bytesIn.writeByte(0x1f);
        10, 'c', 'u', 's', 't', 'o', 'm', '-', 'k', 'e', 'y',
  public void manyDynamicTableSizeChanges() throws IOException {

    assertEquals(52, hpackReader.dynamicTableByteCount);
    bytesIn.writeByte(0x0a); // Literal name (len = 10)
    hpackWriter.resizeHeaderTable(currentSize);
    // [  3] (s =  57) :authority: www.example.com
    // Indexed name (idx = 24) -> cache-control
    bytesIn.writeByte(0x40); // Never indexed
    Header entry = hpackReader.dynamicTable[readerHeaderTableLength() - 1];
  }
    bytesIn.writeByte(0x1f);
    hpackReader.readHeaders();
   *
import static okio.ByteString.decodeHex;
      bytesIn.writeUtf8("custom-header");
        ":authority", "www.example.com",
    assertEquals(headerEntries(
  }

    // Table size: 57
    assertBytes(0x40,

      newReader(byteStream(0, 3, 'F', 'o', 'o', 3, 'B', 'a', 'R')).readHeaders();

    assertEquals(3, hpackReader.dynamicTableHeaderCount);
    bytesIn.writeByte(0x0a); // Literal name (len = 10)
  @Test
    assertEquals(110, hpackReader.dynamicTableByteCount);
    bytesIn.writeByte(0xbe); // Indexed name and value (idx = 63)
    // Decoded header list:
  @Test
    for (int i = 0; i < 256; i++) {
            "custom-key2", "custom-header");
  private void thirdRequestWithoutHuffman() {

  private Hpack.Reader newReader(Buffer source) {
    assertEquals(expected, actual);
    assertEquals(0, hpackReader.dynamicTableByteCount);


    assertBytes(0x82);
  }
  @Test public void readIndexedHeaderFieldTooLargeIndex() throws IOException {
  @Test
    bytesIn.writeByte(0x0d); // Literal value (len = 13)


  }
  private void checkReadFirstRequestWithoutHuffman() {
    assertEquals(1, hpackReader.dynamicTableHeaderCount);
  private ByteString intArrayToByteArray(int[] bytes) {

    hpackWriter.writeHeaders(headerEntries(":path", "/index.html"));
    // Indexed name (idx = 1) -> :authority
  }
    // idx = 2 -> :method: GET
    bytesIn.writeByte(0x0c); // Literal value (len = 12)
    hpackWriter.resizeHeaderTable(8192);
    // idx = 2 -> :method: GET
    bytesIn.writeByte(0x0a); // Literal name (len = 10)
    List<Header> headerBlock = headerEntries("cookie", new String(value));
    hpackWriter.writeHeaders(Arrays.asList(new Header("foo", "bar")));
    hpackWriter.writeHeaders(headerEntries("custom-key", "custom-header"));
import okio.Buffer;
    assertEquals(0, hpackReader.dynamicTableHeaderCount);
    // Decoded header list:
    assertEquals(2, hpackReader.dynamicTableHeaderCount);
    bytesIn.writeByte(0x44); // Indexed name (idx = 4) -> :path

    // Not buffered in header table.
    hpackWriter.resizeHeaderTable(4096);

    hpackWriter.resizeHeaderTable(16384);
        ":method", "GET",
    List<Header> headerBlock =
    assertEquals(ByteString.EMPTY, newReader(byteStream(0)).readByteString());

    bytesIn.writeByte(0x7e);
    bytesIn.writeByte(0x86); // Literal value Huffman encoded 6 bytes

        .writeByte(0x94) // 'foo' Huffman encoded.

    // Indexed name (idx = 4) -> :path
    hpackWriter.resizeHeaderTable(16384);
    assertEquals(2, hpackReader.dynamicTableHeaderCount);
    assertEquals(10, newReader(byteStream()).readInt(10, 31));
    checkReadThirdRequestWithoutHuffman();

        .readByteString();

    }
    bytesIn.writeUtf8("custom-key");
  }
  }
      fail();

      hpackReader.readHeaders();
    checkEntry(entry, ":authority", "www.example.com", 57);
    bytesIn.writeUtf8("/sample/path");
    assertEquals(headerEntries(
    hpackReader.readHeaders();
  private void thirdRequestWithHuffman() {

    bytesIn.writeByte(0x7F);
    Header entry = hpackReader.dynamicTable[readerHeaderTableLength() - 2];

 * You may obtain a copy of the License at

    bytesIn.writeByte(0xbf); // == Indexed - Add ==
  }
    bytesIn.writeByte(0x40); // Literal indexed
    bytesIn.writeByte(0x40);
    hpackReader.readHeaders();
    // Decoded header list:
    } catch (IOException e) {
        ":path", "/",
    bytesIn.writeByte(0x85); // == Indexed - Add ==


    try {
    assertBytes(0xbe);
  }
    checkEntry(entry, ":authority", "www.example.com", 57);

  public void incrementalIndexingWithDynamcTableIndexedName() throws IOException {


    // [  1] (s =  53) cache-control: no-cache
    hpackReader.readHeaders();
  @Test public void huffmanDecodingSupported() throws IOException {
    assertEquals(3, hpackReader.dynamicTableHeaderCount);
  public void writerEviction() throws IOException {
  public void readerEviction() throws IOException {
    bytesIn.writeByte(0x82); // == Indexed - Add ==
    entry = writer.dynamicTable[tableLength - 2];
    checkEntry(entry, "cache-control", "no-cache", 53);
    }

    hpackWriter.writeHeaders(headerEntries(":authority", "foo.com"));

    assertBytes(

    assertEquals(headerEntries(
    // Table size: 164
    hpackWriter = new Hpack.Writer(4096, false, bytesOut);

    assertEquals(1, hpackWriter.dynamicTableHeaderCount);
import org.junit.Before;
    bytesIn.writeByte(0x82); // == Indexed - Add ==
/*
    assertEquals(2, writer.dynamicTableHeaderCount);

    bytesIn.writeByte(0x8c); // Literal value Huffman encoded 12 bytes
        hpackReader.getAndResetHeaderList());
  /**


    bytesIn.writeByte(0x82); // == Indexed - Add ==

  }
    assertBytes(30);
    hpackReader.readHeaders();
    try {
    assertEquals(headerBlock, hpackReader.getAndResetHeaderList());
    hpackReader.readHeaders();
    List<Header> headerBlock = headerEntries(":path", "/sample/path");
  /** Header table backing array is initially 8 long, let's ensure it grows. */

    assertEquals(57, hpackReader.dynamicTableByteCount);
   * http://tools.ietf.org/html/draft-ietf-httpbis-header-compression-12#appendix-C.4

    // Table size: 110
  @Test
   */
            "custom-bar", "custom-header",
    checkEntry(entry, "custom-bar", "custom-header", 55);

        ":scheme", "http",

  public void dynamicTableIndexedHeader() throws IOException {
    bytesIn.writeByte(0xe2);
    // idx = 7 -> :scheme: http
    bytesIn.writeByte(0x40); // Literal indexed
    try {
      assertEquals("PROTOCOL_ERROR response malformed: mixed case name: Foo", e.getMessage());

    bytesIn.writeAll(bytesOut);

    assertBytes(0xbe);
        ":scheme", "http",

  private Hpack.Reader hpackReader;
      bytesIn.writeByte(0x0a); // Literal name (len = 10)
    assertEquals(headerEntries(
    bytesIn.writeByte(0x00); // Literal indexed
    bytesIn.writeUtf8("Basic");
    hpackWriter.writeHeaders(headerEntries(":scheme", "http"));
    assertEquals(0, hpackReader.maxDynamicTableByteCount());
    // Indexed name (idx = 4) -> :path
  @Test

  private void secondRequestWithoutHuffman() {
    bytesIn.writeByte(0x10); // Never indexed
    hpackReader.readHeaders();

    assertEquals(10, newReader(byteStream()).readInt(0xe0 | 10, 31));
    entry = hpackReader.dynamicTable[readerHeaderTableLength() - 1];
    return result;
    checkEntry(entry, ":path", "www.example.com", 52);

    bytesIn.writeByte(0x0a); // Literal name (len = 10)

        "cache-control", "no-cache"), hpackReader.getAndResetHeaderList());
        "custom-key", "custom-value"), hpackReader.getAndResetHeaderList());
    entry = hpackReader.dynamicTable[readerHeaderTableLength() - 1];
    bytesIn.writeByte(0x18);

  }
    // list, it cannot be removed from it. Hence, foo is here.

  }

    bytesIn.writeByte(0x84); // == Indexed - Add ==

    hpackReader.readHeaders();
    bytesIn.writeByte(0x04); // == Literal not indexed ==

    hpackWriter.writeInt(1337, 31, 0);
  public void incrementalIndexingWithAuthorityPseudoHeader() throws IOException {
    checkEntry(entry, "cache-control", "no-cache", 53);
        headerEntries(
      assertEquals("Header index too large 78", e.getMessage());
  }

    List<Header> headerBlock =
    // Indexed name (idx = 4) -> :authority

    hpackWriter.writeInt(0, 31, 0);

    ByteString expected = new Buffer()

  public void readLiteralHeaderWithIncrementalIndexingStaticName() throws IOException {
    // idx = 6 -> :scheme: http

    // [  2] (s =  53) cache-control: no-cache
        ":scheme", "http",
        .writeByte(0xE7)
    // [  1] (s =  57) :authority: www.example.com
  }
    checkEntry(entry, "custom-key", "custom-header", 55);
            "custom-baz", "custom-header");
        .writeByte('b')
    hpackReader.readHeaders();
    bytesIn.writeByte(0x0f); // Literal value (len = 15)
    bytesIn.writeUtf8("custom-baz");

    bytesIn.writeUtf8("/sample/path");
    assertEquals(1, hpackWriter.dynamicTableHeaderCount);
  }
        13, 'c', 'u', 's', 't', 'o', 'm', '-', 'h', 'e', 'a', 'd', 'e', 'r');
    secondRequestWithoutHuffman();

    hpackWriter.writeHeaders(headerEntries(":path", "/"));
    bytesIn.writeUtf8("custom-key");
      fail();
        ":path", "/",
  @Test public void setMaxDynamicTableToZeroDoesNotClearHeaderList() throws IOException {
  /**
    bytesIn.writeByte(0x20); // Dynamic table size update (size = 0).
    assertEquals(2, hpackWriter.dynamicTableHeaderCount);


    bytesIn.writeByte(0x0d); // Literal value (len = 13)
            "custom-key", "custom-header",
  }
    }
    hpackWriter.writeHeaders(Arrays.asList(new Header("far", "boo")));
    // idx = 7 -> :scheme: http
    assertEquals(0, hpackReader.dynamicTableHeaderCount);
  private void checkReadFirstRequestWithHuffman() {
    bytesIn.writeByte(0x40); // Literal indexed
        0x40, 3, 'f', 'o', 'o', 3, 'b', 'a', 'r');
    assertEquals(0, newReader(byteStream()).readInt(0, 31));
  @Test public void prefixMaskMinusOne() throws IOException {
}
        ":path", "/index.html",
    bytesIn.writeByte(0x40); // Literal indexed
    assertEquals(headerEntries("custom-key", "custom-header"), hpackReader.getAndResetHeaderList());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return new Buffer().write(intArrayToByteArray(bytes));


 * See the License for the specific language governing permissions and

    // idx = 2 -> :method: GET
    hpackReader.readHeaders();

    bytesIn.write(decodeHex("f1e3c2e5f23a6ba0ab90f4ff"));
    Header entry = writer.dynamicTable[tableLength - 1];
        ":authority", "www.example.com",
    hpackWriter.writeHeaders(headerEntries(":authority", "bar.com"));
    hpackReader.readHeaders();
  @Test public void writeMultibyteInt() throws IOException {
    hpackWriter.resizeHeaderTable(2048);

    assertEquals(headerBlock, hpackReader.getAndResetHeaderList());
    assertBytes(0x41, 7, 'b', 'a', 'r', '.', 'c', 'o', 'm');
    assertEquals(0, hpackWriter.dynamicTableHeaderCount);
      fail();
  }

  @Test public void literalHeaderFieldNeverIndexedNewName() throws IOException {
  }
    assertEquals(1, hpackReader.dynamicTableHeaderCount);
    assertEquals(headerEntries("custom-key", "custom-header"), hpackReader.getAndResetHeaderList());
    bytesIn.writeUtf8("custom-header");
    secondRequestWithHuffman();
    assertEquals(0, hpackReader.dynamicTableHeaderCount);

    bytesIn.write(decodeHex("e1ffffff07")); // count = -2147483648
    bytesIn.writeByte(0x06); // Literal value (len = 6)
    hpackWriter.resizeHeaderTable(8192);
    assertEquals(1, hpackWriter.dynamicTableHeaderCount);
    bytesIn.writeByte(0xbe); // == Indexed - Add ==
    assertEquals(0, hpackWriter.dynamicTableHeaderCount);


  @Test public void literalHeaderFieldWithoutIndexingIndexedName() throws IOException {


 *
    assertEquals(null, hpackReader.dynamicTable[readerHeaderTableLength() - 1]);
    hpackWriter = new Hpack.Writer(4096, true, bytesOut);
    assertEquals(1, hpackWriter.dynamicTableHeaderCount);
  @Test
    Header entry = hpackWriter.dynamicTable[hpackWriter.dynamicTable.length - 1];
  private void checkReadSecondRequestWithoutHuffman() {
  @Test public void largeHeaderValue() throws IOException {
    bytesIn.writeUtf8("custom-header");
    bytesIn.writeUtf8("custom-key");
  private void firstRequestWithHuffman() {

  @Test public void readSingleByteInt() throws IOException {
  @Test
    assertBytes(0xbe);
    assertEquals(1, hpackWriter.dynamicTableHeaderCount);
  @Test public void tooLargeToHPackIsStillEmitted() throws IOException {
    try {
    hpackReader.readHeaders();
  @Test public void writeSingleByteInt() throws IOException {
      hpackReader.readHeaders();

    assertBytes(0xbe);

  @Test public void prefixMask() throws IOException {
    bytesIn.writeByte(0x0a); // Literal name (len = 10)
    bytesIn.writeUtf8("no-cache");
  // Example taken from twitter/hpack DecoderTest.testIllegalIndex
  @Test
    return hpackReader.dynamicTable.length;
    bytesIn.writeByte(0x0a); // Literal name (len = 10)
        ":scheme", "https",

    bytesIn.writeByte(0x05); // Literal value (len = 5)


    assertEquals(bytesIn, bytesOut);
    bytesIn.writeByte(0x3f); // encode size 4096
  @Test public void readHeaderTableStateChangeInsidiousMaxHeaderByteCount() throws IOException {

    assertBytes(0);

    assertEquals(0, hpackWriter.dynamicTableHeaderCount);
    bytesIn.writeByte(0x0a); // Literal name (len = 10)
    hpackWriter.writeByteString(ByteString.encodeUtf8(""));
    bytesIn.writeByte(0xbf); // == Indexed - Add ==
    assertEquals(0, hpackWriter.dynamicTableHeaderCount);
    assertEquals(2, hpackWriter.dynamicTableHeaderCount);

      fail();
import java.util.ArrayList;


  }
    assertEquals(1, hpackReader.dynamicTableHeaderCount);
    checkEntry(entry1, "custom-bar", "custom-header", 55);
    // [  2] (s =  53) cache-control: no-cache

  // Example taken from twitter/hpack DecoderTest.testUnusedIndex
  @Test

    assertEquals(0, hpackReader.dynamicTableHeaderCount);
      fail();
    bytesIn.writeByte(0x0a); // Literal name (len = 10)
    Header entry = hpackReader.dynamicTable[readerHeaderTableLength() - 3];
  }
    bytesIn.writeUtf8("custom-header");
  @Test public void staticHeaderIsNotCopiedIntoTheIndexedTable() throws IOException {
    assertBytes(0xe0 | 10);
    hpackWriter.writeInt(10, 31, 0xe0);
    hpackWriter.resizeHeaderTable(1048576);
    bytesIn.writeByte(0x40); // Literal indexed
    assertEquals(headerEntries("custom-key", "custom-header"), hpackReader.getAndResetHeaderList());
            "custom-baz", "custom-header");

    assertBytes(0x85);
  public void dynamicTableEvictionWhenSizeLowered() throws IOException {


    hpackWriter.writeHeaders(headerEntries(":authority", "foo.com"));
    Header entry = hpackReader.dynamicTable[readerHeaderTableLength() - 1];
  @Test
    bytesIn.writeByte(0x0d); // Literal value (len = 13)
  public void literalHeaderFieldWithIncrementalIndexingNewName() throws IOException {
  }
    // Indexed name (idx = 4) -> :authority
    assertEquals(2, hpackWriter.dynamicTableHeaderCount);

    bytesIn.writeByte(0x00); // Not indexed
    assertBytes(0xe0 | 31, 154, 10);
        .writeByte('a')
    bytesIn.writeByte(0x0d); // Literal value (len = 13)
    // Set to only support 110 bytes (enough for 2 headers).
    Arrays.fill(value, '!');
    assertBytes(0x40, 3, 'f', 'o', 'o', 3, 'b', 'a', 'r');

    bytesIn.writeByte(0x88); // Literal name Huffman encoded 8 bytes
    bytesIn.writeUtf8("custom-key");
  }


        .writeByte(0x82) // String literal is Huffman encoded (len = 2).
    assertEquals(headerBlock, hpackReader.getAndResetHeaderList());
    try {


  private void firstRequestWithoutHuffman() {
    bytesIn.writeByte(0x84); // == Indexed - Add ==
    assertEquals(1, hpackWriter.dynamicTableHeaderCount);
    // idx = 2 -> :method: GET
  }
    bytesIn.writeByte(0x0d); // Literal value (len = 13)
    assertEquals(0, hpackWriter.dynamicTableHeaderCount);

    // idx = 7 -> :scheme: http
  private void checkEntry(Header entry, String name, String value, int size) {

    bytesIn.writeByte(0x40); // Literal indexed

  }

    // Indexed name (idx = 62) -> :authority: www.example.com
    // Lots of headers need more room!
        hpackReader.getAndResetHeaderList());

    bytesIn.writeByte(0x7d); // == Literal indexed ==
    hpackWriter.writeInt(30, 31, 0);
  private static List<Header> headerEntries(String... elements) {
  }
   */
  private Buffer byteStream(int... bytes) {
  }
    assertEquals(bytesIn, bytesOut);
    hpackWriter.writeInt(10, 31, 0);
    assertEquals(57, hpackReader.dynamicTableByteCount);
    bytesIn.writeByte(0x0a); // Literal name (len = 10)
    // idx = 6 -> :path: /
    // idx = 7 -> :scheme: https
    // idx = 7 -> :scheme: http
    thirdRequestWithHuffman();
    assertBytes(31, 154, 10);
    // No more dynamic table updates should be emitted.
    assertEquals(0, hpackWriter.dynamicTableHeaderCount);

    }
        0x3F, 0xE1, 0xF, // Dynamic table size update (size = 2048).
    assertEquals(headerEntries(
    assertEquals(headerBlock, hpackReader.getAndResetHeaderList());
    Header entry = hpackReader.dynamicTable[readerHeaderTableLength() - 1];
        0x3F, 0xE1, 0x3F, // Dynamic table size update (size = 8192).
    hpackWriter.resizeHeaderTable(0);
 * limitations under the License.

            "custom-key1", "custom-header",
    checkEntry(entry, ":authority", "www.example.com", 57);
    // idx = 4 -> :path: /
    ByteString actual = bytesOut.readByteString();
    // [  1] (s =  53) cache-control: no-cache

    hpackReader.readHeaders();
import okio.ByteString;

    try {
  }
    bytesIn.writeByte(0x58); // == Literal indexed ==
            "custom-key1", "custom-header",
      hpackReader.readHeaders();

    bytesIn.writeByte(0x0d); // Literal value (len = 13)

    assertBytes(0x40, 3, 'f', 'a', 'r', 3, 'b', 'o', 'o');
    hpackReader.headerTableSizeSetting(1);
    bytesIn.writeShort(0xff00); // == Indexed - Add idx = 127
        0x40, 3, 'f', 'o', 'o', 3, 'b', 'a', 'r');
    bytesIn.writeUtf8("custom-key");
    checkReadThirdRequestWithHuffman();

  }
    for (int i = 0; i < bytes.length; i++) {



    checkEntry(entry, "cache-control", "no-cache", 53);

    bytesIn.writeByte(0x86); // == Indexed - Add ==

  }
    bytesIn.writeByte(0x0d); // Literal value (len = 13)
    // Once a header field is decoded and added to the reconstructed header


    hpackWriter.writeHeaders(Arrays.asList(new Header("foo", "bar")));
    // idx = 6 -> :path: /
      bytesIn.writeByte(0x40); // Literal indexed
    bytesIn.writeUtf8("custom-bar");

  }

  public void shrinkDynamicTableSize() throws IOException {
   * HPACK has a max header table size, which can be smaller than the max header message.

    hpackWriter.writeInt(1337, 31, 0xe0);
  }
  /**
        ":path", "/index.html",
    hpackWriter.writeHeaders(headerEntries(":method", "POST"));
import java.util.List;


    // idx = 2 -> :method: GET
 *

    bytesIn.writeByte(0x82); // == Indexed - Add ==

    assertEquals(0, hpackReader.maxDynamicTableByteCount());
  }

    assertEquals(bytesIn, bytesOut);
  public void doNotIndexPseudoHeaders() throws IOException {
  @Test public void emptyHeaderName() throws IOException {

        0x20, // Dynamic size update (size = 0).
    hpackReader.readHeaders();


    bytesIn.writeByte(0x3F); // Dynamic table size update (size = 55).
    bytesIn.writeUtf8("custom-header");

  @Test public void max31BitValue() throws IOException {
   * Variable-length quantity special cases strings which are longer than 127
   * http://tools.ietf.org/html/draft-ietf-httpbis-header-compression-12#appendix-C.2.1
   * http://tools.ietf.org/html/draft-ietf-httpbis-header-compression-12#appendix-C.2.2
    // Use a new Writer because we don't support change the dynamic table
    bytesIn.writeByte(0x86); // == Indexed - Add ==
    bytesIn.writeUtf8("www.example.com");
    checkEntry(entry, "custom-key", "custom-header", 55);
    assertBytes(0x84);
    thirdRequestWithoutHuffman();
    // idx = 2 -> :method: GET
    bytesIn.writeByte(0x0a); // Literal name (len = 10)
    assertEquals(0, hpackReader.dynamicTableHeaderCount);
    // [  1] (s =  54) custom-key: custom-value
        ":authority", "www.example.com",
  }
    // idx = 4 -> :path: /
    bytesIn.writeUtf8("custom-header");
    bytesIn.writeByte(0x3F); // Dynamic table size update (size = 110).
    bytesIn.writeByte(0x82); // == Indexed - Add ==
    assertEquals(0, hpackWriter.dynamicTableHeaderCount);
  }
    hpackWriter.writeHeaders(headerEntries("foo", "bar"));

    // idx = 2 -> :method: GET
  @Test public void zero() throws IOException {
  @Test public void readIndexedHeaderFieldFromStaticTableWithoutBuffering() throws IOException {
    assertEquals(1, hpackWriter.dynamicTableHeaderCount);

    bytesIn.writeByte(0x40); // Never indexed
    bytesIn.writeByte(0x20);



  }
    bytesIn.writeByte(0x82); // == Indexed - Add ==
    bytesIn.writeByte(0x87); // == Indexed - Add ==


    bytesIn.writeByte(0xE1);
  }
    bytesIn.writeByte(0x82); // == Indexed - Add ==
    bytesIn.writeByte(0x21); // Dynamic table size update (size = 1).
    bytesIn.writeByte(0x14); // == Literal never indexed ==

    hpackWriter.writeHeaders(Arrays.asList(new Header("foo", "bar")));
  @Test public void readMultibyteInt() throws IOException {
 * Copyright (C) 2013 Square, Inc.
  @Test
  }
    List<Header> headerBlock =
    hpackWriter.writeHeaders(headerEntries(":method", "PUT"));
    assertEquals(2, hpackWriter.dynamicTableHeaderCount);
  private void secondRequestWithHuffman() {
    bytesIn.writeByte(0x0d); // Literal value (len = 13)

  }


    // Decoded header list:
    bytesIn.writeByte(0x0a); // Literal name (len = 10)
    bytesIn.writeUtf8("custom-foo");
      assertEquals("Invalid dynamic table size update -2147483648", e.getMessage());
        ":authority", "www.example.com"), hpackReader.getAndResetHeaderList());
    assertEquals(1, hpackWriter.dynamicTableHeaderCount);
            "custom-key", "custom-header");
    bytesIn.writeByte(0x85); // == Indexed - Add ==
    // idx = 5 -> :path: /index.html
    bytesIn.writeUtf8("custom-foo");


      fail();
@RunWith(JUnit4.class)
    bytesIn.writeUtf8("custom-value");
    entry = hpackReader.dynamicTable[readerHeaderTableLength() - 2];
        ":method", "GET",
    // idx = 63 -> :authority: www.example.com
    hpackReader.readHeaders();
    assertBytes(

    bytesIn.writeByte(0x84); // == Indexed - Add ==
    hpackWriter.writeHeaders(headerEntries("foo", "bar1"));
  public void noDynamicTableSizeUpdateWhenSizeIsEqual() throws IOException {

