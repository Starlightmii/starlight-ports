package t5;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.R$string;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.customview.widget.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Chip f13128a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Chip chip, Chip chip2) {
        super(chip2);
        this.f13128a = chip;
    }

    @Override // androidx.customview.widget.b
    public final int getVirtualViewAt(float f3, float f10) {
        int i9 = Chip.C;
        Chip chip = this.f13128a;
        return (chip.d() && chip.getCloseIconTouchBounds().contains(f3, f10)) ? 1 : 0;
    }

    @Override // androidx.customview.widget.b
    public final void getVisibleVirtualViews(List list) {
        boolean z10 = false;
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(0);
        int i9 = Chip.C;
        Chip chip = this.f13128a;
        if (chip.d()) {
            d dVar = chip.f5444e;
            if (dVar != null && dVar.R) {
                z10 = true;
            }
            if (!z10 || chip.f5447h == null) {
                return;
            }
            arrayList.add(1);
        }
    }

    @Override // androidx.customview.widget.b
    public final boolean onPerformActionForVirtualView(int i9, int i10, Bundle bundle) {
        boolean z10 = false;
        if (i10 == 16) {
            Chip chip = this.f13128a;
            if (i9 == 0) {
                return chip.performClick();
            }
            if (i9 == 1) {
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.f5447h;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z10 = true;
                }
                if (chip.f5457y) {
                    chip.x.sendEventForVirtualView(1, 1);
                }
            }
        }
        return z10;
    }

    @Override // androidx.customview.widget.b
    public final void onPopulateNodeForHost(a0.e eVar) {
        Chip chip = this.f13128a;
        eVar.f32a.setCheckable(chip.e());
        eVar.f32a.setClickable(chip.isClickable());
        eVar.h(chip.getAccessibilityClassName());
        eVar.l(chip.getText());
    }

    @Override // androidx.customview.widget.b
    public final void onPopulateNodeForVirtualView(int i9, a0.e eVar) {
        if (i9 != 1) {
            eVar.j("");
            eVar.g(Chip.D);
            return;
        }
        Chip chip = this.f13128a;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            eVar.j(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            eVar.j(chip.getContext().getString(R$string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        eVar.g(chip.getCloseIconTouchBoundsInt());
        eVar.b(a0.c.f20g);
        eVar.f32a.setEnabled(chip.isEnabled());
    }

    @Override // androidx.customview.widget.b
    public final void onVirtualViewKeyboardFocusChanged(int i9, boolean z10) {
        if (i9 == 1) {
            Chip chip = this.f13128a;
            chip.f5452s = z10;
            chip.refreshDrawableState();
        }
    }
}
