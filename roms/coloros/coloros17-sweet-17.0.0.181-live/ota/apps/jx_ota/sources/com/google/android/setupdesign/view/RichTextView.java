package com.google.android.setupdesign.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.MovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.TextAppearanceSpan;
import android.text.style.TypefaceSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.c;
import androidx.core.view.t0;
import androidx.preference.a0;
import w6.a;
import w6.b;
import z6.h;
import z6.i;

/* JADX INFO: loaded from: classes.dex */
public class RichTextView extends AppCompatTextView implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f5992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f5993b;

    public RichTextView(Context context) {
        super(context);
        a0 a0Var = new a0();
        this.f5992a = a0Var;
        t0.j(this, a0Var);
    }

    public final boolean b(b bVar) {
        a aVar = this.f5993b;
        if (aVar != null) {
            return ((RichTextView) aVar).b(bVar);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        a0 a0Var = this.f5992a;
        if (a0Var != null) {
            c cVar = (c) a0Var.f1927b;
            if ((cVar instanceof androidx.customview.widget.b) && ((androidx.customview.widget.b) cVar).dispatchHoverEvent(motionEvent)) {
                return true;
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        for (Drawable drawable : getCompoundDrawablesRelative()) {
            if (drawable != null && drawable.setState(drawableState)) {
                invalidateDrawable(drawable);
            }
        }
    }

    public a getOnLinkClickListener() {
        return this.f5993b;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        MovementMethod movementMethod = getMovementMethod();
        if (movementMethod instanceof i) {
            i iVar = (i) movementMethod;
            if (((h) iVar).f13789b == motionEvent) {
                return ((h) iVar).f13788a;
            }
        }
        return zOnTouchEvent;
    }

    public void setOnLinkClickListener(a aVar) {
        this.f5993b = aVar;
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        Context context = getContext();
        if (charSequence instanceof Spanned) {
            SpannableString spannableString = new SpannableString(charSequence);
            for (Annotation annotation : (Annotation[]) spannableString.getSpans(0, spannableString.length(), Annotation.class)) {
                String key = annotation.getKey();
                if ("textAppearance".equals(key)) {
                    int identifier = context.getResources().getIdentifier(annotation.getValue(), "style", context.getPackageName());
                    if (identifier == 0) {
                        Log.w("RichTextView", "Cannot find resource: " + identifier);
                    }
                    Object[] objArr = {new TextAppearanceSpan(context, identifier)};
                    int spanStart = spannableString.getSpanStart(annotation);
                    int spanEnd = spannableString.getSpanEnd(annotation);
                    spannableString.removeSpan(annotation);
                    spannableString.setSpan(objArr[0], spanStart, spanEnd, 0);
                } else if ("link".equals(key)) {
                    annotation.getValue();
                    Object[] objArr2 = {new b(), new TypefaceSpan("sans-serif-medium")};
                    int spanStart2 = spannableString.getSpanStart(annotation);
                    int spanEnd2 = spannableString.getSpanEnd(annotation);
                    spannableString.removeSpan(annotation);
                    for (int i9 = 0; i9 < 2; i9++) {
                        spannableString.setSpan(objArr2[i9], spanStart2, spanEnd2, 0);
                    }
                }
            }
            charSequence = spannableString;
        }
        super.setText(charSequence, bufferType);
        boolean z10 = (charSequence instanceof Spanned) && ((ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class)).length > 0;
        if (z10) {
            h hVar = new h();
            hVar.f13788a = false;
            setMovementMethod(hVar);
        } else {
            setMovementMethod(null);
        }
        setFocusable(z10);
        setRevealOnFocusHint(false);
        setFocusableInTouchMode(z10);
    }

    public RichTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a0 a0Var = new a0();
        this.f5992a = a0Var;
        t0.j(this, a0Var);
    }
}
