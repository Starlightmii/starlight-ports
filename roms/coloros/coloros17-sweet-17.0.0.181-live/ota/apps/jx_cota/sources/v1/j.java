package v1;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.concurrent.Callable;
import w1.q;
import w1.w;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9771b;

    public /* synthetic */ j(int i7, Object obj) {
        this.f9770a = i7;
        this.f9771b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f9770a) {
            case 0:
                l lVar = (l) this.f9771b;
                lVar.f9782a.b(w.f9948c, Timestamp.class);
                w wVar = w.f9947b;
                b2.h hVar = lVar.f9782a;
                hVar.b(wVar, Date.class);
                hVar.b(q.d, Time.class);
                hVar.b(x1.q.f10353a, java.util.Date.class);
                return null;
            default:
                synchronized (((v2.c) this.f9771b)) {
                    try {
                        v2.c cVar = (v2.c) this.f9771b;
                        if (cVar.f9806i == null) {
                            return null;
                        }
                        cVar.M();
                        if (((v2.c) this.f9771b).F()) {
                            ((v2.c) this.f9771b).K();
                            ((v2.c) this.f9771b).f9807k = 0;
                        }
                        return null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
