 *
import java.util.ArrayList;
 *     http://www.apache.org/licenses/LICENSE-2.0
  /** Non-empty list of credentials, in preference order. */
        throw new NullPointerException();
    }

import java.util.Collections;
 * distributed under the License is distributed on an "AS IS" BASIS,
/*
 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
  }
public final class ChoiceServerCredentials extends ServerCredentials {
  }
   * Constructs with the provided {@code creds} as options, with preferred credentials first.
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
}

    if (creds.length == 0) {
import java.util.Arrays;
 * Copyright 2020 The gRPC Authors
   *
  public List<ServerCredentials> getCredentialsList() {
 * you may not use this file except in compliance with the License.
  public static ServerCredentials create(ServerCredentials... creds) {
 * See the License for the specific language governing permissions and
/**
   */
    return creds;
    return new ChoiceServerCredentials(creds);
package io.grpc;
    }
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      if (cred == null) {
 */
  }
 * preference order.
 * limitations under the License.
      throw new IllegalArgumentException("At least one credential is required");
  private ChoiceServerCredentials(ServerCredentials... creds) {
      }
    for (ServerCredentials cred : creds) {
 * Provides a list of {@link ServerCredentials}, where any one may be used. The credentials are in

  private final List<ServerCredentials> creds;
   * @throws IllegalArgumentException if no creds are provided

import java.util.List;
 *
    this.creds = Collections.unmodifiableList(new ArrayList<>(Arrays.asList(creds)));


  /**
