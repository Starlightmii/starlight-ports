package t6;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class c extends z.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f9392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f9393f;

    public c(e eVar, f fVar) {
        this.f9393f = eVar;
        this.f9392e = fVar;
    }

    @Override // z.a
    public final void e(int i7) {
        this.f9393f.f9407m = true;
        this.f9392e.onFontRetrievalFailed(i7);
    }

    @Override // z.a
    public final void f(Typeface typeface) {
        e eVar = this.f9393f;
        eVar.f9408n = Typeface.create(typeface, eVar.f9399c);
        eVar.f9407m = true;
        this.f9392e.onFontRetrieved(eVar.f9408n, false);
    }
}
