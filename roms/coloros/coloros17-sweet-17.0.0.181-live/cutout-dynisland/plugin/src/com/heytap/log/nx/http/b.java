package com.heytap.log.nx.http;

import android.content.Context;
import android.net.SSLSessionCache;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import com.heytap.log.collect.auto.d;
import com.heytap.log.log.h;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static a a;
    public static final Pattern b = Pattern.compile("^https?://[\\w\\-]+(\\.[\\w\\-]+)+([\\w\\-.,@?^=%&:/~+#]*[\\w\\-@?^=%&/~+#])?$");
    public static volatile SSLSessionCache c = null;

    public static synchronized c a(h hVar) {
        String str;
        String str2;
        c cVar = new c();
        d dVar = (d) hVar.f;
        dVar.getClass();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                String str3 = (String) hVar.c;
                if (!TextUtils.isEmpty(null)) {
                    str3 = str3 + "?null";
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                ArrayMap arrayMap = (ArrayMap) hVar.d;
                if (arrayMap != null && arrayMap.size() > 0) {
                    for (Map.Entry entry : ((ArrayMap) hVar.d).entrySet()) {
                        httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                cVar.a = responseCode;
                if (responseCode == 200) {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (inputStream == null) {
                        return cVar;
                    }
                    String strZ = dVar.z();
                    FileOutputStream fileOutputStream2 = new FileOutputStream(strZ);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            fileOutputStream2.write(bArr, 0, i);
                        }
                        inputStream.close();
                        fileOutputStream2.close();
                        cVar.d = new File(strZ);
                        String headerField = httpURLConnection.getHeaderField("hlogcfg");
                        if (!TextUtils.isEmpty(headerField)) {
                            ArrayMap arrayMap2 = new ArrayMap();
                            arrayMap2.put("hlogcfg", headerField);
                            cVar.c = arrayMap2;
                        }
                        fileOutputStream = fileOutputStream2;
                    } catch (MalformedURLException e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        Log.e("httpsConn", "http response error : " + e.toString());
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e2) {
                                str = "httpsConn";
                                str2 = "http response error : " + e2.toString();
                                Log.e(str, str2);
                            }
                        }
                    } catch (ProtocolException e3) {
                        e = e3;
                        fileOutputStream = fileOutputStream2;
                        Log.e("httpsConn", "http response error : " + e.toString());
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e4) {
                                str = "httpsConn";
                                str2 = "http response error : " + e4.toString();
                                Log.e(str, str2);
                            }
                        }
                    } catch (IOException e5) {
                        e = e5;
                        fileOutputStream = fileOutputStream2;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e6) {
                                str = "httpsConn";
                                str2 = "http response error : " + e6.toString();
                                Log.e(str, str2);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e7) {
                                Log.e("httpsConn", "http response error : " + e7.toString());
                            }
                        }
                        throw th;
                    }
                } else {
                    Log.e("httpsConn", "http response error code : " + responseCode);
                }
                httpURLConnection.disconnect();
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e8) {
                        str = "httpsConn";
                        str2 = "http response error : " + e8.toString();
                        Log.e(str, str2);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (MalformedURLException e9) {
            e = e9;
        } catch (ProtocolException e10) {
            e = e10;
        } catch (IOException e11) {
            e = e11;
        }
        return cVar;
    }

    public static SSLSocketFactory b(a aVar) {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{aVar}, null);
            c(sSLContext);
            return sSLContext.getSocketFactory();
        } catch (Exception e) {
            Log.w("HttpsUtils", "getSocketFactory failed : " + e.getMessage());
            return null;
        }
    }

    public static void c(SSLContext sSLContext) {
        sSLContext.getClientSessionContext().setSessionCacheSize(0);
        sSLContext.getClientSessionContext().setSessionTimeout(604800);
        if (c != null) {
            try {
                SSLSessionCache.class.getMethod("install", SSLSessionCache.class, SSLContext.class).invoke(null, c, sSLContext);
            } catch (Throwable th) {
                Log.d("HttpsUtils", "installSSLSessionCache error: " + th.getMessage());
            }
        }
    }

    public static synchronized c d(h hVar) {
        c cVar;
        cVar = new c();
        String string = null;
        try {
            try {
                try {
                    try {
                        String str = (String) hVar.c;
                        Log.d("httpsConn", "request urls : " + str);
                        if (!TextUtils.isEmpty(null)) {
                            str = str + "?null";
                        }
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                        ArrayMap arrayMap = (ArrayMap) hVar.d;
                        if (arrayMap != null && arrayMap.size() > 0) {
                            for (Map.Entry entry : ((ArrayMap) hVar.d).entrySet()) {
                                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                        httpURLConnection.setRequestMethod(hVar.n());
                        if (hVar.n().equalsIgnoreCase("POST")) {
                            httpURLConnection.setDoOutput(true);
                        }
                        httpURLConnection.setConnectTimeout(5000);
                        httpURLConnection.connect();
                        if (((File) hVar.e) != null) {
                            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                            FileInputStream fileInputStream = new FileInputStream((File) hVar.e);
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i = fileInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                dataOutputStream.write(bArr, 0, i);
                            }
                            dataOutputStream.flush();
                            dataOutputStream.close();
                            fileInputStream.close();
                        }
                        if (!TextUtils.isEmpty(null)) {
                            DataOutputStream dataOutputStream2 = new DataOutputStream(httpURLConnection.getOutputStream());
                            dataOutputStream2.writeBytes(null);
                            dataOutputStream2.flush();
                            dataOutputStream2.close();
                        }
                        int responseCode = httpURLConnection.getResponseCode();
                        cVar.a = responseCode;
                        Log.d("httpsConn", "response code : " + responseCode);
                        if (responseCode < 200 || responseCode >= 300) {
                            try {
                                InputStream errorStream = httpURLConnection.getErrorStream();
                                try {
                                    if (errorStream != null) {
                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream));
                                        StringBuilder sb = new StringBuilder();
                                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                            sb.append(line);
                                        }
                                        string = sb.toString();
                                    } else {
                                        string = "HTTP error: " + responseCode;
                                    }
                                    if (errorStream != null) {
                                        errorStream.close();
                                    }
                                } catch (Throwable th) {
                                    if (errorStream != null) {
                                        try {
                                            errorStream.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                    throw th;
                                }
                            } catch (IOException unused) {
                                string = "HTTP error: " + responseCode + " (failed to read error response)";
                            }
                        } else {
                            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                            try {
                                String line2 = bufferedReader2.readLine();
                                while (line2 != null) {
                                    if (string != null) {
                                        line2 = string + line2;
                                    }
                                    string = line2;
                                    line2 = bufferedReader2.readLine();
                                }
                                bufferedReader2.close();
                            } catch (Throwable th3) {
                                try {
                                    bufferedReader2.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                                throw th3;
                            }
                        }
                        cVar.b = string;
                        httpURLConnection.disconnect();
                    } catch (MalformedURLException e) {
                        e.printStackTrace();
                    }
                } catch (ProtocolException e2) {
                    e2.printStackTrace();
                }
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            cVar.b = string;
        } catch (Throwable th5) {
            cVar.b = null;
            throw th5;
        }
        return cVar;
    }

    public static synchronized c e(h hVar) {
        c cVar;
        Context context;
        cVar = new c();
        String string = null;
        try {
            try {
                String str = (String) hVar.c;
                if (!TextUtils.isEmpty(null)) {
                    str = str + "?null";
                }
                URL url = new URL(str);
                if (a == null) {
                    Log.d("HttpsUtils", "createUrlConnection systemDefaultTrustManager");
                    a = new a(f());
                    if (c == null && (context = com.heytap.log.util.a.e) != null) {
                        c = new SSLSessionCache(context);
                    }
                }
                HttpsURLConnection.setDefaultSSLSocketFactory(b(a));
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                ArrayMap arrayMap = (ArrayMap) hVar.d;
                if (arrayMap != null && arrayMap.size() > 0) {
                    for (Map.Entry entry : arrayMap.entrySet()) {
                        httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                httpsURLConnection.setRequestMethod(hVar.n());
                if (hVar.n().equalsIgnoreCase("POST")) {
                    httpsURLConnection.setDoOutput(true);
                }
                httpsURLConnection.connect();
                if (((File) hVar.e) != null) {
                    DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
                    FileInputStream fileInputStream = new FileInputStream((File) hVar.e);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        dataOutputStream.write(bArr, 0, i);
                    }
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    fileInputStream.close();
                }
                if (!TextUtils.isEmpty(null)) {
                    DataOutputStream dataOutputStream2 = new DataOutputStream(httpsURLConnection.getOutputStream());
                    dataOutputStream2.writeBytes(null);
                    dataOutputStream2.flush();
                    dataOutputStream2.close();
                }
                int responseCode = httpsURLConnection.getResponseCode();
                ArrayMap arrayMap2 = new ArrayMap();
                arrayMap2.putAll(httpsURLConnection.getHeaderFields());
                cVar.c = arrayMap2;
                cVar.a = responseCode;
                if (responseCode < 200 || responseCode >= 300) {
                    try {
                        InputStream errorStream = httpsURLConnection.getErrorStream();
                        try {
                            if (errorStream != null) {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream));
                                StringBuilder sb = new StringBuilder();
                                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                    sb.append(line);
                                }
                                string = sb.toString();
                            } else {
                                string = "HTTP error: " + responseCode;
                            }
                            if (errorStream != null) {
                                errorStream.close();
                            }
                        } catch (Throwable th) {
                            if (errorStream != null) {
                                try {
                                    errorStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (IOException unused) {
                        string = "HTTP error: " + responseCode + " (failed to read error response)";
                    }
                } else {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
                    try {
                        for (String line2 = bufferedReader2.readLine(); line2 != null; line2 = bufferedReader2.readLine()) {
                            string = string != null ? string + line2 : line2;
                        }
                        bufferedReader2.close();
                    } catch (Throwable th3) {
                        try {
                            bufferedReader2.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
                httpsURLConnection.disconnect();
            } catch (Throwable th5) {
                cVar.b = null;
                throw th5;
            }
        } catch (Exception e) {
            Log.e("HttpsUtils", "HttpsURLConnection exception : " + e.getMessage());
        }
        cVar.b = string;
        return cVar;
    }

    public static X509TrustManager f() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (GeneralSecurityException unused) {
            throw new AssertionError();
        }
    }
}
