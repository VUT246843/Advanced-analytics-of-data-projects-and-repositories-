/*
 * you may not use this file except in compliance with the License.
 */
  /**
 *
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * processing arbitrary {@code ChannelCredentials}; the consumer of the credential (the channel)
 * implementation decision. Users should generally use the {@code ChannelCredentials} type for
   * @since 1.35.0
 * different from {@link CallCredentials}, which only provides client identity. They can also

   * that are safe from replay attacks (e.g., if the token is bound to the
 * must support each implementation explicitly and separately. Consumers are not required to support
 * You may obtain a copy of the License at
 * distributed under the License is distributed on an "AS IS" BASIS,
 * See the License for the specific language governing permissions and
   * channel's certificate).
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * {@code ChannelCredentials} instead of a concrete type to encourage this pattern. Concrete types
 * <em>must</em> at least fully support {@link ChoiceChannelCredentials}.
 *
 */

   *
   * this may strip only some of the CallCredentials, preserving call credentials
 * all types or even all possible configurations for types that are partially supported, but they
 * Copyright 2020 The gRPC Authors
 * {@code ChoiceChannelCredentials}!).
   */
 *
public abstract class ChannelCredentials {
 * Unless required by applicable law or agreed to in writing, software
/**
 * limitations under the License.
 * Represents a security configuration to be used for channels. There is no generic mechanism for
package io.grpc;
  public abstract ChannelCredentials withoutBearerTokens();
 * would only be used after {@code instanceof} checks (which must consider
 * variables instead of the concrete type. Freshly-constructed credentials should be returned as
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * influence types of encryption used and similar security configuration.
 * <p>The concrete credential type should not be relevant to most users of the API and may be an
}
 * <p>A {@code ChannelCredential} provides client identity and authenticates the server. This is
   * Returns the ChannelCredentials stripped of its CallCredentials. In the future,
