package com.oplus.systemui.plugins.seedling.common.transition;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.SurfaceControl;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.shared.data.parse.CustomUIParseException;
import com.oplus.systemui.plugins.shared.template.component.model.C0847c;
import com.oplus.systemui.plugins.shared.template.component.model.C0848d;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0849e;
import com.oplus.utrace.lib.ConstValuesKt;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public Object a = com.oplus.systemui.plugins.common.util.o.y("com.android.wm.shell.shared.CounterRotator", null, new Object[0]);

    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:23:0x0042 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:8:0x0010, B:10:0x001d, B:23:0x0042, B:26:0x005b, B:29:0x0075, B:36:0x0085, B:37:0x0093, B:34:0x0081, B:35:0x0084, B:18:0x0033, B:21:0x0038, B:17:0x002f, B:32:0x007f, B:14:0x0025, B:28:0x0065), top: B:50:0x0010, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #1 {all -> 0x0059, blocks: (B:8:0x0010, B:10:0x001d, B:23:0x0042, B:26:0x005b, B:29:0x0075, B:36:0x0085, B:37:0x0093, B:34:0x0081, B:35:0x0084, B:18:0x0033, B:21:0x0038, B:17:0x002f, B:32:0x007f, B:14:0x0025, B:28:0x0065), top: B:50:0x0010, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0085 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:8:0x0010, B:10:0x001d, B:23:0x0042, B:26:0x005b, B:29:0x0075, B:36:0x0085, B:37:0x0093, B:34:0x0081, B:35:0x0084, B:18:0x0033, B:21:0x0038, B:17:0x002f, B:32:0x007f, B:14:0x0025, B:28:0x0065), top: B:50:0x0010, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static InterfaceC0849e b(Context context, com.oplus.systemui.plugins.shared.data.protocol.b bVar) {
        Object objA;
        Object objA2;
        boolean zEquals;
        InputStream inputStreamOpenInputStream;
        String str = bVar.b;
        if (!StringsKt__StringsJVMKt.startsWith(str, "content://", true)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            g(context, uri, str);
            String path = uri.getPath();
            if (path != null) {
                zEquals = true;
                if (!StringsKt__StringsJVMKt.endsWith(path, ".webp", true)) {
                    try {
                        objA2 = context.getContentResolver().getType(uri);
                    } catch (Throwable th) {
                        objA2 = kotlin.b.a(th);
                    }
                    if (objA2 instanceof Result.Failure) {
                        objA2 = null;
                    }
                    zEquals = StringsKt__StringsJVMKt.equals((String) objA2, "image/webp", true);
                    if (zEquals) {
                        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(context.getContentResolver(), uri));
                        Intrinsics.checkNotNullExpressionValue(drawableDecodeDrawable, "decodeDrawable(...)");
                        objA = new C0848d(str, drawableDecodeDrawable);
                    } else {
                        inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            int i = CustomUIParseException.b;
                            throw com.heytap.log.core.bean.b.D("fetchContentUri", "animation content", "cannot read content from URI: ".concat(str));
                        }
                        byte[] bArrG = AbstractC0324kl.G(inputStreamOpenInputStream);
                        Charset UTF_8 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                        String str2 = new String(bArrG, UTF_8);
                        inputStreamOpenInputStream.close();
                        objA = new C0847c(str, str2);
                    }
                } else if (zEquals) {
                    Drawable drawableDecodeDrawable2 = ImageDecoder.decodeDrawable(ImageDecoder.createSource(context.getContentResolver(), uri));
                    Intrinsics.checkNotNullExpressionValue(drawableDecodeDrawable2, "decodeDrawable(...)");
                    objA = new C0848d(str, drawableDecodeDrawable2);
                } else {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream == null) {
                        int i2 = CustomUIParseException.b;
                        throw com.heytap.log.core.bean.b.D("fetchContentUri", "animation content", "cannot read content from URI: ".concat(str));
                    }
                    try {
                        byte[] bArrG2 = AbstractC0324kl.G(inputStreamOpenInputStream);
                        Charset UTF_9 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_9, "UTF_8");
                        String str3 = new String(bArrG2, UTF_9);
                        inputStreamOpenInputStream.close();
                        objA = new C0847c(str, str3);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            AbstractC0423o8.g(inputStreamOpenInputStream, th2);
                            throw th3;
                        }
                    }
                }
            } else {
                objA2 = context.getContentResolver().getType(uri);
                if (objA2 instanceof Result.Failure) {
                    objA2 = null;
                }
                zEquals = StringsKt__StringsJVMKt.equals((String) objA2, "image/webp", true);
                if (zEquals) {
                    Drawable drawableDecodeDrawable3 = ImageDecoder.decodeDrawable(ImageDecoder.createSource(context.getContentResolver(), uri));
                    Intrinsics.checkNotNullExpressionValue(drawableDecodeDrawable3, "decodeDrawable(...)");
                    objA = new C0848d(str, drawableDecodeDrawable3);
                } else {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream == null) {
                        int i3 = CustomUIParseException.b;
                        throw com.heytap.log.core.bean.b.D("fetchContentUri", "animation content", "cannot read content from URI: ".concat(str));
                    }
                    byte[] bArrG3 = AbstractC0324kl.G(inputStreamOpenInputStream);
                    Charset UTF_10 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(UTF_10, "UTF_8");
                    String str4 = new String(bArrG3, UTF_10);
                    inputStreamOpenInputStream.close();
                    objA = new C0847c(str, str4);
                }
            }
        } catch (Throwable th4) {
            objA = kotlin.b.a(th4);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.oplus.systemui.plugins.common.util.o.B("Template", "ResourceParser", com.heytap.log.a.h("fetchContentUri failed, uri=", str, ", error=", thA.getMessage()), 8);
        }
        return (InterfaceC0849e) (objA instanceof Result.Failure ? null : objA);
    }

    public static String c(Context context, com.oplus.systemui.plugins.shared.data.protocol.b bVar) {
        String str = bVar.c;
        if (str == null) {
            return null;
        }
        String str2 = bVar.b;
        try {
            Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(str);
            Intrinsics.checkNotNullExpressionValue(resourcesForApplication, "getResourcesForApplication(...)");
            int identifier = resourcesForApplication.getIdentifier(str2, "raw", str);
            if (identifier == 0) {
                return null;
            }
            InputStream inputStreamOpenRawResource = resourcesForApplication.openRawResource(identifier);
            try {
                Intrinsics.checkNotNull(inputStreamOpenRawResource);
                byte[] bArrG = AbstractC0324kl.G(inputStreamOpenRawResource);
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                String str3 = new String(bArrG, UTF_8);
                inputStreamOpenRawResource.close();
                return str3;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0423o8.g(inputStreamOpenRawResource, th);
                    throw th2;
                }
            }
        } catch (Resources.NotFoundException | IOException unused) {
            return null;
        }
    }

    public static int f(String str) {
        String strTrimStart = StringsKt.trimStart(str, '#');
        int length = strTrimStart.length();
        if (length == 3) {
            ArrayList arrayList = new ArrayList(strTrimStart.length());
            for (int i = 0; i < strTrimStart.length(); i++) {
                arrayList.add(String.valueOf(strTrimStart.charAt(i)));
            }
            return Color.parseColor("#" + L6.g0(arrayList, "", null, null, new com.oplus.systemui.livealert.classic.origin.m(17), 30));
        }
        if (length == 6) {
            return Color.parseColor("#".concat(strTrimStart));
        }
        if (length != 8) {
            throw new IllegalArgumentException(com.heytap.log.a.C("不支持的颜色格式：", str, "，仅支持 3/6/8 位十六进制字符串"));
        }
        String strSubstring = strTrimStart.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int i2 = Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
        String strSubstring2 = strTrimStart.substring(2, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        int i3 = Integer.parseInt(strSubstring2, CharsKt.checkRadix(16));
        String strSubstring3 = strTrimStart.substring(4, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        int i4 = Integer.parseInt(strSubstring3, CharsKt.checkRadix(16));
        String strSubstring4 = strTrimStart.substring(6, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        return Color.argb(i2, i3, i4, Integer.parseInt(strSubstring4, CharsKt.checkRadix(16)));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:38:0x005b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:56:0x0089  */
    /* JADX WARN: Code duplicated, block: B:61:0x0094  */
    /* JADX WARN: Code duplicated, block: B:64:0x0099  */
    /* JADX WARN: Code duplicated, block: B:68:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x00a5, please report this as an issue */
    public static void g(Context context, Uri uri, String str) {
        Uri uri2;
        Object objA;
        Long l;
        Object objA2;
        Long l2;
        long jLongValue;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        long length;
        int columnIndex;
        try {
            uri2 = uri;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri2, new String[]{"_size"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_size")) >= 0 && !cursorQuery.isNull(columnIndex)) {
                            long j = cursorQuery.getLong(columnIndex);
                            objA = Long.valueOf(j);
                            if (j < 0) {
                                objA = null;
                            }
                        } else {
                            objA = null;
                        }
                        cursorQuery.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC0423o8.g(cursorQuery, th);
                            throw th2;
                        }
                    }
                } else {
                    objA = null;
                }
            } catch (Throwable th3) {
                th = th3;
                objA = kotlin.b.a(th);
                if (objA instanceof Result.Failure) {
                    objA = null;
                }
                l = (Long) objA;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    try {
                        assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri2, "r");
                        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                            try {
                                length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                                objA2 = Long.valueOf(length);
                                if (length < 0) {
                                    objA2 = null;
                                }
                                assetFileDescriptorOpenAssetFileDescriptor.close();
                            } catch (Throwable th4) {
                                try {
                                    throw th4;
                                } catch (Throwable th5) {
                                    AbstractC0423o8.g(assetFileDescriptorOpenAssetFileDescriptor, th4);
                                    throw th5;
                                }
                            }
                        } else {
                            objA2 = null;
                        }
                    } catch (Throwable th6) {
                        objA2 = kotlin.b.a(th6);
                    }
                    l2 = (Long) (objA2 instanceof Result.Failure ? null : objA2);
                    if (l2 != null) {
                        return;
                    } else {
                        jLongValue = l2.longValue();
                    }
                }
                if (jLongValue <= ConstValuesKt.MB) {
                    return;
                }
                int i = CustomUIParseException.b;
                throw com.heytap.log.core.bean.b.E("validateContentUriSize", "URI animation exceeds size limit", "uri=" + str + ", size=" + jLongValue + ", max=1048576");
            }
        } catch (Throwable th7) {
            th = th7;
            uri2 = uri;
        }
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        l = (Long) objA;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri2, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                objA2 = Long.valueOf(length);
                if (length < 0) {
                    objA2 = null;
                }
                assetFileDescriptorOpenAssetFileDescriptor.close();
            } else {
                objA2 = null;
            }
            l2 = (Long) (objA2 instanceof Result.Failure ? null : objA2);
            if (l2 != null) {
                return;
            } else {
                jLongValue = l2.longValue();
            }
        }
        if (jLongValue <= ConstValuesKt.MB) {
            return;
        }
        int i2 = CustomUIParseException.b;
        throw com.heytap.log.core.bean.b.E("validateContentUriSize", "URI animation exceeds size limit", "uri=" + str + ", size=" + jLongValue + ", max=1048576");
    }

    public void a(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        com.oplus.systemui.plugins.common.util.o.x(this.a, "addChild", new Class[]{SurfaceControl.Transaction.class, SurfaceControl.class}, transaction, surfaceControl);
    }

    public SurfaceControl d() {
        return (SurfaceControl) com.oplus.systemui.plugins.common.util.o.x(this.a, "getSurface", null, new Object[0]);
    }

    public void e(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int i, float f, float f2) {
        Class cls = Integer.TYPE;
        Class cls2 = Float.TYPE;
        Object[] objArr = {transaction, surfaceControl, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)};
        com.oplus.systemui.plugins.common.util.o.x(this.a, "setup", new Class[]{SurfaceControl.Transaction.class, SurfaceControl.class, cls, cls2, cls2}, objArr);
    }
}
