package j2;

import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6445c = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6444b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6443a = 0;
    public Object d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f6446e = null;

    public c a() throws k2.c {
        c cVar = new c();
        cVar.f6443a = this.f6443a;
        cVar.f6444b = (SecretKey) this.f6444b;
        cVar.f6445c = (byte[]) this.d;
        cVar.d = (byte[]) this.f6446e;
        cVar.f6446e = (byte[]) this.f6445c;
        if (((SecretKey) cVar.f6444b) == null) {
            throw new k2.c("The key has not been set");
        }
        if (((byte[]) cVar.f6446e) != null) {
            return cVar;
        }
        throw new k2.c("The cryptoText has not been set");
    }
}
