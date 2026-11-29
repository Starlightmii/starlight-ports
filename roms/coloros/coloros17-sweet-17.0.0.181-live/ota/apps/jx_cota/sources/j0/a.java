package j0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f6391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6392c;

    public a(int i7, g gVar, int i10) {
        this.f6390a = i7;
        this.f6391b = gVar;
        this.f6392c = i10;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f6390a);
        this.f6391b.f6407a.performAction(this.f6392c, bundle);
    }
}
