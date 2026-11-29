package com.oplus.systemui.plugins.r8;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.yc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0706yc extends X2 {
    public final C0123de C;
    public final Rect D;
    public final Rect E;
    public final Bf F;
    public C0719yp G;
    public C0719yp H;

    public C0706yc(com.airbnb.lottie.b bVar, C0150ee c0150ee) {
        Bf bf;
        super(bVar, c0150ee);
        this.C = new C0123de(3, 0);
        this.D = new Rect();
        this.E = new Rect();
        C0346lf c0346lf = bVar.b;
        if (c0346lf == null) {
            bf = null;
        } else {
            bf = (Bf) ((HashMap) c0346lf.c()).get(c0150ee.g);
        }
        this.F = bf;
    }

    @Override // com.oplus.systemui.plugins.r8.X2, com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        Bf bf = this.F;
        if (bf != null) {
            float fC = AbstractC0579tp.c();
            rectF.set(0.0f, 0.0f, bf.a * fC, bf.b * fC);
            this.n.mapRect(rectF);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.X2, com.oplus.systemui.plugins.r8.Vd
    public final void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        super.d(colorFilter, c0667x1);
        if (colorFilter == Ef.F) {
            this.G = new C0719yp(c0667x1, null);
        } else if (colorFilter == Ef.I) {
            this.H = new C0719yp(c0667x1, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0104  */
    @Override // com.oplus.systemui.plugins.r8.X2
    public final void j(Canvas canvas, Matrix matrix, int i) {
        Bitmap bitmap;
        Bitmap bitmapDecodeStream;
        C0719yp c0719yp = this.H;
        com.airbnb.lottie.b bVar = this.o;
        Bf bf = this.F;
        if (c0719yp == null || (bitmap = (Bitmap) c0719yp.e()) == null) {
            String str = this.p.g;
            C0222h2 c0222h2 = bVar.i;
            if (c0222h2 != null) {
                Drawable.Callback callback = bVar.getCallback();
                Context context = (callback != null && (callback instanceof View)) ? ((View) callback).getContext() : null;
                Context context2 = (Context) c0222h2.a;
                if (context2 instanceof Application) {
                    context = context.getApplicationContext();
                }
                if (context != context2) {
                    bVar.i = null;
                }
            }
            if (bVar.i == null) {
                bVar.i = new C0222h2(bVar.getCallback(), bVar.j, bVar.b.c());
            }
            C0222h2 c0222h3 = bVar.i;
            if (c0222h3 != null) {
                String str2 = (String) c0222h3.b;
                Bf bf2 = (Bf) ((Map) c0222h3.c).get(str);
                if (bf2 != null) {
                    Bitmap bitmap2 = bf2.f;
                    if (bitmap2 != null) {
                        bitmap = bitmap2;
                    } else {
                        Context context3 = (Context) c0222h3.a;
                        if (context3 == null) {
                            bitmap = null;
                        } else {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inScaled = true;
                            options.inDensity = 160;
                            String str3 = bf2.d;
                            if (!str3.startsWith("data:") || str3.indexOf("base64,") <= 0) {
                                try {
                                    if (TextUtils.isEmpty(str2)) {
                                        throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                                    }
                                    try {
                                        bitmapDecodeStream = BitmapFactory.decodeStream(context3.getAssets().open(str2 + str3), null, options);
                                        if (bitmapDecodeStream == null) {
                                            AbstractC0068bf.b("Decoded image `" + str + "` is null.");
                                            bitmap = null;
                                        } else {
                                            int i2 = bf2.a;
                                            int i3 = bf2.b;
                                            com.heytap.log.core.a aVar = AbstractC0579tp.a;
                                            if (bitmapDecodeStream.getWidth() != i2 || bitmapDecodeStream.getHeight() != i3) {
                                                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, i2, i3, true);
                                                bitmapDecodeStream.recycle();
                                                bitmapDecodeStream = bitmapCreateScaledBitmap;
                                            }
                                            synchronized (C0222h2.f) {
                                                ((Bf) ((Map) c0222h3.c).get(str)).f = bitmapDecodeStream;
                                            }
                                            bitmap = bitmapDecodeStream;
                                        }
                                    } catch (IllegalArgumentException e) {
                                        AbstractC0068bf.c("Unable to decode image `" + str + "`.", e);
                                    }
                                } catch (IOException e2) {
                                    AbstractC0068bf.c("Unable to open asset.", e2);
                                }
                            } else {
                                try {
                                    byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                                    bitmapDecodeStream = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                    synchronized (C0222h2.f) {
                                        ((Bf) ((Map) c0222h3.c).get(str)).f = bitmapDecodeStream;
                                    }
                                    bitmap = bitmapDecodeStream;
                                } catch (IllegalArgumentException e3) {
                                    AbstractC0068bf.c("data URL did not have correct base64 format.", e3);
                                    bitmap = null;
                                }
                            }
                        }
                    }
                } else {
                    bitmap = null;
                }
            } else {
                bitmap = null;
            }
            if (bitmap == null) {
                bitmap = bf != null ? bf.f : null;
            }
        }
        if (bitmap == null || bitmap.isRecycled() || bf == null) {
            return;
        }
        float fC = AbstractC0579tp.c();
        C0123de c0123de = this.C;
        c0123de.setAlpha(i);
        C0719yp c0719yp2 = this.G;
        if (c0719yp2 != null) {
            c0123de.setColorFilter((ColorFilter) c0719yp2.e());
        }
        canvas.save();
        canvas.concat(matrix);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Rect rect = this.D;
        rect.set(0, 0, width, height);
        boolean z = bVar.o;
        Rect rect2 = this.E;
        if (z) {
            rect2.set(0, 0, (int) (bf.a * fC), (int) (bf.b * fC));
        } else {
            rect2.set(0, 0, (int) (bitmap.getWidth() * fC), (int) (bitmap.getHeight() * fC));
        }
        canvas.drawBitmap(bitmap, rect, rect2, c0123de);
        canvas.restore();
    }
}
