package u;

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
import k.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final te.a f13213a = new te.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final io.protostuff.b f13214b = new io.protostuff.b(16);

    public static Typeface a(Context context, y.h[] hVarArr, int i9) {
        f13213a.getClass();
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (y.h hVar : hVarArr) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(hVar.f13632a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                        }
                    } else {
                        try {
                            Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(hVar.c).setSlant(hVar.d ? 1 : 0).setTtcIndex(hVar.f13633b).build();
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
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(te.a.o(fontFamilyBuild, i9).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface b(Context context, t.d dVar, Resources resources, int i9, String str, int i10, int i11, t.a aVar, boolean z10) {
        Typeface typefaceCreate;
        Typeface typeface;
        int i12 = 10;
        int i13 = 2;
        int i14 = 9;
        int i15 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Typeface typefaceBuild = null;
        int i16 = -3;
        if (dVar instanceof t.g) {
            t.g gVar = (t.g) dVar;
            String str2 = gVar.d;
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
                if (aVar != null) {
                    new Handler(Looper.getMainLooper()).post(new p000if.c(i14, aVar, typefaceCreate));
                }
                return typefaceCreate;
            }
            Object[] objArr5 = !z10 ? aVar != null : gVar.c != 0;
            int i17 = z10 ? gVar.f13102b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            sc.c cVar = new sc.c();
            cVar.f13066a = aVar;
            com.oplus.ota.enterprise.download.b bVar = gVar.f13101a;
            aa.g gVar2 = new aa.g(cVar, 18, handler, objArr4 == true ? 1 : 0);
            if (objArr5 == true) {
                io.protostuff.b bVar2 = y.g.f13630a;
                String str3 = ((String) bVar.f8020f) + "-" + i11;
                typeface = (Typeface) y.g.f13630a.b(str3);
                if (typeface != null) {
                    handler.post(new ta.a(cVar, i13, typeface, objArr3 == true ? 1 : 0));
                    typefaceBuild = typeface;
                } else if (i17 == -1) {
                    y.f fVarA = y.g.a(str3, context, bVar, i11);
                    gVar2.q(fVarA);
                    typefaceBuild = fVarA.f13628a;
                } else {
                    try {
                        try {
                            try {
                                y.f fVar = (y.f) y.g.f13631b.submit(new y.d(str3, context, bVar, i11, 0)).get(i17, TimeUnit.MILLISECONDS);
                                gVar2.q(fVar);
                                typefaceBuild = fVar.f13628a;
                            } catch (InterruptedException e3) {
                                throw e3;
                            }
                        } catch (ExecutionException e10) {
                            throw new RuntimeException(e10);
                        } catch (TimeoutException unused) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused2) {
                        ((Handler) gVar2.c).post(new androidx.emoji2.text.h((sc.c) gVar2.f195b, i16, i12));
                    }
                }
            } else {
                io.protostuff.b bVar3 = y.g.f13630a;
                String str4 = ((String) bVar.f8020f) + "-" + i11;
                typeface = (Typeface) y.g.f13630a.b(str4);
                if (typeface != null) {
                    handler.post(new ta.a(cVar, i13, typeface, objArr2 == true ? 1 : 0));
                    typefaceBuild = typeface;
                } else {
                    y.e eVar = new y.e(gVar2, objArr == true ? 1 : 0);
                    synchronized (y.g.c) {
                        try {
                            j jVar = y.g.d;
                            ArrayList arrayList = (ArrayList) jVar.getOrDefault(str4, null);
                            if (arrayList != null) {
                                arrayList.add(eVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(eVar);
                                jVar.put(str4, arrayList2);
                                y.d dVar2 = new y.d(str4, context, bVar, i11, 1);
                                ThreadPoolExecutor threadPoolExecutor = y.g.f13631b;
                                y.e eVar2 = new y.e(str4, i15);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                ab.f fVar2 = new ab.f(i12);
                                fVar2.f212b = dVar2;
                                fVar2.d = eVar2;
                                fVar2.c = handler2;
                                threadPoolExecutor.execute(fVar2);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } else {
            t.e eVar3 = (t.e) dVar;
            f13213a.getClass();
            try {
                FontFamily.Builder builder = null;
                for (t.f fVar3 : eVar3.f13097a) {
                    try {
                        try {
                            try {
                                Font fontBuild = new Font.Builder(resources, fVar3.f13100e).setWeight(fVar3.f13098a).setSlant(fVar3.f13099b ? 1 : 0).setTtcIndex(fVar3.d).setFontVariationSettings(fVar3.c).build();
                                if (builder == null) {
                                    builder = new FontFamily.Builder(fontBuild);
                                } else {
                                    builder.addFont(fontBuild);
                                }
                            } catch (IOException unused3) {
                            }
                        } catch (Exception unused4) {
                        }
                    } catch (IOException unused5) {
                    }
                }
                if (builder != null) {
                    FontFamily fontFamilyBuild = builder.build();
                    typefaceBuild = new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(te.a.o(fontFamilyBuild, i11).getStyle()).build();
                }
            } catch (Exception unused6) {
            }
            if (aVar != null) {
                if (typefaceBuild != null) {
                    new Handler(Looper.getMainLooper()).post(new p000if.c(i14, aVar, typefaceBuild));
                } else {
                    aVar.a(-3);
                }
            }
        }
        if (typefaceBuild != null) {
            f13214b.d(d(resources, i9, str, i10, i11), typefaceBuild);
        }
        return typefaceBuild;
    }

    public static Typeface c(Resources resources, int i9, String str, int i10, int i11) {
        Typeface typefaceBuild;
        f13213a.getClass();
        try {
            Font fontBuild = new Font.Builder(resources, i9).build();
            typefaceBuild = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            typefaceBuild = null;
        }
        if (typefaceBuild != null) {
            f13214b.d(d(resources, i9, str, i10, i11), typefaceBuild);
        }
        return typefaceBuild;
    }

    public static String d(Resources resources, int i9, String str, int i10, int i11) {
        return resources.getResourcePackageName(i9) + '-' + str + '-' + i10 + '-' + i9 + '-' + i11;
    }
}
