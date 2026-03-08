
 * {@code ChannelCredentials} which use per-RPC {@link CallCredentials}. If the {@code
  }
 * Unless required by applicable law or agreed to in writing, software
/**
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
 *
  public static ChannelCredentials create(
  }
    return channelCredentials;
  }
  }

 * you may not use this file except in compliance with the License.

 * Copyright 2020 The gRPC Authors
      ChannelCredentials channelCreds, CallCredentials callCreds) {

 */
  public ChannelCredentials getChannelCredentials() {
  private final CallCredentials callCredentials;
import com.google.common.base.Preconditions;
 * limitations under the License.
  }

  private CompositeChannelCredentials(ChannelCredentials channelCreds, CallCredentials callCreds) {
    return channelCredentials.withoutBearerTokens();
 * CallCredentials} does not override another.
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");

public final class CompositeChannelCredentials extends ChannelCredentials {
 * composite credential), then all of the {@code CallCredentials} should be used; one {@code
    return new CompositeChannelCredentials(channelCreds, callCreds);
 * ChannelCredentials} has multiple {@code CallCredentials} (e.g., a composite credential inside a
 *
 * See the License for the specific language governing permissions and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    this.channelCredentials = Preconditions.checkNotNull(channelCreds, "channelCreds");
  public ChannelCredentials withoutBearerTokens() {
 * You may obtain a copy of the License at
    this.callCredentials = Preconditions.checkNotNull(callCreds, "callCreds");
    return callCredentials;
package io.grpc;
  private final ChannelCredentials channelCredentials;
}

  @Override

  public CallCredentials getCallCredentials() {
/*
