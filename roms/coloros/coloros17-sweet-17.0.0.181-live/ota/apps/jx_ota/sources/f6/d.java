package f6;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f8845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextPaint f8846b;
    public final /* synthetic */ f c;
    public final /* synthetic */ e d;

    public d(e eVar, Context context, TextPaint textPaint, f fVar) {
        this.d = eVar;
        this.f8845a = context;
        this.f8846b = textPaint;
        this.c = fVar;
    }

    @Override // f6.f
    public final void onFontRetrievalFailed(int i9) {
        this.c.onFontRetrievalFailed(i9);
    }

    @Override // f6.f
    public final void onFontRetrieved(Typeface typeface, boolean z10) {
        this.d.g(this.f8845a, this.f8846b, typeface);
        this.c.onFontRetrieved(typeface, z10);
    }
}
