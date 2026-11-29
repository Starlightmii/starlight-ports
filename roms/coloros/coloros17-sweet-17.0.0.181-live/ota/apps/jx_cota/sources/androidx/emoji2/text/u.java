package androidx.emoji2.text;

import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class u implements TextWatcher, SpanWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f1417b = new AtomicInteger(0);

    public u(Object obj) {
        this.f1416a = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f1416a).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i7, int i10, int i11) {
        ((TextWatcher) this.f1416a).beforeTextChanged(charSequence, i7, i10, i11);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i7, int i10) {
        if (this.f1417b.get() <= 0 || !(obj instanceof x)) {
            ((SpanWatcher) this.f1416a).onSpanAdded(spannable, obj, i7, i10);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i7, int i10, int i11, int i12) {
        if (this.f1417b.get() <= 0 || !(obj instanceof x)) {
            ((SpanWatcher) this.f1416a).onSpanChanged(spannable, obj, i7, i10, i11, i12);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i7, int i10) {
        if (this.f1417b.get() <= 0 || !(obj instanceof x)) {
            ((SpanWatcher) this.f1416a).onSpanRemoved(spannable, obj, i7, i10);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i7, int i10, int i11) {
        ((TextWatcher) this.f1416a).onTextChanged(charSequence, i7, i10, i11);
    }
}
