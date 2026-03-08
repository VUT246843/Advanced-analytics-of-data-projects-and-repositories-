      return false;
import java.util.Map;
import javax.tools.JavaCompiler.CompilationTask;
  public static class AnnotationProcessor extends AbstractProcessor {
        MethodDescriptor<SimpleRequest, SimpleResponse> descriptor, RpcMethod annotation) {
            SimpleServiceGrpc.getUnaryRpcMethod(), methodToAnnotation.get("getUnaryRpcMethod"));
        assertEquals(SimpleRequest.class.getCanonicalName(), e.getTypeMirror().toString());
import javax.lang.model.element.TypeElement;
      }
}
      }
  }
          continue;
        Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
        processedClass = true;
            SimpleServiceGrpc.getServerStreamingRpcMethod(),


import static io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING;
        }
      return SourceVersion.latestSupported();
import org.junit.runner.RunWith;
import javax.tools.JavaFileObject;
  @Test
 * You may obtain a copy of the License at
  public void serviceDescriptor() {
    private void verifyRpcMethodAnnotation(


 * limitations under the License.
      } catch (MirroredTypeException e) {
import static org.junit.Assert.assertTrue;

    genericTypeShouldMatchWhenAssigned = SimpleServiceGrpc.getBidiStreamingRpcMethod();

    Iterable<? extends JavaFileObject> obs = fileManager.getJavaFileObjects(grpcJavaFile);
      // Class objects may not be available at runtime, handle MirroredTypeException if it occurs

    assertTrue(processor.processedClass);
            methodToAnnotation.get("getClientStreamingRpcMethod"));
      try {
        verifyRpcMethodAnnotation(

    public synchronized boolean process(
@RunWith(JUnit4.class)

        verifyRpcMethodAnnotation(
            null,
          RpcMethod annotation = enclosedElement.getAnnotation(RpcMethod.class);
  public void generatedMethodsAreSampledToLocalTracing() throws Exception {
    @Override
            fileManager,
 *
 * See the License for the specific language governing permissions and
      for (Element rootElement : roundEnv.getRootElements()) {
    @Override
import io.grpc.stub.annotations.RpcMethod;
 *     http://www.apache.org/licenses/LICENSE-2.0

        compiler.getTask(
    assertEquals(UNARY, genericTypeShouldMatchWhenAssigned.getType());
    JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
            Collections.singleton("-proc:only"),
        for (Element enclosedElement : rootElement.getEnclosedElements()) {
import javax.tools.JavaCompiler;
    assertEquals("grpc.testing.SimpleService", SimpleServiceGrpc.getServiceDescriptor().getName());
    assertTrue(task.call());
    }
/** Test to verify that the proto file simpleservice.proto generates the expected service. */
            Collections.singleton(SimpleServiceGrpc.class.getCanonicalName()),
import java.util.Set;
 * Licensed under the Apache License, Version 2.0 (the "License");
            obs);
 * distributed under the License is distributed on an "AS IS" BASIS,
      }

import javax.tools.ToolProvider;


    fileManager.close();
  @Test
        assertEquals(SimpleResponse.class, annotation.responseType());
          }
 *
import io.grpc.MethodDescriptor;

    File grpcJavaFile =
            SimpleServiceGrpc.getBidiStreamingRpcMethod(),
    StandardJavaFileManager fileManager = compiler.getStandardFileManager(null, null, null);
      assertEquals(descriptor.getType(), annotation.methodType());
    task.setProcessors(Collections.singleton(processor));
 * Unless required by applicable law or agreed to in writing, software
 * Copyright 2017 The gRPC Authors
    @Override
import static io.grpc.MethodDescriptor.MethodType.UNARY;
    public Set<String> getSupportedAnnotationTypes() {
          if (annotation != null) {
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertTrue(SimpleServiceGrpc.getUnaryRpcMethod().isSampledToLocalTracing());
      return Collections.singleton(RpcMethod.class.getCanonicalName());
    genericTypeShouldMatchWhenAssigned = SimpleServiceGrpc.getUnaryRpcMethod();
import javax.annotation.processing.RoundEnvironment;
    }
    public SourceVersion getSupportedSourceVersion() {
package io.grpc.testing.protobuf;
import javax.lang.model.SourceVersion;

 * you may not use this file except in compliance with the License.
  }
import java.io.File;
        if (!rootElement.asType().toString().equals(SimpleServiceGrpc.class.getCanonicalName())) {
import static io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING;
    MethodDescriptor<SimpleRequest, SimpleResponse> genericTypeShouldMatchWhenAssigned;
  }

import org.junit.Test;
    Assume.assumeTrue(grpcJavaFile.exists());
      } catch (MirroredTypeException e) {
 *
import java.util.Collections;
            methodToAnnotation.put(enclosedElement.getSimpleName().toString(), annotation);

  public void testRpcMethodAnnotations() throws Exception {
  public void serviceMethodDescriotrs() {
            null,
        new File("./src/generated/main/grpc/io/grpc/testing/protobuf/SimpleServiceGrpc.java");
    genericTypeShouldMatchWhenAssigned = SimpleServiceGrpc.getServerStreamingRpcMethod();

        verifyRpcMethodAnnotation(
import static org.junit.Assert.assertEquals;
/*
 */
        assertEquals(SimpleResponse.class.getCanonicalName(), e.getTypeMirror().toString());
public class SimpleServiceTest {

    private boolean processedClass = false;
        }
  }
            SimpleServiceGrpc.getClientStreamingRpcMethod(),

        Map<String, RpcMethod> methodToAnnotation = new HashMap<>();
    assertEquals(CLIENT_STREAMING, genericTypeShouldMatchWhenAssigned.getType());
      try {
import javax.lang.model.element.Element;
import static io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING;
    AnnotationProcessor processor = new AnnotationProcessor();

    assertEquals(SERVER_STREAMING, genericTypeShouldMatchWhenAssigned.getType());
import org.junit.runners.JUnit4;


import java.util.HashMap;
    assertEquals(BIDI_STREAMING, genericTypeShouldMatchWhenAssigned.getType());
        assertEquals(SimpleRequest.class, annotation.requestType());
  }
import org.junit.Assume;
    genericTypeShouldMatchWhenAssigned = SimpleServiceGrpc.getClientStreamingRpcMethod();
  @Test

    CompilationTask task =
        verifyRpcMethodAnnotation(
import javax.lang.model.type.MirroredTypeException;
    }
import javax.tools.StandardJavaFileManager;
            methodToAnnotation.get("getServerStreamingRpcMethod"));
      assertEquals(descriptor.getFullMethodName(), annotation.fullMethodName());
            methodToAnnotation.get("getBidiStreamingRpcMethod"));
    }
import javax.annotation.processing.AbstractProcessor;
