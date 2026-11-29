package v1;

import java.lang.reflect.ParameterizedType;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f9765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f9766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9767c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ParameterizedType f9768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient String f9769f;

    public i(i iVar, Object obj, Object obj2) {
        this.f9766b = iVar;
        this.f9765a = obj;
        this.f9767c = obj2;
        this.d = iVar == null ? 0 : iVar.d + 1;
    }

    public final String toString() {
        if (this.f9769f == null) {
            i iVar = this.f9766b;
            if (iVar == null) {
                this.f9769f = "$";
            } else {
                Object obj = this.f9767c;
                if (obj instanceof Integer) {
                    this.f9769f = iVar.toString() + "[" + obj + "]";
                } else {
                    this.f9769f = iVar.toString() + "." + obj;
                }
            }
        }
        return this.f9769f;
    }
}
