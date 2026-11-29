package m1;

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
import com.airbnb.lottie.a0;
import com.airbnb.lottie.x;
import com.airbnb.lottie.y;
import h1.r;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {
    public final f1.a C;
    public final Rect D;
    public final Rect E;
    public final y F;
    public r G;
    public r H;

    public d(x xVar, e eVar) {
        y yVar;
        super(xVar, eVar);
        this.C = new f1.a(3, 0);
        this.D = new Rect();
        this.E = new Rect();
        com.airbnb.lottie.j jVar = xVar.f2861a;
        if (jVar == null) {
            yVar = null;
        } else {
            yVar = (y) ((HashMap) jVar.c()).get(eVar.f7124g);
        }
        this.F = yVar;
    }

    @Override // m1.b, g1.f
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        super.a(rectF, matrix, z10);
        y yVar = this.F;
        if (yVar != null) {
            float fC = q1.g.c();
            rectF.set(0.0f, 0.0f, yVar.f2885a * fC, yVar.f2886b * fC);
            this.f7106n.mapRect(rectF);
        }
    }

    @Override // m1.b, j1.f
    public final void g(ColorFilter colorFilter, q8.b bVar) {
        super.g(colorFilter, bVar);
        if (colorFilter == a0.F) {
            this.G = new r(bVar, null);
        } else if (colorFilter == a0.I) {
            this.H = new r(bVar, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00fa  */
    @Override // m1.b
    public final void j(Canvas canvas, Matrix matrix, int i7) {
        Bitmap bitmap;
        Bitmap bitmapDecodeStream;
        r rVar = this.H;
        x xVar = this.f7107o;
        y yVar = this.F;
        if (rVar == null || (bitmap = (Bitmap) rVar.e()) == null) {
            String str = this.f7108p.f7124g;
            i1.a aVar = xVar.f2866g;
            if (aVar != null) {
                Drawable.Callback callback = xVar.getCallback();
                Context context = (callback != null && (callback instanceof View)) ? ((View) callback).getContext() : null;
                Context context2 = aVar.f6347a;
                if (context2 instanceof Application) {
                    context = context.getApplicationContext();
                }
                if (context != context2) {
                    xVar.f2866g = null;
                }
            }
            if (xVar.f2866g == null) {
                xVar.f2866g = new i1.a(xVar.getCallback(), xVar.f2867h, xVar.f2861a.c());
            }
            i1.a aVar2 = xVar.f2866g;
            if (aVar2 != null) {
                String str2 = aVar2.f6348b;
                y yVar2 = (y) aVar2.f6349c.get(str);
                if (yVar2 != null) {
                    Bitmap bitmap2 = yVar2.f2889f;
                    if (bitmap2 != null) {
                        bitmap = bitmap2;
                    } else {
                        Context context3 = aVar2.f6347a;
                        if (context3 == null) {
                            bitmap = null;
                        } else {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inScaled = true;
                            options.inDensity = 160;
                            String str3 = yVar2.d;
                            if (!str3.startsWith("data:") || str3.indexOf("base64,") <= 0) {
                                try {
                                    if (TextUtils.isEmpty(str2)) {
                                        throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                                    }
                                    try {
                                        bitmapDecodeStream = BitmapFactory.decodeStream(context3.getAssets().open(str2 + str3), null, options);
                                        if (bitmapDecodeStream == null) {
                                            q1.b.b("Decoded image `" + str + "` is null.");
                                            bitmap = null;
                                        } else {
                                            int i10 = yVar2.f2885a;
                                            int i11 = yVar2.f2886b;
                                            na.b bVar = q1.g.f8410a;
                                            if (bitmapDecodeStream.getWidth() != i10 || bitmapDecodeStream.getHeight() != i11) {
                                                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, i10, i11, true);
                                                bitmapDecodeStream.recycle();
                                                bitmapDecodeStream = bitmapCreateScaledBitmap;
                                            }
                                            synchronized (i1.a.d) {
                                                ((y) aVar2.f6349c.get(str)).f2889f = bitmapDecodeStream;
                                            }
                                            bitmap = bitmapDecodeStream;
                                        }
                                    } catch (IllegalArgumentException e10) {
                                        q1.b.c("Unable to decode image `" + str + "`.", e10);
                                    }
                                } catch (IOException e11) {
                                    q1.b.c("Unable to open asset.", e11);
                                }
                            } else {
                                try {
                                    byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                                    bitmapDecodeStream = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                    synchronized (i1.a.d) {
                                        ((y) aVar2.f6349c.get(str)).f2889f = bitmapDecodeStream;
                                    }
                                    bitmap = bitmapDecodeStream;
                                } catch (IllegalArgumentException e12) {
                                    q1.b.c("data URL did not have correct base64 format.", e12);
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
                bitmap = yVar != null ? yVar.f2889f : null;
            }
        }
        if (bitmap == null || bitmap.isRecycled() || yVar == null) {
            return;
        }
        float fC = q1.g.c();
        f1.a aVar3 = this.C;
        aVar3.setAlpha(i7);
        r rVar2 = this.G;
        if (rVar2 != null) {
            aVar3.setColorFilter((ColorFilter) rVar2.e());
        }
        canvas.save();
        canvas.concat(matrix);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Rect rect = this.D;
        rect.set(0, 0, width, height);
        boolean z10 = xVar.f2871m;
        Rect rect2 = this.E;
        if (z10) {
            rect2.set(0, 0, (int) (yVar.f2885a * fC), (int) (yVar.f2886b * fC));
        } else {
            rect2.set(0, 0, (int) (bitmap.getWidth() * fC), (int) (bitmap.getHeight() * fC));
        }
        canvas.drawBitmap(bitmap, rect, rect2, aVar3);
        canvas.restore();
    }
}
