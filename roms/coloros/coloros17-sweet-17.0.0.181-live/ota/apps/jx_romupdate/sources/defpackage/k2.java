package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import com.oplus.romupdate.R;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class k2 {
    public int[] a;
    public int[] b;
    public int[] c;
    public int[] d;
    public int[] e;
    public int[] f;

    public static boolean a(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList b(Context context, int i) {
        int iC = ue.c(context, R.attr.colorControlHighlight);
        int iB = ue.b(context, R.attr.colorButtonNormal);
        int[] iArr = ue.b;
        int[] iArr2 = ue.d;
        int iA = h5.a(iC, i);
        return new ColorStateList(new int[][]{iArr, iArr2, ue.c, ue.f}, new int[]{iB, iA, h5.a(iC, i), i});
    }

    public static void d(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterE;
        if (d6.a(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = l2.b;
        }
        PorterDuff.Mode mode2 = l2.b;
        synchronized (l2.class) {
            porterDuffColorFilterE = sc.e(i, mode);
        }
        drawable.setColorFilter(porterDuffColorFilterE);
    }

    public final ColorStateList c(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            int i2 = o2.a;
            return context.getColorStateList(R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            int i3 = o2.a;
            return context.getColorStateList(R.color.abc_tint_switch_track);
        }
        if (i == R.drawable.abc_switch_thumb_material) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListD = ue.d(context, R.attr.colorSwitchThumbNormal);
            if (colorStateListD == null || !colorStateListD.isStateful()) {
                iArr[0] = ue.b;
                iArr2[0] = ue.b(context, R.attr.colorSwitchThumbNormal);
                iArr[1] = ue.e;
                iArr2[1] = ue.c(context, R.attr.colorControlActivated);
                iArr[2] = ue.f;
                iArr2[2] = ue.c(context, R.attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = ue.b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
                iArr[1] = ue.e;
                iArr2[1] = ue.c(context, R.attr.colorControlActivated);
                iArr[2] = ue.f;
                iArr2[2] = colorStateListD.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }
        if (i == R.drawable.abc_btn_default_mtrl_shape) {
            return b(context, ue.c(context, R.attr.colorButtonNormal));
        }
        if (i == R.drawable.abc_btn_borderless_material) {
            return b(context, 0);
        }
        if (i == R.drawable.abc_btn_colored_material) {
            return b(context, ue.c(context, R.attr.colorAccent));
        }
        if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
            int i4 = o2.a;
            return context.getColorStateList(R.color.abc_tint_spinner);
        }
        if (a(i, this.b)) {
            return ue.d(context, R.attr.colorControlNormal);
        }
        if (a(i, this.e)) {
            int i5 = o2.a;
            return context.getColorStateList(R.color.abc_tint_default);
        }
        if (a(i, this.f)) {
            int i6 = o2.a;
            return context.getColorStateList(R.color.abc_tint_btn_checkable);
        }
        if (i != R.drawable.abc_seekbar_thumb_material) {
            return null;
        }
        int i7 = o2.a;
        return context.getColorStateList(R.color.abc_tint_seek_thumb);
    }
}
