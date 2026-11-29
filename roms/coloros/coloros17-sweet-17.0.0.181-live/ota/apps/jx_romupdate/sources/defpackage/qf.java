package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.Handler;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class qf {
    public static final rf a;
    public static final r9 b;

    static {
        rf rfVar = new rf();
        new ConcurrentHashMap();
        a = rfVar;
        b = new r9(16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface a(Context context, d7 d7Var, Resources resources, int i, int i2, x2 x2Var) {
        Typeface typefaceBuild = null;
        int i3 = 0;
        int i4 = 1;
        if (d7Var instanceof g7) {
            g7 g7Var = (g7) d7Var;
            Object[] objArr = g7Var.c == 0;
            int i5 = g7Var.b;
            c7 c7Var = g7Var.a;
            r9 r9Var = o7.a;
            String str = c7Var.e + "-" + i2;
            Typeface typeface = (Typeface) o7.a.a(str);
            if (typeface != null) {
                x2Var.c(typeface);
                typefaceBuild = typeface;
            } else if (objArr == true && i5 == -1) {
                n7 n7VarB = o7.b(context, c7Var, i2);
                int i6 = n7VarB.b;
                if (i6 == 0) {
                    x2Var.b(n7VarB.a);
                } else {
                    x2Var.a(i6);
                }
                typefaceBuild = n7VarB.a;
            } else {
                i7 i7Var = new i7();
                i7Var.a = context;
                i7Var.b = c7Var;
                i7Var.c = i2;
                i7Var.d = str;
                VarHandle.storeStoreFence();
                if (objArr == true) {
                    try {
                        typefaceBuild = ((n7) o7.b.b(i7Var, i5)).a;
                    } catch (InterruptedException unused) {
                    }
                } else {
                    j7 j7Var = new j7(i3);
                    j7Var.b = x2Var;
                    VarHandle.storeStoreFence();
                    synchronized (o7.c) {
                        try {
                            yd ydVar = o7.d;
                            ArrayList arrayList = (ArrayList) ydVar.getOrDefault(str, null);
                            if (arrayList != null) {
                                arrayList.add(j7Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(j7Var);
                                ydVar.put(str, arrayList2);
                                qd qdVar = o7.b;
                                j7 j7Var2 = new j7(i4);
                                j7Var2.b = str;
                                VarHandle.storeStoreFence();
                                qdVar.getClass();
                                Handler handler = new Handler();
                                od odVar = new od();
                                odVar.a = i7Var;
                                odVar.b = handler;
                                odVar.c = j7Var2;
                                VarHandle.storeStoreFence();
                                qdVar.a(odVar);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } else {
            a.getClass();
            FontFamily.Builder builder = null;
            for (f7 f7Var : ((e7) d7Var).a) {
                try {
                    Font fontBuild = new Font.Builder(resources, f7Var.e).setWeight(f7Var.a).setSlant(f7Var.b ? 1 : 0).setTtcIndex(f7Var.d).setFontVariationSettings(f7Var.c).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused2) {
                }
            }
            typefaceBuild = builder != null ? new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle((i2 & 1) != 0 ? 700 : 400, (i2 & 2) != 0 ? 1 : 0)).build() : null;
            if (typefaceBuild != null) {
                x2Var.b(typefaceBuild);
            } else {
                x2Var.a(-3);
            }
        }
        if (typefaceBuild != null) {
            b.b(c(resources, i, i2), typefaceBuild);
        }
        return typefaceBuild;
    }

    public static Typeface b(Resources resources, int i, int i2) {
        Typeface typefaceBuild;
        a.getClass();
        try {
            typefaceBuild = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(new Font.Builder(resources, i).build()).build()).setStyle(new FontStyle((i2 & 1) != 0 ? 700 : 400, (i2 & 2) != 0 ? 1 : 0)).build();
        } catch (IOException unused) {
            typefaceBuild = null;
        }
        if (typefaceBuild != null) {
            b.b(c(resources, i, i2), typefaceBuild);
        }
        return typefaceBuild;
    }

    public static String c(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }
}
