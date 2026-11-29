package retrofit2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f12882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public OkHttpClient f12883b;
    public okhttp3.x c;
    public final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f12884e;

    public m0() {
        g0 g0Var = g0.f12828a;
        this.d = new ArrayList();
        this.f12884e = new ArrayList();
        this.f12882a = g0Var;
    }

    public final void a(i iVar) {
        ArrayList arrayList = this.d;
        Objects.requireNonNull(iVar, "factory == null");
        arrayList.add(iVar);
    }

    public final void b(String str) {
        Objects.requireNonNull(str, "baseUrl == null");
        okhttp3.w wVar = new okhttp3.w();
        wVar.e(null, str);
        okhttp3.x xVarA = wVar.a();
        ArrayList arrayList = xVarA.f12255f;
        if ("".equals(arrayList.get(arrayList.size() - 1))) {
            this.c = xVarA;
        } else {
            throw new IllegalArgumentException("baseUrl must end in /: " + xVarA);
        }
    }

    public final n0 c() {
        if (this.c == null) {
            throw new IllegalStateException("Base URL required.");
        }
        OkHttpClient okHttpClient = this.f12883b;
        if (okHttpClient == null) {
            okHttpClient = new OkHttpClient();
        }
        OkHttpClient okHttpClient2 = okHttpClient;
        g0 g0Var = this.f12882a;
        Executor executorA = g0Var.a();
        ArrayList arrayList = new ArrayList(this.f12884e);
        g0Var.getClass();
        arrayList.addAll(Arrays.asList(h.f12829a, new l(executorA)));
        ArrayList arrayList2 = this.d;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + 2);
        b bVar = new b();
        bVar.f12819a = true;
        arrayList3.add(bVar);
        arrayList3.addAll(arrayList2);
        arrayList3.addAll(Collections.singletonList(t.f12907a));
        return new n0(okHttpClient2, this.c, Collections.unmodifiableList(arrayList3), Collections.unmodifiableList(arrayList), executorA);
    }
}
