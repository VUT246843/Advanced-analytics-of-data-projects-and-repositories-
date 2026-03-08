  }
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Override
  @Override
import io.grpc.ChannelCredentials;
 * Copyright 2022 The gRPC Authors

  private static final String CREDS_NAME = "google_default";
  @Override
 * A wrapper class that supports {@link GoogleDefaultChannelCredentials} for
  }
 * you may not use this file except in compliance with the License.
package io.grpc.xds.internal;
import io.grpc.alts.GoogleDefaultChannelCredentials;
  protected String getName() {
 *
 * limitations under the License.
 *
 * You may obtain a copy of the License at
  protected ChannelCredentials newChannelCredentials(Map<String, ?> jsonConfig) {
 *
 */

  }
 */
    return true;

public final class GoogleDefaultXdsCredentialsProvider extends XdsCredentialsProvider {
/*
/**
}

    return GoogleDefaultChannelCredentials.create();
 * Unless required by applicable law or agreed to in writing, software

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

import io.grpc.xds.XdsCredentialsProvider;
  public boolean isAvailable() {
 * See the License for the specific language governing permissions and
import java.util.Map;
    return 5;
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
    return CREDS_NAME;

 * Xds by implementing {@link XdsCredentialsProvider}.
  public int priority() {
