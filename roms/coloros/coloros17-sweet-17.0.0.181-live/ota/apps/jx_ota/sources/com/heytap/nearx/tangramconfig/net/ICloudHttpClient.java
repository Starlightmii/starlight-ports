package com.heytap.nearx.tangramconfig.net;

import com.heytap.msp.okipc.Constants;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.bean.Okio_api_250Kt;
import com.heytap.nearx.tangramconfig.stat.Const;
import hg.k;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.BindException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.collections.x;
import kotlin.io.b;
import kotlin.jvm.internal.j;
import kotlin.text.c;
import kotlin.text.o;
import okio.BufferedSource;
import sf.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient;", "", "sendRequest", "Lcom/heytap/nearx/tangramconfig/net/IResponse;", "request", "Lcom/heytap/nearx/tangramconfig/net/IRequest;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ICloudHttpClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient$Companion;", "", "()V", "DEFAULT", "Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient;", "getDEFAULT", "()Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final ICloudHttpClient DEFAULT = new ICloudHttpClient() { // from class: com.heytap.nearx.tangramconfig.net.ICloudHttpClient$Companion$DEFAULT$1
            @Override // com.heytap.nearx.tangramconfig.net.ICloudHttpClient
            public IResponse sendRequest(IRequest request) {
                String url;
                List<String> value;
                j.g(request, "request");
                try {
                    if (o.a0(request.getUrl(), Const.UPDATE_PATH_V3) && o.a0(request.getUrl(), Const.UPDATE_PATH_CHECK_UPDATE)) {
                        url = request.getUrl();
                    } else {
                        String url2 = request.getUrl();
                        String str = o.a0(url2, "?") ? "&" : "?";
                        String str2 = str;
                        url = url2;
                        for (Map.Entry<String, String> entry : request.getParams().entrySet()) {
                            url = url + str2 + entry.getKey() + '=' + entry.getValue();
                            str2 = "&";
                        }
                    }
                    URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
                    j.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    final HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    int iIntValue = ((Number) request.config(IRequest.CONNECT_TIME_OUT)).intValue();
                    if (iIntValue > 0) {
                        httpURLConnection.setConnectTimeout(iIntValue);
                    }
                    int iIntValue2 = ((Number) request.config(IRequest.READ_TIME_OUT)).intValue();
                    if (iIntValue2 > 0) {
                        httpURLConnection.setReadTimeout(iIntValue2);
                    }
                    for (Map.Entry<String, String> entry2 : request.getHeader().entrySet()) {
                        httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
                    }
                    request.getParams().get(Constants.BODY);
                    if (o.a0(request.getUrl(), Const.UPDATE_PATH_V3) && o.a0(request.getUrl(), Const.UPDATE_PATH_CHECK_UPDATE)) {
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setDoOutput(true);
                        OutputStream outputStream = httpURLConnection.getOutputStream();
                        try {
                            String str3 = request.getParams().get(Constants.BODY);
                            if (str3 != null) {
                                Charset charset = c.f10965a;
                                byte[] bytes = str3.getBytes(charset);
                                j.f(bytes, "this as java.lang.String).getBytes(charset)");
                                int length = bytes.length;
                                byte[] bytes2 = str3.getBytes(charset);
                                j.f(bytes2, "this as java.lang.String).getBytes(charset)");
                                outputStream.write(bytes2, 0, length);
                            }
                            b.a(outputStream, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                b.a(outputStream, th);
                                throw th2;
                            }
                        }
                    } else {
                        httpURLConnection.setRequestMethod("GET");
                    }
                    httpURLConnection.connect();
                    InputStream inputStream = httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    j.f(inputStream, "if (connection.responseC…eam\n                    }");
                    BufferedSource buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSource(inputStream));
                    final byte[] byteArray = buffer.readByteArray();
                    buffer.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    String responseMessage = httpURLConnection.getResponseMessage();
                    j.f(responseMessage, "connection.responseMessage");
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    j.f(headerFields, "connection.headerFields");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, List<String>> entry3 : headerFields.entrySet()) {
                        if (entry3.getKey() != null && (value = entry3.getValue()) != null && !value.isEmpty()) {
                            linkedHashMap.put(entry3.getKey(), entry3.getValue());
                        }
                    }
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                        Object key = entry4.getKey();
                        j.d(key);
                        Object value2 = entry4.getValue();
                        j.f(value2, "it.value");
                        arrayList.add(k.K(key, n.D0((Iterable) value2, null, null, null, null, 63)));
                    }
                    return new IResponse(responseCode, responseMessage, x.v0(x.t0(arrayList)), new a() { // from class: com.heytap.nearx.tangramconfig.net.ICloudHttpClient$Companion$DEFAULT$1$sendRequest$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // sf.a
                        /* JADX INFO: renamed from: invoke */
                        public final byte[] mo43invoke() {
                            return byteArray;
                        }
                    }, new a() { // from class: com.heytap.nearx.tangramconfig.net.ICloudHttpClient$Companion$DEFAULT$1$sendRequest$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // sf.a
                        /* JADX INFO: renamed from: invoke */
                        public final Long mo43invoke() {
                            return Long.valueOf(httpURLConnection.getContentLength());
                        }
                    }, request.getConfigs());
                } catch (BindException e3) {
                    return new IResponse(IResponse.RESPONSE_CODE_BIND, e3.toString(), null, null, null, null, 60, null);
                } catch (ConnectException e10) {
                    return new IResponse(IResponse.RESPONSE_CODE_CONNECT, e10.toString(), null, null, null, null, 60, null);
                } catch (HttpRetryException e11) {
                    return new IResponse(IResponse.RESPONSE_CODE_HTTP_RETRY, e11.toString(), null, null, null, null, 60, null);
                } catch (MalformedURLException e12) {
                    return new IResponse(IResponse.RESPONSE_CODE_MALFORMED_URL, e12.toString(), null, null, null, null, 60, null);
                } catch (NoRouteToHostException e13) {
                    return new IResponse(IResponse.RESPONSE_CODE_NO_ROUTE_TO_HOST, e13.toString(), null, null, null, null, 60, null);
                } catch (PortUnreachableException e14) {
                    return new IResponse(IResponse.RESPONSE_CODE_PORT_UNREACHABLE, e14.toString(), null, null, null, null, 60, null);
                } catch (ProtocolException e15) {
                    return new IResponse(IResponse.RESPONSE_CODE_PROTOCOL, e15.toString(), null, null, null, null, 60, null);
                } catch (SocketException e16) {
                    return new IResponse(IResponse.RESPONSE_CODE_SOCKET, e16.toString(), null, null, null, null, 60, null);
                } catch (SocketTimeoutException e17) {
                    return new IResponse(IResponse.RESPONSE_CODE_SOCKET_TIMEOUT, e17.toString(), null, null, null, null, 60, null);
                } catch (UnknownHostException e18) {
                    return new IResponse(IResponse.RESPONSE_CODE_UNKNOWN_HOST, e18.toString(), null, null, null, null, 60, null);
                } catch (UnknownServiceException e19) {
                    return new IResponse(IResponse.RESPONSE_CODE_UNKNOWN_SERVICE, e19.toString(), null, null, null, null, 60, null);
                } catch (SSLHandshakeException e20) {
                    return new IResponse(IResponse.RESPONSE_CODE_SSL_HAND_SHAKE, e20.toString(), null, null, null, null, 60, null);
                } catch (SSLKeyException e21) {
                    return new IResponse(IResponse.RESPONSE_CODE_SSL_KEY, e21.toString(), null, null, null, null, 60, null);
                } catch (SSLPeerUnverifiedException e22) {
                    return new IResponse(IResponse.RESPONSE_CODE_SSL_PEER_UNVERIFIED, e22.toString(), null, null, null, null, 60, null);
                } catch (SSLProtocolException e23) {
                    return new IResponse(IResponse.RESPONSE_CODE_SSL_PROTOCOL, e23.toString(), null, null, null, null, 60, null);
                } catch (SSLException e24) {
                    return new IResponse(IResponse.RESPONSE_CODE_SSL, e24.toString(), null, null, null, null, 60, null);
                } catch (IOException e25) {
                    return new IResponse(IResponse.RESPONSE_CODE_IO, e25.toString(), null, null, null, null, 60, null);
                } catch (URISyntaxException e26) {
                    return new IResponse(IResponse.RESPONSE_CODE_URI_SYNTAX, e26.toString(), null, null, null, null, 60, null);
                } catch (Exception e27) {
                    return new IResponse(999, e27.toString(), null, null, null, null, 60, null);
                }
            }
        };

        private Companion() {
        }

        public final ICloudHttpClient getDEFAULT() {
            return DEFAULT;
        }
    }

    IResponse sendRequest(IRequest request);
}
