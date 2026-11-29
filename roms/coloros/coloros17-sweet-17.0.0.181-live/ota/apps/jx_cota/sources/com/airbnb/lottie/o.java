package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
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
import okio.BufferedSource;
import okio.Okio;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f2839a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f2840b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f2841c = {80, TarConstants.LF_GNUTYPE_LONGLINK, 3, 4};
    public static final byte[] d = {31, -117, 8};

    public static d0 a(final String str, Callable callable, androidx.activity.b bVar) {
        j jVarA = str == null ? null : j1.g.f6435b.a(str);
        d0 d0Var = jVarA != null ? new d0(jVarA) : null;
        HashMap map = f2839a;
        if (str != null && map.containsKey(str)) {
            d0Var = (d0) map.get(str);
        }
        if (d0Var != null) {
            if (bVar != null) {
                bVar.run();
            }
            return d0Var;
        }
        d0 d0Var2 = new d0(callable, false);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final int i7 = 0;
            d0Var2.b(new z() { // from class: com.airbnb.lottie.m
                @Override // com.airbnb.lottie.z
                public final void a(Object obj) {
                    switch (i7) {
                        case 0:
                            HashMap map2 = o.f2839a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                o.i();
                            }
                            break;
                        default:
                            HashMap map3 = o.f2839a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                o.i();
                            }
                            break;
                    }
                }
            });
            final int i10 = 1;
            d0Var2.a(new z() { // from class: com.airbnb.lottie.m
                @Override // com.airbnb.lottie.z
                public final void a(Object obj) {
                    switch (i10) {
                        case 0:
                            HashMap map2 = o.f2839a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                o.i();
                            }
                            break;
                        default:
                            HashMap map3 = o.f2839a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                o.i();
                            }
                            break;
                    }
                }
            });
            if (!atomicBoolean.get()) {
                map.put(str, d0Var2);
                if (map.size() == 1) {
                    i();
                }
            }
        }
        return d0Var2;
    }

    public static b0 b(Context context, String str, String str2) {
        j jVarA = str2 == null ? null : j1.g.f6435b.a(str2);
        if (jVarA != null) {
            return new b0(jVarA);
        }
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getAssets().open(str)));
            if (h(bufferedSourceBuffer, f2841c).booleanValue()) {
                return f(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str2);
            }
            return h(bufferedSourceBuffer, d).booleanValue() ? c(new GZIPInputStream(bufferedSourceBuffer.inputStream()), str2) : c(bufferedSourceBuffer.inputStream(), str2);
        } catch (IOException e10) {
            return new b0(e10);
        }
    }

    public static b0 c(InputStream inputStream, String str) {
        BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(inputStream));
        String[] strArr = p1.b.f8110e;
        return d(new p1.c(bufferedSourceBuffer), str, true);
    }

    public static b0 d(p1.c cVar, String str, boolean z10) {
        try {
            j jVarA = str == null ? null : j1.g.f6435b.a(str);
            if (jVarA != null) {
                return new b0(jVarA);
            }
            j jVarA2 = o1.r.a(cVar);
            if (str != null) {
                j1.g.f6435b.f6436a.b(str, jVarA2);
            }
            return new b0(jVarA2);
        } catch (Exception e10) {
            return new b0(e10);
        } finally {
            if (z10) {
                q1.g.b(cVar);
            }
        }
    }

    public static b0 e(int i7, Context context, String str) {
        j jVarA = str == null ? null : j1.g.f6435b.a(str);
        if (jVarA != null) {
            return new b0(jVarA);
        }
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i7)));
            if (h(bufferedSourceBuffer, f2841c).booleanValue()) {
                return f(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str);
            }
            if (!h(bufferedSourceBuffer, d).booleanValue()) {
                return c(bufferedSourceBuffer.inputStream(), str);
            }
            try {
                return c(new GZIPInputStream(bufferedSourceBuffer.inputStream()), str);
            } catch (IOException e10) {
                return new b0(e10);
            }
        } catch (Resources.NotFoundException e11) {
            return new b0(e11);
        }
    }

    public static b0 f(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return g(context, zipInputStream, str);
        } finally {
            q1.g.b(zipInputStream);
        }
    }

    public static b0 g(Context context, ZipInputStream zipInputStream, String str) {
        j jVarA;
        y yVar;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            jVarA = null;
        } else {
            try {
                jVarA = j1.g.f6435b.a(str);
            } catch (IOException e10) {
                return new b0(e10);
            }
        }
        if (jVarA != null) {
            return new b0(jVarA);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        j jVar = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(zipInputStream));
                String[] strArr = p1.b.f8110e;
                jVar = d(new p1.c(bufferedSourceBuffer), null, false).f2786a;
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
                            int i7 = zipInputStream.read(bArr);
                            if (i7 == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i7);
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
                    q1.b.c("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th3);
                }
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                if (!file.delete()) {
                    q1.b.b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                }
                map2.put(str3, typefaceCreateFromFile);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (jVar == null) {
            return new b0(new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            Iterator it = ((HashMap) jVar.c()).values().iterator();
            do {
                if (!it.hasNext()) {
                    yVar = null;
                    break;
                }
                yVar = (y) it.next();
            } while (!yVar.d.equals(str4));
            if (yVar != null) {
                Bitmap bitmap = (Bitmap) entry.getValue();
                int width = bitmap.getWidth();
                int i10 = yVar.f2885a;
                int i11 = yVar.f2886b;
                if (width != i10 || bitmap.getHeight() != i11) {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, true);
                    bitmap.recycle();
                    bitmap = bitmapCreateScaledBitmap;
                }
                yVar.f2889f = bitmap;
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z10 = false;
            for (j1.c cVar : jVar.f2818f.values()) {
                if (cVar.f6425a.equals(entry2.getKey())) {
                    cVar.d = (Typeface) entry2.getValue();
                    z10 = true;
                }
            }
            if (!z10) {
                q1.b.b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator it2 = ((HashMap) jVar.c()).entrySet().iterator();
            while (it2.hasNext()) {
                y yVar2 = (y) ((Map.Entry) it2.next()).getValue();
                if (yVar2 == null) {
                    return null;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                String str5 = yVar2.d;
                if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                        yVar2.f2889f = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                    } catch (IllegalArgumentException e11) {
                        q1.b.c("data URL did not have correct base64 format.", e11);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            j1.g.f6435b.f6436a.b(str, jVar);
        }
        return new b0(jVar);
    }

    public static Boolean h(BufferedSource bufferedSource, byte[] bArr) {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b10 : bArr) {
                if (bufferedSourcePeek.readByte() != b10) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception unused) {
            q1.b.f8392a.getClass();
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused2) {
            return Boolean.FALSE;
        }
    }

    public static void i() {
        ArrayList arrayList = new ArrayList(f2840b);
        if (arrayList.size() > 0) {
            throw a0.c.i(arrayList, 0);
        }
    }

    public static String j(Context context, int i7) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append((context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
        sb.append(i7);
        return sb.toString();
    }
}
