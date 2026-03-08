    buf.writeByte(0);
      return new Executor() {
      return this.inUse;
          var1.run();
    }
    // Write the compression header followed by the context frame.
 *
    dos.close();
      inUse = false;
import io.netty.buffer.ByteBuf;
      inUse = true;
    return new String(bytes, UTF_8);
import com.google.common.io.ByteStreams;
  }
    public boolean isInUse() {
  }
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
  static ByteBuf messageFrame(String message) throws Exception {

    public Executor getObject() {

    return compressionFrame(os.toByteArray());
  public static class TrackingObjectPoolForTest implements ObjectPool<Executor> {
    buf.writeInt(data.length);
import io.netty.buffer.Unpooled;
import java.util.concurrent.Executor;

package io.grpc.netty;
    }
  // A simple implementation of ObjectPool<Executor> that could track if the resource is returned.
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
    buf.writeBytes(data);

      };
/**
import static io.netty.util.CharsetUtil.UTF_8;
    ByteStreams.readFully(in, bytes);
 *
    private boolean inUse;
    DataOutputStream dos = new DataOutputStream(os);
 */

import java.io.DataOutputStream;
    dos.write(message.getBytes(UTF_8));
      return null;
    }
 * Copyright 2014 The gRPC Authors

    ByteArrayOutputStream os = new ByteArrayOutputStream();
    return buf;
        public void execute(Runnable var1) {
import java.io.InputStream;

    public TrackingObjectPoolForTest() { }
public class NettyTestUtil {
import java.io.ByteArrayOutputStream;
 * Utility methods for supporting Netty tests.
/*
    @Override
    ByteBuf buf = Unpooled.buffer();
 * You may obtain a copy of the License at
        }
 * Unless required by applicable law or agreed to in writing, software
    public Executor returnObject(Object object) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }


  static ByteBuf compressionFrame(byte[] data) {



 *
 *     http://www.apache.org/licenses/LICENSE-2.0
  static String toString(InputStream in) throws Exception {
}

        @Override
    @Override
    byte[] bytes = new byte[in.available()];
 */
import io.grpc.internal.ObjectPool;
