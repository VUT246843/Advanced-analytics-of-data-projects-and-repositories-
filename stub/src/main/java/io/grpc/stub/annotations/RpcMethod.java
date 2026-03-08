  /**
   * The response type of the method.  The response type class should be assignable from (i.e.
import java.lang.annotation.RetentionPolicy;
   * {@link Class#isAssignableFrom(Class)} the request type {@code ReqT} of the

 *   have this annotation, so consumers should not assume that it is present.

  Class<?> requestType();
import java.lang.annotation.ElementType;
 * distributed under the License is distributed on an "AS IS" BASIS,
/**
import java.lang.annotation.Retention;
 */
   * from {@code MethodDescriptor.ReflectableMarshaller#getMessageClass()}.
 *
   * The request type of the method.  The request type class should be assignable from (i.e.
  /**
}
import io.grpc.MethodDescriptor;
  Class<?> responseType();
   * {@link Class#isAssignableFrom(Class)} the response type {@code RespT} of the
 *
   * {@link MethodDescriptor#generateFullMethodName(String, String)}.
 * Copyright 2018 The gRPC Authors
 *
   */
@Target(ElementType.METHOD)
 * <p>
 *     http://www.apache.org/licenses/LICENSE-2.0
public @interface RpcMethod {

 * limitations under the License.
 * @since 1.14.0
   */
   * from {@code MethodDescriptor.ReflectableMarshaller#getMessageClass()}.
 * <a href="https://docs.oracle.com/javase/6/docs/api/javax/annotation/processing/Processor.html">
 * Unless required by applicable law or agreed to in writing, software
  String fullMethodName();
@Retention(RetentionPolicy.CLASS)

   * is a {@code MethodDescriptor.ReflectableMarshaller}, the request type should be assignable

 *
 *
 * Java Annotation Processors</a>.
  /**
/*
 * See the License for the specific language governing permissions and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * {@link MethodDescriptor}.  Additionally, if the request {@code MethodDescriptor.Marshaller}
 * You may obtain a copy of the License at
   * The fully qualified method name.  This should match the name as returned by
 * you may not use this file except in compliance with the License.
   */
  MethodDescriptor.MethodType methodType();
   * The call type of the method.
import java.lang.annotation.Target;
 */
 *   getters.  Users should not annotate their own classes with this annotation.  Not all stubs may
 * {@link RpcMethod} contains a limited subset of information about the RPC to assist
 *   This annotation is used by the gRPC stub compiler to annotate {@link MethodDescriptor}


  /**
package io.grpc.stub.annotations;
 * </p>
   * is a {@code MethodDescriptor.ReflectableMarshaller}, the response type should be assignable
   * {@link MethodDescriptor}.  Additionally, if the response {@code MethodDescriptor.Marshaller}
   */
 * Licensed under the Apache License, Version 2.0 (the "License");
