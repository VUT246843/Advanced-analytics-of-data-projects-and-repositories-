
      throw new IllegalArgumentException("At least one credential is required");
 * limitations under the License.
}
import static java.util.Collections.unmodifiableList;
    }
 *
 * Unless required by applicable law or agreed to in writing, software
public final class ChoiceChannelCredentials extends ChannelCredentials {
  public static ChannelCredentials create(ChannelCredentials... creds) {


   * @throws IllegalArgumentException if no creds are provided
  /** Non-empty list of credentials, in preference order. */
    return creds;
 * Copyright 2020 The gRPC Authors
    return new ChoiceChannelCredentials(unmodifiableList(new ArrayList<>(Arrays.asList(creds))));
/**
  private ChoiceChannelCredentials(List<ChannelCredentials> creds) {
  }

 * preference order.
  public List<ChannelCredentials> getCredentialsList() {
 * you may not use this file except in compliance with the License.
 */
import java.util.List;
import java.util.Arrays;
 * distributed under the License is distributed on an "AS IS" BASIS,
package io.grpc;

 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0
   *
import java.util.ArrayList;
   */
    for (ChannelCredentials cred : creds) {
 * Provides a list of {@link ChannelCredentials}, where any one may be used. The credentials are in
    this.creds = creds;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at

      credsWithoutTokens.add(cred.withoutBearerTokens());
    return new ChoiceChannelCredentials(unmodifiableList(credsWithoutTokens));
  }
   * Constructs with the provided {@code creds} as options, with preferred credentials first.
      if (cred == null) {
 * Licensed under the Apache License, Version 2.0 (the "License");
    if (creds.length == 0) {
    for (ChannelCredentials cred : creds) {
  private final List<ChannelCredentials> creds;
  public ChannelCredentials withoutBearerTokens() {
    }
 *
  @Override
 */
    List<ChannelCredentials> credsWithoutTokens = new ArrayList<>();
    }
  }
  /**
  }

 *
      }
/*
        throw new NullPointerException();
