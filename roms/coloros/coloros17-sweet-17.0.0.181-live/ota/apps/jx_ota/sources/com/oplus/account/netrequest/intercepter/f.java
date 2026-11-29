package com.oplus.account.netrequest.intercepter;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.i0;
import okio.BufferedSink;
import okio.GzipSink;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f7206a;

    public f(i0 i0Var) {
        this.f7206a = i0Var;
    }

    @Override // okhttp3.i0
    public final long a() {
        return -1L;
    }

    @Override // okhttp3.i0
    public final MediaType b() {
        return this.f7206a.b();
    }

    @Override // okhttp3.i0
    public final void c(BufferedSink bufferedSink) throws IOException {
        BufferedSink bufferedSinkBuffer = Okio.buffer(new GzipSink(bufferedSink));
        this.f7206a.c(bufferedSinkBuffer);
        bufferedSinkBuffer.close();
    }
}
