package com.oplus.anim;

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
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f5229a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f5230b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f5231c = {80, TarConstants.LF_GNUTYPE_LONGLINK, 3, 4};

    public static m a(final String str, Callable callable) {
        a aVar = str == null ? null : (a) n7.c.f7327b.f7328a.a(str);
        if (aVar != null) {
            return new m(new r(0, aVar), false);
        }
        HashMap map = f5229a;
        if (str != null && map.containsKey(str)) {
            return (m) map.get(str);
        }
        m mVar = new m(callable, false);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final int i7 = 0;
            mVar.b(new j() { // from class: com.oplus.anim.s
                @Override // com.oplus.anim.j
                public final void a(Object obj) {
                    switch (i7) {
                        case 0:
                            HashMap map2 = t.f5229a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                t.h();
                            }
                            break;
                        default:
                            HashMap map3 = t.f5229a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                t.h();
                            }
                            break;
                    }
                }
            });
            final int i10 = 1;
            mVar.a(new j() { // from class: com.oplus.anim.s
                @Override // com.oplus.anim.j
                public final void a(Object obj) {
                    switch (i10) {
                        case 0:
                            HashMap map2 = t.f5229a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                t.h();
                            }
                            break;
                        default:
                            HashMap map3 = t.f5229a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                t.h();
                            }
                            break;
                    }
                }
            });
            if (!atomicBoolean.get()) {
                map.put(str, mVar);
                if (map.size() == 1) {
                    h();
                }
            }
        }
        return mVar;
    }

    public static l b(Context context, String str, String str2) {
        try {
            if (!u7.f.f(str, ".zip") && !u7.f.f(str, ".lottie")) {
                return c(context.getAssets().open(str), str2);
            }
            return f(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e10) {
            return new l((Throwable) e10);
        }
    }

    public static l c(InputStream inputStream, String str) {
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(inputStream));
            String[] strArr = t7.a.f9409e;
            return d(new t7.b(bufferedSourceBuffer), str, true);
        } finally {
            u7.f.b(inputStream);
        }
    }

    public static l d(t7.b bVar, String str, boolean z10) {
        try {
            a aVarA = s7.j.a(bVar);
            if (str != null) {
                n7.c.f7327b.f7328a.b(str, aVarA);
            }
            return new l(aVarA);
        } catch (Exception e10) {
            return new l((Throwable) e10);
        } finally {
            if (z10) {
                u7.f.b(bVar);
            }
        }
    }

    public static l e(int i7, Context context, String str) {
        Boolean bool;
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i7)));
            try {
                try {
                    BufferedSource bufferedSourcePeek = bufferedSourceBuffer.peek();
                    byte[] bArr = f5231c;
                    int length = bArr.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            bufferedSourcePeek.close();
                            bool = Boolean.TRUE;
                            break;
                        }
                        if (bufferedSourcePeek.readByte() != bArr[i10]) {
                            bool = Boolean.FALSE;
                            break;
                        }
                        i10++;
                    }
                } catch (Exception unused) {
                    u7.c.f9680a.getClass();
                    bool = Boolean.FALSE;
                }
            } catch (NoSuchMethodError unused2) {
                bool = Boolean.FALSE;
            }
            return bool.booleanValue() ? f(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str) : c(bufferedSourceBuffer.inputStream(), str);
        } catch (Resources.NotFoundException e10) {
            return new l((Throwable) e10);
        }
    }

    public static l f(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return g(context, zipInputStream, str);
        } finally {
            u7.f.b(zipInputStream);
        }
    }

    public static l g(Context context, ZipInputStream zipInputStream, String str) {
        u uVar;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            a aVar = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(zipInputStream));
                    String[] strArr = t7.a.f9409e;
                    aVar = (a) d(new t7.b(bufferedSourceBuffer), null, false).f5209a;
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else if (name.contains(".ttf") || name.contains(".otf")) {
                    String[] strArrSplit2 = name.split("/");
                    String str2 = strArrSplit2[strArrSplit2.length - 1];
                    String str3 = str2.split("\\.")[0];
                    File file = new File(context.getCacheDir(), str2);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i7 = zipInputStream.read(bArr);
                                if (i7 == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i7);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                            if (!file.delete()) {
                                u7.c.b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                            }
                            map2.put(str3, typefaceCreateFromFile);
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        u7.c.c("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th3);
                    }
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (aVar == null) {
                return new l((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                String str4 = (String) entry.getKey();
                Iterator it = aVar.d.values().iterator();
                do {
                    if (!it.hasNext()) {
                        uVar = null;
                        break;
                    }
                    uVar = (u) it.next();
                } while (!uVar.f5234c.equals(str4));
                if (uVar != null) {
                    Bitmap bitmap = (Bitmap) entry.getValue();
                    na.b bVar = u7.f.f9683a;
                    int width = bitmap.getWidth();
                    int i10 = uVar.f5232a;
                    int i11 = uVar.f5233b;
                    if (width != i10 || bitmap.getHeight() != i11) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, true);
                        bitmap.recycle();
                        bitmap = bitmapCreateScaledBitmap;
                    }
                    uVar.d = bitmap;
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z10 = false;
                for (n7.d dVar : aVar.f5135e.values()) {
                    if (dVar.f7329a.equals(entry2.getKey())) {
                        dVar.d = (Typeface) entry2.getValue();
                        z10 = true;
                    }
                }
                if (!z10) {
                    u7.c.b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                }
            }
            if (map.isEmpty()) {
                Iterator it2 = aVar.d.entrySet().iterator();
                while (it2.hasNext()) {
                    u uVar2 = (u) ((Map.Entry) it2.next()).getValue();
                    if (uVar2 == null) {
                        return null;
                    }
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    String str5 = uVar2.f5234c;
                    if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                            uVar2.d = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        } catch (IllegalArgumentException e10) {
                            u7.c.c("data URL did not have correct base64 format.", e10);
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry entry3 : aVar.d.entrySet()) {
                if (((u) entry3.getValue()).d == null) {
                    return new l((Throwable) new IllegalStateException("There is no image for ".concat(((u) entry3.getValue()).f5234c)));
                }
            }
            if (str != null) {
                n7.c.f7327b.f7328a.b(str, aVar);
            }
            return new l(aVar);
        } catch (IOException e11) {
            return new l((Throwable) e11);
        }
    }

    public static void h() {
        ArrayList arrayList = new ArrayList(f5230b);
        if (arrayList.size() > 0) {
            throw a0.c.i(arrayList, 0);
        }
    }

    public static String i(Context context, int i7) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append((context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
        sb.append(i7);
        return sb.toString();
    }
}
