package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$drawable;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static j2 f765g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f768b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f769c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e0 f770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f764f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i2 f766h = new i2(6);

    public static synchronized j2 b() {
        try {
            if (f765g == null) {
                f765g = new j2();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f765g;
    }

    public static synchronized PorterDuffColorFilter e(int i7, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        i2 i2Var = f766h;
        i2Var.getClass();
        int i10 = (31 + i7) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) i2Var.a(Integer.valueOf(mode.hashCode() + i10));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i7, mode);
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i7) {
        Drawable drawableNewDrawable;
        WeakReference weakReference;
        if (this.f769c == null) {
            this.f769c = new TypedValue();
        }
        TypedValue typedValue = this.f769c;
        context.getResources().getValue(i7, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            l.e eVar = (l.e) this.f768b.get(context);
            drawableNewDrawable = null;
            if (eVar != null && (weakReference = (WeakReference) eVar.c(j, null)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    int iB = l.d.b(eVar.f6848b, eVar.d, j);
                    if (iB >= 0) {
                        Object[] objArr = eVar.f6849c;
                        Object obj = objArr[iB];
                        Object obj2 = l.e.f6846e;
                        if (obj != obj2) {
                            objArr[iB] = obj2;
                            eVar.f6847a = true;
                        }
                    }
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawableD = null;
        if (this.f770e != null) {
            if (i7 == R$drawable.abc_cab_background_top_material) {
                layerDrawableD = new LayerDrawable(new Drawable[]{c(context, R$drawable.abc_cab_background_internal_bg), c(context, R$drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i7 == R$drawable.abc_ratingbar_material) {
                layerDrawableD = e0.d(this, context, R$dimen.abc_star_big);
            } else if (i7 == R$drawable.abc_ratingbar_indicator_material) {
                layerDrawableD = e0.d(this, context, R$dimen.abc_star_medium);
            } else if (i7 == R$drawable.abc_ratingbar_small_material) {
                layerDrawableD = e0.d(this, context, R$dimen.abc_star_small);
            }
        }
        if (layerDrawableD == null) {
            return layerDrawableD;
        }
        layerDrawableD.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableD.getConstantState();
                if (constantState2 != null) {
                    l.e eVar2 = (l.e) this.f768b.get(context);
                    if (eVar2 == null) {
                        eVar2 = new l.e();
                        this.f768b.put(context, eVar2);
                    }
                    eVar2.e(new WeakReference(constantState2), j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return layerDrawableD;
    }

    public final synchronized Drawable c(Context context, int i7) {
        return d(context, i7, false);
    }

    public final synchronized Drawable d(Context context, int i7, boolean z10) {
        Drawable drawableA;
        try {
            if (!this.d) {
                this.d = true;
                Drawable drawableC = c(context, androidx.appcompat.resources.R$drawable.abc_vector_test);
                if (drawableC == null || (!(drawableC instanceof c1.a) && !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName()))) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(context, i7);
            if (drawableA == null) {
                drawableA = y.a.b(context, i7);
            }
            if (drawableA != null) {
                drawableA = g(context, i7, z10, drawableA);
            }
            if (drawableA != null) {
                Rect rect = l1.f787a;
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableA;
    }

    public final synchronized ColorStateList f(Context context, int i7) {
        ColorStateList colorStateList;
        l.m mVar;
        WeakHashMap weakHashMap = this.f767a;
        ColorStateList colorStateListE = null;
        colorStateList = (weakHashMap == null || (mVar = (l.m) weakHashMap.get(context)) == null) ? null : (ColorStateList) mVar.b(null, i7);
        if (colorStateList == null) {
            e0 e0Var = this.f770e;
            if (e0Var != null) {
                colorStateListE = e0Var.e(context, i7);
            }
            if (colorStateListE != null) {
                if (this.f767a == null) {
                    this.f767a = new WeakHashMap();
                }
                l.m mVar2 = (l.m) this.f767a.get(context);
                if (mVar2 == null) {
                    mVar2 = new l.m();
                    this.f767a.put(context, mVar2);
                }
                mVar2.a(i7, colorStateListE);
            }
            colorStateList = colorStateListE;
        }
        return colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f5  */
    public final Drawable g(Context context, int i7, boolean z10, Drawable drawable) {
        int i10;
        boolean z11;
        int iRound;
        Drawable drawableMutate;
        ColorStateList colorStateListF = f(context, i7);
        PorterDuff.Mode mode = null;
        if (colorStateListF != null) {
            Drawable drawableMutate2 = drawable.mutate();
            b0.a.h(drawableMutate2, colorStateListF);
            if (this.f770e != null && i7 == R$drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                b0.a.i(drawableMutate2, mode);
            }
            return drawableMutate2;
        }
        if (this.f770e != null) {
            if (i7 == R$drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i11 = R$attr.colorControlNormal;
                int iC = h3.c(context, i11);
                PorterDuff.Mode mode2 = f0.f735b;
                e0.h(drawableFindDrawableByLayerId, iC, mode2);
                e0.h(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), h3.c(context, i11), mode2);
                e0.h(layerDrawable.findDrawableByLayerId(R.id.progress), h3.c(context, R$attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i7 == R$drawable.abc_ratingbar_material || i7 == R$drawable.abc_ratingbar_indicator_material || i7 == R$drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.background);
                int iB = h3.b(context, R$attr.colorControlNormal);
                PorterDuff.Mode mode3 = f0.f735b;
                e0.h(drawableFindDrawableByLayerId2, iB, mode3);
                Drawable drawableFindDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
                int i12 = R$attr.colorControlActivated;
                e0.h(drawableFindDrawableByLayerId3, h3.c(context, i12), mode3);
                e0.h(layerDrawable2.findDrawableByLayerId(R.id.progress), h3.c(context, i12), mode3);
                return drawable;
            }
        }
        e0 e0Var = this.f770e;
        boolean z12 = false;
        if (e0Var != null) {
            PorterDuff.Mode mode4 = f0.f735b;
            if (e0.b(i7, (int[]) e0Var.f714b)) {
                i10 = R$attr.colorControlNormal;
            } else if (e0.b(i7, (int[]) e0Var.d)) {
                i10 = R$attr.colorControlActivated;
            } else {
                if (e0.b(i7, (int[]) e0Var.f716e)) {
                    mode4 = PorterDuff.Mode.MULTIPLY;
                } else {
                    if (i7 == R$drawable.abc_list_divider_mtrl_alpha) {
                        iRound = Math.round(40.8f);
                        i10 = 16842800;
                        z11 = true;
                    } else {
                        if (i7 != R$drawable.abc_dialog_material_background) {
                            i10 = 0;
                            z11 = false;
                        }
                        iRound = -1;
                    }
                    if (z11) {
                        drawableMutate = drawable.mutate();
                        drawableMutate.setColorFilter(f0.c(h3.c(context, i10), mode4));
                        if (iRound != -1) {
                            drawableMutate.setAlpha(iRound);
                        }
                        z12 = true;
                    }
                }
                i10 = 16842801;
            }
            z11 = true;
            iRound = -1;
            if (z11) {
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(f0.c(h3.c(context, i10), mode4));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                z12 = true;
            }
        }
        if (z12 || !z10) {
            return drawable;
        }
        return null;
    }
}
