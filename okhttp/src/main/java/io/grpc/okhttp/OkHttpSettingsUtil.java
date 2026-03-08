  public static void set(Settings settings, int id, int value) {
    return settings.get(id);


/**
 *
 * See the License for the specific language governing permissions and
  public static final int MAX_HEADER_LIST_SIZE = Settings.MAX_HEADER_LIST_SIZE;
 * you may not use this file except in compliance with the License.
 * Copyright 2014 The gRPC Authors
 *
  }
import io.grpc.okhttp.internal.framed.Settings;
  public static final int MAX_CONCURRENT_STREAMS = Settings.MAX_CONCURRENT_STREAMS;
  public static boolean isSet(Settings settings, int id) {
 * A utility class help gRPC get/set the necessary fields of OkHttp's Settings.
    settings.set(id, 0, value);
    return settings.isSet(id);
  }
}
package io.grpc.okhttp;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
 */

 */

 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
 *     http://www.apache.org/licenses/LICENSE-2.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *

 * distributed under the License is distributed on an "AS IS" BASIS,
  public static final int INITIAL_WINDOW_SIZE = Settings.INITIAL_WINDOW_SIZE;
/*
  public static final int ENABLE_PUSH = Settings.ENABLE_PUSH;

  public static int get(Settings settings, int id) {
  }
class OkHttpSettingsUtil {
