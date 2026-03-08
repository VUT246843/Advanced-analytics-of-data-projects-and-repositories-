    doReturn(asyncContext).when(request).startAsync(request, response);
    verify(asyncContext).setTimeout(1 + ServletAdapter.ASYNC_TIMEOUT_SAFETY_MARGIN);
    doReturn(outputStream).when(response).getOutputStream();
    HttpServletRequest request = mock(HttpServletRequest.class);
 *
    doReturn("remote").when(request).getRemoteHost();
import javax.servlet.ServletOutputStream;
    doReturn(true).when(request).isAsyncSupported();
    doReturn(8080).when(request).getLocalPort();
import static org.mockito.ArgumentMatchers.any;
    // StringTokenizer is actually Enumeration<String>
    servletAdapter.doPost(request, response);
        new ServletServerBuilder().scheduledExecutorService(scheduler);
 * You may obtain a copy of the License at
 */



    doReturn(headerNames).when(request).getHeaderNames();
    verify(scheduler, timeout(5000).atLeastOnce())
    @SuppressWarnings({"JdkObsolete", "unchecked"})
import java.util.concurrent.ScheduledExecutorService;
import org.junit.runner.RunWith;
  public void scheduledExecutorService() throws Exception {
    ServletAdapter servletAdapter = serverBuilder.buildServletAdapter();
import javax.servlet.ServletInputStream;
  @Test
import org.junit.Test;
import java.util.concurrent.TimeUnit;
    ServletInputStream inputStream = mock(ServletInputStream.class);
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
import static org.mockito.Mockito.doReturn;

        .schedule(any(Runnable.class), anyLong(), any(TimeUnit.class));
import org.junit.runners.JUnit4;
}

import static org.mockito.Mockito.mock;
        (Enumeration<String>) ((Enumeration<?>) new StringTokenizer("1m"));
 * See the License for the specific language governing permissions and
public class ServletServerBuilderTest {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
    doReturn("application/grpc").when(request).getContentType();
    doReturn(headers).when(request).getHeaders("grpc-timeout");
/** Test for {@link ServletServerBuilder}. */
@RunWith(JUnit4.class)
    doReturn(future).when(scheduler).schedule(any(Runnable.class), anyLong(), any(TimeUnit.class));
 * Licensed under the Apache License, Version 2.0 (the "License");
    doReturn("1.1.1.1").when(request).getLocalAddr();

    doReturn(80).when(request).getRemotePort();
    HttpServletResponse response = mock(HttpServletResponse.class);

import static org.mockito.Mockito.verify;
/*
    // scheduled.
    Enumeration<String> headers =
import static org.mockito.Mockito.timeout;
 *
import java.util.concurrent.ScheduledFuture;
import static org.mockito.ArgumentMatchers.anyLong;
    doReturn(request).when(asyncContext).getRequest();
        (Enumeration<String>) ((Enumeration<?>) new StringTokenizer("grpc-timeout"));
import javax.servlet.http.HttpServletRequest;
 * limitations under the License.
    // It doesn't matter what tasks (such as handshake timeout and request deadline) are actually
    ServletServerBuilder serverBuilder =
    @SuppressWarnings({"JdkObsolete", "unchecked"}) // Required by servlet API signatures.
 * Copyright 2022 The gRPC Authors
package io.grpc.servlet;
import java.util.Enumeration;
    Enumeration<String> headerNames =
    doReturn(new StringBuffer("localhost:8080")).when(request).getRequestURL();
    ScheduledFuture<?> future = mock(ScheduledFuture.class);
 *
 * you may not use this file except in compliance with the License.
    doReturn(inputStream).when(request).getInputStream();

    AsyncContext asyncContext = mock(AsyncContext.class);
import javax.servlet.http.HttpServletResponse;

    ServletOutputStream outputStream = mock(ServletOutputStream.class);
    doReturn("/hello/world").when(request).getRequestURI();
 * Unless required by applicable law or agreed to in writing, software
    doReturn(response).when(asyncContext).getResponse();
import javax.servlet.AsyncContext;
    // The following just verifies that scheduler is populated to the transport.
import java.util.StringTokenizer;
    ScheduledExecutorService scheduler = mock(ScheduledExecutorService.class);
