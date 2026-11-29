package com.oplus.systemui.plugins.seedling.util;

import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.HardwareBuffer;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.OplusWindowManager;
import android.view.WindowManager;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.systemui.livealert.classic.origin.m;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.Um;
import com.oplus.systemui.plugins.r8.W7;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final h a = new h();
    public static final OplusWindowManager b = new OplusWindowManager();
    public static final W7 c = AbstractC0200g8.a(CoroutineContext.Element.DefaultImpls.plus(new Um(), (kotlinx.coroutines.f) kotlin.a.b(new com.oplus.systemui.plugins.seedling.notification.rule.c(9)).getValue()));
    public static final DisplayMetrics d = new DisplayMetrics();
    public static final int[] e = {VibrateUtils.STRENGTH_MAX_STEP};

    /* JADX WARN: Code duplicated, block: B:104:0x0249  */
    /* JADX WARN: Code duplicated, block: B:108:0x025d  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e2 A[Catch: all -> 0x0226, TryCatch #3 {all -> 0x0226, blocks: (B:82:0x01fe, B:84:0x0206, B:76:0x01dd, B:78:0x01e2), top: B:114:0x01dd }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:84:0x0206 A[Catch: all -> 0x0226, TRY_LEAVE, TryCatch #3 {all -> 0x0226, blocks: (B:82:0x01fe, B:84:0x0206, B:76:0x01dd, B:78:0x01e2), top: B:114:0x01dd }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0229 A[Catch: all -> 0x0223, TRY_LEAVE, TryCatch #1 {all -> 0x0223, blocks: (B:89:0x021f, B:86:0x020c, B:94:0x0229), top: B:113:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0237  */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x021c, code lost:
    
        if (r4 == r7) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(com.oplus.systemui.plugins.seedling.util.h r21, android.content.Context r22, java.lang.String r23, boolean r24, boolean r25, kotlin.coroutines.jvm.internal.ContinuationImpl r26) {
        /*
            Method dump skipped, instruction units count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.seedling.util.h.a(com.oplus.systemui.plugins.seedling.util.h, android.content.Context, java.lang.String, boolean, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static Bitmap b(Bitmap bitmap, int i, int i2) {
        Object objA;
        if (bitmap.getWidth() == 0 || bitmap.getHeight() == 0 || bitmap.isRecycled()) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            boolean zIsRecycled = bitmap.isRecycled();
            StringBuilder sbN = com.heytap.log.a.n("[compress] width=", width, height, ", height=", ", isRecycled = ");
            sbN.append(zIsRecycled);
            o.B("Base", "OplusScreenshotHelper", sbN.toString(), 8);
            return null;
        }
        if (bitmap.getHeight() <= i2 && bitmap.getWidth() <= i) {
            o.B("Base", "OplusScreenshotHelper", AbstractC0517rj.k(com.heytap.log.a.n("[compress] width=", bitmap.getWidth(), bitmap.getHeight(), ", height=", ", dstHeight = "), i2, i2, ", dstHeight="), 8);
            return bitmap;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        float height2 = i2 / bitmap.getHeight();
        float width2 = i / bitmap.getWidth();
        if (height2 < width2) {
            height2 = width2;
        }
        try {
            Bitmap bitmapCopy = bitmap.getConfig() == Bitmap.Config.HARDWARE ? bitmap.copy(Bitmap.Config.RGB_565, false) : bitmap;
            int width3 = (int) (bitmap.getWidth() * height2);
            int i3 = 1;
            if (width3 < 1) {
                width3 = 1;
            }
            int height3 = (int) (bitmap.getHeight() * height2);
            if (height3 >= 1) {
                i3 = height3;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width3, i3, Bitmap.Config.RGB_565);
            new Canvas(bitmapCreateBitmap).drawBitmap(bitmapCopy, (Rect) null, new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight()), (Paint) null);
            objA = bitmapCreateBitmap;
            objA = bitmapCreateBitmap;
            if (!Intrinsics.areEqual(bitmapCopy, bitmap) && bitmapCopy != null) {
                bitmapCopy.recycle();
                objA = bitmapCreateBitmap;
            }
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.heytap.log.a.q(8, "[compressAsBitmap] exception ", thA.getMessage(), "Base", "OplusScreenshotHelper");
        }
        Object obj = bitmap;
        if (!(objA instanceof Result.Failure)) {
            obj = objA;
        }
        Bitmap bitmap2 = (Bitmap) obj;
        o.d("Base", "OplusScreenshotHelper", "[compressAsBitmap] cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms, " + bitmap2, null, 8);
        return bitmap2;
    }

    public static Bitmap c(HardwareBuffer hardwareBuffer, int i) {
        Bitmap bitmapB;
        try {
            Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, (i < 0 || i >= ColorSpace.Named.values().length) ? null : ColorSpace.get(ColorSpace.Named.values()[i]));
            if (bitmapWrapHardwareBuffer == null) {
                bitmapB = null;
            } else {
                bitmapWrapHardwareBuffer.prepareToDraw();
                bitmapB = b(bitmapWrapHardwareBuffer, (int) (bitmapWrapHardwareBuffer.getWidth() * 0.05f), (int) (bitmapWrapHardwareBuffer.getHeight() * 0.05f));
                if (!Intrinsics.areEqual(bitmapB, bitmapWrapHardwareBuffer)) {
                    bitmapWrapHardwareBuffer.recycle();
                }
            }
            AbstractC0324kl.n(hardwareBuffer, null);
            return bitmapB;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC0324kl.n(hardwareBuffer, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006a  */
    public static Serializable d(Context context) {
        Serializable serializableA;
        try {
            Drawable drawable = WallpaperManager.getInstance(context).getDrawable();
            o.d("Base", "OplusScreenshotHelper", "[getDefaultBitmap] wallpaperManager.drawable = " + drawable, null, 8);
            if (drawable != null) {
                Object systemService = context.getSystemService("window");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                DisplayMetrics displayMetrics = d;
                defaultDisplay.getRealMetrics(displayMetrics);
                int i = displayMetrics.widthPixels;
                int i2 = displayMetrics.heightPixels;
                if (drawable instanceof BitmapDrawable) {
                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                    Intrinsics.checkNotNull(bitmap);
                    Bitmap bitmapB = b(bitmap, (int) (i * 0.05f), (int) (i2 * 0.05f));
                    if (bitmapB != null) {
                        serializableA = new Pair(bitmapB, Boxing.boxBoolean(!Intrinsics.areEqual(bitmapB, bitmap)));
                    } else {
                        serializableA = null;
                    }
                } else {
                    int i3 = (int) (i * 0.05f);
                    if (i3 < 1) {
                        i3 = 1;
                    }
                    int i4 = (int) (i2 * 0.05f);
                    if (i4 < 1) {
                        i4 = 1;
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                    drawable.draw(canvas);
                    serializableA = new Pair(bitmapCreateBitmap, Boxing.boxBoolean(true));
                }
            } else {
                serializableA = null;
            }
        } catch (Throwable th) {
            serializableA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(serializableA);
        if (thA != null) {
            com.heytap.log.a.q(8, "[getDefaultBitmap] ", thA.getMessage(), "Base", "OplusScreenshotHelper");
        }
        if (serializableA instanceof Result.Failure) {
            serializableA = null;
        }
        o.d("Base", "OplusScreenshotHelper", "[getDefaultBitmap] return " + ((Pair) serializableA), null, 8);
        return serializableA;
    }

    public static Rect e(Context context, boolean z) {
        o.d("Base", "OplusScreenshotHelper", AbstractC0517rj.j("[capture] isOneHandMode: ", z), null, 8);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.screen_shot_height);
        int i = z ? displayMetrics.heightPixels / 2 : 0;
        if (z) {
            dimensionPixelSize += displayMetrics.heightPixels / 2;
        }
        return new Rect(0, i, displayMetrics.widthPixels, dimensionPixelSize);
    }

    public static void f(Context context, boolean z, i callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("tryTakeScreenshotForSeedling", "from");
        Intrinsics.checkNotNullParameter(callback, "callback");
        o.t("Base", "OplusScreenshotHelper", "[start] from tryTakeScreenshotForSeedling");
        kotlinx.coroutines.a.d(c, null, new OplusScreenshotHelper$start$1(0L, context, "tryTakeScreenshotForSeedling", true, z, callback, null), 3).D(false, true, new m(16));
    }
}
