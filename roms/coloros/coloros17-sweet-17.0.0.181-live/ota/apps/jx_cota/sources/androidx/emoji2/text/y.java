package androidx.emoji2.text;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1427a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Spannable f1428b;

    public y(Spannable spannable) {
        this.f1428b = spannable;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i7) {
        return this.f1428b.charAt(i7);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f1428b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f1428b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f1428b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f1428b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f1428b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i7, int i10, Class cls) {
        return this.f1428b.getSpans(i7, i10, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f1428b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i7, int i10, Class cls) {
        return this.f1428b.nextSpanTransition(i7, i10, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        Spannable spannable = this.f1428b;
        if (!this.f1427a && (spannable instanceof PrecomputedText)) {
            this.f1428b = new SpannableString(spannable);
        }
        this.f1427a = true;
        this.f1428b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i7, int i10, int i11) {
        Spannable spannable = this.f1428b;
        if (!this.f1427a && (spannable instanceof PrecomputedText)) {
            this.f1428b = new SpannableString(spannable);
        }
        this.f1427a = true;
        this.f1428b.setSpan(obj, i7, i10, i11);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i7, int i10) {
        return this.f1428b.subSequence(i7, i10);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f1428b.toString();
    }
}
