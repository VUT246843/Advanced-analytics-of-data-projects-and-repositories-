 * <p>However, if you want to implement an alternative transport you may use the internal parts.
 *
import java.lang.annotation.RetentionPolicy;
 * <p>Note: This annotation is intended only for gRPC library code. Users should not attach this
 * Error Prone plugin to automatically check for usages of this API.

 * Annotates a program element (class, method, package, etc) which is internal to gRPC, not part of
 *     http://www.apache.org/licenses/LICENSE-2.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
@Target({
package io.grpc;
/*
 * guarantee as the public APIs do.
 */
 * Copyright 2015 The gRPC Authors
 * you may not use this file except in compliance with the License.
/**

    ElementType.PACKAGE,
 * <p>See: <a href="https://github.com/grpc/grpc-java-api-checker">grpc-java-api-checker</a>, an
 * limitations under the License.
import java.lang.annotation.Documented;
 * See the License for the specific language governing permissions and
 * the public API, and should not be used by users of gRPC.
    ElementType.ANNOTATION_TYPE,
 *
@Documented
 * Licensed under the Apache License, Version 2.0 (the "License");

 *
 * annotation to their own code.
public @interface Internal {
}
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Unless required by applicable law or agreed to in writing, software
import java.lang.annotation.Target;
    ElementType.CONSTRUCTOR,
 */
 *
    ElementType.TYPE})
import java.lang.annotation.ElementType;
    ElementType.METHOD,
 *
import java.lang.annotation.Retention;
 *
 * Please consult the gRPC team first, because internal APIs don't have the same API stability
@Retention(RetentionPolicy.CLASS)
    ElementType.FIELD,
