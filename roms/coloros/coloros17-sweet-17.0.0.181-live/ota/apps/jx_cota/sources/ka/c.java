package ka;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements qa.a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient qa.a f6734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f6736c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6738f;

    public c(Object obj, Class cls, String str, String str2, boolean z10) {
        this.f6735b = obj;
        this.f6736c = cls;
        this.d = str;
        this.f6737e = str2;
        this.f6738f = z10;
    }

    public final d a() {
        Class cls = this.f6736c;
        if (!this.f6738f) {
            return p.a(cls);
        }
        p.f6749a.getClass();
        return new k(cls);
    }
}
