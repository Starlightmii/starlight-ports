package t6;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f9389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f9390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9391c;

    public b(a aVar, Typeface typeface) {
        this.f9389a = typeface;
        this.f9390b = aVar;
    }

    @Override // t6.f
    public final void onFontRetrievalFailed(int i7) {
        if (this.f9391c) {
            return;
        }
        this.f9390b.apply(this.f9389a);
    }

    @Override // t6.f
    public final void onFontRetrieved(Typeface typeface, boolean z10) {
        if (this.f9391c) {
            return;
        }
        this.f9390b.apply(typeface);
    }
}
