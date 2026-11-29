package androidx.appcompat.app;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f284a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f285b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Context f286c;

    public static androidx.emoji2.text.r a(Context context) {
        ProviderInfo providerInfo;
        f0.c cVar;
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        x1.d.f(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            cVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArr = packageManager.getPackageInfo(str2, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                cVar = new f0.c(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e10) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e10);
                cVar = null;
            }
        }
        if (cVar == null) {
            return null;
        }
        return new androidx.emoji2.text.r(new androidx.emoji2.text.q(context, cVar));
    }

    public static com.bumptech.glide.h b(com.bumptech.glide.b bVar, ArrayList arrayList) {
        x2.k fVar;
        x2.k aVar;
        a3.b bVar2 = bVar.f2896a;
        com.bumptech.glide.e eVar = bVar.f2898c;
        Context applicationContext = eVar.getApplicationContext();
        r7.b bVar3 = eVar.f2910h;
        com.bumptech.glide.h hVar = new com.bumptech.glide.h();
        g3.l lVar = new g3.l();
        r7.b bVar4 = hVar.f2921g;
        synchronized (bVar4) {
            ((ArrayList) bVar4.f8510a).add(lVar);
        }
        g3.s sVar = new g3.s();
        r7.b bVar5 = hVar.f2921g;
        synchronized (bVar5) {
            ((ArrayList) bVar5.f8510a).add(sVar);
        }
        Resources resources = applicationContext.getResources();
        ArrayList arrayListE = hVar.e();
        a3.g gVar = bVar.d;
        k3.a aVar2 = new k3.a(applicationContext, arrayListE, bVar2, gVar);
        g3.f0 f0Var = new g3.f0(bVar2, new r2.b(17));
        g3.o oVar = new g3.o(hVar.e(), resources.getDisplayMetrics(), bVar2, gVar);
        if (((Map) bVar3.f8510a).containsKey(com.bumptech.glide.c.class)) {
            aVar = new g3.g(1);
            fVar = new g3.g(0);
        } else {
            fVar = new g3.f(oVar, 0);
            aVar = new g3.a(2, oVar, gVar);
        }
        hVar.d("Animation", InputStream.class, Drawable.class, new i3.a(new x1.i(6, arrayListE, gVar), 1));
        hVar.d("Animation", ByteBuffer.class, Drawable.class, new i3.a(new x1.i(6, arrayListE, gVar), 0));
        i3.c cVar = new i3.c(applicationContext);
        g3.b bVar6 = new g3.b(gVar);
        r8.m0 m0Var = new r8.m0(3);
        l3.d dVar = new l3.d(1);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        hVar.b(ByteBuffer.class, new d3.b0(5));
        hVar.b(InputStream.class, new y8.c(7, gVar));
        hVar.d("Bitmap", ByteBuffer.class, Bitmap.class, fVar);
        hVar.d("Bitmap", InputStream.class, Bitmap.class, aVar);
        String str = Build.FINGERPRINT;
        if (!"robolectric".equals(str)) {
            hVar.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new g3.f(oVar, 1));
        }
        hVar.d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new g3.f0(bVar2, new w6.e(15)));
        hVar.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, f0Var);
        d3.b0 b0Var = d3.b0.f5359b;
        hVar.a(Bitmap.class, Bitmap.class, b0Var);
        hVar.d("Bitmap", Bitmap.class, Bitmap.class, new g3.b0(0));
        hVar.c(Bitmap.class, bVar6);
        hVar.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new g3.a(resources, fVar));
        hVar.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new g3.a(resources, aVar));
        hVar.d("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new g3.a(resources, f0Var));
        hVar.c(BitmapDrawable.class, new x1.i(5, bVar2, bVar6));
        hVar.d("Animation", InputStream.class, k3.c.class, new k3.j(arrayListE, aVar2, gVar));
        hVar.d("Animation", ByteBuffer.class, k3.c.class, aVar2);
        hVar.c(k3.c.class, new r2.b(19));
        hVar.a(w2.d.class, w2.d.class, b0Var);
        hVar.d("Bitmap", w2.d.class, Bitmap.class, new g3.c(bVar2));
        hVar.d("legacy_append", Uri.class, Drawable.class, cVar);
        hVar.d("legacy_append", Uri.class, Bitmap.class, new g3.a(1, cVar, bVar2));
        hVar.h(new com.bumptech.glide.load.data.h(2));
        hVar.a(File.class, ByteBuffer.class, new d3.b0(6));
        hVar.a(File.class, InputStream.class, new d3.h(new d3.b0(9)));
        hVar.d("legacy_append", File.class, File.class, new g3.b0(2));
        hVar.a(File.class, ParcelFileDescriptor.class, new d3.h(new d3.b0(8)));
        hVar.a(File.class, File.class, b0Var);
        hVar.h(new com.bumptech.glide.load.data.m(gVar));
        if (!"robolectric".equals(str)) {
            hVar.h(new com.bumptech.glide.load.data.h(1));
        }
        com.bumptech.glide.manager.j jVar = new com.bumptech.glide.manager.j(applicationContext, 1);
        n1.d dVar2 = new n1.d(6, applicationContext);
        b3.d dVar3 = new b3.d(applicationContext);
        Class cls = Integer.TYPE;
        hVar.a(cls, InputStream.class, jVar);
        hVar.a(Integer.class, InputStream.class, jVar);
        hVar.a(cls, AssetFileDescriptor.class, dVar2);
        hVar.a(Integer.class, AssetFileDescriptor.class, dVar2);
        hVar.a(cls, Drawable.class, dVar3);
        hVar.a(Integer.class, Drawable.class, dVar3);
        hVar.a(Uri.class, InputStream.class, new com.oplus.anim.x(applicationContext, 2));
        hVar.a(Uri.class, AssetFileDescriptor.class, new com.bumptech.glide.manager.j(applicationContext, 2));
        d3.z zVar = new d3.z(resources);
        n1.c cVar2 = new n1.c(6, resources);
        n1.d dVar4 = new n1.d(7, resources);
        hVar.a(Integer.class, Uri.class, zVar);
        hVar.a(cls, Uri.class, zVar);
        hVar.a(Integer.class, AssetFileDescriptor.class, cVar2);
        hVar.a(cls, AssetFileDescriptor.class, cVar2);
        hVar.a(Integer.class, InputStream.class, dVar4);
        hVar.a(cls, InputStream.class, dVar4);
        hVar.a(String.class, InputStream.class, new n1.c(5));
        hVar.a(Uri.class, InputStream.class, new n1.c(5));
        hVar.a(String.class, InputStream.class, new d3.b0(13));
        hVar.a(String.class, ParcelFileDescriptor.class, new d3.b0(12));
        hVar.a(String.class, AssetFileDescriptor.class, new d3.b0(11));
        hVar.a(Uri.class, InputStream.class, new com.coui.appcompat.progressbar.q(6, applicationContext.getAssets()));
        hVar.a(Uri.class, AssetFileDescriptor.class, new y8.c(5, applicationContext.getAssets()));
        int i7 = 3;
        hVar.a(Uri.class, InputStream.class, new com.bumptech.glide.manager.j(applicationContext, i7));
        hVar.a(Uri.class, InputStream.class, new com.oplus.anim.x(applicationContext, i7));
        hVar.a(Uri.class, InputStream.class, new e3.b(applicationContext, InputStream.class));
        hVar.a(Uri.class, ParcelFileDescriptor.class, new e3.b(applicationContext, ParcelFileDescriptor.class));
        hVar.a(Uri.class, InputStream.class, new n1.d(8, contentResolver));
        hVar.a(Uri.class, ParcelFileDescriptor.class, new n1.c(7, contentResolver));
        hVar.a(Uri.class, AssetFileDescriptor.class, new com.coui.appcompat.progressbar.q(8, contentResolver));
        hVar.a(Uri.class, InputStream.class, new d3.b0(14));
        hVar.a(URL.class, InputStream.class, new r2.b(14));
        hVar.a(Uri.class, File.class, new com.oplus.anim.x(applicationContext, 1));
        hVar.a(d3.i.class, InputStream.class, new r7.b(5));
        hVar.a(byte[].class, ByteBuffer.class, new d3.b0(2));
        hVar.a(byte[].class, InputStream.class, new d3.b0(4));
        hVar.a(Uri.class, Uri.class, b0Var);
        hVar.a(Drawable.class, Drawable.class, b0Var);
        hVar.d("legacy_append", Drawable.class, Drawable.class, new g3.b0(1));
        hVar.i(Bitmap.class, BitmapDrawable.class, new d3.z(resources));
        hVar.i(Bitmap.class, byte[].class, m0Var);
        hVar.i(Drawable.class, byte[].class, new t8.a(bVar2, m0Var, dVar, 14));
        hVar.i(k3.c.class, byte[].class, dVar);
        g3.f0 f0Var2 = new g3.f0(bVar2, new r2.b(16));
        hVar.d("legacy_append", ByteBuffer.class, Bitmap.class, f0Var2);
        hVar.d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new g3.a(resources, f0Var2));
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw okio.a.e(it);
        }
        return hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AnimatorSet c(i6.e eVar, float f2, float f10, float f11) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(eVar, i6.b.f6384a, i6.a.f6382b, new i6.d(f2, f10, f11));
        i6.d revealInfo = eVar.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) eVar, (int) f2, (int) f10, revealInfo.f6388c, f11);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    public static Typeface e(Configuration configuration, Typeface typeface) {
        int i7 = configuration.fontWeightAdjustment;
        if (i7 == Integer.MAX_VALUE || i7 == 0) {
            return null;
        }
        return Typeface.create(typeface, t2.d.f(typeface.getWeight() + configuration.fontWeightAdjustment, 1, TarArchiveEntry.MILLIS_PER_SECOND), typeface.isItalic());
    }

    public static o7.a f(t7.b bVar, com.oplus.anim.a aVar) {
        return new o7.a(s7.q.a(bVar, aVar, 1.0f, s7.f.f9056b, false), 0);
    }

    public static o7.b g(t7.a aVar, com.oplus.anim.a aVar2, boolean z10) {
        return new o7.b(s7.q.a(aVar, aVar2, z10 ? u7.f.c() : 1.0f, s7.f.f9057c, false), 1);
    }

    public static o7.a h(t7.b bVar, com.oplus.anim.a aVar, int i7) {
        kotlinx.coroutines.scheduling.i iVar = new kotlinx.coroutines.scheduling.i();
        iVar.f6807a = i7;
        ArrayList arrayListA = s7.q.a(bVar, aVar, 1.0f, iVar, false);
        for (int i10 = 0; i10 < arrayListA.size(); i10++) {
            v7.a aVar2 = (v7.a) arrayListA.get(i10);
            p7.c cVar = (p7.c) aVar2.f9858b;
            p7.c cVar2 = (p7.c) aVar2.f9859c;
            if (cVar != null && cVar2 != null) {
                float[] fArr = cVar.f8222a;
                int length = fArr.length;
                float[] fArr2 = cVar2.f8222a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f2 = Float.NaN;
                    int i11 = 0;
                    for (int i12 = 0; i12 < length2; i12++) {
                        float f10 = fArr3[i12];
                        if (f10 != f2) {
                            fArr3[i11] = f10;
                            i11++;
                            f2 = fArr3[i12];
                        }
                    }
                    float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i11);
                    aVar2 = new v7.a(cVar.a(fArrCopyOfRange), cVar2.a(fArrCopyOfRange));
                }
            }
            arrayListA.set(i10, aVar2);
        }
        return new o7.a(arrayListA, 1);
    }

    public static o7.a i(t7.b bVar, com.oplus.anim.a aVar) {
        return new o7.a(s7.q.a(bVar, aVar, 1.0f, s7.f.d, false), 2);
    }

    public static void j(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                throw new RuntimeException(okio.a.g(cls.getDeclaredConstructor(null).newInstance(null), "Expected instanceof GlideModule, but found: "));
            } catch (IllegalAccessException e10) {
                p(cls, e10);
                throw null;
            } catch (InstantiationException e11) {
                p(cls, e11);
                throw null;
            } catch (NoSuchMethodException e12) {
                p(cls, e12);
                throw null;
            } catch (InvocationTargetException e13) {
                p(cls, e13);
                throw null;
            }
        } catch (ClassNotFoundException e14) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e14);
        }
    }

    public static o7.a k(t7.b bVar, com.oplus.anim.a aVar) {
        return new o7.a(s7.q.a(bVar, aVar, u7.f.c(), s7.f.f9059f, true), 3);
    }

    public static void l(ViewGroup viewGroup, int i7) {
        String strValueOf = "com.oplus.inner.view.ViewWrapper";
        try {
            Class.forName("com.oplus.inner.view.ViewWrapper");
        } catch (Exception e10) {
            Log.d("ViewNative", e10.toString());
            w5.a.a().getClass();
            char[] cArr = new char[32];
            for (int i10 = 0; i10 < 32; i10++) {
                cArr[i10] = w5.a.f10037b[w5.a.f10038c[i10]];
            }
            strValueOf = String.valueOf(cArr);
        }
        try {
            Class.forName(strValueOf).getDeclaredMethod("setScrollXForColor", View.class, Integer.TYPE).invoke(null, viewGroup, Integer.valueOf(i7));
        } catch (Exception e11) {
            Log.d("ViewNative", e11.toString());
        }
    }

    public static void m(ViewGroup viewGroup, int i7) {
        String strValueOf = "com.oplus.inner.view.ViewWrapper";
        try {
            Class.forName("com.oplus.inner.view.ViewWrapper");
        } catch (Exception e10) {
            Log.d("ViewNative", e10.toString());
            w5.a.a().getClass();
            char[] cArr = new char[32];
            for (int i10 = 0; i10 < 32; i10++) {
                cArr[i10] = w5.a.f10037b[w5.a.f10038c[i10]];
            }
            strValueOf = String.valueOf(cArr);
        }
        try {
            Class.forName(strValueOf).getDeclaredMethod("setScrollYForColor", View.class, Integer.TYPE).invoke(null, viewGroup, Integer.valueOf(i7));
        } catch (Exception e11) {
            Log.d("ViewNative", e11.toString());
        }
    }

    public static void o(ja.p pVar, ta.a aVar, ta.a aVar2) {
        try {
            kotlinx.coroutines.internal.a.b(x1.j.i(x1.j.c(aVar, aVar2, pVar)), w9.k.f10214a);
        } catch (Throwable th) {
            aVar2.resumeWith(ra.i.a(th));
            throw th;
        }
    }

    public static void p(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, reflectiveOperationException);
    }

    public abstract float d(Object obj);

    public abstract void n(Object obj, float f2);
}
