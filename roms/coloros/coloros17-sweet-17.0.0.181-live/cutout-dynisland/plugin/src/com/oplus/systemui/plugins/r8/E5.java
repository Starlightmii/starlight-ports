package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.view.animation.PathInterpolator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class E5 extends C0583u1 {
    public final PathInterpolator e;
    public boolean f;
    public final Paint g;
    public final RuntimeShader h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E5(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new PathInterpolator(0.0f, 0.0f, 0.1f, 1.0f);
        Paint paint = new Paint();
        this.g = paint;
        RuntimeShader runtimeShader = new RuntimeShader("uniform shader iTex0;\nuniform float2 iTex0Size;\nuniform shader iTex1;\nuniform float2 iTex1Size;\nuniform float2 iResolution;\nuniform float2 normalizeValueOfWH;\nuniform float rotateAngle;\nuniform float2 light;\nconst int AA = 5;\n\nvec4 tex0(vec2 uv){\n    return iTex0.eval(uv * iTex0Size).rgba;\n}\n\nvec4 tex1(vec2 uv){\n    return iTex1.eval(uv * iTex1Size).rgba;\n}\n\nvec4 iBox( in vec3 ro, in vec3 rd, in mat4 txx, in mat4 txi, in vec3 rad ) \n{\n    vec3 rdd = (txx * vec4(rd,0.0)).xyz;\n    vec3 roo = (txx * vec4(ro,1.0)).xyz;\n    vec3 m = 1.0/rdd;\n    vec3 n = m * roo;\n    vec3 k = abs(m) * rad;\n    vec3 t1 = -n - k;\n    vec3 t2 = -n + k;\n    float tN = max(max(t1.x,t1.y),t1.z);\n    float tF = min(min(t2.x,t2.y),t2.z);\n    \n    if( tN>tF || tF<0.0 ) return vec4(-1.0);\n    vec4 res = vec4(tN, step(tN,t1) );\n    res.yzw = (txi * vec4(-sign(rdd)*res.yzw,0.0)).xyz;\n    return res;\n}\n\nmat4 rotY( float angle )\n{\n    float s = sin( angle );\n    float c = cos( angle );\n    return mat4(  c,  0.,   s, 0.0,\n                 0.,  1.,   0.,0.0,\n                 -s,  0.,   c, 0.0,\n                0.0, 0.0, 0.0,1.0);\n}\n\nmat4 translate( float x, float y, float z )\n{\n    return mat4( 1.0, 0.0, 0.0, 0.0,\n                 0.0, 1.0, 0.0, 0.0,\n                 0.0, 0.0, 1.0, 0.0,\n                 x,   y,   z,   1.0 );\n}\n\nvec4 main(vec2 fragCoord)\n{\n    vec3 ro = vec3( 0.0, 1.0, 11. );\n    vec3 ta = vec3( 0.0, 1.0, 0.0 );\n    // camera matrix\n    vec3 ww = normalize( ta - ro );\n    vec3 uu = normalize( cross(ww,vec3(0.0,1.0,0.0) ) );\n    vec3 vv = normalize( cross(uu,ww));\n    float rota = rotateAngle;\n    mat4 rot = rotY(rota);\n    mat4 tra = translate( 0.0, 1.0, 0.0 );\n    mat4 txi = tra * rot; \n    mat4 txx = inverse( txi );\n    vec4 tot = vec4(0.);\nfor( int m=0; m<AA; m++ )\n    for( int n=0; n<AA; n++ )\n    {\n    vec2 o = vec2(float(m),float(n)) / float(AA) - 0.5;\n    vec2 p = (2.0*(fragCoord+o*2.0)-iResolution.xy);\n    p/= iResolution.x;\n    \n    vec3 rd = normalize( p.x*uu + p.y*vv + 11.*ww );\n\n    vec3  nor = vec3(0.0);\n    vec3  pos = vec3(0.0);\n    \n    vec3 box = vec3(normalizeValueOfWH.x,normalizeValueOfWH.y,0.001) ;\n    box.xy*=1.2;\n    vec4 res = iBox( ro, rd, txx, txi, box);\n    vec3 col = vec3(0.);\n    vec4 mate = vec4(0.0);\n    if( res.x>0.0)\n    {\n        nor = normalize(res.yzw);\n        pos = ro + res.x*rd;\n        vec3 opos = (txx*vec4(pos,1.0)).xyz;\n        vec3 onor = (txx*vec4(nor,0.0)).xyz;\n        vec2 uv = fract((opos.xy/box.xy-1.0)*0.5);\n        uv-=0.5;\n        uv*=1.2;\n        uv+=0.5;\n        if(dot(opos,vec3(0.,0.,1.0))>0.0){\n            mate+=tex0(uv);\n        }else{\n            uv = vec2(1.0-uv.x,uv.y);\n            mate+=tex1(uv);\n        }\n       \t\n        vec3  lig = normalize(vec3(light.x,0.2,light.y));\n        rd.y = 0.;\n        vec3  hal = normalize(lig-rd);\n        col = mate.xyz;\n        float spe = smoothstep(0.95,1.0,dot(nor,hal));\n        col += pow(spe,12.0)*0.38*mate.w;\n    }\n    tot+=vec4(col, mate.w);\n    }\n    tot /= float(AA*AA);\n    return tot;\n}");
        this.h = runtimeShader;
        runtimeShader.setFloatUniform("light", -0.8f, 0.95f);
        paint.setShader(runtimeShader);
    }

    public final void a(Bitmap frontBmp, Bitmap backBmp) {
        Intrinsics.checkNotNullParameter(frontBmp, "frontBmp");
        Intrinsics.checkNotNullParameter(backBmp, "backBmp");
        Shader.TileMode tileMode = Shader.TileMode.DECAL;
        BitmapShader bitmapShader = new BitmapShader(frontBmp, tileMode, tileMode);
        BitmapShader bitmapShader2 = new BitmapShader(backBmp, tileMode, tileMode);
        RuntimeShader runtimeShader = this.h;
        runtimeShader.setInputShader("iTex0", bitmapShader);
        runtimeShader.setFloatUniform("iTex0Size", frontBmp.getWidth(), frontBmp.getHeight());
        runtimeShader.setInputShader("iTex1", bitmapShader2);
        runtimeShader.setFloatUniform("iTex1Size", backBmp.getWidth(), backBmp.getHeight());
        Log.i("UIFX", "Card3DView [1.0.1]");
    }

    public final void d(float f, float f2) {
        this.h.setFloatUniform("normalizeValueOfWH", f, f2);
        Log.d("UIFX", "RatioOfWidthAndHeight: " + f + "/" + f2);
    }

    public final void e(float f) {
        double interpolation;
        double interpolation2;
        double d;
        double d2 = 3.1415925f;
        double d3 = 2.0d * d2;
        double d4 = ((double) f) / d3;
        double d5 = (d4 - ((double) ((int) d4))) * d3;
        PathInterpolator pathInterpolator = this.e;
        if (d5 >= 1.5700000524520874d) {
            if (d5 < d2) {
                interpolation2 = pathInterpolator.getInterpolation((float) (((double) 1.0f) - ((d5 - 1.57d) / (d2 - 1.57d)))) * 0.6f;
                d = 4.6d;
            } else if (d5 < 1.5d * d2) {
                interpolation = ((double) (pathInterpolator.getInterpolation((float) (((double) 1.0f) - ((d5 - d2) / (d2 * 0.5d)))) * 2.0f)) + 5.0d;
            } else {
                interpolation = d5 < d3 ? 5.0d : 0.0d;
            }
            double dSin = Math.sin(interpolation);
            double dCos = Math.cos(interpolation);
            Pair pair = new Pair(Double.valueOf(((-0.8d) * dCos) - (0.95d * dSin)), Double.valueOf((0.95d * dCos) + ((-0.8d) * dSin)));
            double dDoubleValue = ((Number) pair.a()).doubleValue();
            double dDoubleValue2 = ((Number) pair.b()).doubleValue();
            RuntimeShader runtimeShader = this.h;
            runtimeShader.setFloatUniform("light", (float) dDoubleValue, (float) dDoubleValue2);
            runtimeShader.setFloatUniform("rotateAngle", f);
            invalidate();
        }
        interpolation2 = pathInterpolator.getInterpolation((float) (((double) 1.0f) - (d5 / ((double) 1.57f)))) * 4.0f;
        d = 4.0d;
        interpolation = d - interpolation2;
        double dSin2 = Math.sin(interpolation);
        double dCos2 = Math.cos(interpolation);
        Pair pair2 = new Pair(Double.valueOf(((-0.8d) * dCos2) - (0.95d * dSin2)), Double.valueOf((0.95d * dCos2) + ((-0.8d) * dSin2)));
        double dDoubleValue3 = ((Number) pair2.a()).doubleValue();
        double dDoubleValue4 = ((Number) pair2.b()).doubleValue();
        RuntimeShader runtimeShader2 = this.h;
        runtimeShader2.setFloatUniform("light", (float) dDoubleValue3, (float) dDoubleValue4);
        runtimeShader2.setFloatUniform("rotateAngle", f);
        invalidate();
    }

    public final PathInterpolator getInterpolator11() {
        return this.e;
    }

    public final boolean getUseSuperDraw() {
        return this.f;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.f) {
            super.onDraw(canvas);
        } else if (canvas.isHardwareAccelerated()) {
            canvas.drawPaint(this.g);
        } else {
            Log.d("UIFX", "onDraw:  no HardwareAccelerated");
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.h.setFloatUniform("iResolution", i, i2);
        Log.d("UIFX", "onSizeChanged: " + i + "/" + i2);
    }

    public final void setUseSuperDraw(boolean z) {
        this.f = z;
    }
}
