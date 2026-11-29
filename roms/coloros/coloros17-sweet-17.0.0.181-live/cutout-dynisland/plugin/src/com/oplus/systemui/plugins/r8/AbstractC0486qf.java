package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.qf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0486qf {
    public static final HashMap a = new HashMap();
    public static final HashSet b = new HashSet();
    public static final byte[] c = {80, 75, 3, 4};
    public static final byte[] d = {31, -117, 8};

    public static Hf a(final String str, Callable callable, com.oplus.systemui.livealert.seedling.origin.x xVar) {
        C0346lf c0346lfA = str == null ? null : C0374mf.b.a(str);
        Hf hf = c0346lfA != null ? new Hf(c0346lfA) : null;
        HashMap map = a;
        if (str != null && map.containsKey(str)) {
            hf = (Hf) map.get(str);
        }
        if (hf != null) {
            if (xVar != null) {
                xVar.run();
            }
            return hf;
        }
        Hf hf2 = new Hf(callable, false);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final int i = 0;
            hf2.b(new Cf() { // from class: com.oplus.systemui.plugins.r8.of
                @Override // com.oplus.systemui.plugins.r8.Cf
                public final void onResult(Object obj) {
                    switch (i) {
                        case 0:
                            HashMap map2 = AbstractC0486qf.a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                AbstractC0486qf.i();
                            }
                            break;
                        default:
                            HashMap map3 = AbstractC0486qf.a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                AbstractC0486qf.i();
                            }
                            break;
                    }
                }
            });
            final int i2 = 1;
            hf2.a(new Cf() { // from class: com.oplus.systemui.plugins.r8.of
                @Override // com.oplus.systemui.plugins.r8.Cf
                public final void onResult(Object obj) {
                    switch (i2) {
                        case 0:
                            HashMap map2 = AbstractC0486qf.a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                AbstractC0486qf.i();
                            }
                            break;
                        default:
                            HashMap map3 = AbstractC0486qf.a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                AbstractC0486qf.i();
                            }
                            break;
                    }
                }
            });
            if (!atomicBoolean.get()) {
                map.put(str, hf2);
                if (map.size() == 1) {
                    i();
                }
            }
        }
        return hf2;
    }

    public static Ff b(Context context, String str, String str2) {
        C0346lf c0346lfA = str2 == null ? null : C0374mf.b.a(str2);
        if (c0346lfA != null) {
            return new Ff(c0346lfA);
        }
        try {
            C0350lj c0350lj = new C0350lj(AbstractC0432oh.a(context.getAssets().open(str)));
            if (h(c0350lj, c).booleanValue()) {
                return f(context, new ZipInputStream(new C0322kj(c0350lj)), str2);
            }
            return h(c0350lj, d).booleanValue() ? c(new GZIPInputStream(new C0322kj(c0350lj)), str2) : c(new C0322kj(c0350lj), str2);
        } catch (IOException e) {
            return new Ff(e);
        }
    }

    public static Ff c(InputStream inputStream, String str) {
        C0350lj c0350lj = new C0350lj(AbstractC0432oh.a(inputStream));
        String[] strArr = com.airbnb.lottie.parser.moshi.a.f;
        return d(new com.airbnb.lottie.parser.moshi.b(c0350lj), str, true);
    }

    public static Ff d(com.airbnb.lottie.parser.moshi.b bVar, String str, boolean z) {
        try {
            C0346lf c0346lfA = str == null ? null : C0374mf.b.a(str);
            if (c0346lfA != null) {
                return new Ff(c0346lfA);
            }
            C0346lf c0346lfA2 = AbstractC0513rf.a(bVar);
            if (str != null) {
                C0374mf.b.a.b(str, c0346lfA2);
            }
            return new Ff(c0346lfA2);
        } catch (Exception e) {
            return new Ff(e);
        } finally {
            if (z) {
                AbstractC0579tp.b(bVar);
            }
        }
    }

    public static Ff e(Context context, int i, String str) {
        C0346lf c0346lfA = str == null ? null : C0374mf.b.a(str);
        if (c0346lfA != null) {
            return new Ff(c0346lfA);
        }
        try {
            C0350lj c0350lj = new C0350lj(AbstractC0432oh.a(context.getResources().openRawResource(i)));
            if (h(c0350lj, c).booleanValue()) {
                return f(context, new ZipInputStream(new C0322kj(c0350lj)), str);
            }
            if (!h(c0350lj, d).booleanValue()) {
                return c(new C0322kj(c0350lj), str);
            }
            try {
                return c(new GZIPInputStream(new C0322kj(c0350lj)), str);
            } catch (IOException e) {
                return new Ff(e);
            }
        } catch (Resources.NotFoundException e2) {
            return new Ff(e2);
        }
    }

    public static Ff f(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return g(context, zipInputStream, str);
        } finally {
            AbstractC0579tp.b(zipInputStream);
        }
    }

    public static Ff g(Context context, ZipInputStream zipInputStream, String str) {
        C0346lf c0346lfA;
        Bf bf;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            c0346lfA = null;
        } else {
            try {
                c0346lfA = C0374mf.b.a(str);
            } catch (IOException e) {
                return new Ff(e);
            }
        }
        if (c0346lfA != null) {
            return new Ff(c0346lfA);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        C0346lf c0346lf = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                C0350lj c0350lj = new C0350lj(AbstractC0432oh.a(zipInputStream));
                String[] strArr = com.airbnb.lottie.parser.moshi.a.f;
                c0346lf = d(new com.airbnb.lottie.parser.moshi.b(c0350lj), null, false).a;
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                File file = new File(context.getCacheDir(), str2);
                new FileOutputStream(file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i = zipInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i);
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    AbstractC0068bf.c("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th3);
                }
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                if (!file.delete()) {
                    AbstractC0068bf.b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                }
                map2.put(str3, typefaceCreateFromFile);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (c0346lf == null) {
            return new Ff(new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            Iterator it = ((HashMap) c0346lf.c()).values().iterator();
            do {
                if (!it.hasNext()) {
                    bf = null;
                    break;
                }
                bf = (Bf) it.next();
            } while (!bf.d.equals(str4));
            if (bf != null) {
                Bitmap bitmap = (Bitmap) entry.getValue();
                int width = bitmap.getWidth();
                int i2 = bf.a;
                int i3 = bf.b;
                if (width != i2 || bitmap.getHeight() != i3) {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i2, i3, true);
                    bitmap.recycle();
                    bitmap = bitmapCreateScaledBitmap;
                }
                bf.f = bitmap;
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z = false;
            for (Ua ua : c0346lf.f.values()) {
                if (ua.a.equals(entry2.getKey())) {
                    ua.d = (Typeface) entry2.getValue();
                    z = true;
                }
            }
            if (!z) {
                AbstractC0068bf.b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator it2 = ((HashMap) c0346lf.c()).entrySet().iterator();
            while (it2.hasNext()) {
                Bf bf2 = (Bf) ((Map.Entry) it2.next()).getValue();
                if (bf2 == null) {
                    return null;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                String str5 = bf2.d;
                if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                        bf2.f = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                    } catch (IllegalArgumentException e2) {
                        AbstractC0068bf.c("data URL did not have correct base64 format.", e2);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            C0374mf.b.a.b(str, c0346lf);
        }
        return new Ff(c0346lf);
    }

    public static Boolean h(C0350lj c0350lj, byte[] bArr) {
        try {
            C0350lj c0350lj2 = new C0350lj(new C0210gi(c0350lj));
            for (byte b2 : bArr) {
                if (!c0350lj2.i(1L)) {
                    throw new EOFException();
                }
                if (c0350lj2.b.p() != b2) {
                    return Boolean.FALSE;
                }
            }
            c0350lj2.close();
            return Boolean.TRUE;
        } catch (Exception unused) {
            AbstractC0068bf.a.getClass();
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused2) {
            return Boolean.FALSE;
        }
    }

    public static void i() {
        ArrayList arrayList = new ArrayList(b);
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public static String j(Context context, int i) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append((context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }
}
