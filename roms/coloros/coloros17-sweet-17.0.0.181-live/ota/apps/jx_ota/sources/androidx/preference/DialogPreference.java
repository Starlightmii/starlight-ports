package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class DialogPreference extends Preference {
    public final CharSequence T;
    public final String U;
    public final Drawable V;
    public final String W;
    public final String X;
    public final int Y;

    public DialogPreference(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.DialogPreference, i9, 0);
        int i10 = R$styleable.DialogPreference_dialogTitle;
        int i11 = R$styleable.DialogPreference_android_dialogTitle;
        String string = typedArrayObtainStyledAttributes.getString(i10);
        string = string == null ? typedArrayObtainStyledAttributes.getString(i11) : string;
        this.T = string;
        if (string == null) {
            this.T = this.f1891h;
        }
        int i12 = R$styleable.DialogPreference_dialogMessage;
        int i13 = R$styleable.DialogPreference_android_dialogMessage;
        String string2 = typedArrayObtainStyledAttributes.getString(i12);
        this.U = string2 == null ? typedArrayObtainStyledAttributes.getString(i13) : string2;
        int i14 = R$styleable.DialogPreference_dialogIcon;
        int i15 = R$styleable.DialogPreference_android_dialogIcon;
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(i14);
        this.V = drawable == null ? typedArrayObtainStyledAttributes.getDrawable(i15) : drawable;
        int i16 = R$styleable.DialogPreference_positiveButtonText;
        int i17 = R$styleable.DialogPreference_android_positiveButtonText;
        String string3 = typedArrayObtainStyledAttributes.getString(i16);
        this.W = string3 == null ? typedArrayObtainStyledAttributes.getString(i17) : string3;
        int i18 = R$styleable.DialogPreference_negativeButtonText;
        int i19 = R$styleable.DialogPreference_android_negativeButtonText;
        String string4 = typedArrayObtainStyledAttributes.getString(i18);
        this.X = string4 == null ? typedArrayObtainStyledAttributes.getString(i19) : string4;
        this.Y = typedArrayObtainStyledAttributes.getResourceId(R$styleable.DialogPreference_dialogLayout, typedArrayObtainStyledAttributes.getResourceId(R$styleable.DialogPreference_android_dialogLayout, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.preference.w, java.lang.Object] */
    @Override // androidx.preference.Preference
    public void s() {
        ?? r0 = this.f1887b.f1975i;
        if (r0 != 0) {
            r0.f(this);
        }
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, t.a.b(context, R$attr.dialogPreferenceStyle, R.attr.dialogPreferenceStyle));
    }
}
