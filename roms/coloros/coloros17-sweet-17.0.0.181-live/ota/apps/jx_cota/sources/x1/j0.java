package x1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import com.google.android.material.R$styleable;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10283c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f10284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f10285f;

    public j0(Class cls, t1.d dVar, String str, String str2, int i7, b2.d[] dVarArr, b2.d[] dVarArr2) {
        this.f10282b = cls;
        this.f10283c = str;
        this.d = str2;
        this.f10281a = i7;
        this.f10284e = dVarArr;
        this.f10285f = dVarArr2;
    }

    public static j0 a(Context context, int i7) {
        d.c("Cannot create a CalendarItemStyle with a styleResId of 0", i7 != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, R$styleable.MaterialCalendarItem);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetLeft, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetTop, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetRight, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetBottom, 0));
        ColorStateList colorStateListE = z7.d.e(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemFillColor);
        ColorStateList colorStateListE2 = z7.d.e(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemTextColor);
        ColorStateList colorStateListE3 = z7.d.e(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemStrokeColor);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialCalendarItem_itemStrokeWidth, 0);
        w6.m mVarA = w6.m.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendarItem_itemShapeAppearance, 0), typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendarItem_itemShapeAppearanceOverlay, 0), new w6.a(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new j0(colorStateListE, colorStateListE2, colorStateListE3, dimensionPixelSize, mVarA, rect);
    }

    public static String b(b2.d dVar) {
        String str = dVar.f2441a;
        if (e(str)) {
            return a0.c.n(str, "_asm_deser__");
        }
        return "_asm_deser__" + b2.q.t(str);
    }

    public static String c(b2.d dVar) {
        boolean zE = e(dVar.f2441a);
        String str = dVar.f2441a;
        if (zE) {
            return a0.c.n(str, "_asm_prefix__");
        }
        return "asm_field_" + b2.q.t(str);
    }

    public static boolean e(String str) {
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt == 0) {
                boolean[] zArr = b2.g.f2461c;
                if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                    return false;
                }
            } else {
                boolean[] zArr2 = b2.g.d;
                if (cCharAt >= zArr2.length || !zArr2[cCharAt]) {
                    return false;
                }
            }
        }
        return true;
    }

    public void d(TextView textView) {
        w6.h hVar = new w6.h();
        w6.h hVar2 = new w6.h();
        w6.m mVar = (w6.m) this.f10285f;
        hVar.setShapeAppearanceModel(mVar);
        hVar2.setShapeAppearanceModel(mVar);
        hVar.l((ColorStateList) this.d);
        hVar.f10065a.j = this.f10281a;
        hVar.invalidateSelf();
        hVar.q((ColorStateList) this.f10284e);
        ColorStateList colorStateList = (ColorStateList) this.f10283c;
        textView.setTextColor(colorStateList);
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateList.withAlpha(30), hVar, hVar2);
        Rect rect = (Rect) this.f10282b;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap weakHashMap = i0.o0.f6329a;
        textView.setBackground(insetDrawable);
    }

    public int f(String str) {
        HashMap map = (HashMap) this.d;
        if (((Integer) map.get(str)) == null) {
            int i7 = this.f10281a;
            this.f10281a = i7 + 1;
            map.put(str, Integer.valueOf(i7));
        }
        return ((Integer) map.get(str)).intValue();
    }

    public int g(b2.d dVar) {
        return f(dVar.f2441a + "_asm");
    }

    public int h(b2.d dVar) {
        String strQ = a0.c.q(new StringBuilder(), dVar.f2441a, "_asm");
        HashMap map = (HashMap) this.d;
        if (((Integer) map.get(strQ)) == null) {
            map.put(strQ, Integer.valueOf(this.f10281a));
            this.f10281a += 2;
        }
        return ((Integer) map.get(strQ)).intValue();
    }

    public j0(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i7, w6.m mVar, Rect rect) {
        d.d(rect.left);
        d.d(rect.top);
        d.d(rect.right);
        d.d(rect.bottom);
        this.f10282b = rect;
        this.f10283c = colorStateList2;
        this.d = colorStateList;
        this.f10284e = colorStateList3;
        this.f10281a = i7;
        this.f10285f = mVar;
    }

    public j0(String str, b2.i iVar, int i7) {
        this.f10281a = -1;
        this.d = new HashMap();
        this.f10283c = str;
        this.f10282b = iVar.f2475a;
        this.f10281a = i7;
        this.f10285f = iVar;
        this.f10284e = iVar.f2481h;
    }
}
