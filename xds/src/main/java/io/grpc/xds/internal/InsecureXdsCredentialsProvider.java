  protected ChannelCredentials newChannelCredentials(Map<String, ?> jsonConfig) {
/**
 *
 * Copyright 2022 The gRPC Authors
  }
 * by implementing {@link XdsCredentialsProvider}.
    return true;
  }

 * Licensed under the Apache License, Version 2.0 (the "License");
    return 5;
  private static final String CREDS_NAME = "insecure";
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Override
import io.grpc.InsecureChannelCredentials;
  public boolean isAvailable() {

 * Unless required by applicable law or agreed to in writing, software
package io.grpc.xds.internal;
 * limitations under the License.
 *

import io.grpc.ChannelCredentials;


  }
import java.util.Map;
  public int priority() {

import io.grpc.xds.XdsCredentialsProvider;
  @Override
/*
 */
 * See the License for the specific language governing permissions and
    return InsecureChannelCredentials.create();
 * you may not use this file except in compliance with the License.
  @Override


    return CREDS_NAME;
 * A wrapper class that supports {@link InsecureChannelCredentials} for Xds
}
  }
 */
 *     http://www.apache.org/licenses/LICENSE-2.0
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
public final class InsecureXdsCredentialsProvider extends XdsCredentialsProvider {
  protected String getName() {
  @Override
