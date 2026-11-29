package e3;

import android.content.Context;
import android.net.Uri;
import d3.r;
import d3.s;
import ra.i;

/* JADX INFO: loaded from: classes.dex */
public final class d implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f5571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f5572c;
    public final Class d;

    public d(Context context, s sVar, s sVar2, Class cls) {
        this.f5570a = context.getApplicationContext();
        this.f5571b = sVar;
        this.f5572c = sVar2;
        this.d = cls;
    }

    @Override // d3.s
    public final boolean a(Object obj) {
        return i.f((Uri) obj);
    }

    @Override // d3.s
    public final r b(Object obj, int i7, int i10, x2.i iVar) {
        Uri uri = (Uri) obj;
        return new r(new r3.b(uri), new c(this.f5570a, this.f5571b, this.f5572c, uri, i7, i10, iVar, this.d));
    }
}
