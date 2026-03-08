import org.junit.runner.RunWith;

  @Test
 */
 * See the License for the specific language governing permissions and
import java.io.InputStream;
        ProtoUtils.keyForProto(Type.getDefaultInstance()).originalName());
  }
import com.google.protobuf.Type;
 * you may not use this file except in compliance with the License.
 *
}
    is = new ByteArrayInputStream(ByteStreams.toByteArray(is));
    assertEquals("google.protobuf.Type-bin",
    Marshaller<Type> marshaller = ProtoUtils.marshaller(Type.getDefaultInstance());
import org.junit.runners.JUnit4;
  @Test
/*
 * You may obtain a copy of the License at

  private Type proto = Type.newBuilder().setName("value").build();
    assertEquals(proto, marshaller.parse(is));
  public void testRoundtrip() throws Exception {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
@RunWith(JUnit4.class)
/** Unit tests for {@link ProtoUtils}. */
import static org.junit.Assert.assertEquals;
 * distributed under the License is distributed on an "AS IS" BASIS,
  }

    InputStream is = marshaller.stream(proto);

 *
  public void keyForProto() {
import java.io.ByteArrayInputStream;
public class ProtoUtilsTest {
 * limitations under the License.
 *
import org.junit.Test;
 * Copyright 2015 The gRPC Authors
 * Unless required by applicable law or agreed to in writing, software

 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.MethodDescriptor.Marshaller;
import com.google.common.io.ByteStreams;

 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.protobuf;
