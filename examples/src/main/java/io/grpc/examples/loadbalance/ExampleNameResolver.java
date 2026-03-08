 * Licensed under the Apache License, Version 2.0 (the "License");
 *
        }
import java.net.InetSocketAddress;
            .put(exampleServiceName,
        }
    private SocketAddress toSocketAddress(InetSocketAddress address) {

                    .map(Arrays::asList)
import java.util.Arrays;
    public void refresh() {
    @Override
        return new EquivalentAddressGroup(addrList);
import java.net.URI;
            this.listener.onError(Status.UNAVAILABLE.withDescription("Unable to resolve host ").withCause(e));
 * limitations under the License.
                .build();

    }
        // Be consistent with behavior in grpc-go, authority is saved in Host field of URI.

import java.util.stream.Collectors;
    private Listener2 listener;
    static private final int[] SERVER_PORTS = {50051, 50052, 50053};
    private EquivalentAddressGroup addrToEquivalentAddressGroup(List<SocketAddress> addrList) {
    public ExampleNameResolver(URI targetUri) {
                    .map(this::addrToEquivalentAddressGroup)
        try {
                    .collect(Collectors.toList());
    }
package io.grpc.examples.loadbalance;
                    .collect(Collectors.toList())
        this.resolve();

import io.grpc.NameResolver;
        this.resolve();
                    // every socket address is a single EquivalentAddressGroup, so they can be accessed randomly
            List<EquivalentAddressGroup> equivalentAddressGroup = addresses.stream()
    }
    @Override

}
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            return uri.getHost();
                    .map(this::toSocketAddress)
import com.google.common.collect.ImmutableMap;

    @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
    public void shutdown() {
        this.uri = targetUri;
    }


            this.listener.onResult(resolutionResult);
        return "no host";
import static io.grpc.examples.loadbalance.LoadBalanceClient.exampleServiceName;
import java.util.Map;


    private final Map<String,List<InetSocketAddress>> addrStore;


                    .build();
 * Copyright 2022 The gRPC Authors
                Arrays.stream(SERVER_PORTS)
/*
    private void resolve() {
    public String getServiceAuthority() {
        if (uri.getHost() != null) {
        addrStore = ImmutableMap.<String,List<InetSocketAddress>>builder()
 * You may obtain a copy of the License at
    }
                    .setAddresses(equivalentAddressGroup)
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
public class ExampleNameResolver extends NameResolver {
    }
            // when error occurs, notify listener
        return new InetSocketAddress(address.getHostName(), address.getPort());
                    .mapToObj(port->new InetSocketAddress("localhost",port))

        List<InetSocketAddress> addresses = addrStore.get(uri.getPath().substring(1));
import io.grpc.Status;


                    // convert to socket address
        // This is a fake name resolver, so we just hard code the address here.
import java.util.List;
            )

    @Override
    }

 */
import io.grpc.EquivalentAddressGroup;
 * See the License for the specific language governing permissions and

 * Unless required by applicable law or agreed to in writing, software
        this.listener = listener;
import java.net.SocketAddress;

            ResolutionResult resolutionResult = ResolutionResult.newBuilder()
        } catch (Exception e){
    private final URI uri;
    }
 *
 * you may not use this file except in compliance with the License.
    public void start(Listener2 listener) {
