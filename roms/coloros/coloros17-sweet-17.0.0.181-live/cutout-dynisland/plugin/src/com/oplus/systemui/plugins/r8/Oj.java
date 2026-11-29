package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.oplus.systemui.plugins.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class Oj {
    public static Oj g;
    public WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public C0388n1 e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final Nj h = new Nj(6);

    public static synchronized Oj b() {
        try {
            if (g == null) {
                g = new Oj();
            }
        } catch (Throwable th) {
            throw th;
        }
        return g;
    }

    public static synchronized PorterDuffColorFilter e(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        Nj nj = h;
        nj.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) nj.a(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i) {
        Drawable drawableNewDrawable;
        WeakReference weakReference;
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            C0179ff c0179ff = (C0179ff) this.b.get(context);
            drawableNewDrawable = null;
            if (c0179ff != null && (weakReference = (WeakReference) c0179ff.b(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    int iD = AbstractC0423o8.d(c0179ff.c, c0179ff.e, j);
                    if (iD >= 0) {
                        Object[] objArr = c0179ff.d;
                        Object obj = objArr[iD];
                        Object obj2 = AbstractC0324kl.l;
                        if (obj != obj2) {
                            objArr[iD] = obj2;
                            c0179ff.b = true;
                        }
                    }
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawableM = null;
        if (this.e != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawableM = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                layerDrawableM = C0388n1.m(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableM = C0388n1.m(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                layerDrawableM = C0388n1.m(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableM == null) {
            return layerDrawableM;
        }
        layerDrawableM.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableM.getConstantState();
                if (constantState2 != null) {
                    C0179ff c0179ff2 = (C0179ff) this.b.get(context);
                    if (c0179ff2 == null) {
                        c0179ff2 = new C0179ff();
                        this.b.put(context, c0179ff2);
                    }
                    c0179ff2.e(j, new WeakReference(constantState2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return layerDrawableM;
    }

    public final synchronized Drawable c(Context context, int i) {
        return d(context, i, false);
    }

    public final synchronized Drawable d(Context context, int i, boolean z) {
        Drawable drawableA;
        try {
            if (!this.d) {
                this.d = true;
                Drawable drawableC = c(context, R.drawable.abc_vector_test);
                if (drawableC == null || (!(drawableC instanceof Bp) && !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName()))) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(context, i);
            if (drawableA == null) {
                drawableA = S7.b(context, i);
            }
            if (drawableA != null) {
                drawableA = g(context, i, z, drawableA);
            }
            if (drawableA != null) {
                Rect rect = AbstractC0173f9.a;
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableA;
    }

    public final synchronized ColorStateList f(Context context, int i) {
        ColorStateList colorStateList;
        C0269im c0269im;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateListN = null;
        colorStateList = (weakHashMap == null || (c0269im = (C0269im) weakHashMap.get(context)) == null) ? null : (ColorStateList) c0269im.b(i);
        if (colorStateList == null) {
            C0388n1 c0388n1 = this.e;
            if (c0388n1 != null) {
                colorStateListN = c0388n1.n(context, i);
            }
            if (colorStateListN != null) {
                if (this.a == null) {
                    this.a = new WeakHashMap();
                }
                C0269im c0269im2 = (C0269im) this.a.get(context);
                if (c0269im2 == null) {
                    c0269im2 = new C0269im();
                    this.a.put(context, c0269im2);
                }
                c0269im2.a(i, colorStateListN);
            }
            colorStateList = colorStateListN;
        }
        return colorStateList;
    }

    public final Drawable g(Context context, int i, boolean z, Drawable drawable) {
        boolean z2;
        int iRound;
        PorterDuffColorFilter porterDuffColorFilterE;
        int i2 = R.attr.colorControlNormal;
        ColorStateList colorStateListF = f(context, i);
        PorterDuff.Mode mode = null;
        if (colorStateListF != null) {
            Rect rect = AbstractC0173f9.a;
            Drawable drawableMutate = drawable.mutate();
            AbstractC0090c9.h(drawableMutate, colorStateListF);
            if (this.e != null && i == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                AbstractC0090c9.i(drawableMutate, mode);
            }
            return drawableMutate;
        }
        if (this.e != null) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = AbstractC0689xn.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C0416o1.b;
                C0388n1.p(drawableFindDrawableByLayerId, iC, mode2);
                C0388n1.p(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), AbstractC0689xn.c(context, R.attr.colorControlNormal), mode2);
                C0388n1.p(layerDrawable.findDrawableByLayerId(android.R.id.progress), AbstractC0689xn.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = AbstractC0689xn.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C0416o1.b;
                C0388n1.p(drawableFindDrawableByLayerId2, iB, mode3);
                C0388n1.p(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), AbstractC0689xn.c(context, R.attr.colorControlActivated), mode3);
                C0388n1.p(layerDrawable2.findDrawableByLayerId(android.R.id.progress), AbstractC0689xn.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        C0388n1 c0388n1 = this.e;
        boolean z3 = false;
        if (c0388n1 != null) {
            PorterDuff.Mode mode4 = C0416o1.b;
            if (C0388n1.k((int[]) c0388n1.a, i)) {
                z2 = true;
                iRound = -1;
            } else {
                if (C0388n1.k((int[]) c0388n1.c, i)) {
                    i2 = R.attr.colorControlActivated;
                } else {
                    boolean zK = C0388n1.k((int[]) c0388n1.d, i);
                    i2 = android.R.attr.colorBackground;
                    if (zK) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i == R.drawable.abc_list_divider_mtrl_alpha) {
                        iRound = Math.round(40.8f);
                        i2 = android.R.attr.colorForeground;
                        z2 = true;
                    } else {
                        if (i != R.drawable.abc_dialog_material_background) {
                            z2 = false;
                            i2 = 0;
                        }
                        iRound = -1;
                    }
                }
                z2 = true;
                iRound = -1;
            }
            if (z2) {
                Rect rect2 = AbstractC0173f9.a;
                Drawable drawableMutate2 = drawable.mutate();
                int iC2 = AbstractC0689xn.c(context, i2);
                synchronized (C0416o1.class) {
                    porterDuffColorFilterE = e(iC2, mode4);
                }
                drawableMutate2.setColorFilter(porterDuffColorFilterE);
                if (iRound != -1) {
                    drawableMutate2.setAlpha(iRound);
                }
                z3 = true;
            }
        }
        if (z3 || !z) {
            return drawable;
        }
        return null;
    }
}
