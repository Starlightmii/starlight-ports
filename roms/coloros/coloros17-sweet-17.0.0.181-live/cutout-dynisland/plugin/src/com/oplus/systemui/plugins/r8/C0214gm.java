package com.oplus.systemui.plugins.r8;

import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.gm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0214gm implements TextWatcher, SpanWatcher {
    public final Object b;
    public final AtomicInteger c = new AtomicInteger(0);

    public C0214gm(Object obj) {
        this.b = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.b).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ((TextWatcher) this.b).beforeTextChanged(charSequence, i, i2, i3);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i, int i2) {
        if (this.c.get() <= 0 || !(obj instanceof Io)) {
            ((SpanWatcher) this.b).onSpanAdded(spannable, obj, i, i2);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i, int i2, int i3, int i4) {
        if (this.c.get() <= 0 || !(obj instanceof Io)) {
            ((SpanWatcher) this.b).onSpanChanged(spannable, obj, i, i2, i3, i4);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i, int i2) {
        if (this.c.get() <= 0 || !(obj instanceof Io)) {
            ((SpanWatcher) this.b).onSpanRemoved(spannable, obj, i, i2);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ((TextWatcher) this.b).onTextChanged(charSequence, i, i2, i3);
    }
}
