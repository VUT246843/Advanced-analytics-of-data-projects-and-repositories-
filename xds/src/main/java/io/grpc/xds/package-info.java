 * <p>The package currently includes a name resolver plugin and a family of load balancer plugins.
 */
 * A gRPC channel for a target with {@code "xds:"} scheme will load the plugins and a
 */
 * Copyright 2019 The gRPC Authors
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Library for gRPC proxyless service mesh using Envoy xDS protocol.
 * distributed under the License is distributed on an "AS IS" BASIS,

 *
 *
/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
 * breaking changes.
 *
@io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/5288")
 * You may obtain a copy of the License at
package io.grpc.xds;
 * Unless required by applicable law or agreed to in writing, software
 * <p>The library is currently in an agile development phase, so API and design are subject to
 * reporting configurations etc. for the channel. More features will be added.
/**
 * Traffic Director) that speaks Envoy xDS protocol to retrieve routing, load balancing, load
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * bootstrap file, and will communicate with an external control plane management server (e.g.
