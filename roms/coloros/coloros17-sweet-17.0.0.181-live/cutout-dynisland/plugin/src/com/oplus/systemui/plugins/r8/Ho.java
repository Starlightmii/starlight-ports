package com.oplus.systemui.plugins.r8;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Ho {
    public static final C0730z8 a = new C0730z8();
    public static final Kf b = new Kf(16);

    public static Typeface a(Context context, C0342lb[] c0342lbArr, int i) {
        a.getClass();
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (C0342lb c0342lb : c0342lbArr) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(c0342lb.a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                        }
                    } else {
                        try {
                            Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(c0342lb.c).setSlant(c0342lb.d ? 1 : 0).setTtcIndex(c0342lb.b).build();
                            if (builder == null) {
                                builder = new FontFamily.Builder(fontBuild);
                            } else {
                                builder.addFont(fontBuild);
                            }
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(C0730z8.g(fontFamilyBuild, i).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface b(Context context, InterfaceC0231hb interfaceC0231hb, Resources resources, int i, String str, int i2, int i3, Q1 q1) {
        Typeface typefaceCreate;
        Typeface typeface;
        int i4 = 11;
        int i5 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Typeface typefaceBuild = null;
        if (interfaceC0231hb instanceof C0314kb) {
            C0314kb c0314kb = (C0314kb) interfaceC0231hb;
            String str2 = c0314kb.d;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                new Handler(Looper.getMainLooper()).post(new com.oplus.systemui.livealert.classic.source.d(i4, q1, typefaceCreate));
                return typefaceCreate;
            }
            Object[] objArr5 = c0314kb.c == 0;
            int i6 = c0314kb.b;
            Handler handler = new Handler(Looper.getMainLooper());
            Vg vg = new Vg(16, (boolean) (objArr4 == true ? 1 : 0));
            vg.c = q1;
            N6 n6 = c0314kb.a;
            C0667x1 c0667x1 = new C0667x1(6, vg, handler);
            if (objArr5 == true) {
                Kf kf = AbstractC0175fb.a;
                String str3 = ((String) n6.f) + "-" + i3;
                typeface = (Typeface) AbstractC0175fb.a.a(str3);
                if (typeface != null) {
                    handler.post(new RunnableC0192g0(i5, vg, typeface, objArr3 == true ? 1 : 0));
                    typefaceBuild = typeface;
                } else if (i6 == -1) {
                    C0147eb c0147ebA = AbstractC0175fb.a(str3, context, n6, i3);
                    c0667x1.x(c0147ebA);
                    typefaceBuild = c0147ebA.a;
                } else {
                    try {
                        try {
                            C0147eb c0147eb = (C0147eb) AbstractC0175fb.b.submit(new CallableC0092cb(str3, context, n6, i3, 0)).get(i6, TimeUnit.MILLISECONDS);
                            c0667x1.x(c0147eb);
                            typefaceBuild = c0147eb.a;
                        } catch (InterruptedException e) {
                            throw e;
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        } catch (TimeoutException unused) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused2) {
                        ((Handler) c0667x1.d).post(new M2((Vg) c0667x1.c, -3));
                    }
                }
            } else {
                Kf kf2 = AbstractC0175fb.a;
                String str4 = ((String) n6.f) + "-" + i3;
                typeface = (Typeface) AbstractC0175fb.a.a(str4);
                if (typeface != null) {
                    handler.post(new RunnableC0192g0(i5, vg, typeface, objArr2 == true ? 1 : 0));
                    typefaceBuild = typeface;
                } else {
                    C0120db c0120db = new C0120db(objArr == true ? 1 : 0, c0667x1);
                    synchronized (AbstractC0175fb.c) {
                        try {
                            Xl xl = AbstractC0175fb.d;
                            ArrayList arrayList = (ArrayList) xl.get(str4);
                            if (arrayList != null) {
                                arrayList.add(c0120db);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(c0120db);
                                xl.put(str4, arrayList2);
                                CallableC0092cb callableC0092cb = new CallableC0092cb(str4, context, n6, i3, 1);
                                ThreadPoolExecutor threadPoolExecutor = AbstractC0175fb.b;
                                C0120db c0120db2 = new C0120db(i5, str4);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                Dh dh = new Dh();
                                dh.c = callableC0092cb;
                                dh.e = c0120db2;
                                dh.d = handler2;
                                threadPoolExecutor.execute(dh);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } else {
            C0259ib c0259ib = (C0259ib) interfaceC0231hb;
            a.getClass();
            try {
                FontFamily.Builder builder = null;
                for (C0286jb c0286jb : c0259ib.a) {
                    try {
                        Font fontBuild = new Font.Builder(resources, c0286jb.e).setWeight(c0286jb.a).setSlant(c0286jb.b ? 1 : 0).setTtcIndex(c0286jb.d).setFontVariationSettings(c0286jb.c).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (IOException unused3) {
                    }
                }
                if (builder != null) {
                    FontFamily fontFamilyBuild = builder.build();
                    typefaceBuild = new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(C0730z8.g(fontFamilyBuild, i3).getStyle()).build();
                }
            } catch (Exception unused4) {
            }
            if (typefaceBuild != null) {
                new Handler(Looper.getMainLooper()).post(new com.oplus.systemui.livealert.classic.source.d(i4, q1, typefaceBuild));
            } else {
                q1.a();
            }
        }
        if (typefaceBuild != null) {
            b.b(d(resources, i, str, i2, i3), typefaceBuild);
        }
        return typefaceBuild;
    }

    public static Typeface c(Resources resources, int i, String str, int i2, int i3) {
        Typeface typefaceBuild;
        a.getClass();
        try {
            Font fontBuild = new Font.Builder(resources, i).build();
            typefaceBuild = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            typefaceBuild = null;
        }
        if (typefaceBuild != null) {
            b.b(d(resources, i, str, i2, i3), typefaceBuild);
        }
        return typefaceBuild;
    }

    public static String d(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
