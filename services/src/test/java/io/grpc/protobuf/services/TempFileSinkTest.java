  @Test

    sink.write(e2);
 * limitations under the License.
/*
    sink.close();
    }
    } finally {

      assertEquals(e2, read2);
  }
      assertEquals(e1, read1);
    TempFileSink sink = new TempFileSink();
      assertEquals(-1, input.read());
    sink.write(e1);
import java.io.IOException;
      GrpcLogEntry read1 = GrpcLogEntry.parseDelimitedFrom(input);
  public void readMyWrite() throws Exception {
    sink.write(GrpcLogEntry.newBuilder()
      input.close();
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
        .build());
  }
        .build();
import static org.junit.Assert.assertEquals;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.

 * You may obtain a copy of the License at
}
 */
  @Test
 *
import java.io.FileInputStream;
import io.grpc.binarylog.v1.GrpcLogEntry;
    DataInputStream input = new DataInputStream(new FileInputStream(sink.getPath()));
 * Tests for {@link TempFileSink}.
        .setCallId(1234)
    GrpcLogEntry e2 = GrpcLogEntry.newBuilder()
    GrpcLogEntry e1 = GrpcLogEntry.newBuilder()
    sink.close();
import java.io.DataInputStream;
    try {

/**
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;
        .setCallId(1234)
    TempFileSink sink = new TempFileSink();
        .setCallId(5678)
  public void writeAfterCloseIsSilent() throws IOException {
 * Copyright 2018, gRPC Authors All rights reserved.
      GrpcLogEntry read2 = GrpcLogEntry.parseDelimitedFrom(input);

 * See the License for the specific language governing permissions and

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

package io.grpc.protobuf.services;
        .build();
 *
public class TempFileSinkTest {
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
import io.grpc.protobuf.services.TempFileSink;
@RunWith(JUnit4.class)
 * Unless required by applicable law or agreed to in writing, software
