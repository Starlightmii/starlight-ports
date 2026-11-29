package androidx.emoji2.text;

import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class t implements TextWatcher, SpanWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f1585b = new AtomicInteger(0);

    public t(Object obj) {
        this.f1584a = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f1584a).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        ((TextWatcher) this.f1584a).beforeTextChanged(charSequence, i9, i10, i11);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i9, int i10) {
        if (this.f1585b.get() <= 0 || !(obj instanceof v)) {
            ((SpanWatcher) this.f1584a).onSpanAdded(spannable, obj, i9, i10);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i9, int i10, int i11, int i12) {
        if (this.f1585b.get() <= 0 || !(obj instanceof v)) {
            ((SpanWatcher) this.f1584a).onSpanChanged(spannable, obj, i9, i10, i11, i12);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i9, int i10) {
        if (this.f1585b.get() <= 0 || !(obj instanceof v)) {
            ((SpanWatcher) this.f1584a).onSpanRemoved(spannable, obj, i9, i10);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        ((TextWatcher) this.f1584a).onTextChanged(charSequence, i9, i10, i11);
    }
}
