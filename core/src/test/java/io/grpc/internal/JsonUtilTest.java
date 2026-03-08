      JsonUtil.getNumberAsInteger(map, "key_string_six");
          .isEqualTo("value 'null' for key 'key' in '{key=null}' is not object");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

      assertThat(e).hasMessageThat().isEqualTo("Number expected to be long: 5.5");
    assertThat(JsonUtil.getNumberAsLong(map, "key_number_1")).isEqualTo(1L);
    } catch (RuntimeException e) {
 *
import java.util.HashMap;
    assertThat(JsonUtil.getNumberAsFloat(map, "key_string_2.0")).isEqualTo(2F);
}
      JsonUtil.getNumberAsLong(map, "key_string_six");
 * Licensed under the Apache License, Version 2.0 (the "License");
          "value 'NaN' for key 'key_string_nan' is not an integer");
    Map<String, Object> map = new HashMap<>();
package io.grpc.internal;

    assertThat(JsonUtil.getNumberAsDouble(map, "key_string_infinity")).isPositiveInfinity();
    assertThat(JsonUtil.getNumberAsFloat(map, "key_number_7")).isEqualTo(7F);
    assertThat(JsonUtil.getNumberAsFloat(map, "key_string_infinity")).isPositiveInfinity();
 *
    assertThat(JsonUtil.getNumberAsFloat(map, "key_string_minus_infinity")).isNegativeInfinity();
      assertThat(e).hasMessageThat().isEqualTo(

    assertThat(JsonUtil.getNumberAsLong(map, "key_nonexistent")).isNull();
    map.put("key_string_3", "3");
      fail("expecting to throw but did not");
      fail("expecting to throw but did not");
      JsonUtil.getObject(mapWithNullValue, "key");
    try {
      assertThat(e).hasMessageThat().isEqualTo(
          "value '2.0' for key 'key_string_2.0' is not an integer");
  @Test

          "value 'six' for key 'key_string_six' is not a double");
    } catch (ClassCastException e) {
 * Unless required by applicable law or agreed to in writing, software
    assertThat(JsonUtil.getNumberAsLong(map, "key_string_3")).isEqualTo(3L);
    try {
      fail("expecting to throw but did not");
    assertThat(JsonUtil.getNumberAsDouble(map, "key_number_5.5")).isEqualTo(5.5D);

      JsonUtil.getNumberAsLong(map, "key_string_nan");
      fail("expecting to throw but did not");
          "string value 'six' for key 'key_string_six' cannot be parsed as a float");
    try {
/** Tests for {@link JsonUtil}. */
    try {
    map.put("key_string_minus_infinity", "-Infinity");
      JsonUtil.getNumberAsInteger(map, "key_string_nan");
    assertThat(JsonUtil.getNumberAsFloat(map, "key_string_3")).isEqualTo(3F);
      fail("expecting to throw but did not");
    assertThat(JsonUtil.getNumberAsDouble(map, "key_string_minus_infinity")).isNegativeInfinity();
    }

      fail("expecting to throw but did not");
    assertThat(JsonUtil.getNumberAsFloat(map, "key_string_exponent")).isEqualTo(2.998e8F);
import org.junit.runners.JUnit4;
 * You may obtain a copy of the License at
    assertThat(JsonUtil.getNumberAsFloat(map, "key_string_minus_zero")).isZero();
    try {
    assertThat(JsonUtil.getNumberAsDouble(map, "key_string_3")).isEqualTo(3D);
    map.put("key_string_minus_zero", "-0");
import java.util.Collections;
      JsonUtil.getNumberAsLong(map, "key_string_2.0");
/*
          "value 'six' for key 'key_string_six' is not a long integer");
    } catch (RuntimeException e) {
      fail("expecting to throw but did not");
    }
    }
    map.put("key_string_nan", "NaN");
      assertThat(e).hasMessageThat().isEqualTo(
      assertThat(e).hasMessageThat().isEqualTo(
          "value true for key 'key_string_boolean' is not a float");
      fail("expecting to throw but did not");
      fail("expecting to throw but did not");
  public void getObject_mapExplicitNullValue() {
      assertThat(e).hasMessageThat().isEqualTo(
      JsonUtil.getNumberAsFloat(map, "key_string_six");

    assertThat(JsonUtil.getNumberAsLong(map, "key_string_minus_zero")).isEqualTo(0L);
    map.put("key_string_six", "six");
    assertThat(JsonUtil.getNumberAsInteger(map, "key_string_minus_zero")).isEqualTo(0);
public class JsonUtilTest {
 *

import java.util.Map;
    } catch (RuntimeException e) {
          "value 'NaN' for key 'key_string_nan' is not a long integer");
    assertThat(JsonUtil.getNumberAsDouble(map, "key_string_minus_zero")).isZero();

    assertThat(JsonUtil.getNumberAsDouble(map, "key_number_1")).isEqualTo(1D);
          "value 'six' for key 'key_string_six' is not an integer");
      assertThat(e).hasMessageThat().isEqualTo(
    assertThat(JsonUtil.getNumberAsDouble(map, "key_string_nan")).isNaN();
 */
      JsonUtil.getNumberAsLong(map, "key_number_5.5");
          "value '2.0' for key 'key_string_2.0' is not a long integer");
    } catch (RuntimeException e) {
    assertThat(JsonUtil.getNumberAsDouble(map, "key_string_exponent")).isEqualTo(2.998e8D);
    assertThat(JsonUtil.getNumberAsFloat(map, "key_nonexistent")).isNull();
 * Copyright 2021, gRPC Authors All rights reserved.
      assertThat(e).hasMessageThat().isEqualTo(
    assertThat(JsonUtil.getNumberAsInteger(map, "key_number_1")).isEqualTo(1);
    }
    } catch (RuntimeException e) {
      JsonUtil.getNumberAsInteger(map, "key_number_5.5");
 * you may not use this file except in compliance with the License.
      assertThat(e).hasMessageThat().isEqualTo(
      JsonUtil.getNumberAsDouble(map, "key_string_six");
    try {
    }
      fail("expecting to throw but did not");


    assertThat(JsonUtil.getNumberAsDouble(map, "key_string_2.0")).isEqualTo(2D);
  }
    try {
    } catch (RuntimeException e) {
    assertThat(JsonUtil.getNumberAsDouble(map, "key_nonexistent")).isNull();
    assertThat(JsonUtil.getNumberAsInteger(map, "key_string_3")).isEqualTo(3);
    map.put("key_number_5.5", 5.5D);
      assertThat(e).hasMessageThat().isEqualTo(
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
    } catch (RuntimeException e) {
      fail("expecting to throw but did not");

    Map<String, ?> mapWithNullValue = Collections.singletonMap("key", null);
import org.junit.Test;
    map.put("key_string_2.0", "2.0");
    }
      JsonUtil.getNumberAsFloat(map, "key_string_boolean");
 * distributed under the License is distributed on an "AS IS" BASIS,

    try {
import static com.google.common.truth.Truth.assertThat;
  public void getNumber() {
    } catch (RuntimeException e) {

import static org.junit.Assert.fail;

    }
    try {
    map.put("key_number_7", 7F);
    try {
      fail("ClassCastException expected");
    }
import org.junit.runner.RunWith;
      assertThat(e).hasMessageThat().isEqualTo("Number expected to be integer: 5.5");
@RunWith(JUnit4.class)
    }
    }
    } catch (RuntimeException e) {
    map.put("key_string_boolean", true);
 * limitations under the License.


    } catch (RuntimeException e) {
  }
    assertThat(JsonUtil.getNumberAsInteger(map, "key_nonexistent")).isNull();
    map.put("key_string_infinity", "Infinity");
    }
 * See the License for the specific language governing permissions and
    } catch (RuntimeException e) {
    map.put("key_string_exponent", "2.998e8");
    try {
    map.put("key_number_1", 1D);
      assertThat(e).hasMessageThat()
      JsonUtil.getNumberAsInteger(map, "key_string_2.0");
  @Test
    try {
    assertThat(JsonUtil.getNumberAsFloat(map, "key_string_nan")).isNaN();
