package h6;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.R$string;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b extends o0.b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Chip f6241n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Chip chip, Chip chip2) {
        super(chip2);
        this.f6241n = chip;
    }

    @Override // o0.b
    public final int e(float f2, float f10) {
        int i7 = Chip.f4362w;
        Chip chip = this.f6241n;
        return (chip.d() && chip.getCloseIconTouchBounds().contains(f2, f10)) ? 1 : 0;
    }

    @Override // o0.b
    public final void f(ArrayList arrayList) {
        d dVar;
        arrayList.add(0);
        int i7 = Chip.f4362w;
        Chip chip = this.f6241n;
        if (!chip.d() || (dVar = chip.f4366e) == null || !dVar.L || chip.f4369h == null) {
            return;
        }
        arrayList.add(1);
    }

    @Override // o0.b
    public final boolean j(int i7, int i10, Bundle bundle) {
        boolean z10 = false;
        if (i10 == 16) {
            Chip chip = this.f6241n;
            if (i7 == 0) {
                return chip.performClick();
            }
            if (i7 == 1) {
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.f4369h;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z10 = true;
                }
                if (chip.f4379s) {
                    chip.f4378r.p(1, 1);
                }
            }
        }
        return z10;
    }

    @Override // o0.b
    public final void l(j0.g gVar) {
        Chip chip = this.f6241n;
        d dVar = chip.f4366e;
        boolean z10 = dVar != null && dVar.R;
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6407a;
        accessibilityNodeInfo.setCheckable(z10);
        accessibilityNodeInfo.setClickable(chip.isClickable());
        gVar.i(chip.getAccessibilityClassName());
        accessibilityNodeInfo.setText(chip.getText());
    }

    @Override // o0.b
    public final void m(int i7, j0.g gVar) {
        if (i7 != 1) {
            gVar.k("");
            gVar.h(Chip.f4363x);
            return;
        }
        Chip chip = this.f6241n;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            gVar.k(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            gVar.k(chip.getContext().getString(R$string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        gVar.h(chip.getCloseIconTouchBoundsInt());
        gVar.b(j0.b.f6395g);
        gVar.f6407a.setEnabled(chip.isEnabled());
    }

    @Override // o0.b
    public final void n(int i7, boolean z10) {
        if (i7 == 1) {
            Chip chip = this.f6241n;
            chip.f4373m = z10;
            chip.refreshDrawableState();
        }
    }
}
