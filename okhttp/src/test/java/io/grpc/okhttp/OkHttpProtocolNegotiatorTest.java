 * distributed under the License is distributed on an "AS IS" BASIS,


 */
        () -> negotiator.negotiate(androidSock, "hostname", ImmutableList.of(Protocol.HTTP_2)));
    when(platform.getTlsExtensionType()).thenReturn(TlsExtensionType.NPN);
    FakeAndroidSslSocket androidSock = new FakeAndroidSslSocketNpn();
    doReturn(parameters).when(sock).getSSLParameters();
import java.io.IOException;

  @Test
      return "h2".getBytes(UTF_8);
import static java.nio.charset.StandardCharsets.UTF_8;
    assertEquals("h2", actual);
  }
    OkHttpProtocolNegotiator negotiator = OkHttpProtocolNegotiator.createNegotiator(cl);
import static org.mockito.Mockito.doThrow;
      return null;
import javax.net.ssl.HandshakeCompletedListener;
 */
    OkHttpProtocolNegotiator negotiator = OkHttpProtocolNegotiator.createNegotiator(cl);
      return null;
    @Override
      @Override

import io.grpc.okhttp.internal.Protocol;
    public void setNpnProtocols(byte[] arg) {}

        () -> negotiator.negotiate(sock, "hostname", ImmutableList.of(Protocol.HTTP_2)));
    verify(platform).afterHandshake(sock);

import org.junit.runner.RunWith;

    @Override
      return null;
      }
  @Test


 * limitations under the License.
    public void setUseSessionTickets(boolean arg) {}
  }
    AndroidNegotiator negotiator = new AndroidNegotiator(platform);
    public void addHandshakeCompletedListener(HandshakeCompletedListener listener) {}
    assertThat(e).hasMessageThat().isEqualTo("TLS ALPN negotiation failed with protocols: [h2]");
    }
import io.grpc.okhttp.internal.Platform;
    public boolean getWantClientAuth() {
  @Test
      @Override
    }
    public boolean getUseClientMode() {
      @Override
    @Override
    ClassLoader cl = new ClassLoader(this.getClass().getClassLoader()) {
 *

    public void setAlpnProtocols(byte[] arg) {}
  }

    @Override

  @VisibleForTesting // Must be public for reflection to work
    public boolean getEnableSessionCreation() {
    }
    public String[] getSupportedCipherSuites() {
 * You may obtain a copy of the License at
  public void negotiate_handshakeFails() throws IOException {
    @Override
  @Test

import static org.junit.Assert.assertNotNull;
    }
import io.grpc.okhttp.OkHttpProtocolNegotiator.AndroidNegotiator;

 *     http://www.apache.org/licenses/LICENSE-2.0
    verify(sock).startHandshake();
    ClassLoader cl = new ClassLoader(this.getClass().getClassLoader()) {
    AndroidNegotiator negotiator = new AndroidNegotiator(platform);
        return super.findClass(name);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      return null;
    public boolean getNeedClientAuth() {
    String actual = negotiator.getSelectedProtocol(androidSock);
    assertThat(e).hasMessageThat().isEqualTo("expected");
    }
}
    }
    assertEquals("h2", actual);
    FakeAndroidSslSocket androidSock = new FakeAndroidSslSocket() {
import javax.net.ssl.SSLSocket;
          throw new ClassNotFoundException();
      return false;


    assertFalse(OkHttpProtocolNegotiator.isValidHostName("test_cert_2"));
        }
  }

    assertEquals(OkHttpProtocolNegotiator.class, negotiator.getClass());
 * you may not use this file except in compliance with the License.


  public void negotiate_android_handshakeFails() {
  }
    @Override
  }
    @Override
    when(platform.getTlsExtensionType()).thenReturn(TlsExtensionType.ALPN_AND_NPN);
        // Just don't throw.
  // Checks that the super class is properly invoked.
    public void setNeedClientAuth(boolean need) {}
    public SSLSession getSession() {
    @Override

  @Test
    };

import io.grpc.okhttp.internal.Platform.TlsExtensionType;
package io.grpc.okhttp;
    @Override
import javax.net.ssl.SSLParameters;
    OkHttpProtocolNegotiator negotiator = new OkHttpProtocolNegotiator(platform);

  @Test
        throw new IOException("expected");
      return false;

    @Override
 * Copyright 2015 The gRPC Authors
    public String[] getEnabledCipherSuites() {
  }
    when(platform.getTlsExtensionType()).thenReturn(TlsExtensionType.ALPN_AND_NPN);

      return null;
    public byte[] getAlpnSelectedProtocol() {


    ClassLoader cl = new ClassLoader(this.getClass().getClassLoader()) {

  @Test
  @VisibleForTesting
    public byte[] getNpnSelectedProtocol() {
          return null;
    assertEquals(AndroidNegotiator.class, negotiator.getClass());
import static org.mockito.Mockito.doReturn;
 * Tests for {@link OkHttpProtocolNegotiator}.
  @Test
import static org.junit.Assert.assertThrows;
import org.junit.runners.JUnit4;
import com.google.common.annotations.VisibleForTesting;
    };
import javax.net.ssl.SSLSession;
 *
    assertNotNull(OkHttpProtocolNegotiator.get());
    }
  public static class FakeAndroidSslSocketNpn extends FakeAndroidSslSocket {
      return null;


        }
    @Override
  public static class FakeAndroidSslSocketAlpn extends FakeAndroidSslSocket {
    IOException e = assertThrows(IOException.class,
    assertThrows(IOException.class,
        () -> negotiator.negotiate(sock, "hostname", ImmutableList.of(Protocol.HTTP_2)));


import static org.mockito.Mockito.verify;
          return null;

  }
    @Override
    }

    public byte[] getNpnSelectedProtocol() {
  public void createNegotiator_isAndroidLegacy() {

        return super.findClass(name);
@RunWith(JUnit4.class)

    @Override
  // A fake of org.conscrypt.OpenSSLSocketImpl
 *

    when(platform.getSelectedProtocol(ArgumentMatchers.<SSLSocket>any())).thenReturn("h2");
  public void createNegotiator_isAndroid() {
    public byte[] getAlpnSelectedProtocol() {
  }
    public void startHandshake() throws IOException {}
    public String[] getSupportedProtocols() {
/**
    doThrow(new IOException()).when(sock).startHandshake();
import org.junit.Test;
    @Override

import static org.junit.Assert.assertFalse;
    };
    public void setWantClientAuth(boolean want) {}
        if ("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl".equals(name)) {


    FakeAndroidSslSocket androidSock = new FakeAndroidSslSocketAlpn();
    }
import com.google.common.collect.ImmutableList;
    };

    String actual = negotiator.getSelectedProtocol(androidSock);
/*
  }
import static org.junit.Assert.assertEquals;

  }
    public void setEnabledCipherSuites(String[] suites) {}
    public String[] getEnabledProtocols() {

      protected Class<?> findClass(String name) throws ClassNotFoundException {
        if ("com.android.org.conscrypt.OpenSSLSocketImpl".equals(name)) {
    SSLParameters parameters = new SSLParameters();
  @VisibleForTesting
    RuntimeException e = assertThrows(RuntimeException.class,
    Platform platform = mock(Platform.class);
import static org.mockito.Mockito.mock;
  }
  public static class FakeAndroidSslSocket extends SSLSocket {
    @Override
      @Override
  public void negotiatorNotNull() {
    assertEquals("h2", actual);




    assertEquals(AndroidNegotiator.class, negotiator.getClass());
import static org.mockito.Mockito.when;
  }
      protected Class<?> findClass(String name) throws ClassNotFoundException {
      }
      protected Class<?> findClass(String name) throws ClassNotFoundException {
    @Override
  public void negotiate_success() throws Exception {
    @Override
      public void startHandshake() throws IOException {
  public void getSelectedProtocol_alpn() throws Exception {
    }
  public void getSelectedProtocol_npn() throws Exception {



import static com.google.common.truth.Truth.assertThat;
    public void setHostname(String arg) {}
  public void createNegotiator_notAndroid() {

        }
      return false;
    public void setEnableSessionCreation(boolean flag) {}
    OkHttpProtocolNegotiator negotiator = OkHttpProtocolNegotiator.createNegotiator(cl);
 * See the License for the specific language governing permissions and
  private final Platform platform = mock(Platform.class);
    }
    verify(platform).getSelectedProtocol(sock);
    public void setEnabledProtocols(String[] protocols) {}

 * Unless required by applicable law or agreed to in writing, software
    public void removeHandshakeCompletedListener(HandshakeCompletedListener listener) {}

      return null;
  public void isValidHostName_withUnderscore() {

  @Test
    String actual = negotiator.negotiate(sock, "hostname", ImmutableList.of(Protocol.HTTP_2));
    OkHttpProtocolNegotiator negotiator = OkHttpProtocolNegotiator.get();
    }
        if ("com.android.org.conscrypt.OpenSSLSocketImpl".equals(name)) {

  @Test
      return "h2".getBytes(UTF_8);
 * Licensed under the Apache License, Version 2.0 (the "License");
        return super.findClass(name);
public class OkHttpProtocolNegotiatorTest {
import org.mockito.ArgumentMatchers;
  @Test
      }

        // Just don't throw.
  public void negotiate_noSelectedProtocol() {
    }
  }
    @Override

    AndroidNegotiator negotiator = new AndroidNegotiator(platform);
      }
    public void setUseClientMode(boolean mode) {}
      return false;
    @Override
  private final SSLSocket sock = mock(SSLSocket.class);
    OkHttpProtocolNegotiator negotiator = new OkHttpProtocolNegotiator(platform);
    @Override

