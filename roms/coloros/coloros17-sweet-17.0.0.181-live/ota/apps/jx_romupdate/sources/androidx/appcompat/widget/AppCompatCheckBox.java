package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.romupdate.R;
import defpackage.o2;
import defpackage.u1;
import defpackage.ue;
import defpackage.w1;
import defpackage.y2;
import defpackage.ze;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatCheckBox extends CheckBox {
    public final w1 a;
    public final u1 b;
    public final y2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckBox(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ze.a(context);
        ue.a(this, getContext());
        w1 w1Var = new w1(this);
        this.a = w1Var;
        w1Var.a(attributeSet, i);
        u1 u1Var = new u1(this);
        this.b = u1Var;
        u1Var.c(attributeSet, i);
        y2 y2Var = new y2(this);
        this.c = y2Var;
        y2Var.d(attributeSet, i);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        u1 u1Var = this.b;
        if (u1Var != null) {
            u1Var.a();
        }
        y2 y2Var = this.c;
        if (y2Var != null) {
            y2Var.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public final int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        w1 w1Var = this.a;
        if (w1Var != null) {
            w1Var.getClass();
        }
        return compoundPaddingLeft;
    }

    @Override // android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        u1 u1Var = this.b;
        if (u1Var != null) {
            u1Var.d();
        }
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        u1 u1Var = this.b;
        if (u1Var != null) {
            u1Var.e(i);
        }
    }

    @Override // android.widget.CompoundButton
    public final void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        w1 w1Var = this.a;
        if (w1Var != null) {
            if (w1Var.b) {
                w1Var.b = false;
            } else {
                w1Var.b = true;
                w1Var.a.getButtonDrawable();
            }
        }
    }

    @Override // android.widget.CompoundButton
    public final void setButtonDrawable(int i) {
        setButtonDrawable(o2.a(getContext(), i));
    }

    public AppCompatCheckBox(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }
}
