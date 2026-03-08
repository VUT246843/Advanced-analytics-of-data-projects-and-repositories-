import java.nio.charset.Charset;
}
    return a == b || (a != null && a.equals(b));
 * Copyright (C) 2012 The Android Open Source Project
   */


      for (T b : second) {
  }

   * {@code second}. The returned elements are in the same order as in {@code first}.
    return result.toArray((T[]) Array.newInstance(arrayType, result.size()));
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
   * Returns an array containing containing only elements found in {@code first}  and also in
  public static final Charset UTF_8 = Charset.forName("UTF-8");
    return Collections.unmodifiableList(Arrays.asList(elements.clone()));
  public static boolean equal(Object a, Object b) {
        }
 *

        if (a.equals(b)) {
import java.lang.reflect.Array;

 * Unless required by applicable law or agreed to in writing, software
  public static <T> T[] intersect(Class<T> arrayType, T[] first, T[] second) {
  private static <T> List<T> intersect(T[] first, T[] second) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  /**
package io.grpc.okhttp.internal;
   * {@code second}. The returned elements are in the same order as in {@code first}.
  /** Returns true if two possibly-null objects are equal. */
import java.util.List;
/*
   * Returns a list containing containing only elements found in {@code first}  and also in
import java.util.ArrayList;
  /**

    return result;

import java.util.Arrays;
  }
 *      http://www.apache.org/licenses/LICENSE-2.0
    List<T> result = new ArrayList<>();
    for (T a : first) {
  private Util() {
  /** A cheap and type-safe constant for the UTF-8 Charset. */
      }
  /** Returns an immutable list containing {@code elements}. */
 * You may obtain a copy of the License at
          result.add(b);
  @SuppressWarnings("unchecked")
    List<T> result = intersect(first, second);
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  public static <T> List<T> immutableList(T[] elements) {
import java.util.Collections;

  }
/** Junk drawer of utility methods. */
 * limitations under the License.
 */
          break;
   */
  public static final String[] EMPTY_STRING_ARRAY = new String[0];
  }
 * Forked from OkHttp 2.5.0
public final class Util {
 * See the License for the specific language governing permissions and
 */
    }
 * you may not use this file except in compliance with the License.
 *
/*
