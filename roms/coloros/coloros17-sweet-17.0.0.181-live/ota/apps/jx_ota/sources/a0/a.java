package a0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f17b;
    public final int c;

    public a(int i9, e eVar, int i10) {
        this.f16a = i9;
        this.f17b = eVar;
        this.c = i10;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f16a);
        this.f17b.f32a.performAction(this.c, bundle);
    }
}
