 */
 * Licensed under the Apache License, Version 2.0 (the "License");
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
 * dependening on animalsniffer-annotations.
 * <p>FIELD is purposefully not supported, as Android wouldn't be able to ignore a field. Instead,
 *
 * Unless required by applicable law or agreed to in writing, software
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.TYPE})
 * Copyright 2024 The gRPC Authors
@interface IgnoreJRERequirement {}
package io.grpc;

import java.lang.annotation.ElementType;
 * See the License for the specific language governing permissions and

 * you may not use this file except in compliance with the License.
 * the entire class would need to be avoided on Android.
/*
 * limitations under the License.

/**
import java.lang.annotation.Target;
 *
 * Disables Animal Sniffer's signature checking. This is our own package-private version to avoid
 *
