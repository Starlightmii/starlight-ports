package com.oplus.nearx.net;

import java.net.HttpURLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import sf.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
final class DefaultHttpClient$sendRequest$4 extends Lambda implements a {
    final /* synthetic */ HttpURLConnection $requestClient;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultHttpClient$sendRequest$4(HttpURLConnection httpURLConnection) {
        super(0);
        this.$requestClient = httpURLConnection;
    }

    @Override // sf.a
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ Object mo43invoke() {
        return Long.valueOf(invoke());
    }

    public final long invoke() {
        return this.$requestClient.getContentLength();
    }
}
