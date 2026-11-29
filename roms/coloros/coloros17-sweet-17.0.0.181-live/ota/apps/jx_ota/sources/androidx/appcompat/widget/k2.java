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
public final class k2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static k2 f799g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f802b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c0 f803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f798f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j2 f800h = new j2(6);

    public static synchronized k2 b() {
        try {
            if (f799g == null) {
                f799g = new k2();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f799g;
    }

    public static synchronized PorterDuffColorFilter e(int i9, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        j2 j2Var = f800h;
        j2Var.getClass();
        int i10 = (31 + i9) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) j2Var.b(Integer.valueOf(mode.hashCode() + i10));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i9, mode);
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(int i9, Context context) {
        Drawable drawableNewDrawable;
        WeakReference weakReference;
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        context.getResources().getValue(i9, typedValue, true);
        long j2 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            k.e eVar = (k.e) this.f802b.get(context);
            drawableNewDrawable = null;
            if (eVar != null && (weakReference = (WeakReference) eVar.d(null, j2)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    int iB = k.d.b(eVar.f10563b, eVar.d, j2);
                    if (iB >= 0) {
                        Object[] objArr = eVar.c;
                        Object obj = objArr[iB];
                        Object obj2 = k.e.f10561e;
                        if (obj != obj2) {
                            objArr[iB] = obj2;
                            eVar.f10562a = true;
                        }
                    }
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawableL = null;
        if (this.f803e != null) {
            if (i9 == R$drawable.abc_cab_background_top_material) {
                layerDrawableL = new LayerDrawable(new Drawable[]{c(context, R$drawable.abc_cab_background_internal_bg), c(context, R$drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i9 == R$drawable.abc_ratingbar_material) {
                layerDrawableL = c0.l(this, context, R$dimen.abc_star_big);
            } else if (i9 == R$drawable.abc_ratingbar_indicator_material) {
                layerDrawableL = c0.l(this, context, R$dimen.abc_star_medium);
            } else if (i9 == R$drawable.abc_ratingbar_small_material) {
                layerDrawableL = c0.l(this, context, R$dimen.abc_star_small);
            }
        }
        if (layerDrawableL != null) {
            layerDrawableL.setChangingConfigurations(typedValue.changingConfigurations);
            synchronized (this) {
                try {
                    Drawable.ConstantState constantState2 = layerDrawableL.getConstantState();
                    if (constantState2 != null) {
                        k.e eVar2 = (k.e) this.f802b.get(context);
                        if (eVar2 == null) {
                            eVar2 = new k.e();
                            this.f802b.put(context, eVar2);
                        }
                        eVar2.e(new WeakReference(constantState2), j2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return layerDrawableL;
    }

    public final synchronized Drawable c(Context context, int i9) {
        return d(context, i9, false);
    }

    public final synchronized Drawable d(Context context, int i9, boolean z10) {
        Drawable drawableA;
        try {
            if (!this.d) {
                this.d = true;
                Drawable drawableC = c(context, androidx.appcompat.resources.R$drawable.abc_vector_test);
                if (drawableC == null || (!(drawableC instanceof n0.a) && !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName()))) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(i9, context);
            if (drawableA == null) {
                drawableA = r.c.b(context, i9);
            }
            if (drawableA != null) {
                drawableA = g(context, i9, z10, drawableA);
            }
            if (drawableA != null) {
                Rect rect = l1.f806a;
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableA;
    }

    public final synchronized ColorStateList f(int i9, Context context) {
        ColorStateList colorStateList;
        k.k kVar;
        WeakHashMap weakHashMap = this.f801a;
        ColorStateList colorStateListM = null;
        colorStateList = (weakHashMap == null || (kVar = (k.k) weakHashMap.get(context)) == null) ? null : (ColorStateList) kVar.c(i9, null);
        if (colorStateList == null) {
            c0 c0Var = this.f803e;
            if (c0Var != null) {
                colorStateListM = c0Var.m(i9, context);
            }
            if (colorStateListM != null) {
                if (this.f801a == null) {
                    this.f801a = new WeakHashMap();
                }
                k.k kVar2 = (k.k) this.f801a.get(context);
                if (kVar2 == null) {
                    kVar2 = new k.k();
                    this.f801a.put(context, kVar2);
                }
                kVar2.b(i9, colorStateListM);
            }
            colorStateList = colorStateListM;
        }
        return colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc  */
    public final Drawable g(Context context, int i9, boolean z10, Drawable drawable) {
        int i10;
        boolean z11;
        int iRound;
        Drawable drawableMutate;
        ColorStateList colorStateListF = f(i9, context);
        PorterDuff.Mode mode = null;
        if (colorStateListF != null) {
            Rect rect = l1.f806a;
            Drawable drawableMutate2 = drawable.mutate();
            v.b.h(drawableMutate2, colorStateListF);
            if (this.f803e != null && i9 == R$drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode == null) {
                return drawableMutate2;
            }
            v.b.i(drawableMutate2, mode);
            return drawableMutate2;
        }
        if (this.f803e != null) {
            if (i9 == R$drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i11 = R$attr.colorControlNormal;
                int iC = j3.c(i11, context);
                PorterDuff.Mode mode2 = d0.f725b;
                c0.z(drawableFindDrawableByLayerId, iC, mode2);
                c0.z(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), j3.c(i11, context), mode2);
                c0.z(layerDrawable.findDrawableByLayerId(R.id.progress), j3.c(R$attr.colorControlActivated, context), mode2);
                return drawable;
            }
            if (i9 == R$drawable.abc_ratingbar_material || i9 == R$drawable.abc_ratingbar_indicator_material || i9 == R$drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.background);
                int iB = j3.b(R$attr.colorControlNormal, context);
                PorterDuff.Mode mode3 = d0.f725b;
                c0.z(drawableFindDrawableByLayerId2, iB, mode3);
                Drawable drawableFindDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
                int i12 = R$attr.colorControlActivated;
                c0.z(drawableFindDrawableByLayerId3, j3.c(i12, context), mode3);
                c0.z(layerDrawable2.findDrawableByLayerId(R.id.progress), j3.c(i12, context), mode3);
                return drawable;
            }
        }
        c0 c0Var = this.f803e;
        boolean z12 = false;
        if (c0Var != null) {
            PorterDuff.Mode mode4 = d0.f725b;
            if (c0.b((int[]) c0Var.f716a, i9)) {
                i10 = R$attr.colorControlNormal;
            } else if (c0.b((int[]) c0Var.c, i9)) {
                i10 = R$attr.colorControlActivated;
            } else {
                if (c0.b((int[]) c0Var.d, i9)) {
                    mode4 = PorterDuff.Mode.MULTIPLY;
                } else {
                    if (i9 == R$drawable.abc_list_divider_mtrl_alpha) {
                        z11 = true;
                        iRound = Math.round(40.8f);
                        i10 = 16842800;
                    } else {
                        if (i9 != R$drawable.abc_dialog_material_background) {
                            i10 = 0;
                            z11 = false;
                        }
                        iRound = -1;
                    }
                    if (z11) {
                        Rect rect2 = l1.f806a;
                        drawableMutate = drawable.mutate();
                        drawableMutate.setColorFilter(d0.c(j3.c(i10, context), mode4));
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
                Rect rect3 = l1.f806a;
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(d0.c(j3.c(i10, context), mode4));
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
