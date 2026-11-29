package f6;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f8841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f8842b;
    public boolean c;

    public b(a aVar, Typeface typeface) {
        this.f8841a = typeface;
        this.f8842b = aVar;
    }

    @Override // f6.f
    public final void onFontRetrievalFailed(int i9) {
        if (this.c) {
            return;
        }
        this.f8842b.apply(this.f8841a);
    }

    @Override // f6.f
    public final void onFontRetrieved(Typeface typeface, boolean z10) {
        if (this.c) {
            return;
        }
        this.f8842b.apply(typeface);
    }
}
