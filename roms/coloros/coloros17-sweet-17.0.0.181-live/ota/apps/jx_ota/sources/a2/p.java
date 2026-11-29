package a2;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import com.coui.appcompat.edittext.COUIEditText;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p extends androidx.customview.widget.b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Rect f106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIEditText f107b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(COUIEditText cOUIEditText, COUIEditText cOUIEditText2) {
        super(cOUIEditText2);
        this.f107b = cOUIEditText;
        this.f106a = null;
    }

    public final void d() {
        Rect rect = new Rect();
        this.f106a = rect;
        COUIEditText cOUIEditText = this.f107b;
        rect.left = cOUIEditText.getDeleteButtonLeft();
        this.f106a.right = cOUIEditText.getWidth();
        Rect rect2 = this.f106a;
        rect2.top = 0;
        rect2.bottom = cOUIEditText.getHeight();
    }

    @Override // androidx.customview.widget.b
    public final int getVirtualViewAt(float f3, float f10) {
        if (this.f106a == null) {
            d();
        }
        Rect rect = this.f106a;
        return (f3 < ((float) rect.left) || f3 > ((float) rect.right) || f10 < ((float) rect.top) || f10 > ((float) rect.bottom) || !this.f107b.d()) ? Integer.MIN_VALUE : 0;
    }

    @Override // androidx.customview.widget.b
    public final void getVisibleVirtualViews(List list) {
        if (this.f107b.d()) {
            ((ArrayList) list).add(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
    }

    @Override // androidx.customview.widget.b
    public final boolean onPerformActionForVirtualView(int i9, int i10, Bundle bundle) {
        if (i10 != 16) {
            return false;
        }
        if (i9 != 0) {
            return true;
        }
        COUIEditText cOUIEditText = this.f107b;
        if (!cOUIEditText.d()) {
            return true;
        }
        Editable text = cOUIEditText.getText();
        text.delete(0, text.length());
        return true;
    }

    @Override // androidx.customview.widget.b
    public final void onPopulateEventForVirtualView(int i9, AccessibilityEvent accessibilityEvent) {
        accessibilityEvent.setContentDescription(this.f107b.f3573u);
    }

    @Override // androidx.customview.widget.b
    public final void onPopulateNodeForVirtualView(int i9, a0.e eVar) {
        Rect rect;
        if (i9 == 0) {
            eVar.j(this.f107b.f3573u);
            eVar.h(Button.class.getName());
            eVar.a(16);
        }
        if (i9 == 0) {
            if (this.f106a == null) {
                d();
            }
            rect = this.f106a;
        } else {
            rect = new Rect();
        }
        eVar.g(rect);
    }
}
