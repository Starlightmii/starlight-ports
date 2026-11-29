package bh;

import a8.d;
import com.google.gson.l;
import com.oplus.drs.core.rt.c;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import retrofit2.i;
import retrofit2.j;
import retrofit2.n0;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2688a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.gson.b f2689b;

    public /* synthetic */ a() {
    }

    @Override // retrofit2.i
    public final j requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, n0 n0Var) {
        switch (this.f2688a) {
            case 0:
                r7.a aVar = new r7.a(type);
                com.google.gson.b bVar = this.f2689b;
                return new b(bVar, bVar.g(aVar));
            default:
                r7.a aVar2 = new r7.a(type);
                com.google.gson.b bVar2 = this.f2689b;
                l lVarG = bVar2.g(aVar2);
                y7.a aVar3 = new y7.a();
                aVar3.f13655a = bVar2;
                aVar3.f13656b = lVarG;
                return aVar3;
        }
    }

    @Override // retrofit2.i
    public final j responseBodyConverter(Type type, Annotation[] annotationArr, n0 n0Var) {
        switch (this.f2688a) {
            case 0:
                r7.a aVar = new r7.a(type);
                com.google.gson.b bVar = this.f2689b;
                return new d(3, bVar, bVar.g(aVar));
            default:
                c cVar = new c(18, false);
                cVar.f7520b = this.f2689b;
                cVar.c = type;
                return cVar;
        }
    }

    public a(com.google.gson.b bVar) {
        this.f2689b = bVar;
    }
}
