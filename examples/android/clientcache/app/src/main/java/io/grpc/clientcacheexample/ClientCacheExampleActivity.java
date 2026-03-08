          }
            onlyIfCachedCheckBox.isChecked());
  private CheckBox onlyIfCachedCheckBox;
      boolean onlyIfCached = (boolean) params[5];
      }
      }
        try {
    @Override
        return;
 * Copyright 2015 The gRPC Authors
        }
import io.grpc.examples.helloworld.HelloRequest;
          reply =
        return reply.getMessage();

      sendButton.setEnabled(true);
        } else {
  private EditText portEdit;


    }
        return String.format("Failed... : %n%s", sw);
    ((InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE))
 * Unless required by applicable law or agreed to in writing, software
    }
      String portStr = (String) params[2];
                channel, SafeMethodCachingInterceptor.newSafeMethodCachingInterceptor(cache));
        HelloReply reply;
                    SafeMethodCachingInterceptor.ONLY_IF_CACHED_CALL_OPTION, true);
    resultText.setMovementMethod(new ScrollingMovementMethod());
    @Override

import android.widget.EditText;
    }
      } catch (Exception e) {
  private SafeMethodCachingInterceptor.Cache cache;
            noCacheCheckBox.isChecked(),
      boolean useGet = (boolean) params[3];
  private CheckBox getCheckBox;
  private EditText hostEdit;

    setContentView(R.layout.activity_clientcacheexample);
    cache = SafeMethodCachingInterceptor.newLruCache(CACHE_SIZE_IN_BYTES);
        e.printStackTrace(pw);
    onlyIfCachedCheckBox = (CheckBox) findViewById(R.id.only_if_cached_checkbox);
            hostEdit.getText().toString(),
        channel = ManagedChannelBuilder.forAddress(host, port).usePlaintext().build();
 * Licensed under the Apache License, Version 2.0 (the "License");
    private final WeakReference<Activity> activityReference;
      this.cache = cache;

import io.grpc.examples.helloworld.GreeterGrpc;
  private static final int CACHE_SIZE_IN_BYTES = 1 * 1024 * 1024; // 1MB
import android.text.method.ScrollingMovementMethod;
      Activity activity = activityReference.get();
              ClientCalls.blockingUnaryCall(
    super.onCreate(savedInstanceState);
    sendButton.setEnabled(false);
import java.lang.ref.WeakReference;
      String message = (String) params[1];
      if (channel != null) {
                callOptions.withOption(
    private ManagedChannel channel;
            callOptions =
      Button sendButton = (Button) activity.findViewById(R.id.send_button);
 *
  private static class GrpcTask extends AsyncTask<Object, Void, String> {
    getCheckBox = (CheckBox) findViewById(R.id.get_checkbox);
    sendButton = (Button) findViewById(R.id.send_button);
      this.activityReference = new WeakReference<Activity>(activity);
      }
import io.grpc.Channel;
  private EditText messageEdit;
 *
    protected void onPostExecute(String result) {
          }
import androidx.appcompat.app.AppCompatActivity;
        }
        Channel channelToUse =
            portEdit.getText().toString(),


      resultText.setText(result);
        HelloRequest request = HelloRequest.newBuilder().setName(message).build();
          MethodDescriptor<HelloRequest, HelloReply> safeCacheableUnaryCallMethod =
 * You may obtain a copy of the License at
 *
        Log.e(TAG, "RPC failed", e);
    hostEdit = (EditText) findViewById(R.id.host_edit_text);
  private CheckBox noCacheCheckBox;
        .hideSoftInputFromWindow(hostEdit.getWindowToken(), 0);
 * you may not use this file except in compliance with the License.
    resultText = (TextView) findViewById(R.id.grpc_response_text);
        .execute(
    portEdit = (EditText) findViewById(R.id.port_edit_text);
import android.widget.CheckBox;
      if (activity == null) {
package io.grpc.clientcacheexample;
import android.widget.Button;
import android.os.AsyncTask;
import android.util.Log;
          CallOptions callOptions = CallOptions.DEFAULT;
      boolean noCache = (boolean) params[4];
    resultText.setText("");
        if (useGet) {
    noCacheCheckBox = (CheckBox) findViewById(R.id.no_cache_checkbox);
import android.os.Bundle;
          channel.shutdown().awaitTermination(1, TimeUnit.SECONDS);
            ClientInterceptors.intercept(
        pw.flush();
        } catch (InterruptedException e) {
import android.content.Context;
}
 * See the License for the specific language governing permissions and
import io.grpc.ClientInterceptors;
  }
            callOptions =
  @Override
          reply = stub.sayHello(request);
          Thread.currentThread().interrupt();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          if (onlyIfCached) {
    new GrpcTask(this, cache)
          GreeterGrpc.GreeterBlockingStub stub = GreeterGrpc.newBlockingStub(channelToUse);
import android.widget.TextView;
  protected void onCreate(Bundle savedInstanceState) {
            messageEdit.getText().toString(),
import io.grpc.ManagedChannel;
        PrintWriter pw = new PrintWriter(sw);
import io.grpc.CallOptions;
  public void sendMessage(View view) {
import java.io.PrintWriter;
import java.util.concurrent.TimeUnit;
import java.io.StringWriter;
 *     http://www.apache.org/licenses/LICENSE-2.0
              GreeterGrpc.getSayHelloMethod().toBuilder().setSafe(true).build();
import android.view.inputmethod.InputMethodManager;
import io.grpc.ManagedChannelBuilder;
public final class ClientCacheExampleActivity extends AppCompatActivity {
 */
/*
    private final SafeMethodCachingInterceptor.Cache cache;
                callOptions.withOption(SafeMethodCachingInterceptor.NO_CACHE_CALL_OPTION, true);
                  channelToUse, safeCacheableUnaryCallMethod, callOptions, request);
    private GrpcTask(Activity activity, SafeMethodCachingInterceptor.Cache cache) {
import io.grpc.stub.ClientCalls;
  }
  private TextView resultText;
      int port = TextUtils.isEmpty(portStr) ? 0 : Integer.valueOf(portStr);
          if (noCache) {

  /** Sends RPC. Invoked when app button is pressed. */
  private static final String TAG = "grpcCacheExample";
import android.view.View;
 * distributed under the License is distributed on an "AS IS" BASIS,
      String host = (String) params[0];
    messageEdit = (EditText) findViewById(R.id.message_edit_text);
      TextView resultText = (TextView) activity.findViewById(R.id.grpc_response_text);
      try {
            getCheckBox.isChecked(),
        StringWriter sw = new StringWriter();
import io.grpc.examples.helloworld.HelloReply;
import android.app.Activity;
import android.text.TextUtils;
import io.grpc.MethodDescriptor;
  private Button sendButton;
  }
    protected String doInBackground(Object... params) {
 * limitations under the License.
