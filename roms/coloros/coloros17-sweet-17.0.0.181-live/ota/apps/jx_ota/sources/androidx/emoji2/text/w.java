package androidx.emoji2.text;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1590a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Spannable f1591b;

    public w(Spannable spannable) {
        this.f1591b = spannable;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i9) {
        return this.f1591b.charAt(i9);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f1591b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f1591b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f1591b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f1591b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f1591b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i9, int i10, Class cls) {
        return this.f1591b.getSpans(i9, i10, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f1591b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i9, int i10, Class cls) {
        return this.f1591b.nextSpanTransition(i9, i10, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        Spannable spannable = this.f1591b;
        if (!this.f1590a && (spannable instanceof PrecomputedText)) {
            this.f1591b = new SpannableString(spannable);
        }
        this.f1590a = true;
        this.f1591b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i9, int i10, int i11) {
        Spannable spannable = this.f1591b;
        if (!this.f1590a && (spannable instanceof PrecomputedText)) {
            this.f1591b = new SpannableString(spannable);
        }
        this.f1590a = true;
        this.f1591b.setSpan(obj, i9, i10, i11);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i9, int i10) {
        return this.f1591b.subSequence(i9, i10);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f1591b.toString();
    }

    public w(CharSequence charSequence) {
        this.f1591b = new SpannableString(charSequence);
    }
}
