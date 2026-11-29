package t6;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f9394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextPaint f9395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f9396c;
    public final /* synthetic */ e d;

    public d(e eVar, Context context, TextPaint textPaint, f fVar) {
        this.d = eVar;
        this.f9394a = context;
        this.f9395b = textPaint;
        this.f9396c = fVar;
    }

    @Override // t6.f
    public final void onFontRetrievalFailed(int i7) {
        this.f9396c.onFontRetrievalFailed(i7);
    }

    @Override // t6.f
    public final void onFontRetrieved(Typeface typeface, boolean z10) {
        this.d.g(this.f9394a, this.f9395b, typeface);
        this.f9396c.onFontRetrieved(typeface, z10);
    }
}
