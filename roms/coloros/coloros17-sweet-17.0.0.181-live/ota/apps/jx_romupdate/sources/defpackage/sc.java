package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.oplus.romupdate.R;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class sc {
    public static sc g;
    public WeakHashMap a;
    public WeakHashMap b;
    public TypedValue c;
    public boolean d;
    public k2 e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final rc h = new rc(6);

    public static synchronized sc b() {
        try {
            if (g == null) {
                sc scVar = new sc();
                scVar.b = new WeakHashMap(0);
                VarHandle.storeStoreFence();
                g = scVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return g;
    }

    public static synchronized PorterDuffColorFilter e(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        rc rcVar = h;
        rcVar.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) rcVar.a(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i) {
        LayerDrawable layerDrawable;
        Object obj;
        Drawable drawableNewDrawable;
        int i2;
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            p9 p9Var = (p9) this.b.get(context);
            layerDrawable = null;
            if (p9Var != null) {
                int iE = yb.e(p9Var.b, p9Var.d, j);
                if (iE < 0 || (obj = p9Var.c[iE]) == p9.e) {
                    obj = null;
                }
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        drawableNewDrawable = constantState.newDrawable(context.getResources());
                    } else {
                        int iE2 = yb.e(p9Var.b, p9Var.d, j);
                        if (iE2 >= 0) {
                            Object[] objArr = p9Var.c;
                            Object obj2 = objArr[iE2];
                            Object obj3 = p9.e;
                            if (obj2 != obj3) {
                                objArr[iE2] = obj3;
                                p9Var.a = true;
                            }
                        }
                    }
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        if (this.e != null && i == R.drawable.abc_cab_background_top_material) {
            layerDrawable = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
        }
        if (layerDrawable == null) {
            return layerDrawable;
        }
        layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawable.getConstantState();
                if (constantState2 == null) {
                    return layerDrawable;
                }
                p9 p9Var2 = (p9) this.b.get(context);
                if (p9Var2 == null) {
                    p9Var2 = new p9();
                    p9Var2.a = false;
                    int i3 = 4;
                    while (true) {
                        i2 = 80;
                        if (i3 >= 32) {
                            break;
                        }
                        int i4 = (1 << i3) - 12;
                        if (80 <= i4) {
                            i2 = i4;
                            break;
                        }
                        i3++;
                    }
                    int i5 = i2 / 8;
                    p9Var2.b = new long[i5];
                    p9Var2.c = new Object[i5];
                    this.b.put(context, p9Var2);
                }
                p9Var2.b(j, new WeakReference(constantState2));
                return layerDrawable;
            } catch (Throwable th) {
                throw th;
            }
        }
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
                if (drawableC == null || !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName())) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(context, i);
            if (drawableA == null) {
                drawableA = context.getDrawable(i);
            }
            if (drawableA != null) {
                drawableA = g(context, i, z, drawableA);
            }
            if (drawableA != null) {
                Rect rect = d6.a;
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableA;
    }

    public final synchronized ColorStateList f(Context context, int i) {
        ColorStateList colorStateList;
        zd zdVar;
        Object obj;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateListC = null;
        if (weakHashMap == null || (zdVar = (zd) weakHashMap.get(context)) == null) {
            colorStateList = null;
        } else {
            int iD = yb.d(zdVar.d, i, zdVar.b);
            if (iD < 0 || (obj = zdVar.c[iD]) == zd.e) {
                obj = null;
            }
            colorStateList = (ColorStateList) obj;
        }
        if (colorStateList == null) {
            k2 k2Var = this.e;
            if (k2Var != null) {
                colorStateListC = k2Var.c(context, i);
            }
            if (colorStateListC != null) {
                if (this.a == null) {
                    this.a = new WeakHashMap();
                }
                zd zdVar2 = (zd) this.a.get(context);
                if (zdVar2 == null) {
                    zdVar2 = new zd();
                    this.a.put(context, zdVar2);
                }
                zdVar2.a(i, colorStateListC);
            }
            colorStateList = colorStateListC;
        }
        return colorStateList;
    }

    public final Drawable g(Context context, int i, boolean z, Drawable drawable) {
        boolean z2;
        int iRound;
        PorterDuffColorFilter porterDuffColorFilterE;
        ColorStateList colorStateListF = f(context, i);
        PorterDuff.Mode mode = null;
        if (colorStateListF != null) {
            if (d6.a(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setTintList(colorStateListF);
            if (this.e != null && i == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
            return drawable;
        }
        k2 k2Var = this.e;
        int i2 = R.attr.colorControlNormal;
        if (k2Var != null) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = ue.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = l2.b;
                k2.d(drawableFindDrawableByLayerId, iC, mode2);
                k2.d(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), ue.c(context, R.attr.colorControlNormal), mode2);
                k2.d(layerDrawable.findDrawableByLayerId(android.R.id.progress), ue.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = ue.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = l2.b;
                k2.d(drawableFindDrawableByLayerId2, iB, mode3);
                k2.d(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), ue.c(context, R.attr.colorControlActivated), mode3);
                k2.d(layerDrawable2.findDrawableByLayerId(android.R.id.progress), ue.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        k2 k2Var2 = this.e;
        boolean z3 = false;
        if (k2Var2 != null) {
            PorterDuff.Mode mode4 = l2.b;
            if (k2.a(i, k2Var2.a)) {
                z2 = true;
                iRound = -1;
            } else {
                if (k2.a(i, k2Var2.c)) {
                    i2 = R.attr.colorControlActivated;
                } else {
                    boolean zA = k2.a(i, k2Var2.d);
                    i2 = android.R.attr.colorBackground;
                    if (zA) {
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
                Drawable drawableMutate = d6.a(drawable) ? drawable.mutate() : drawable;
                int iC2 = ue.c(context, i2);
                synchronized (l2.class) {
                    porterDuffColorFilterE = e(iC2, mode4);
                }
                drawableMutate.setColorFilter(porterDuffColorFilterE);
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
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
