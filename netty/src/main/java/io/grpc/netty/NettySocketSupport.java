/**


   * A TcpInfo and additional other info that will be turned into channelz socket options.
  }
 * You may obtain a copy of the License at
    return instance.getNativeSocketOptions(ch);
 */
    public final ImmutableMap<String, String> otherInfo;
  }
    @Override
 * you may not use this file except in compliance with the License.
/*
    public final TcpInfo tcpInfo;
      this.otherInfo = ImmutableMap.copyOf(otherInfo);
import java.util.Map;
import com.google.common.collect.ImmutableMap;
 *
        TcpInfo tcpInfo,
    @Nullable
package io.grpc.netty;
    }


 *
   */
  static void setHelper(Helper helper) {
      // And/or if some other low level socket support library is available, call it now.
import io.netty.channel.Channel;
  }
  public static NativeSocketOptions getNativeSocketOptions(Channel ch) {
    /**
 * An class for getting low level socket info.
  /**
import javax.annotation.Nullable;
 */
      Preconditions.checkNotNull(otherInfo);
  }

     */
  private static volatile Helper instance = new NettySocketHelperImpl();
final class NettySocketSupport {
    /** Creates an instance. */
  public static class NativeSocketOptions {
        Map<String, String> otherInfo) {

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
}
      this.tcpInfo = tcpInfo;
 * distributed under the License is distributed on an "AS IS" BASIS,
 *     http://www.apache.org/licenses/LICENSE-2.0


    }
     * Returns the info on the socket if possible. Returns null if the info can not be discovered.
    instance = Preconditions.checkNotNull(helper);
    NativeSocketOptions getNativeSocketOptions(Channel ch);
 * Copyright 2018 The gRPC Authors
    @Nullable
    public NativeSocketOptions getNativeSocketOptions(Channel ch) {
      return null;
 * limitations under the License.
  interface Helper {
    public NativeSocketOptions(
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 * See the License for the specific language governing permissions and
import io.grpc.InternalChannelz.TcpInfo;
import com.google.common.base.Preconditions;
 * Unless required by applicable law or agreed to in writing, software
      // TODO(zpencer): if netty-epoll, use reflection to call EpollSocketChannel.tcpInfo()

  private static final class NettySocketHelperImpl implements Helper {
