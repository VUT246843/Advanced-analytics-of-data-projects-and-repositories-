                .addOption(HEALTH_CONSUMER_LISTENER_ARG_KEY, healthConsumerListener)
    assertThat(createSubchannelArgCaptor.getValue().getOption(HEALTH_CONSUMER_LISTENER_ARG_KEY))
  @Rule
  @Mock
 *     http://www.apache.org/licenses/LICENSE-2.0
    parentListener.onSubchannelState(
    assertThat(mockSubchannel).isSameInstanceAs(subchannel.delegate());
  @Mock
import io.grpc.Status;
import org.junit.Rule;
    LoadBalancer.Helper producerHelper = new HealthProducerHelper(mockHelper);
import static com.google.common.truth.Truth.assertThat;
        .onSubchannelState(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
  ArgumentCaptor<LoadBalancer.CreateSubchannelArgs> createSubchannelArgCaptor;
import org.junit.runner.RunWith;
        new HealthProducerHelper.HealthProducerSubchannel(
    assertThat(mockSubchannel).isSameInstanceAs(subchannel.delegate());
  public void helper_parentProducer() {
import io.grpc.ConnectivityStateInfo;
    LoadBalancer.Helper producerHelper = new HealthProducerHelper(mockHelper);
 *
    verify(listener).onSubchannelState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
    verify(mockSubchannel).start(listenerCaptor.capture());
    subchannel.start(listener);
  private LoadBalancer.SubchannelStateListener healthConsumerListener;
    verify(listener)
  }


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/*
        ConnectivityStateInfo.forNonError(ConnectivityState.CONNECTING));
import static org.mockito.Mockito.verify;
import org.mockito.ArgumentCaptor;
 * You may obtain a copy of the License at

            LoadBalancer.CreateSubchannelArgs.newBuilder()
import static org.mockito.Mockito.when;
import org.mockito.Mock;
    assertThat(subchannel.getAttributes().get(HAS_HEALTH_PRODUCER_LISTENER_KEY))
        mock(LoadBalancer.SubchannelStateListener.class);
 */
    when(mockHelper.createSubchannel(any(LoadBalancer.CreateSubchannelArgs.class))).thenReturn(
import static org.mockito.Mockito.verifyNoInteractions;
  public void setup() {
@RunWith(JUnit4.class)

            LoadBalancer.CreateSubchannelArgs.newBuilder()
import io.grpc.LoadBalancer;

import static org.mockito.ArgumentMatchers.any;
        .isEqualTo(Boolean.TRUE);


 * Copyright 2023 The gRPC Authors
import io.grpc.ConnectivityState;

import static org.mockito.Mockito.mock;
                .build());
 * you may not use this file except in compliance with the License.
import org.mockito.Captor;
import java.net.InetSocketAddress;
        .isEqualTo(Boolean.TRUE);
import org.junit.runners.JUnit4;
 * Unless required by applicable law or agreed to in writing, software
    verify(listener).onSubchannelState(


                .addOption(HEALTH_CONSUMER_LISTENER_ARG_KEY, healthConsumerListener)
}
        .isEqualTo(healthConsumerListener);
                .build());
  @Mock
  private LoadBalancer.Helper mockHelper;
    verify(mockHelper).createSubchannel(createSubchannelArgCaptor.capture());
  public final MockitoRule mocks = MockitoJUnit.rule();
            mockSubchannel, mock(LoadBalancer.SubchannelStateListener.class)));
        (HealthProducerHelper.HealthProducerSubchannel) producerHelper.createSubchannel(
        (HealthProducerHelper.HealthProducerSubchannel) producerHelper.createSubchannel(
    ArgumentCaptor<LoadBalancer.SubchannelStateListener> listenerCaptor =
  }
package io.grpc.util;
  public void helper_notParentProducer() {
  }
 * See the License for the specific language governing permissions and
 *
  @Captor
import org.mockito.junit.MockitoRule;
        ArgumentCaptor.forClass(LoadBalancer.SubchannelStateListener.class);
public class HealthProducerHelperTest {
import org.junit.Before;
import io.grpc.EquivalentAddressGroup;
import org.mockito.junit.MockitoJUnit;
  @Test
import java.util.Collections;
                .setAddresses(new EquivalentAddressGroup(
    when(mockSubchannel.getAttributes()).thenReturn(Attributes.EMPTY);
    LoadBalancer.SubchannelStateListener listener =

        ConnectivityStateInfo.forNonError(ConnectivityState.READY));
                    Collections.singletonList(new InetSocketAddress(10))))
    HealthProducerHelper.HealthProducerSubchannel subchannel =
        ConnectivityStateInfo.forNonError(ConnectivityState.CONNECTING));
    ArgumentCaptor<LoadBalancer.SubchannelStateListener> listenerCaptor =
import io.grpc.Attributes;
import static io.grpc.LoadBalancer.HEALTH_CONSUMER_LISTENER_ARG_KEY;
 * limitations under the License.
    subchannel.start(listener);
    verify(mockSubchannel).start(listenerCaptor.capture());
    verify(healthConsumerListener)
        ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
    when(mockHelper.createSubchannel(
        ArgumentCaptor.forClass(LoadBalancer.SubchannelStateListener.class);
  @Before
    parentListener.onSubchannelState(
import org.junit.Test;
    verifyNoInteractions(healthConsumerListener);
        mock(LoadBalancer.SubchannelStateListener.class);
        .onSubchannelState(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
                .setAddresses(new EquivalentAddressGroup(
  private LoadBalancer.Subchannel mockSubchannel;

    LoadBalancer.SubchannelStateListener parentListener = listenerCaptor.getValue();
                    Collections.singletonList(new InetSocketAddress(10))))
    assertThat(subchannel.getAttributes().get(HAS_HEALTH_PRODUCER_LISTENER_KEY))
    HealthProducerHelper.HealthProducerSubchannel subchannel =
  @Test
    listenerCaptor.getValue().onSubchannelState(
    LoadBalancer.SubchannelStateListener listener =
 * Licensed under the Apache License, Version 2.0 (the "License");
        any(LoadBalancer.CreateSubchannelArgs.class))).thenReturn(mockSubchannel);
    verify(mockHelper).createSubchannel(createSubchannelArgCaptor.capture());
 *
import static io.grpc.LoadBalancer.HAS_HEALTH_PRODUCER_LISTENER_KEY;
 * distributed under the License is distributed on an "AS IS" BASIS,
