package retrofit2;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12911b;
    public final String c;
    public final j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12912e;

    public w(String str, j jVar, boolean z10, int i9) {
        this.f12911b = i9;
        switch (i9) {
            case 1:
                Objects.requireNonNull(str, "name == null");
                this.c = str;
                this.d = jVar;
                this.f12912e = z10;
                break;
            default:
                Objects.requireNonNull(str, "name == null");
                this.c = str;
                this.d = jVar;
                this.f12912e = z10;
                break;
        }
    }

    @Override // retrofit2.o
    public final void a(h0 h0Var, Object obj) {
        String str;
        String str2;
        switch (this.f12911b) {
            case 0:
                if (obj != null && (str = (String) this.d.convert(obj)) != null) {
                    h0Var.a(this.c, str, this.f12912e);
                }
                break;
            default:
                if (obj != null && (str2 = (String) this.d.convert(obj)) != null) {
                    h0Var.d(this.c, str2, this.f12912e);
                }
                break;
        }
    }
}
