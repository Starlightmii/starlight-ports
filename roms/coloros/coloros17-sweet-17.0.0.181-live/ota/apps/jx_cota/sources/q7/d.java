package q7;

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
import com.oplus.anim.k;
import com.oplus.anim.u;
import java.io.IOException;
import l7.p;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {
    public final /* synthetic */ int C;
    public final f1.a D;
    public p E;
    public final Parcelable F;
    public final Object G;
    public final Object H;
    public Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(com.oplus.anim.i iVar, e eVar, int i7) {
        super(iVar, eVar);
        this.C = i7;
        switch (i7) {
            case 1:
                super(iVar, eVar);
                this.F = new RectF();
                f1.a aVar = new f1.a(1);
                this.D = aVar;
                this.G = new float[8];
                this.H = new Path();
                this.I = eVar;
                aVar.setAlpha(0);
                aVar.setStyle(Paint.Style.FILL);
                aVar.setColor(eVar.f8457l);
                break;
            default:
                this.D = new f1.a(3, 1);
                this.F = new Rect();
                this.G = new Rect();
                com.oplus.anim.a aVar2 = iVar.f5161a;
                this.H = aVar2 == null ? null : (u) aVar2.d.get(eVar.f8453g);
                break;
        }
    }

    @Override // q7.b, k7.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        switch (this.C) {
            case 0:
                super.a(rectF, matrix, z10);
                u uVar = (u) this.H;
                if (uVar != null) {
                    float fC = u7.f.c();
                    rectF.set(0.0f, 0.0f, uVar.f5232a * fC, uVar.f5233b * fC);
                    this.f8435n.mapRect(rectF);
                }
                break;
            default:
                super.a(rectF, matrix, z10);
                RectF rectF2 = (RectF) this.F;
                e eVar = (e) this.I;
                rectF2.set(0.0f, 0.0f, eVar.j, eVar.f8456k);
                this.f8435n.mapRect(rectF2);
                rectF.set(rectF2);
                break;
        }
    }

    @Override // q7.b, n7.g
    public final void h(ColorFilter colorFilter, q8.b bVar) {
        switch (this.C) {
            case 0:
                super.h(colorFilter, bVar);
                if (colorFilter == k.F) {
                    this.E = new p(bVar, null);
                } else if (colorFilter == k.I) {
                    this.I = new p(bVar, null);
                }
                break;
            default:
                super.h(colorFilter, bVar);
                if (colorFilter == k.F) {
                    this.E = new p(bVar, null);
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0207  */
    @Override // q7.b
    public final void k(Canvas canvas, Matrix matrix, int i7) {
        Object obj;
        Bitmap bitmap;
        Bitmap bitmap2;
        Object obj2 = this.H;
        Object obj3 = this.G;
        f1.a aVar = this.D;
        switch (this.C) {
            case 0:
                p pVar = (p) this.I;
                com.oplus.anim.i iVar = this.f8436o;
                u uVar = (u) obj2;
                if (pVar == null || (bitmap2 = (Bitmap) pVar.f()) == null) {
                    String str = this.f8437p.f8453g;
                    m7.a aVar2 = iVar.f5166g;
                    if (aVar2 != null) {
                        Drawable.Callback callback = iVar.getCallback();
                        Context context = (callback != null && (callback instanceof View)) ? ((View) callback).getContext() : null;
                        Context context2 = aVar2.f7158a;
                        if ((context != null || context2 != null) && !context2.equals(context)) {
                            iVar.f5166g = null;
                        }
                    }
                    if (iVar.f5166g == null) {
                        iVar.f5166g = new m7.a(iVar.getCallback(), iVar.f5167h, iVar.f5161a.d);
                    }
                    m7.a aVar3 = iVar.f5166g;
                    if (aVar3 != null) {
                        String str2 = aVar3.f7159b;
                        u uVar2 = (u) aVar3.f7160c.get(str);
                        if (uVar2 == null) {
                            obj = obj3;
                            bitmap = null;
                        } else {
                            Bitmap bitmap3 = uVar2.d;
                            if (bitmap3 != null) {
                                obj = obj3;
                                bitmap2 = bitmap3;
                            } else {
                                Context context3 = aVar3.f7158a;
                                if (context3 == null) {
                                    obj = obj3;
                                } else {
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inScaled = true;
                                    options.inDensity = 160;
                                    String str3 = uVar2.f5234c;
                                    obj = obj3;
                                    if (!str3.startsWith("data:") || str3.indexOf("base64,") <= 0) {
                                        try {
                                            if (TextUtils.isEmpty(str2)) {
                                                u7.c.b("Set non folder.");
                                                bitmap2 = null;
                                            } else {
                                                u7.c.b("bitmapForId filename = " + str3 + ";imagesFolder = " + str2);
                                                bitmap = null;
                                                try {
                                                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context3.getAssets().open(str2 + str3), null, options);
                                                    if (bitmapDecodeStream == null) {
                                                        u7.c.b("Decoded image `" + str + "` is null.");
                                                    } else {
                                                        na.b bVar = u7.f.f9683a;
                                                        int width = bitmapDecodeStream.getWidth();
                                                        int i10 = uVar2.f5232a;
                                                        int i11 = uVar2.f5233b;
                                                        if (width != i10 || bitmapDecodeStream.getHeight() != i11) {
                                                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, i10, i11, true);
                                                            bitmapDecodeStream.recycle();
                                                            bitmapDecodeStream = bitmapCreateScaledBitmap;
                                                        }
                                                        aVar3.a(str, bitmapDecodeStream);
                                                        bitmap2 = bitmapDecodeStream;
                                                    }
                                                } catch (IllegalArgumentException e10) {
                                                    u7.c.c("Unable to decode image `" + str + "`.", e10);
                                                }
                                            }
                                        } catch (IOException e11) {
                                            bitmap = null;
                                            u7.c.c("Unable to open asset.", e11);
                                        }
                                    } else {
                                        try {
                                            byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                                            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                            aVar3.a(str, bitmapDecodeByteArray);
                                            bitmap2 = bitmapDecodeByteArray;
                                        } catch (IllegalArgumentException e12) {
                                            u7.c.c("data URL did not have correct base64 format.", e12);
                                            bitmap = null;
                                            bitmap2 = bitmap;
                                        }
                                    }
                                }
                                bitmap = null;
                            }
                            bitmap = null;
                        }
                        bitmap2 = bitmap;
                    } else {
                        obj = obj3;
                        bitmap = null;
                        bitmap2 = bitmap;
                    }
                    if (bitmap2 == null) {
                        bitmap2 = uVar != null ? uVar.d : bitmap;
                    }
                } else {
                    obj = obj3;
                }
                if (bitmap2 != null && !bitmap2.isRecycled() && uVar != null) {
                    float fC = u7.f.c();
                    aVar.setAlpha(i7);
                    p pVar2 = this.E;
                    if (pVar2 != null) {
                        aVar.setColorFilter((ColorFilter) pVar2.f());
                    }
                    canvas.save();
                    canvas.concat(matrix);
                    int width2 = bitmap2.getWidth();
                    int height = bitmap2.getHeight();
                    Rect rect = (Rect) this.F;
                    rect.set(0, 0, width2, height);
                    Rect rect2 = (Rect) obj;
                    if (iVar.f5171m) {
                        rect2.set(0, 0, (int) (uVar.f5232a * fC), (int) (uVar.f5233b * fC));
                    } else {
                        rect2.set(0, 0, (int) (bitmap2.getWidth() * fC), (int) (bitmap2.getHeight() * fC));
                    }
                    canvas.drawBitmap(bitmap2, rect, rect2, aVar);
                    canvas.restore();
                    break;
                }
                break;
            default:
                e eVar = (e) this.I;
                int iAlpha = Color.alpha(eVar.f8457l);
                if (iAlpha != 0) {
                    l7.c cVar = this.f8444w.j;
                    int iIntValue = (int) ((((iAlpha / 255.0f) * (cVar == null ? 100 : ((Integer) cVar.f()).intValue())) / 100.0f) * (i7 / 255.0f) * 255.0f);
                    aVar.setAlpha(iIntValue);
                    p pVar3 = this.E;
                    if (pVar3 != null) {
                        aVar.setColorFilter((ColorFilter) pVar3.f());
                    }
                    if (iIntValue > 0) {
                        float[] fArr = (float[]) obj3;
                        fArr[0] = 0.0f;
                        fArr[1] = 0.0f;
                        float f2 = eVar.j;
                        fArr[2] = f2;
                        fArr[3] = 0.0f;
                        fArr[4] = f2;
                        float f10 = eVar.f8456k;
                        fArr[5] = f10;
                        fArr[6] = 0.0f;
                        fArr[7] = f10;
                        matrix.mapPoints(fArr);
                        Path path = (Path) obj2;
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
