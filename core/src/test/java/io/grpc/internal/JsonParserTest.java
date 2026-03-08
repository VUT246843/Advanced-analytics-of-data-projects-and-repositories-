import org.junit.runner.RunWith;
import java.util.LinkedHashMap;
    assertEquals(Double.valueOf("1.2"), JsonParser.parse("1.2"));
  @Test
    assertThrows(EOFException.class, () -> JsonParser.parse("[1, 2, "));
  @Test
  }
import org.junit.runners.JUnit4;
  }
  }
 *
    assertThrows(MalformedJsonException.class, () -> JsonParser.parse("[1, 2, ]"));
  @Test
  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0

  public void objectMissingElement() {
import java.io.IOException;
 */
  }
 * Copyright 2018 The gRPC Authors
  @Test
 *
/**
import static org.junit.Assert.assertThrows;
  }

public class JsonParserTest {
}


import java.util.ArrayList;

 * Unless required by applicable law or agreed to in writing, software



  }
    assertEquals(null, JsonParser.parse("null"));
 * Tests for {@link JsonParser}.
    assertThrows(IllegalArgumentException.class, () -> JsonParser.parse("{\"hi\": 2, \"hi\": 3}"));
  @Test


  @Test

  }
    assertThrows(MalformedJsonException.class, () -> JsonParser.parse("{: 1"));


  public void objectEarlyEnd() {
import java.io.EOFException;
  @Test
  }
    assertEquals(Double.valueOf("9999999999"), JsonParser.parse("9999999999"));
  }
  public void intNumber() throws IOException {

  }
 * See the License for the specific language governing permissions and
 * limitations under the License.
  public void longNumber() throws IOException {

  }
  @Test
  public void emptyArray() throws IOException {
package io.grpc.internal;
 * you may not use this file except in compliance with the License.

  @Test
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Test

  @Test
    assertEquals(Double.valueOf("1"), JsonParser.parse("1"));
 *
    LinkedHashMap<String, Object> expected = new LinkedHashMap<>();

  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void doubleNumber() throws IOException {
  public void nanFails() {
  public void nullValue() throws IOException {

  }
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertEquals(new LinkedHashMap<String, Object>(), JsonParser.parse("{}"));
  @Test

  public void duplicate() {
    expected.put("hi", Double.valueOf("2"));
  public void booleanValue() throws IOException {
    assertEquals(new ArrayList<>(), JsonParser.parse("[]"));
  }
@RunWith(JUnit4.class)
import static org.junit.Assert.assertEquals;
  }
  @Test
  public void earlyEndArray() {
    assertThrows(MalformedJsonException.class, () -> JsonParser.parse("{foo:}"));
  public void objectStringName() throws IOException {
    assertEquals(true, JsonParser.parse("true"));
    assertThrows(MalformedJsonException.class, () -> JsonParser.parse("{1: "));
  public void objectNoName() {
    assertEquals(expected, JsonParser.parse("{\"hi\": 2}"));
/*
  public void arrayMissingElement() {
import org.junit.Test;
 */
 * You may obtain a copy of the License at
  public void emptyObject() throws IOException {
import com.google.gson.stream.MalformedJsonException;
    assertThrows(MalformedJsonException.class, () -> JsonParser.parse("NaN"));
