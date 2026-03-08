    Map<String, Object> obj = new LinkedHashMap<>();
/**
      case BEGIN_ARRAY:
    }
        throw new IllegalStateException("Bad token: " + jr.getPath());
    }
import java.util.Map;
  }
import com.google.gson.stream.JsonToken;
        logger.log(Level.WARNING, "Failed to close", e);
 */
import java.io.IOException;
      try {
      default:

import java.util.Collections;
    checkState(jr.peek() == JsonToken.END_ARRAY, "Bad token: " + jr.getPath());
    }
 */
      array.add(value);

    switch (jr.peek()) {
    return Collections.unmodifiableList(array);
 * Licensed under the Apache License, Version 2.0 (the "License");
   */
    return null;
  private static Object parseRecursive(JsonReader jr) throws IOException {
  }
import java.util.logging.Level;
    List<Object> array = new ArrayList<>();
   * found.
    while (jr.hasNext()) {
 *
    jr.endArray();
 * Unless required by applicable law or agreed to in writing, software
  private static final Logger logger = Logger.getLogger(JsonParser.class.getName());
    jr.beginObject();
  private static Map<String, ?> parseJsonObject(JsonReader jr) throws IOException {

 * Copyright 2018 The gRPC Authors
    try {
import static com.google.common.base.Preconditions.checkState;

/*
  /**
import java.util.ArrayList;
    jr.nextNull();
public final class JsonParser {
      case NULL:
    checkState(jr.peek() == JsonToken.END_OBJECT, "Bad token: " + jr.getPath());

import com.google.gson.stream.JsonReader;
package io.grpc.internal;
      obj.put(name, value);
  private static Void parseJsonNull(JsonReader jr) throws IOException {
import java.util.List;
   * {@code String}, {@code Double}, {@code Boolean}, or {@code null}. Fails if duplicate names
        return parseJsonObject(jr);
      }
import java.io.StringReader;
      } catch (IOException e) {
      case NUMBER:
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
    return Collections.unmodifiableMap(obj);
    }
import java.util.LinkedHashMap;
    checkState(jr.hasNext(), "unexpected end of JSON");

      case STRING:
}import java.util.logging.Logger;

      String name = jr.nextName();
 *
  }
    } finally {
      case BEGIN_OBJECT:
      Object value = parseRecursive(jr);
 * distributed under the License is distributed on an "AS IS" BASIS,
    jr.beginArray();
  }
        return parseJsonNull(jr);
 * you may not use this file except in compliance with the License.
 *
  private static List<?> parseJsonArray(JsonReader jr) throws IOException {
      case BOOLEAN:
 * limitations under the License.
      checkArgument(!obj.containsKey(name), "Duplicate key found: %s", name);
    JsonReader jr = new JsonReader(new StringReader(raw));

  public static Object parse(String raw) throws IOException {
 * Parses JSON with as few preconceived notions as possible.
   * Parses a json string, returning either a {@code Map<String, ?>}, {@code List<?>},


        return jr.nextString();
 * See the License for the specific language governing permissions and
  private JsonParser() {}
      return parseRecursive(jr);
        return parseJsonArray(jr);
        return jr.nextBoolean();
    jr.endObject();
    while (jr.hasNext()) {
        jr.close();
 * You may obtain a copy of the License at
import static com.google.common.base.Preconditions.checkArgument;
      Object value = parseRecursive(jr);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

        return jr.nextDouble();
