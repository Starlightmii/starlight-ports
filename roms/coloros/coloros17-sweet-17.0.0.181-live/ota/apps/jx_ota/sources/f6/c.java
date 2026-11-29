package f6;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class c extends t.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f8843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f8844f;

    public c(e eVar, f fVar) {
        this.f8844f = eVar;
        this.f8843e = fVar;
    }

    @Override // t.a
    public final void e(int i9) {
        this.f8844f.f8857m = true;
        this.f8843e.onFontRetrievalFailed(i9);
    }

    @Override // t.a
    public final void f(Typeface typeface) {
        e eVar = this.f8844f;
        eVar.f8858n = Typeface.create(typeface, eVar.c);
        eVar.f8857m = true;
        this.f8843e.onFontRetrieved(eVar.f8858n, false);
    }
}
