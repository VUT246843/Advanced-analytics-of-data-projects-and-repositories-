  }
  }
    assertBytes(data, 0, 10, 1);
    assertThat(bis.read(buff, 0, 20)).isEqualTo(10);
  @Test
 * you may not use this file except in compliance with the License.
    assertBytes(buff, 0, 10, 1);
        new BlockInputStream(new byte[][] {getBytes(10, 1), getBytes(10, 2)}, 15);
    ByteArrayOutputStream baos = new ByteArrayOutputStream();

    try (BlockInputStream bis = new BlockInputStream(new byte[0][], 0)) {
    return res;
@RunWith(JUnit4.class)
    BlockInputStream bis =
    assertBytes(buff, 10, 10, 2);
      assertThat(data[i]).isEqualTo((byte) val);
    assertBytes(data, 0, 10, 1);
 * distributed under the License is distributed on an "AS IS" BASIS,

    assertThat(bis.read(buff, 0, 20)).isEqualTo(-1);


  }
 * You may obtain a copy of the License at
  }

  @Test
    assertThat(data).hasLength(10);
    assertBytes(buff, 0, 10, 1);
    bis.drainTo(baos);
    assertBytes(data, 0, 10, 1);
    assertBytes(buff, 0, 10, 1);
  }
 * Copyright 2020 The gRPC Authors
    byte[] data = baos.toByteArray();
    BlockInputStream bis = new BlockInputStream(new byte[][] {getBytes(10, 1)}, 10);
    Arrays.fill(res, 0, size, (byte) val);
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void testMultipleBlocksLessData() throws Exception {
    bis.drainTo(baos);
    assertThat(bis.read(buff, 0, 20)).isEqualTo(10);
 * limitations under the License.
  @Test

    assertThat(bis.read()).isEqualTo(-1);
 */
      assertThat(bis.read()).isEqualTo(-1);
    assertBytes(data, 10, 5, 2);
    }

 *
    assertThat(data).hasLength(15);
import java.io.ByteArrayOutputStream;
    byte[] data = baos.toByteArray();
  private static void assertBytes(byte[] data, int off, int len, int val) {

  public void testMultipleBlocks_drain() throws Exception {

        new BlockInputStream(new byte[][] {getBytes(10, 1), getBytes(10, 2)}, 20);
    }

import org.junit.runners.JUnit4;
    bis.drainTo(baos);
  }
  public void testNoBytes() throws Exception {
  public void testMultipleBlocks() throws Exception {
    assertThat(bis.read(buff, 0, 20)).isEqualTo(20);
  @Test
  public void testNoBlocks() throws Exception {
  public void testMultipleBlocksEmptyFinalBlock_drain() throws Exception {
 *
    BlockInputStream bis = new BlockInputStream(new byte[][] {getBytes(10, 1), getBytes(0, 0)}, 10);
    assertBytes(buff, 0, 10, 1);
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
public final class BlockInputStreamTest {
    assertThat(data).hasLength(20);
  @Test

  }
  }

  @Test
    BlockInputStream bis =
  }
  @Test

    assertThat(bis.read(buff, 0, 20)).isEqualTo(15);
  @Test
        new BlockInputStream(new byte[][] {getBytes(10, 1), getBytes(10, 2)}, 20);
 * Unless required by applicable law or agreed to in writing, software
 * See the License for the specific language governing permissions and
    byte[] data = baos.toByteArray();
  public void testMultipleBlocksLessData_drain() throws Exception {
  private final byte[] buff = new byte[1024];
        new BlockInputStream(new byte[][] {getBytes(10, 1), getBytes(10, 2)}, 15);
    assertBytes(data, 10, 10, 2);
import static com.google.common.truth.Truth.assertThat;
    ByteArrayOutputStream baos = new ByteArrayOutputStream();
import org.junit.runner.RunWith;
    for (int i = off; i < off + len; i++) {


    assertBytes(buff, 10, 5, 2);
    byte[] res = new byte[size];
  public void testMultipleBlocksEmptyFinalBlock() throws Exception {
    ByteArrayOutputStream baos = new ByteArrayOutputStream();
  private static byte[] getBytes(int size, int val) {
}
/*
    }
  }
import java.util.Arrays;
  @Test
package io.grpc.binder.internal;
import org.junit.Test;
    BlockInputStream bis = new BlockInputStream(new byte[][] {getBytes(10, 1), getBytes(0, 0)}, 10);
    try (BlockInputStream bis = new BlockInputStream(new byte[0])) {


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      assertThat(bis.read()).isEqualTo(-1);
    BlockInputStream bis =
  }
  public void testSingleBlock() throws Exception {
    BlockInputStream bis =
