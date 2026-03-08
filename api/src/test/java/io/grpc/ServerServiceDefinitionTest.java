  }
 * Unless required by applicable law or agreed to in writing, software
        .build();
    ServerServiceDefinition.Builder ssd = ServerServiceDefinition.builder(sd);
    assertSame(sd, ssd.getServiceDescriptor());
  @Test
        .build();
  @Test
 *
    goldenMethods.add(method2);
  }
        new HashSet<>(ssd.getMethods()));
  private ServerMethodDefinition<String, Integer> methodDef1
      }
        .addMethod(method1, methodHandler1)


    ServerServiceDefinition.Builder ssd = ServerServiceDefinition.builder(sd)
  public void buildMisaligned_missingMethod() {

        .addMethod(method2, methodHandler2)
      = new NoopServerCallHandler<>();
    ServerServiceDefinition ssd = ServerServiceDefinition.builder(sd)

    ServerServiceDefinition ssd = ServerServiceDefinition.builder(sd)
        .build();
        = ServerMethodDefinition.create(method1, methodHandler1);
    assertThrows(IllegalStateException.class, ssd::build);
  private MethodDescriptor<String, Integer> method1 = MethodDescriptor.<String, Integer>newBuilder()
        .build();
import org.junit.runners.JUnit4;
      } else {
  }
 */
        .addMethod(methodDef2)

/** Unit tests for {@link ServerServiceDefinition}. */
import static org.junit.Assert.assertSame;
    ServerServiceDefinition ssd = ServerServiceDefinition.builder(serviceName)
      MethodDescriptor<?, ?> method = serverMethod.getMethodDescriptor();
    }

import org.junit.runner.RunWith;
  private MethodDescriptor<String, Integer> method2 = method1.toBuilder()
  }
        fail("Unexpected method descriptor: " + method.getFullMethodName());
import static org.junit.Assert.fail;
package io.grpc;
 * you may not use this file except in compliance with the License.
  public void builderWithServiceName() {
      .build();
    for (ServerMethodDefinition<?, ?> serverMethod : ssd.getMethods()) {
    HashSet<MethodDescriptor<?, ?>> goldenMethods = new HashSet<>();
  public void builderWithServiceName_noMethods() {
    HashSet<ServerMethodDefinition<?, ?>> goldenMethodDefs
    goldenMethodDefs.add(methodDef2);
import java.util.ArrayList;
  }
 *
import static org.junit.Assert.assertThrows;
    assertEquals(Collections.<ServerMethodDefinition<?, ?>>emptySet(),
import static org.junit.Assert.assertEquals;
    ServiceDescriptor sd = new ServiceDescriptor(serviceName, method1);
  @Test
  public void addMethod_twoArg() {
      .setType(MethodDescriptor.MethodType.UNKNOWN)
  private String serviceName = "com.example.service";
    public ServerCall.Listener<ReqT> startCall(ServerCall<ReqT, RespT> call, Metadata headers) {
    ServiceDescriptor sd = new ServiceDescriptor(serviceName, method1);
    ServerServiceDefinition.Builder ssd = ServerServiceDefinition.builder(sd)
  }
      if (method1.equals(method)) {
      .build();
  @Test
  public void buildMisaligned_diffMethodInstance() {
    goldenMethodDefs.add(methodDef1);
        = new HashSet<>();

    ServerServiceDefinition ssd = ServerServiceDefinition.builder(serviceName)
 * Licensed under the Apache License, Version 2.0 (the "License");

  private static class NoopServerCallHandler<ReqT, RespT>
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    ServerServiceDefinition.Builder ssd = ServerServiceDefinition.builder(sd)
 * You may obtain a copy of the License at
      = new NoopServerCallHandler<>();
@RunWith(JUnit4.class)
      .setRequestMarshaller(StringMarshaller.INSTANCE)
/*
    @Override
  private ServerCallHandler<String, Integer> methodHandler1

    assertEquals(goldenMethods,
    assertEquals(goldenMethodDefs, new HashSet<>(ssd.getMethods()));
    goldenMethods.add(method1);
        assertSame(methodHandler2, serverMethod.getServerCallHandler());

 *     http://www.apache.org/licenses/LICENSE-2.0
public class ServerServiceDefinitionTest {
import java.util.HashSet;
  private MethodDescriptor<String, Integer> diffMethod1 =
  public void buildMisaligned_extraMethod() {
        .addMethod(methodDef1);
  @Test
    assertThrows(IllegalStateException.class, () -> ssd.addMethod(diffMethod1, methodHandler2));
    ServiceDescriptor sd = new ServiceDescriptor(serviceName, method1, method2);
        = ServerMethodDefinition.create(method2, methodHandler2);

      .setFullMethodName(MethodDescriptor.generateFullMethodName(serviceName, "method2"))
        .addMethod(method1, methodHandler1);
    assertEquals(Collections.<MethodDescriptor<?, ?>>emptyList(),

    ServiceDescriptor sd = new ServiceDescriptor(serviceName);
  public void noMethods() {
      method1.toBuilder().setIdempotent(true).build();
    }
}
    ServiceDescriptor sd = new ServiceDescriptor(serviceName);
      .setFullMethodName(MethodDescriptor.generateFullMethodName(serviceName, "method1"))
    assertThrows(IllegalStateException.class, ssd::build);

 * Copyright 2016 The gRPC Authors
    assertEquals(Collections.<MethodDescriptor<?, ?>>emptyList(),
    assertSame(sd, ssd.getServiceDescriptor());
  private ServerCallHandler<String, Integer> methodHandler2
 * distributed under the License is distributed on an "AS IS" BASIS,
        new ArrayList<>(ssd.getServiceDescriptor().getMethods()));
    ServiceDescriptor sd = new ServiceDescriptor(serviceName, method1);
        assertSame(methodHandler1, serverMethod.getServerCallHandler());
        .addMethod(methodDef1)

  @Test
        new HashSet<>(ssd.getServiceDescriptor().getMethods()));
      implements ServerCallHandler<ReqT, RespT> {
      } else if (method2.equals(method)) {
  }
 *
  @Test

import org.junit.Test;
  private ServerMethodDefinition<String, Integer> methodDef2
      throw new UnsupportedOperationException();
    assertEquals(serviceName, ssd.getServiceDescriptor().getName());
      .setResponseMarshaller(IntegerMarshaller.INSTANCE)
 * See the License for the specific language governing permissions and
import java.util.Collections;
  }
        new ArrayList<>(ssd.getServiceDescriptor().getMethods()));
        .addMethod(diffMethod1, methodHandler1);
  public void addMethod_duplicateName() {
    assertThrows(IllegalStateException.class, ssd::build);
 * limitations under the License.
  }
  @Test
