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

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f7365a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f7366b = new HashSet();
    public static final byte[] c = {80, 75, 3, 4};

    public static n a(final String str, Callable callable) {
        a aVar = str == null ? null : (a) f8.c.f8875b.f8876a.b(str);
        if (aVar != null) {
            return new n(new t(aVar, 1), false);
        }
        HashMap map = f7365a;
        if (str != null && map.containsKey(str)) {
            return (n) map.get(str);
        }
        n nVar = new n(callable, false);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final int i9 = 0;
            nVar.b(new j() { // from class: com.oplus.anim.w
                @Override // com.oplus.anim.j
                public final void onResult(Object obj) {
                    switch (i9) {
                        case 0:
                            HashMap map2 = x.f7365a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                x.h();
                            }
                            break;
                        default:
                            HashMap map3 = x.f7365a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                x.h();
                            }
                            break;
                    }
                }
            });
            final int i10 = 1;
            nVar.a(new j() { // from class: com.oplus.anim.w
                @Override // com.oplus.anim.j
                public final void onResult(Object obj) {
                    switch (i10) {
                        case 0:
                            HashMap map2 = x.f7365a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                x.h();
                            }
                            break;
                        default:
                            HashMap map3 = x.f7365a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                x.h();
                            }
                            break;
                    }
                }
            });
            if (!atomicBoolean.get()) {
                map.put(str, nVar);
                if (map.size() == 1) {
                    h();
                }
            }
        }
        return nVar;
    }

    public static l b(Context context, String str, String str2) {
        try {
            if (!l8.f.f(str, ".zip") && !l8.f.f(str, ".lottie")) {
                return c(context.getAssets().open(str), str2);
            }
            return f(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e3) {
            return new l((Throwable) e3);
        }
    }

    public static l c(InputStream inputStream, String str) {
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(inputStream));
            String[] strArr = com.oplus.anim.parser.moshi.a.f7328e;
            return d(new com.oplus.anim.parser.moshi.b(bufferedSourceBuffer), str, true);
        } finally {
            l8.f.b(inputStream);
        }
    }

    public static l d(com.oplus.anim.parser.moshi.b bVar, String str, boolean z10) {
        try {
            a aVarA = k8.j.a(bVar);
            if (str != null) {
                f8.c.f8875b.f8876a.d(str, aVarA);
            }
            return new l(aVarA);
        } catch (Exception e3) {
            return new l((Throwable) e3);
        } finally {
            if (z10) {
                l8.f.b(bVar);
            }
        }
    }

    public static l e(Context context, int i9, String str) {
        Boolean bool;
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i9)));
            try {
                BufferedSource bufferedSourcePeek = bufferedSourceBuffer.peek();
                byte[] bArr = c;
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
                l8.c.f11407a.getClass();
                bool = Boolean.FALSE;
            } catch (NoSuchMethodError unused2) {
                bool = Boolean.FALSE;
            }
            return bool.booleanValue() ? f(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str) : c(bufferedSourceBuffer.inputStream(), str);
        } catch (Resources.NotFoundException e3) {
            return new l((Throwable) e3);
        }
    }

    public static l f(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return g(context, zipInputStream, str);
        } finally {
            l8.f.b(zipInputStream);
        }
    }

    public static l g(Context context, ZipInputStream zipInputStream, String str) {
        y yVar;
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
                    String[] strArr = com.oplus.anim.parser.moshi.a.f7328e;
                    aVar = (a) d(new com.oplus.anim.parser.moshi.b(bufferedSourceBuffer), null, false).f7305a;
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
                                int i9 = zipInputStream.read(bArr);
                                if (i9 == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i9);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                            if (!file.delete()) {
                                l8.c.b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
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
                        l8.c.c("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th3);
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
                        yVar = null;
                        break;
                    }
                    yVar = (y) it.next();
                } while (!yVar.c.equals(str4));
                if (yVar != null) {
                    Bitmap bitmap = (Bitmap) entry.getValue();
                    a8.b bVar = l8.f.f11410a;
                    int width = bitmap.getWidth();
                    int i10 = yVar.f7367a;
                    int i11 = yVar.f7368b;
                    if (width != i10 || bitmap.getHeight() != i11) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, true);
                        bitmap.recycle();
                        bitmap = bitmapCreateScaledBitmap;
                    }
                    yVar.d = bitmap;
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z10 = false;
                for (f8.d dVar : aVar.f7239e.values()) {
                    if (dVar.f8877a.equals(entry2.getKey())) {
                        dVar.d = (Typeface) entry2.getValue();
                        z10 = true;
                    }
                }
                if (!z10) {
                    l8.c.b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                }
            }
            if (map.isEmpty()) {
                Iterator it2 = aVar.d.entrySet().iterator();
                while (it2.hasNext()) {
                    y yVar2 = (y) ((Map.Entry) it2.next()).getValue();
                    if (yVar2 == null) {
                        return null;
                    }
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    String str5 = yVar2.c;
                    if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                            yVar2.d = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        } catch (IllegalArgumentException e3) {
                            l8.c.c("data URL did not have correct base64 format.", e3);
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry entry3 : aVar.d.entrySet()) {
                if (((y) entry3.getValue()).d == null) {
                    return new l((Throwable) new IllegalStateException("There is no image for ".concat(((y) entry3.getValue()).c)));
                }
            }
            if (str != null) {
                f8.c.f8875b.f8876a.d(str, aVar);
            }
            return new l(aVar);
        } catch (IOException e10) {
            return new l((Throwable) e10);
        }
    }

    public static void h() {
        ArrayList arrayList = new ArrayList(f7366b);
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public static String i(int i9, Context context) {
        StringBuilder sb2 = new StringBuilder("rawRes");
        sb2.append((context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
        sb2.append(i9);
        return sb2.toString();
    }
}
