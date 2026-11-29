package eg;

import g4.p;
import java.util.ArrayList;
import kotlin.jvm.internal.j;
import okhttp3.f0;
import okhttp3.internal.connection.i;
import okhttp3.k0;
import okhttp3.y;
import okhttp3.z;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f8758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f8759b;
    public final int c;
    public final p d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0 f8760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8764i;

    public f(i call, ArrayList arrayList, int i9, p pVar, f0 request, int i10, int i11, int i12) {
        j.g(call, "call");
        j.g(request, "request");
        this.f8758a = call;
        this.f8759b = arrayList;
        this.c = i9;
        this.d = pVar;
        this.f8760e = request;
        this.f8761f = i10;
        this.f8762g = i11;
        this.f8763h = i12;
    }

    public static f a(f fVar, int i9, p pVar, f0 f0Var, int i10, int i11, int i12, int i13) {
        int i14 = (i13 & 1) != 0 ? fVar.c : i9;
        p pVar2 = (i13 & 2) != 0 ? fVar.d : pVar;
        f0 request = (i13 & 4) != 0 ? fVar.f8760e : f0Var;
        int i15 = (i13 & 8) != 0 ? fVar.f8761f : i10;
        int i16 = (i13 & 16) != 0 ? fVar.f8762g : i11;
        int i17 = (i13 & 32) != 0 ? fVar.f8763h : i12;
        fVar.getClass();
        j.g(request, "request");
        return new f(fVar.f8758a, fVar.f8759b, i14, pVar2, request, i15, i16, i17);
    }

    public final k0 b(f0 request) {
        j.g(request, "request");
        ArrayList arrayList = this.f8759b;
        int size = arrayList.size();
        int i9 = this.c;
        if (i9 >= size) {
            throw new IllegalStateException("Check failed.");
        }
        this.f8764i++;
        p pVar = this.d;
        if (pVar != null) {
            if (!((okhttp3.internal.connection.e) pVar.d).b(request.d())) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i9 - 1) + " must retain the same host and port").toString());
            }
            if (this.f8764i != 1) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i9 - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i10 = i9 + 1;
        f fVarA = a(this, i10, null, request, 0, 0, 0, 58);
        z zVar = (z) arrayList.get(i9);
        k0 k0VarIntercept = zVar.intercept(fVarA);
        if (k0VarIntercept == null) {
            throw new NullPointerException("interceptor " + zVar + " returned null");
        }
        if (pVar != null && i10 < arrayList.size() && fVarA.f8764i != 1) {
            throw new IllegalStateException(("network interceptor " + zVar + " must call proceed() exactly once").toString());
        }
        if (k0VarIntercept.f12211g != null) {
            return k0VarIntercept;
        }
        throw new IllegalStateException(("interceptor " + zVar + " returned a response with no body").toString());
    }
}
