package kotlinx.coroutines.selects;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FunctionReferenceImpl f11222b;
    public final sf.d c;
    public final com.google.gson.internal.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.a f11223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final sf.d f11224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f11225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11226h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f11227i;

    /* JADX WARN: Multi-variable type inference failed */
    public d(e eVar, Object obj, sf.d dVar, sf.d dVar2, com.google.gson.internal.b bVar, kotlin.a aVar, sf.d dVar3) {
        this.f11227i = eVar;
        this.f11221a = obj;
        this.f11222b = (FunctionReferenceImpl) dVar;
        this.c = dVar2;
        this.d = bVar;
        this.f11223e = aVar;
        this.f11224f = dVar3;
    }

    public final void a() {
        Object obj = this.f11225g;
        if (obj instanceof q) {
            ((q) obj).h(this.f11226h, this.f11227i.f11229a);
            return;
        }
        h0 h0Var = obj instanceof h0 ? (h0) obj : null;
        if (h0Var != null) {
            h0Var.dispose();
        }
    }
}
