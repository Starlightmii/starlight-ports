package i8;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.oplus.anim.y;
import d8.r;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c {
    public final /* synthetic */ int C;
    public final b8.a D;
    public r E;
    public final Parcelable F;
    public final Object G;
    public final Object H;
    public Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(com.oplus.anim.i iVar, g gVar, int i9) {
        super(iVar, gVar);
        this.C = i9;
        switch (i9) {
            case 1:
                super(iVar, gVar);
                this.F = new RectF();
                b8.a aVar = new b8.a();
                this.D = aVar;
                this.G = new float[8];
                this.H = new Path();
                this.I = gVar;
                aVar.setAlpha(0);
                aVar.setStyle(Paint.Style.FILL);
                aVar.setColor(gVar.f9903l);
                break;
            default:
                this.D = new b8.a(3, 0);
                this.F = new Rect();
                this.G = new Rect();
                com.oplus.anim.a aVar2 = iVar.f7265a;
                this.H = aVar2 == null ? null : (y) aVar2.d.get(gVar.f9898g);
                break;
        }
    }

    @Override // i8.c, c8.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        switch (this.C) {
            case 0:
                super.a(rectF, matrix, z10);
                y yVar = (y) this.H;
                if (yVar != null) {
                    float fC = l8.f.c();
                    rectF.set(0.0f, 0.0f, yVar.f7367a * fC, yVar.f7368b * fC);
                    this.f9881n.mapRect(rectF);
                }
                break;
            default:
                super.a(rectF, matrix, z10);
                RectF rectF2 = (RectF) this.F;
                g gVar = (g) this.I;
                rectF2.set(0.0f, 0.0f, gVar.f9901j, gVar.f9902k);
                this.f9881n.mapRect(rectF2);
                rectF.set(rectF2);
                break;
        }
    }

    @Override // i8.c, f8.g
    public final void g(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        switch (this.C) {
            case 0:
                super.g(colorFilter, cVar);
                if (colorFilter == com.oplus.anim.k.F) {
                    this.E = new r(cVar, null);
                } else if (colorFilter == com.oplus.anim.k.I) {
                    this.I = new r(cVar, null);
                }
                break;
            default:
                super.g(colorFilter, cVar);
                if (colorFilter == com.oplus.anim.k.F) {
                    this.E = new r(cVar, null);
                }
                break;
        }
    }

    @Override // i8.c
    public final void k(Canvas canvas, Matrix matrix, int i9) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Object obj = this.H;
        Object obj2 = this.G;
        b8.a aVar = this.D;
        switch (this.C) {
            case 0:
                r rVar = (r) this.I;
                com.oplus.anim.i iVar = this.f9882o;
                y yVar = (y) obj;
                if (rVar == null || (bitmap = (Bitmap) rVar.f()) == null) {
                    String str = this.f9883p.f9898g;
                    e8.a aVar2 = iVar.f7270h;
                    Bitmap bitmap3 = null;
                    if (aVar2 != null) {
                        Drawable.Callback callback = iVar.getCallback();
                        Context context = (callback != null && (callback instanceof View)) ? ((View) callback).getContext() : null;
                        Context context2 = aVar2.f8706a;
                        if ((context != null || context2 != null) && !context2.equals(context)) {
                            iVar.f7270h = null;
                        }
                    }
                    if (iVar.f7270h == null) {
                        iVar.f7270h = new e8.a(iVar.getCallback(), iVar.f7271i, iVar.f7265a.d);
                    }
                    e8.a aVar3 = iVar.f7270h;
                    if (aVar3 != null) {
                        String str2 = aVar3.f8707b;
                        y yVar2 = (y) aVar3.c.get(str);
                        if (yVar2 != null) {
                            Bitmap bitmap4 = yVar2.d;
                            if (bitmap4 != null) {
                                bitmap2 = bitmap4;
                            } else {
                                Context context3 = aVar3.f8706a;
                                if (context3 == null) {
                                    bitmap3 = null;
                                    bitmap2 = null;
                                } else {
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inScaled = true;
                                    options.inDensity = 160;
                                    String str3 = yVar2.c;
                                    if (!str3.startsWith("data:") || str3.indexOf("base64,") <= 0) {
                                        try {
                                            if (TextUtils.isEmpty(str2)) {
                                                l8.c.b("Set non folder.");
                                            } else {
                                                l8.c.b("bitmapForId filename = " + str3 + ";imagesFolder = " + str2);
                                                InputStream inputStreamOpen = context3.getAssets().open(str2 + str3);
                                                bitmap3 = null;
                                                try {
                                                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen, null, options);
                                                    if (bitmapDecodeStream == null) {
                                                        l8.c.b("Decoded image `" + str + "` is null.");
                                                        bitmap2 = bitmap3;
                                                    } else {
                                                        a8.b bVar = l8.f.f11410a;
                                                        int width = bitmapDecodeStream.getWidth();
                                                        int i10 = yVar2.f7367a;
                                                        int i11 = yVar2.f7368b;
                                                        if (width != i10 || bitmapDecodeStream.getHeight() != i11) {
                                                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, i10, i11, true);
                                                            bitmapDecodeStream.recycle();
                                                            bitmapDecodeStream = bitmapCreateScaledBitmap;
                                                        }
                                                        aVar3.a(str, bitmapDecodeStream);
                                                        bitmap2 = bitmapDecodeStream;
                                                    }
                                                } catch (IllegalArgumentException e3) {
                                                    l8.c.c("Unable to decode image `" + str + "`.", e3);
                                                }
                                            }
                                        } catch (IOException e10) {
                                            bitmap3 = null;
                                            l8.c.c("Unable to open asset.", e10);
                                        }
                                    } else {
                                        try {
                                            byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                                            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                            aVar3.a(str, bitmapDecodeByteArray);
                                            bitmap2 = bitmapDecodeByteArray;
                                        } catch (IllegalArgumentException e11) {
                                            l8.c.c("data URL did not have correct base64 format.", e11);
                                            bitmap3 = null;
                                            bitmap2 = null;
                                        }
                                    }
                                    bitmap3 = null;
                                    bitmap2 = null;
                                }
                            }
                            bitmap3 = null;
                        } else {
                            bitmap2 = bitmap3;
                        }
                        bitmap = bitmap2;
                    } else {
                        bitmap = null;
                    }
                    if (bitmap == null) {
                        bitmap = yVar != null ? yVar.d : bitmap3;
                    }
                }
                if (bitmap != null && !bitmap.isRecycled() && yVar != null) {
                    float fC = l8.f.c();
                    aVar.setAlpha(i9);
                    r rVar2 = this.E;
                    if (rVar2 != null) {
                        aVar.setColorFilter((ColorFilter) rVar2.f());
                    }
                    canvas.save();
                    canvas.concat(matrix);
                    int width2 = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = (Rect) this.F;
                    rect.set(0, 0, width2, height);
                    Rect rect2 = (Rect) obj2;
                    if (iVar.f7276t) {
                        rect2.set(0, 0, (int) (yVar.f7367a * fC), (int) (yVar.f7368b * fC));
                    } else {
                        rect2.set(0, 0, (int) (bitmap.getWidth() * fC), (int) (bitmap.getHeight() * fC));
                    }
                    canvas.drawBitmap(bitmap, rect, rect2, aVar);
                    canvas.restore();
                    break;
                }
                break;
            default:
                g gVar = (g) this.I;
                int iAlpha = Color.alpha(gVar.f9903l);
                if (iAlpha != 0) {
                    d8.e eVar = (d8.e) this.f9890w.f8534j;
                    int iIntValue = (int) ((((iAlpha / 255.0f) * (eVar == null ? 100 : ((Integer) eVar.f()).intValue())) / 100.0f) * (i9 / 255.0f) * 255.0f);
                    aVar.setAlpha(iIntValue);
                    r rVar3 = this.E;
                    if (rVar3 != null) {
                        aVar.setColorFilter((ColorFilter) rVar3.f());
                    }
                    if (iIntValue > 0) {
                        float[] fArr = (float[]) obj2;
                        fArr[0] = 0.0f;
                        fArr[1] = 0.0f;
                        float f3 = gVar.f9901j;
                        fArr[2] = f3;
                        fArr[3] = 0.0f;
                        fArr[4] = f3;
                        float f10 = gVar.f9902k;
                        fArr[5] = f10;
                        fArr[6] = 0.0f;
                        fArr[7] = f10;
                        matrix.mapPoints(fArr);
                        Path path = (Path) obj;
                        path.reset();
                        path.moveTo(fArr[0], fArr[1]);
                        path.lineTo(fArr[2], fArr[3]);
                        path.lineTo(fArr[4], fArr[5]);
                        path.lineTo(fArr[6], fArr[7]);
                        path.lineTo(fArr[0], fArr[1]);
                        path.close();
                        canvas.drawPath(path, aVar);
                    }
                    break;
                }
                break;
        }
    }
}
