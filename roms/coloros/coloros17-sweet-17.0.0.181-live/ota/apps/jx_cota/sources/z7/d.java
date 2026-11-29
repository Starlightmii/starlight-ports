package z7;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.TypedValue;
import androidx.appcompat.widget.l3;
import com.oplus.cota.main.activity.CompanyDownloadActivity;
import com.oplus.cota.main.activity.DownloadActivity;
import com.oplus.cota.util.NetWorkManager$SimStateReceive;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import ka.i;
import r8.d0;
import r8.e0;
import r8.g0;
import r8.r;
import r8.s;
import r8.t;
import r8.x;
import z.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile n1.d f11084a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile n1.c f11085b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static float f11086c = 0.008333334f;
    public static float d = 160.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f11087e = true;

    public static int a(int i7, int i10, int i11) {
        float f2 = i11 * 0.3731f;
        return i7 + ((int) (((double) (i10 * f2)) / Math.sqrt((f2 * f2) + (i10 * i10))));
    }

    public static int b(int i7, int i10, int i11) {
        return (int) ((((1.0f - Math.min((Math.abs(i10) * 1.0f) / i11, 1.0f)) * i7) / 5.0f) * 2.0f);
    }

    public static synchronized boolean c() {
        ArrayList arrayList;
        arrayList = e.f11088m;
        return arrayList != null && arrayList.size() > 0;
    }

    public static int d(int i7, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(a0.c.l("Cannot coerce value to an empty range: maximum ", i10, " is less than minimum 0."));
        }
        if (i7 < 0) {
            return 0;
        }
        return i7 > i10 ? i10 : i7;
    }

    public static ColorStateList e(Context context, TypedArray typedArray, int i7) {
        int resourceId;
        ColorStateList colorStateListQ;
        return (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0 || (colorStateListQ = x1.d.q(context, resourceId)) == null) ? typedArray.getColorStateList(i7) : colorStateListQ;
    }

    public static ColorStateList f(Context context, l3 l3Var, int i7) {
        int resourceId;
        ColorStateList colorStateListQ;
        return (!l3Var.f796b.hasValue(i7) || (resourceId = l3Var.f796b.getResourceId(i7, 0)) == 0 || (colorStateListQ = x1.d.q(context, resourceId)) == null) ? l3Var.a(i7) : colorStateListQ;
    }

    public static int g(Context context, TypedArray typedArray, int i7, int i10) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i7, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i7, i10);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i10);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static Drawable h(Context context, Context context2, int i7, Resources.Theme theme) {
        try {
            if (f11087e) {
                return m(context2, i7, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e10) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e10;
            }
            return y.a.b(context2, i7);
        } catch (NoClassDefFoundError unused2) {
            f11087e = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal threadLocal = n.f10869a;
        return z.h.a(resources, i7, theme);
    }

    public static Drawable i(Context context, TypedArray typedArray, int i7) {
        int resourceId;
        Drawable drawableN;
        return (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0 || (drawableN = pa.e.n(context, resourceId)) == null) ? typedArray.getDrawable(i7) : drawableN;
    }

    public static boolean l(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static Drawable m(Context context, int i7, Resources.Theme theme) {
        if (theme != null) {
            g.d dVar = new g.d(context);
            dVar.f5792b = theme;
            dVar.a(theme.getResources().getConfiguration());
            context = dVar;
        }
        return pa.e.n(context, i7);
    }

    public static synchronized void n() {
        if (c()) {
            for (int size = e.f11088m.size() - 1; size >= 0; size--) {
                if (((a8.d) e.f11088m.get(size)).c()) {
                    return;
                }
            }
        }
    }

    public static synchronized void o() {
        if (c()) {
            for (int size = e.f11088m.size() - 1; size >= 0; size--) {
                if (((a8.d) e.f11088m.get(size)).d()) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ab A[LOOP:0: B:37:0x007b->B:48:0x00ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object, w9.c] */
    public static synchronized void p() {
        boolean z10;
        int i7 = 2;
        synchronized (d.class) {
            try {
                r rVarA = s.a();
                if (!r8.a.i(rVarA) && t.b().c(f8.b.TYPE_CARRIER) && rVarA.f8631z) {
                    ((e0) e0.f8543h.getValue()).getClass();
                    if (e0.f8537a) {
                        boolean z11 = g0.f8555a;
                        ConnectivityManager connectivityManager = e0.f8539c;
                        if (connectivityManager == null) {
                            i.h("mConnectivityManager");
                            throw null;
                        }
                        d0 d0Var = e0.d;
                        if (d0Var == null) {
                            i.h("mNetworkCallbackImpl");
                            throw null;
                        }
                        connectivityManager.unregisterNetworkCallback(d0Var);
                        WeakReference weakReference = e0.f8540e;
                        if (weakReference == null) {
                            i.h("mContext");
                            throw null;
                        }
                        Context context = (Context) weakReference.get();
                        if (context != null) {
                            NetWorkManager$SimStateReceive netWorkManager$SimStateReceive = e0.f8541f;
                            if (netWorkManager$SimStateReceive == null) {
                                i.h("mSimStateReceive");
                                throw null;
                            }
                            context.unregisterReceiver(netWorkManager$SimStateReceive);
                        }
                        e0.f8537a = false;
                    }
                }
                if (c()) {
                    for (int size = e.f11088m.size() - 1; size >= 0; size--) {
                        a8.d dVar = (a8.d) e.f11088m.get(size);
                        switch (dVar.f140a) {
                            case 0:
                                ((CompanyDownloadActivity) dVar.f141b).runOnUiThread(new a8.b(dVar, i7));
                                break;
                            case 1:
                                ((DownloadActivity) dVar.f141b).runOnUiThread(new a8.n(dVar, i7));
                                break;
                            default:
                                z10 = false;
                                if (z10) {
                                    return;
                                }
                                break;
                        }
                        z10 = true;
                        if (z10) {
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized void q() {
        try {
            r rVarA = s.a();
            if (!r8.a.i(rVarA)) {
                t tVarB = t.b();
                f8.b bVar = f8.b.TYPE_CARRIER;
                if (tVarB.c(bVar) && rVarA.f8631z && ((x) r8.a.f8516f.get(bVar)).S.contains("pref.cota_download_status")) {
                    ((x) r8.a.f8516f.get(bVar)).c("pref.cota_download_status");
                }
            }
            if (c()) {
                for (int size = e.f11088m.size() - 1; size >= 0; size--) {
                    if (((a8.d) e.f11088m.get(size)).e()) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void r(int i7) {
        if (c()) {
            for (int size = e.f11088m.size() - 1; size >= 0; size--) {
                if (((a8.d) e.f11088m.get(size)).f(i7)) {
                    return;
                }
            }
        }
    }

    public static final void s(Object[] objArr, int i7, int i10) {
        i.e(objArr, "<this>");
        while (i7 < i10) {
            objArr[i7] = null;
            i7++;
        }
    }

    public static pa.f v(pa.h hVar, int i7) {
        i.e(hVar, "<this>");
        boolean z10 = i7 > 0;
        Integer numValueOf = Integer.valueOf(i7);
        if (z10) {
            if (hVar.f8307c <= 0) {
                i7 = -i7;
            }
            return new pa.f(hVar.f8305a, hVar.f8306b, i7);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
    }

    public static pa.h w(int i7, int i10) {
        if (i10 > Integer.MIN_VALUE) {
            return new pa.h(i7, i10 - 1, 1);
        }
        pa.h hVar = pa.h.d;
        return pa.h.d;
    }

    public abstract InputFilter[] j(InputFilter[] inputFilterArr);

    public abstract boolean k();

    public abstract void t(boolean z10);

    public abstract void u(boolean z10);

    public abstract TransformationMethod x(TransformationMethod transformationMethod);
}
