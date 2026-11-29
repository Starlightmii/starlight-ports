package xc;

import androidx.view.e;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13613b;
    public boolean c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f13614e;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Result{bizCode='");
        sb2.append(this.f13612a);
        sb2.append("', verCode=");
        sb2.append(this.f13613b);
        sb2.append(", isSuccess=");
        sb2.append(this.c);
        sb2.append(", failedType=");
        sb2.append(this.d);
        sb2.append(", failedMsg='");
        return e.p(sb2, this.f13614e, "'}");
    }
}
