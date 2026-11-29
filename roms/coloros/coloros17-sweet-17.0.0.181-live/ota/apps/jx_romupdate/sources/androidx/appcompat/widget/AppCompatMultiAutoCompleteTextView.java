package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.cf;
import defpackage.g8;
import defpackage.o2;
import defpackage.u1;
import defpackage.ue;
import defpackage.y2;
import defpackage.ze;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatMultiAutoCompleteTextView extends MultiAutoCompleteTextView {
    public static final int[] c = {R.attr.popupBackground};
    public final u1 a;
    public final y2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatMultiAutoCompleteTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ze.a(context);
        ue.a(this, getContext());
        cf cfVarE = cf.e(getContext(), attributeSet, c, i);
        if (cfVarE.b.hasValue(0)) {
            setDropDownBackgroundDrawable(cfVarE.b(0));
        }
        cfVarE.f();
        u1 u1Var = new u1(this);
        this.a = u1Var;
        u1Var.c(attributeSet, i);
        y2 y2Var = new y2(this);
        this.b = y2Var;
        y2Var.d(attributeSet, i);
        y2Var.b();
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        u1 u1Var = this.a;
        if (u1Var != null) {
            u1Var.a();
        }
        y2 y2Var = this.b;
        if (y2Var != null) {
            y2Var.b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        g8.D(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        u1 u1Var = this.a;
        if (u1Var != null) {
            u1Var.d();
        }
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        u1 u1Var = this.a;
        if (u1Var != null) {
            u1Var.e(i);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public final void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(o2.a(getContext(), i));
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        y2 y2Var = this.b;
        if (y2Var != null) {
            y2Var.e(context, i);
        }
    }

    public AppCompatMultiAutoCompleteTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, com.oplus.romupdate.R.attr.autoCompleteTextViewStyle);
    }
}
