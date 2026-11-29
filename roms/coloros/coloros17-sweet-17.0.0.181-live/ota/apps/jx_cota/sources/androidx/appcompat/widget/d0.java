package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f679a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PorterDuff.Mode f680b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f681c = false;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f683f;

    public /* synthetic */ d0(TextView textView) {
        this.f683f = textView;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f683f;
        Drawable drawableA = androidx.core.widget.c.a(compoundButton);
        if (drawableA != null) {
            if (this.f681c || this.d) {
                Drawable drawableMutate = drawableA.mutate();
                if (this.f681c) {
                    b0.a.h(drawableMutate, this.f679a);
                }
                if (this.d) {
                    b0.a.i(drawableMutate, this.f680b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b() {
        AppCompatCheckedTextView appCompatCheckedTextView = (AppCompatCheckedTextView) this.f683f;
        Drawable checkMarkDrawable = appCompatCheckedTextView.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f681c || this.d) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f681c) {
                    b0.a.h(drawableMutate, this.f679a);
                }
                if (this.d) {
                    b0.a.i(drawableMutate, this.f680b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(appCompatCheckedTextView.getDrawableState());
                }
                appCompatCheckedTextView.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public void c(AttributeSet attributeSet, int i7) {
        int i10;
        int resourceId;
        int resourceId2;
        TextView textView = this.f683f;
        CompoundButton compoundButton = (CompoundButton) textView;
        Context context = compoundButton.getContext();
        int[] iArr = R$styleable.CompoundButton;
        l3 l3VarF = l3.f(context, attributeSet, iArr, i7, 0);
        TypedArray typedArray = l3VarF.f796b;
        CompoundButton compoundButton2 = (CompoundButton) textView;
        Context context2 = compoundButton2.getContext();
        WeakHashMap weakHashMap = i0.o0.f6329a;
        i0.l0.d(compoundButton2, context2, iArr, attributeSet, l3VarF.f796b, i7, 0);
        try {
            int i11 = R$styleable.CompoundButton_buttonCompat;
            if (!typedArray.hasValue(i11) || (resourceId2 = typedArray.getResourceId(i11, 0)) == 0) {
                i10 = R$styleable.CompoundButton_android_button;
                if (typedArray.hasValue(i10) && (resourceId = typedArray.getResourceId(i10, 0)) != 0) {
                    compoundButton.setButtonDrawable(pa.e.n(compoundButton.getContext(), resourceId));
                }
            } else {
                try {
                    compoundButton.setButtonDrawable(pa.e.n(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    i10 = R$styleable.CompoundButton_android_button;
                    if (typedArray.hasValue(i10)) {
                        compoundButton.setButtonDrawable(pa.e.n(compoundButton.getContext(), resourceId));
                    }
                }
            }
            int i12 = R$styleable.CompoundButton_buttonTint;
            if (typedArray.hasValue(i12)) {
                androidx.core.widget.b.c(compoundButton, l3VarF.a(i12));
            }
            int i13 = R$styleable.CompoundButton_buttonTintMode;
            if (typedArray.hasValue(i13)) {
                androidx.core.widget.b.d(compoundButton, l1.b(typedArray.getInt(i13, -1), null));
            }
        } finally {
            l3VarF.g();
        }
    }
}
