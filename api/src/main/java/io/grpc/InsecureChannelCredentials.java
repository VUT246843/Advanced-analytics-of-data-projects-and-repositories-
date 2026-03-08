 *

 * you may not use this file except in compliance with the License.
 */
    return new InsecureChannelCredentials();

 * You may obtain a copy of the License at
/** No client identity, authentication, or encryption is to be used. */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Unless required by applicable law or agreed to in writing, software
  public ChannelCredentials withoutBearerTokens() {
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Override
  }
 * Copyright 2020 The gRPC Authors
 * See the License for the specific language governing permissions and


 * limitations under the License.
 *
    return this;
package io.grpc;
  public static ChannelCredentials create() {
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
  }
  private InsecureChannelCredentials() {}
 *     http://www.apache.org/licenses/LICENSE-2.0
}
public final class InsecureChannelCredentials extends ChannelCredentials {
/*
