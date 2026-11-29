package r8;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a8.b0 f8575b;

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.f8575b.onClick(view);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.f8574a);
        textPaint.setUnderlineText(false);
    }
}
