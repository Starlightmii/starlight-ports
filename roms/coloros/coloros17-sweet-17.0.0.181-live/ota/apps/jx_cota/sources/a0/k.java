package a0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import androidx.appcompat.app.t;
import com.coui.appcompat.progressbar.q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import l.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r2.b f16a = new r2.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l.f f17b = new l.f(16);

    public static Typeface a(Context context, f0.h[] hVarArr, int i7) {
        f16a.getClass();
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (f0.h hVar : hVarArr) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(hVar.f5653a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                        }
                    } else {
                        try {
                            Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(hVar.f5655c).setSlant(hVar.d ? 1 : 0).setTtcIndex(hVar.f5654b).build();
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
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(r2.b.o(fontFamilyBuild, i7).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface b(Context context, z.d dVar, Resources resources, int i7, String str, int i10, int i11, z.a aVar, boolean z10) {
        Typeface typefaceCreate;
        int i12 = 11;
        int i13 = 20;
        int i14 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Typeface typefaceBuild = null;
        int i15 = -3;
        if (dVar instanceof z.g) {
            z.g gVar = (z.g) dVar;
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
                    new Handler(Looper.getMainLooper()).post(new t(i13, aVar, typefaceCreate));
                }
                return typefaceCreate;
            }
            Object[] objArr5 = !z10 ? aVar != null : gVar.f10861c != 0;
            int i16 = z10 ? gVar.f10860b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            q qVar = new q(i14, (boolean) (objArr4 == true ? 1 : 0));
            qVar.f3684b = aVar;
            f0.c cVar = gVar.f10859a;
            x1.i iVar = new x1.i(4, qVar, handler);
            if (objArr5 == true) {
                l.f fVar = f0.g.f5650a;
                String str3 = ((String) cVar.f5640e) + "-" + i11;
                Typeface typeface = (Typeface) f0.g.f5650a.a(str3);
                if (typeface != null) {
                    handler.post(new a8.k(qVar, typeface, i12, objArr3 == true ? 1 : 0));
                    typefaceBuild = typeface;
                } else if (i16 == -1) {
                    f0.f fVarA = f0.g.a(str3, context, cVar, i11);
                    iVar.j(fVarA);
                    typefaceBuild = fVarA.f5648a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    f0.f fVar2 = (f0.f) f0.g.f5651b.submit(new f0.d(str3, context, cVar, i11, 0)).get(i16, TimeUnit.MILLISECONDS);
                                    iVar.j(fVar2);
                                    typefaceBuild = fVar2.f5648a;
                                } catch (TimeoutException unused) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e10) {
                                throw e10;
                            }
                        } catch (ExecutionException e11) {
                            throw new RuntimeException(e11);
                        }
                    } catch (InterruptedException unused2) {
                        ((Handler) iVar.f10277c).post(new a8.c(i15, 7, (q) iVar.f10276b));
                    }
                }
            } else {
                l.f fVar3 = f0.g.f5650a;
                String str4 = ((String) cVar.f5640e) + "-" + i11;
                Typeface typeface2 = (Typeface) f0.g.f5650a.a(str4);
                if (typeface2 != null) {
                    handler.post(new a8.k(qVar, typeface2, i12, objArr2 == true ? 1 : 0));
                    typefaceBuild = typeface2;
                } else {
                    f0.e eVar = new f0.e(objArr == true ? 1 : 0, iVar);
                    synchronized (f0.g.f5652c) {
                        try {
                            l lVar = f0.g.d;
                            ArrayList arrayList = (ArrayList) lVar.getOrDefault(str4, null);
                            if (arrayList != null) {
                                arrayList.add(eVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(eVar);
                                lVar.put(str4, arrayList2);
                                f0.d dVar2 = new f0.d(str4, context, cVar, i11, 1);
                                ThreadPoolExecutor threadPoolExecutor = f0.g.f5651b;
                                f0.e eVar2 = new f0.e(i14, str4);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                bb.a aVar2 = new bb.a();
                                aVar2.f2651b = dVar2;
                                aVar2.f2652c = eVar2;
                                aVar2.d = handler2;
                                threadPoolExecutor.execute(aVar2);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } else {
            z.e eVar3 = (z.e) dVar;
            f16a.getClass();
            try {
                FontFamily.Builder builder = null;
                for (z.f fVar4 : eVar3.f10854a) {
                    try {
                        Font fontBuild = new Font.Builder(resources, fVar4.f10858e).setWeight(fVar4.f10855a).setSlant(fVar4.f10856b ? 1 : 0).setTtcIndex(fVar4.d).setFontVariationSettings(fVar4.f10857c).build();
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
                    typefaceBuild = new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(r2.b.o(fontFamilyBuild, i11).getStyle()).build();
                }
            } catch (Exception unused4) {
            }
            if (aVar != null) {
                if (typefaceBuild != null) {
                    new Handler(Looper.getMainLooper()).post(new t(i13, aVar, typefaceBuild));
                } else {
                    aVar.a(-3);
                }
            }
        }
        if (typefaceBuild != null) {
            f17b.b(d(resources, i7, str, i10, i11), typefaceBuild);
        }
        return typefaceBuild;
    }

    public static Typeface c(Resources resources, int i7, String str, int i10, int i11) {
        Typeface typefaceBuild;
        f16a.getClass();
        try {
            Font fontBuild = new Font.Builder(resources, i7).build();
            typefaceBuild = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            typefaceBuild = null;
        }
        if (typefaceBuild != null) {
            f17b.b(d(resources, i7, str, i10, i11), typefaceBuild);
        }
        return typefaceBuild;
    }

    public static String d(Resources resources, int i7, String str, int i10, int i11) {
        return resources.getResourcePackageName(i7) + '-' + str + '-' + i10 + '-' + i7 + '-' + i11;
    }
}
