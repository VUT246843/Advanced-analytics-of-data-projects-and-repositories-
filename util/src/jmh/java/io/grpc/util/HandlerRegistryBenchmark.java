import java.util.ArrayList;
            .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())

  private MutableHandlerRegistry registry;
@Fork(1)
  public int serviceCount;
import io.grpc.testing.TestMethodDescriptors;
import io.grpc.ServerCall.Listener;
 *
 * Unless required by applicable law or agreed to in writing, software

import org.openjdk.jmh.annotations.Param;
      String serviceName = randomString();
 *
import io.grpc.ServerCall;
import io.grpc.Metadata;
}
        MethodDescriptor<Void, Void> methodDescriptor = MethodDescriptor.<Void, Void>newBuilder()
      int charIx = r.nextInt(VALID_CHARACTERS.length());
 * See the License for the specific language governing permissions and
import org.openjdk.jmh.annotations.State;
  @Param({"50"})
 * Benchmark for {@link MutableHandlerRegistry}.

                  Metadata headers) {
    }
        fullMethodNames.add(methodDescriptor.getFullMethodName());
    fullMethodNames = new ArrayList<>(serviceCount * methodCountPerService);
import org.openjdk.jmh.annotations.Setup;


   * Set up the registry.
import org.openjdk.jmh.annotations.Level;
            .setFullMethodName(MethodDescriptor.generateFullMethodName(serviceName, methodName))
 * limitations under the License.
      bytes[ix] = VALID_CHARACTERS.charAt(charIx);
 */
package io.grpc.util;
 *
      ServerServiceDefinition.Builder serviceBuilder = ServerServiceDefinition.builder(serviceName);
import org.openjdk.jmh.annotations.Scope;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
  public int methodCountPerService;
  private String randomString() {
        String methodName = randomString();
 * You may obtain a copy of the License at
  @Param({"100"})
 * you may not use this file except in compliance with the License.
  public void setup() throws Exception {
  @Setup(Level.Trial)

  @Param({"100"})
    }
import org.openjdk.jmh.infra.Blackhole;
  public int nameLength;

      }
      for (int methodIndex = 0; methodIndex < methodCountPerService; ++methodIndex) {

  }
  }
   */

    }
    Random r = new Random();
 * Copyright 2015 The gRPC Authors
    char[] bytes = new char[nameLength];
import io.grpc.MethodDescriptor;
   */
import org.openjdk.jmh.annotations.Fork;
  /**
            .setType(MethodDescriptor.MethodType.UNKNOWN)
/**
 * Licensed under the Apache License, Version 2.0 (the "License");
          "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789.";
import io.grpc.ServerCallHandler;
    for (String fullMethodName : fullMethodNames) {
  private List<String> fullMethodNames;
                return null;
            new ServerCallHandler<Void, Void>() {
import java.util.List;
import java.util.Random;
import io.grpc.ServerServiceDefinition;

import org.openjdk.jmh.annotations.Benchmark;
 */
  private static final String VALID_CHARACTERS =
            });

   * Benchmark the {@link MutableHandlerRegistry#lookupMethod(String)} throughput.
    return new String(bytes);
            .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
@State(Scope.Benchmark)
      registry.addService(serviceBuilder.build());
    for (int ix = 0; ix < nameLength; ++ix) {
  /**
              public Listener<Void> startCall(ServerCall<Void, Void> call,
              }
            .build();
  }
/*
  @Benchmark
    registry = new MutableHandlerRegistry();
    for (int serviceIndex = 0; serviceIndex < serviceCount; ++serviceIndex) {
  public void lookupMethod(Blackhole bh) {
public class HandlerRegistryBenchmark {

              @Override
        serviceBuilder.addMethod(methodDescriptor,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      bh.consume(registry.lookupMethod(fullMethodName));
