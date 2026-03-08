 */
import javax.net.ssl.SSLSession;
 * you may not use this file except in compliance with the License.
  public void setWantClientAuth(boolean want) {


  }
  public boolean getWantClientAuth() {
 *




  public void setNeedClientAuth(boolean need) {
package io.grpc.okhttp;
  }
  public boolean getNeedClientAuth() {
 * Copyright 2024 The gRPC Authors
    return false;
  @Override

  @Override

 */

  }
  @Override
class NoopSslSocket extends SSLSocket {
  public void startHandshake() throws IOException {
  @Override
  @Override
  @Override
  }
 *
}
  }
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0

  public void setEnabledCipherSuites(String[] suites) {
  @Override

  public boolean getEnableSessionCreation() {
    return false;
  public SSLSession getSession() {
/** A no-op ssl socket, to facilitate overriding only the required methods in specific

  public void setUseClientMode(boolean mode) {

  public String[] getSupportedCipherSuites() {
    return new String[0];
/*
  }
  }
  @Override
  @Override
    return new String[0];
import javax.net.ssl.HandshakeCompletedListener;
  public void setEnabledProtocols(String[] protocols) {
  @Override
 * implementations.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return false;



  public void addHandshakeCompletedListener(HandshakeCompletedListener listener) {

  public String[] getEnabledCipherSuites() {
  @Override


  public String[] getEnabledProtocols() {

 * See the License for the specific language governing permissions and
  public void setEnableSessionCreation(boolean flag) {
  }

  }
    return null;
    return new String[0];
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
  }

 *
 * You may obtain a copy of the License at
  }

  }

  }
  @Override
import java.io.IOException;
  }
  @Override
  @Override
    return new String[0];
  @Override
  }
  public String[] getSupportedProtocols() {
 * distributed under the License is distributed on an "AS IS" BASIS,

  @Override
 * Unless required by applicable law or agreed to in writing, software
  public boolean getUseClientMode() {
  public void removeHandshakeCompletedListener(HandshakeCompletedListener listener) {

import javax.net.ssl.SSLSocket;


  }
    return false;

 * limitations under the License.
  }
  }
