
package io.grpc.auth;
   * Converts a Google Auth Library {@link Credentials} to {@link CallCredentials}.
/*

}
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.

 * See the License for the specific language governing permissions and
 */
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
    return new GoogleAuthLibraryCallCredentials(creds);
import io.grpc.CallCredentials;
 * Copyright 2016 The gRPC Authors
 *
   * free to use the class name {@code CallCredentials} and pass the instance to other code, but the
  }
   * instance can't be called directly from code expecting stable behavior. See {@link
 * Licensed under the Apache License, Version 2.0 (the "License");
 * A utility class that converts other types of credentials to {@link CallCredentials}.

   */
   *
  private MoreCallCredentials() {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
  public static CallCredentials from(Credentials creds) {
 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.
   * CallCredentials}.
/**
  }
import com.google.auth.Credentials;
public final class MoreCallCredentials {
  /**
   * <p>Although this is a stable API, note that the returned instance's API is not stable. You are
