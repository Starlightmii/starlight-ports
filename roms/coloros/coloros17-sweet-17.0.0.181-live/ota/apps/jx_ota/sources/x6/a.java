package x6;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import com.google.android.setupcompat.R$id;
import com.google.android.setupcompat.R$styleable;
import com.google.android.setupcompat.internal.TemplateLayout;

/* JADX INFO: loaded from: classes.dex */
public final class a implements s6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TemplateLayout f13566a;

    public a(TemplateLayout templateLayout, AttributeSet attributeSet, int i9) {
        TextView textViewA;
        TextView textViewA2;
        this.f13566a = templateLayout;
        TypedArray typedArrayObtainStyledAttributes = templateLayout.getContext().obtainStyledAttributes(attributeSet, R$styleable.SucHeaderMixin, i9, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R$styleable.SucHeaderMixin_sucHeaderText);
        if (text != null && (textViewA2 = a()) != null) {
            textViewA2.setText(text);
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.SucHeaderMixin_sucHeaderTextColor);
        if (colorStateList != null && (textViewA = a()) != null) {
            textViewA.setTextColor(colorStateList);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final TextView a() {
        return (TextView) this.f13566a.b(R$id.suc_layout_title);
    }
}
