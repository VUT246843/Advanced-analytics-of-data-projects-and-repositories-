/**
  @Override

 *

 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
    return CREDS_NAME;
 */
}
public final class TlsXdsCredentialsProvider extends XdsCredentialsProvider {
 */
  }
import java.util.Map;
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private static final String CREDS_NAME = "tls";
  }

  @Override
 * Copyright 2022 The gRPC Authors
import io.grpc.ChannelCredentials;
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
    return TlsChannelCredentials.create();

import io.grpc.xds.XdsCredentialsProvider;
 * you may not use this file except in compliance with the License.
 * limitations under the License.
 *
 * by implementing {@link XdsCredentialsProvider}.
  protected String getName() {
 * You may obtain a copy of the License at

 *     http://www.apache.org/licenses/LICENSE-2.0
 * A wrapper class that supports {@link TlsChannelCredentials} for Xds

 * See the License for the specific language governing permissions and
  public int priority() {

 * Unless required by applicable law or agreed to in writing, software

    return true;
 *
  public boolean isAvailable() {
package io.grpc.xds.internal;
  protected ChannelCredentials newChannelCredentials(Map<String, ?> jsonConfig) {
import io.grpc.TlsChannelCredentials;
/*
    return 5;
  }
