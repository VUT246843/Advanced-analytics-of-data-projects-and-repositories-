
 * You may obtain a copy of the License at
  public static SubchannelPicker pickerReturns(final ArgumentMatcher<PickResult> matcher) {
        return "[picker returns: result " + matcher + "]";
/*
  private LoadBalancerMatchers() {}

 * Unless required by applicable law or agreed to in writing, software
 */
        return "[with code " + code + "]";
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
      @Override public String toString() {
      @Override public boolean matches(PickResult obj) {
    return pickerReturns(new ArgumentMatcher<PickResult>() {
import io.grpc.LoadBalancer.PickSubchannelArgs;
import io.grpc.LoadBalancer.PickResult;
 */
/**
    return pickerReturns(new ArgumentMatcher<PickResult>() {
    return argThat(new ArgumentMatcher<SubchannelPicker>() {
      }
      }

 *
 * See the License for the specific language governing permissions and
        return result.equals(obj);
        return matcher.matches(picker.pickSubchannel(mock(PickSubchannelArgs.class)));

      @Override public boolean matches(SubchannelPicker picker) {
  }
      }
    });
        return obj.getStatus() != null && code.equals(obj.getStatus().getCode());
 *
      }
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    });
        return "[equals " + result + "]";
}
    });
      @Override public boolean matches(PickResult obj) {
  public static SubchannelPicker pickerReturns(Status.Code code) {
import io.grpc.LoadBalancer.SubchannelPicker;
 * you may not use this file except in compliance with the License.
      @Override public String toString() {
  public static SubchannelPicker pickerReturns(final PickResult result) {
  }


      }

 * Mockito matchers for testing LoadBalancers.

 * Copyright 2023 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");

import static org.mockito.Mockito.argThat;
import org.mockito.ArgumentMatcher;
 * limitations under the License.
      @Override public String toString() {
public final class LoadBalancerMatchers {

      }
import static org.mockito.Mockito.mock;
package io.grpc;
