@Internal

  private InternalNettySocketSupport() {}
    NettySocketSupport.setHelper(helper);
 * you may not use this file except in compliance with the License.

 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

      super(tcpInfo, otherInfo);
 * Copyright 2018 The gRPC Authors

 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.InternalChannelz.TcpInfo;
/**
/*
  }
 * Unless required by applicable law or agreed to in writing, software
 *
 * You may obtain a copy of the License at
  public static void setHelper(InternalHelper helper) {
  }
import io.grpc.Internal;
 *
 * Licensed under the Apache License, Version 2.0 (the "License");


}
 * An internal accessor. Do not use.
 * distributed under the License is distributed on an "AS IS" BASIS,
      extends NettySocketSupport.NativeSocketOptions {
  public interface InternalHelper extends NettySocketSupport.Helper {
  }
 */
public final class InternalNettySocketSupport {
 * limitations under the License.
    public InternalNativeSocketOptions(TcpInfo tcpInfo, Map<String, String> otherInfo) {

package io.grpc.netty;
import java.util.Map;
    }
    InternalNativeSocketOptions getNativeSocketOptions(io.netty.channel.Channel ch);
  public static final class InternalNativeSocketOptions
 *
 * See the License for the specific language governing permissions and
    @Override
