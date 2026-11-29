package r3;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a8.d f12759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f12760b;
    public final HashMap c;

    public e(Context context, d dVar) {
        a8.d dVar2 = new a8.d(context, 17);
        this.c = new HashMap();
        this.f12759a = dVar2;
        this.f12760b = dVar;
    }

    public final synchronized f a(String str) {
        if (this.c.containsKey(str)) {
            return (f) this.c.get(str);
        }
        CctBackendFactory cctBackendFactoryO = this.f12759a.o(str);
        if (cctBackendFactoryO == null) {
            return null;
        }
        d dVar = this.f12760b;
        f fVarCreate = cctBackendFactoryO.create(new b(dVar.f12757a, dVar.f12758b, dVar.c, str));
        this.c.put(str, fVarCreate);
        return fVarCreate;
    }
}
