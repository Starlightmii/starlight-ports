package com.bumptech.glide.load.data;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d3.i f2965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HttpURLConnection f2967c;
    public InputStream d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f2968e;

    public l(d3.i iVar, int i7) {
        this.f2965a = iVar;
        this.f2966b = i7;
    }

    public static int c(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e10) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e10);
            return -1;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        InputStream inputStream = this.d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f2967c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f2967c = null;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f2968e = true;
    }

    public final InputStream d(URL url, int i7, URL url2, Map map) throws x2.c {
        if (i7 >= 5) {
            throw new x2.c("Too many (> 5) redirects!", -1, null);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new x2.c("In re-direct loop", -1, null);
                }
            } catch (URISyntaxException unused) {
            }
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            int i10 = this.f2966b;
            httpURLConnection.setConnectTimeout(i10);
            httpURLConnection.setReadTimeout(i10);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.f2967c = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.d = this.f2967c.getInputStream();
                if (this.f2968e) {
                    return null;
                }
                int iC = c(this.f2967c);
                int i11 = iC / 100;
                if (i11 == 2) {
                    HttpURLConnection httpURLConnection2 = this.f2967c;
                    try {
                        if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                            this.d = new s3.d(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        } else {
                            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                            }
                            this.d = httpURLConnection2.getInputStream();
                        }
                        return this.d;
                    } catch (IOException e10) {
                        throw new x2.c("Failed to obtain InputStream", c(httpURLConnection2), e10);
                    }
                }
                if (i11 != 3) {
                    if (iC == -1) {
                        throw new x2.c("Http request failed", iC, null);
                    }
                    try {
                        throw new x2.c(this.f2967c.getResponseMessage(), iC, null);
                    } catch (IOException e11) {
                        throw new x2.c("Failed to get a response message", iC, e11);
                    }
                }
                String headerField = this.f2967c.getHeaderField("Location");
                if (TextUtils.isEmpty(headerField)) {
                    throw new x2.c("Received empty or null redirect url", iC, null);
                }
                try {
                    URL url3 = new URL(url, headerField);
                    b();
                    return d(url3, i7 + 1, url, map);
                } catch (MalformedURLException e12) {
                    throw new x2.c(okio.a.k("Bad redirect url: ", headerField), iC, e12);
                }
            } catch (IOException e13) {
                throw new x2.c("Failed to connect or obtain data", c(this.f2967c), e13);
            }
        } catch (IOException e14) {
            throw new x2.c("URL.openConnection threw", 0, e14);
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final int e() {
        return 2;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void f(com.bumptech.glide.f fVar, d dVar) {
        d3.i iVar = this.f2965a;
        int i7 = s3.i.f8868b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            dVar.d(d(iVar.d(), 0, null, iVar.f5378b.b()));
        } catch (IOException e10) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e10);
            }
            dVar.c(e10);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + s3.i.a(jElapsedRealtimeNanos));
            }
        }
    }
}
