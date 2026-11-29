package com.coui.appcompat;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.coui.appcompat.effect.R$bool;
import com.oplus.wrapper.os.UserHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.n;
import kotlin.collections.o;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Context f3611m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f3613o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f3614p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f3615q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f3616r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f3617s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f3618t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f3619u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f3620v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f3621w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f3601a = Log.isLoggable("COUIMaterialEffect", 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f3602b = Settings.System.getUriFor("system_material_stroke_enable");
    public static final Uri c = Settings.System.getUriFor("system_material_blur_enable");
    public static final Uri d = Settings.Global.getUriFor("low_power");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Uri f3603e = Settings.System.getUriFor("super_powersave_mode_state");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Uri f3604f = Settings.Global.getUriFor("disable_window_blurs");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f3605g = new f(new Handler(Looper.getMainLooper()), 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f3606h = new f(new Handler(Looper.getMainLooper()), 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f3607i = new f(new Handler(Looper.getMainLooper()), 2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f3608j = new f(new Handler(Looper.getMainLooper()), 2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f f3609k = new f(new Handler(Looper.getMainLooper()), 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ArrayList f3610l = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f3612n = -1;

    public static void a(k kVar) {
        ArrayList arrayList = f3610l;
        if (arrayList == null || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() == kVar) {
                    return;
                }
            }
        }
        arrayList.add(new WeakReference(kVar));
        int i9 = f3613o;
        boolean z10 = false;
        if ((i9 & 15) == 0) {
            kVar.onMaterialStateChange(1, f3617s);
            kVar.onMaterialStateChange(2, f3615q);
            kVar.onMaterialStateChange(4, d());
            if (f3617s && f3614p) {
                z10 = true;
            }
            kVar.onMaterialStateChange(8, z10);
        } else {
            if ((i9 & 1) == 1) {
                kVar.onMaterialStateChange(1, f3617s);
                if (f3617s && f3614p) {
                    z10 = true;
                }
                kVar.onMaterialStateChange(8, z10);
            }
            if ((f3613o & 2) == 2) {
                kVar.onMaterialStateChange(2, f3615q);
                kVar.onMaterialStateChange(4, d());
            }
        }
        int i10 = f3613o;
        if (i10 == 0 || (i10 & 16) == 16) {
            kVar.onMaterialStateChange(16, f3616r);
        }
    }

    public static boolean b(Context context) {
        kotlin.jvm.internal.j.g(context, "context");
        boolean z10 = !(context.getResources().getBoolean(R$bool.is_immersive_theme) | (!context.getResources().getBoolean(R$bool.coui_blur_enable)));
        f3621w = z10;
        return z10;
    }

    public static int c() {
        int i9 = -1;
        if (f3612n == -1) {
            try {
                Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "persist.sys.oplus.anim_level");
                kotlin.jvm.internal.j.e(objInvoke, "null cannot be cast to non-null type kotlin.String");
                String str = (String) objInvoke;
                if (!TextUtils.isEmpty(str)) {
                    int length = str.length() - 1;
                    int i10 = 0;
                    boolean z10 = false;
                    while (i10 <= length) {
                        boolean z11 = kotlin.jvm.internal.j.i(str.charAt(!z10 ? i10 : length), 32) <= 0;
                        if (z10) {
                            if (!z11) {
                                break;
                            }
                            length--;
                        } else if (z11) {
                            i10++;
                        } else {
                            z10 = true;
                        }
                    }
                    i9 = Integer.parseInt(str.subSequence(i10, length + 1).toString());
                }
            } catch (Exception e3) {
                Log.e("MaterialStateManager", "getAnimLevelVersion e: " + e3);
                i9 = Integer.MIN_VALUE;
            }
            f3612n = i9;
        }
        return f3612n;
    }

    public static boolean d() {
        return f3615q && f3614p;
    }

    public static boolean e() {
        int iC = c();
        boolean z10 = false;
        if (1 <= iC && iC < 3) {
            z10 = true;
        }
        return !z10;
    }

    public static boolean f() {
        return j.a(40, 2);
    }

    public static void g(int i9, Context context) {
        int i10;
        kotlin.jvm.internal.j.g(context, "context");
        if (e()) {
            Log.e("MaterialStateManager", "Animate level " + c() + " lower than MID END. Material effect disabled.");
            return;
        }
        if (f()) {
            i10 = i9;
        } else {
            i10 = ((i9 & 16) == 16 && j.a(34, 2)) ? 16 : 0;
        }
        if (i10 == 0) {
            Log.w("MaterialStateManager", "Version check failed for flags=" + i9 + '.');
            return;
        }
        Context applicationContext = context.getApplicationContext();
        f3611m = applicationContext;
        if (applicationContext != null) {
            f3614p = o8.d.b(applicationContext.getContentResolver(), "com.oplus.appcompat.texture_effect.Enable", false);
        }
        if ((f3613o & 256) != 256) {
            context.getContentResolver().registerContentObserver(d, false, f3607i);
            j(256);
            f3613o |= 256;
        }
        if ((f3613o & 512) != 512) {
            context.getContentResolver().registerContentObserver(f3603e, false, f3608j);
            j(512);
            f3613o |= 512;
        }
        if ((i10 & 1) == 1 && (f3613o & 1) == 0) {
            context.getContentResolver().registerContentObserver(f3602b, false, f3606h);
            k(1, context);
            f3613o |= 1;
        }
        int i11 = i10 & 18;
        int i12 = f3613o;
        int i13 = i11 & (~i12);
        if (i13 != 0) {
            if ((i12 & 18) == 0) {
                context.getContentResolver().registerContentObserver(c, false, f3605g);
            }
            if ((i13 & 16) == 16 && (f3613o & Segment.SHARE_MINIMUM) != 1024) {
                context.getContentResolver().registerContentObserver(f3604f, false, f3609k);
                f3613o |= Segment.SHARE_MINIMUM;
            }
            k(i13, context);
            f3613o = i13 | f3613o;
        }
    }

    public static void h(final k listener) {
        int iR0;
        kotlin.jvm.internal.j.g(listener, "listener");
        ArrayList arrayList = f3610l;
        sf.b bVar = new sf.b() { // from class: com.coui.appcompat.COUIMaterialStateManager$removeOnMaterialStateChangedListener$1
            {
                super(1);
            }

            @Override // sf.b
            public final Boolean invoke(WeakReference<k> it) {
                kotlin.jvm.internal.j.g(it, "it");
                return Boolean.valueOf(it.get() == null || it.get() == listener);
            }
        };
        kotlin.jvm.internal.j.g(arrayList, "<this>");
        int iR1 = o.r0(arrayList);
        int i9 = 0;
        if (iR1 >= 0) {
            int i10 = 0;
            while (true) {
                Object obj = arrayList.get(i9);
                if (!((Boolean) bVar.invoke(obj)).booleanValue()) {
                    if (i10 != i9) {
                        arrayList.set(i10, obj);
                    }
                    i10++;
                }
                if (i9 == iR1) {
                    break;
                } else {
                    i9++;
                }
            }
            i9 = i10;
        }
        if (i9 >= arrayList.size() || i9 > (iR0 = o.r0(arrayList))) {
            return;
        }
        while (true) {
            arrayList.remove(iR0);
            if (iR0 == i9) {
                return;
            } else {
                iR0--;
            }
        }
    }

    public static void i() {
        Context context;
        Context context2 = f3611m;
        if (context2 != null) {
            if ((f3613o & 1) == 1) {
                context2.getContentResolver().unregisterContentObserver(f3606h);
            }
            int i9 = f3613o;
            if ((i9 & 18) != 0 && (i9 & 16) == 0) {
                context2.getContentResolver().unregisterContentObserver(f3605g);
            }
            f3613o &= -4;
        }
        int i10 = f3613o;
        if ((i10 & 19) != 0 || (i10 & 768) == 0 || (context = f3611m) == null) {
            return;
        }
        context.getContentResolver().unregisterContentObserver(f3607i);
        context.getContentResolver().unregisterContentObserver(f3608j);
        f3613o &= -769;
        f3611m = null;
    }

    public static void j(int i9) {
        Context context = f3611m;
        if (context != null) {
            if ((i9 & 512) == 512) {
                f3619u = false;
                if (j.a(27, 11)) {
                    int iMyUserId = UserHandle.myUserId();
                    int i10 = UserHandle.USER_SYSTEM;
                    if (iMyUserId == i10) {
                        try {
                            f3619u = com.oplus.wrapper.provider.Settings.System.getIntForUser(context.getContentResolver(), "super_powersave_mode_state", 0, i10) == 1;
                        } catch (SecurityException e3) {
                            Log.e("MaterialStateManager", "updatePowerState: permission denied for current user, fallback to default state.", e3);
                        }
                    }
                }
            }
            if ((i9 & 256) == 256) {
                f3618t = Settings.Global.getInt(context.getContentResolver(), "low_power", 0) == 1;
            }
        }
    }

    public static void k(int i9, Context context) {
        boolean z10;
        kotlin.jvm.internal.j.g(context, "context");
        if (e()) {
            Log.w("MaterialStateManager", "Animate level " + c() + " lower than MID END. Material effect disabled.");
            return;
        }
        boolean z11 = false;
        if (f3611m == null) {
            f3611m = context;
            f3614p = o8.d.b(context.getContentResolver(), "com.oplus.appcompat.texture_effect.Enable", false);
        }
        if (b(context)) {
            z10 = false;
        } else {
            Log.w("MaterialStateManager", "Theme check failed.");
            z10 = true;
        }
        if (f3618t || f3619u) {
            Log.w("MaterialStateManager", "Low power mode, check failed.");
            z10 = true;
        }
        int i10 = i9 & 1;
        ArrayList arrayList = f3610l;
        if (i10 == 1 && f()) {
            boolean z12 = !z10 && Settings.System.getInt(context.getContentResolver(), "system_material_stroke_enable", 0) == 1;
            if (z12 != f3617s) {
                f3617s = z12;
                boolean z13 = f3614p && j.a(40, 12);
                for (WeakReference weakReference : n.K0(arrayList)) {
                    k kVar = (k) weakReference.get();
                    if (kVar == null) {
                        arrayList.remove(weakReference);
                    } else {
                        kVar.onMaterialStateChange(1, z12);
                        if (z13) {
                            kVar.onMaterialStateChange(8, z12);
                        }
                    }
                }
            }
        }
        boolean z14 = (i9 & 2) == 2 && f();
        boolean z15 = (i9 & 16) == 16 && j.a(34, 2);
        if (z14 || z15) {
            boolean z16 = Settings.System.getInt(context.getContentResolver(), "system_material_blur_enable", 0) == 1;
            if (z14) {
                boolean z17 = !z10 && z16;
                if (z17 != f3615q) {
                    f3615q = z17;
                    boolean z18 = f3614p;
                    for (WeakReference weakReference2 : n.K0(arrayList)) {
                        k kVar2 = (k) weakReference2.get();
                        if (kVar2 == null) {
                            arrayList.remove(weakReference2);
                        } else {
                            kVar2.onMaterialStateChange(2, z17);
                            if (z18) {
                                kVar2.onMaterialStateChange(4, z17);
                            }
                        }
                    }
                }
            }
            if (z15) {
                boolean z19 = Settings.Global.getInt(context.getContentResolver(), "disable_window_blurs", 0) == 1;
                f3620v = z19;
                boolean z20 = (z10 || !z16 || z19) ? false : true;
                if (z20 != f3616r) {
                    f3616r = z20;
                    for (WeakReference weakReference3 : n.K0(arrayList)) {
                        k kVar3 = (k) weakReference3.get();
                        if (kVar3 == null) {
                            arrayList.remove(weakReference3);
                        } else {
                            kVar3.onMaterialStateChange(16, z20);
                        }
                    }
                }
            }
        }
        if (f3601a) {
            StringBuilder sb2 = new StringBuilder("stroke enable=");
            sb2.append(f3617s);
            sb2.append("\nblur enable=");
            sb2.append(f3615q);
            sb2.append("\nwindow background blur enable=");
            sb2.append(f3616r);
            sb2.append("\nwindow blur disabled=");
            sb2.append(f3620v);
            sb2.append("\nspot light enable=");
            sb2.append(d());
            sb2.append("\ncaustic shadow enable=");
            if (f3617s && f3614p) {
                z11 = true;
            }
            sb2.append(z11);
            sb2.append("\nlowPower=");
            sb2.append(f3618t);
            sb2.append("\nsuperSavePower=");
            sb2.append(f3619u);
            sb2.append("\ncontext=");
            sb2.append(f3611m);
            sb2.append("\nfeature=");
            sb2.append(f3614p);
            sb2.append("\nversionCheck=");
            sb2.append(f());
            sb2.append("\ncurrentAnimLevel=");
            sb2.append(f3612n);
            sb2.append("\nglobalThemeCheck=");
            sb2.append(f3621w);
            sb2.append("\nregisteredFlags=");
            sb2.append(f3613o);
            sb2.append("\nlisteners:[\n");
            for (WeakReference weakReference4 : n.K0(arrayList)) {
                k kVar4 = (k) weakReference4.get();
                if (kVar4 == null) {
                    arrayList.remove(weakReference4);
                } else {
                    sb2.append(kVar4.onDump());
                    sb2.append("\n");
                }
            }
            sb2.append("]");
            Log.i("MaterialStateManager", sb2.toString());
        }
    }
}
