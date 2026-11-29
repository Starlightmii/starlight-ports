package a5;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import i4.l;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f142a = new i();

    public final void a(ApiException apiException) {
        i iVar = this.f142a;
        iVar.getClass();
        synchronized (iVar.f152a) {
            if (iVar.c) {
                throw DuplicateTaskCompletionException.of(iVar);
            }
            iVar.c = true;
            iVar.f154e = apiException;
        }
        iVar.f153b.g(iVar);
    }

    public final void b(Object obj) {
        i iVar = this.f142a;
        synchronized (iVar.f152a) {
            if (iVar.c) {
                throw DuplicateTaskCompletionException.of(iVar);
            }
            iVar.c = true;
            iVar.d = obj;
        }
        iVar.f153b.g(iVar);
    }

    public final void c(Exception exc) {
        i iVar = this.f142a;
        iVar.getClass();
        l.e(exc, "Exception must not be null");
        synchronized (iVar.f152a) {
            try {
                if (iVar.c) {
                    return;
                }
                iVar.c = true;
                iVar.f154e = exc;
                iVar.f153b.g(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
