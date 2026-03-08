 * limitations under the License.
 * bidirectional-streaming, also return a {@code requestObserver} which is also a {@link
 * <p>In the most common case of gRPC over Protocol Buffers, stub classes are automatically
 * See the License for the specific language governing permissions and
 * onCompleted()} callbacks of {@code requestObserver} to define how the server application would
/**
 *
 * <p>The client side stub classes are implementations of {@link io.grpc.stub.AbstractStub} that
 * .
 * typically implement the {@link io.grpc.stub.StreamObserver#onNext onNext()}, {@link
 * you may not use this file except in compliance with the License.
 * argument to send out a response message, error and completion notification respectively. If the
 * Copyright 2017 The gRPC Authors
 * You may obtain a copy of the License at
 * side.
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 * API for the Stub layer.
 * href="https://grpc.io/docs/reference/java/generated-code.html">gRPC Java Generated Code Guide</a>
 * RPC is client-streaming or bidirectional-streaming, the abstract RPC method should return a
 *
 */
 * io.grpc.stub.StreamObserver#onError onError()} and {@link io.grpc.stub.StreamObserver#onCompleted
 *
 * internally use {@link io.grpc.stub.ClientCalls} to interact with the call layer. For asynchronous
package io.grpc.stub;
 * {@code responseObserver} to the RPC method in the client stub. If the RPC method returns a {@code
 * {@code requestObserver} which is also a {@link io.grpc.stub.StreamObserver} object. User should
 * react when receiving a message, error and completion notification respectively from the client
 * with the call layer. The RPC methods consume a {@link io.grpc.stub.StreamObserver} object {@code
 * send out a request message, error and completion notification respectively.
 * {@link io.grpc.stub.StreamObserver#onError onError()} and {@link
 * responseObserver} as one of its arguments. When users are implementing/override these
 * {@link io.grpc.stub.StreamObserver#onNext onNext()}, {@link io.grpc.stub.StreamObserver#onError
 * methods in the server application, they may call the {@link io.grpc.stub.StreamObserver#onNext
 * onNext()}, {@link io.grpc.stub.StreamObserver#onError onError()} and {@link
 * responseObserver} as one of its arguments, and moreover for client-streaming or
 * stubs, the RPC methods also consume a {@link io.grpc.stub.StreamObserver} object {@code
 * generated from service definition .proto files by the Protobuf compiler. See <a
 * onError()} and {@link io.grpc.stub.StreamObserver#onCompleted onCompleted()} callbacks of {@code

 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
 *
 * <p>The gRPC Java API is split into two main parts: The stub layer and the call layer. The stub
 * layer is a wrapper around the call layer.
 * provide the RPC methods for the client application to call. The RPC methods in the client stubs
 * <p>The server side stub classes are abstract classes with RPC methods for the server application
 * message, error and completion notification respectively from the server side, and then pass the
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Unless required by applicable law or agreed to in writing, software
 * io.grpc.stub.StreamObserver} object. In contrast to the server side, users should implement the
 * to implement/override. These classes internally use {@link io.grpc.stub.ServerCalls} to interact
 * io.grpc.stub.StreamObserver#onCompleted onCompleted()} methods on the {@code responseObserver}
 * requestObserver}, users should call the {@link io.grpc.stub.StreamObserver#onNext onNext()},
 * responseObserver} to define what the client application would do when receiving a response
/*
 */
 *     http://www.apache.org/licenses/LICENSE-2.0
 * io.grpc.stub.StreamObserver#onCompleted onCompleted()} methods on the {@code requestObserver} to
