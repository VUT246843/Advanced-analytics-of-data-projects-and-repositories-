 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
}
 */

import io.grpc.okhttp.OkHttpChannelBuilder;
  }
 *
import io.grpc.InsecureChannelCredentials;
      boolean useTls,
      channelBuilder.overrideAuthority(serverHostOverride);
 */
    }
 * you may not use this file except in compliance with the License.
      int port,
 *
import io.grpc.ChannelCredentials;
      throw new RuntimeException("Did not receive an OkHttpChannelBuilder");
import java.io.InputStream;
        credentials = TlsChannelCredentials.create();
        .maxInboundMessageSize(16 * 1024 * 1024);
/*
/**
    if (useTls) {
        }
import androidx.annotation.Nullable;
    return channelBuilder.build();
      }
 * Unless required by applicable law or agreed to in writing, software
    }
import io.grpc.ManagedChannelBuilder;
 * A helper class to create a OkHttp based channel.
        try {

 * Licensed under the Apache License, Version 2.0 (the "License");
      String host,
    }
      @Nullable String serverHostOverride,
 * distributed under the License is distributed on an "AS IS" BASIS,
      } else {
 * limitations under the License.
    if (!(channelBuilder instanceof OkHttpChannelBuilder)) {
import io.grpc.TlsChannelCredentials;
      // Force the hostname to match the cert the server uses.
import io.grpc.ManagedChannel;
    if (serverHostOverride != null) {
          credentials = TlsChannelCredentials.newBuilder().trustManager(testCa).build();
      if (testCa == null) {

class TesterOkHttpChannelBuilder {
 * See the License for the specific language governing permissions and
      credentials = InsecureChannelCredentials.create();
          host, port, credentials)
 * You may obtain a copy of the License at
    ChannelCredentials credentials;
 * Copyright 2016 The gRPC Authors
  public static ManagedChannel build(
          throw new RuntimeException(e);
 *     http://www.apache.org/licenses/LICENSE-2.0
    } else {
import io.grpc.Grpc;
        } catch (Exception e) {
package io.grpc.android.integrationtest;
      @Nullable InputStream testCa) {
    ManagedChannelBuilder<?> channelBuilder = Grpc.newChannelBuilderForAddress(

 *
