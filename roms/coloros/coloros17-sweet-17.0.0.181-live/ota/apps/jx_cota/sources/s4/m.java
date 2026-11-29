package s4;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import com.coui.appcompat.edittext.COUIEditText;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m extends o0.b implements View.OnClickListener {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f8936n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ COUIEditText f8937o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(COUIEditText cOUIEditText, COUIEditText cOUIEditText2) {
        super(cOUIEditText2);
        this.f8937o = cOUIEditText;
        this.f8936n = null;
    }

    @Override // o0.b
    public final int e(float f2, float f10) {
        if (this.f8936n == null) {
            q();
        }
        Rect rect = this.f8936n;
        return (f2 < ((float) rect.left) || f2 > ((float) rect.right) || f10 < ((float) rect.top) || f10 > ((float) rect.bottom) || !this.f8937o.d()) ? Integer.MIN_VALUE : 0;
    }

    @Override // o0.b
    public final void f(ArrayList arrayList) {
        if (this.f8937o.d()) {
            arrayList.add(0);
        }
    }

    @Override // o0.b
    public final boolean j(int i7, int i10, Bundle bundle) {
        if (i10 != 16) {
            return false;
        }
        if (i7 != 0) {
            return true;
        }
        COUIEditText cOUIEditText = this.f8937o;
        if (!cOUIEditText.d()) {
            return true;
        }
        Editable text = cOUIEditText.getText();
        text.delete(0, text.length());
        return true;
    }

    @Override // o0.b
    public final void k(int i7, AccessibilityEvent accessibilityEvent) {
        accessibilityEvent.setContentDescription(this.f8937o.f3263o);
    }

    @Override // o0.b
    public final void m(int i7, j0.g gVar) {
        Rect rect;
        if (i7 == 0) {
            gVar.k(this.f8937o.f3263o);
            gVar.i(Button.class.getName());
            gVar.a(16);
        }
        if (i7 == 0) {
            if (this.f8936n == null) {
                q();
            }
            rect = this.f8936n;
        } else {
            rect = new Rect();
        }
        gVar.h(rect);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
    }

    public final void q() {
        Rect rect = new Rect();
        this.f8936n = rect;
        COUIEditText cOUIEditText = this.f8937o;
        rect.left = cOUIEditText.getDeleteButtonLeft();
        this.f8936n.right = cOUIEditText.getWidth();
        Rect rect2 = this.f8936n;
        rect2.top = 0;
        rect2.bottom = cOUIEditText.getHeight();
    }
}
