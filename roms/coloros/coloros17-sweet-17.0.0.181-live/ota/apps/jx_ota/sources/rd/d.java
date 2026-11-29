package rd;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import com.oplus.otaui.view.LoadingTextView;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f12805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LoadingTextView f12806b;

    public d(LoadingTextView loadingTextView, Context context) {
        this.f12806b = loadingTextView;
        this.f12805a = context;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i9, int i10, float f3, int i11, int i12, int i13, Paint paint) {
        l.c(this.f12806b.f8303a, "don't draw anything");
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i9, int i10, Paint.FontMetricsInt fontMetricsInt) {
        return g.E(this.f12805a, 20);
    }
}
