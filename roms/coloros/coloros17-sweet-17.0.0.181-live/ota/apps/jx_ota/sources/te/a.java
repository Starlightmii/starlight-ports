package te;

import android.content.Context;
import android.graphics.RuntimeShader;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import androidx.customview.widget.d;
import c7.g;
import com.coui.appcompat.cardview.COUICardView;
import com.coui.appcompat.shadowedge.agsl.ShadowEdge$CornerType;
import com.google.android.gms.common.api.l;
import com.google.gson.internal.i;
import com.heytap.msp.okipc.client.Callback;
import com.heytap.msp.okipc.client.Converter;
import com.heytap.msp.okipc.client.ICall;
import com.heytap.msp.okipc.client.Response;
import com.oplus.drs.base.ChannelMode;
import com.oplus.drs.base.util.Supplier;
import com.oplus.drs.base.util.ToLongFunction;
import com.oplus.drs.core.monitor.IMonitor$RestrictionLevel;
import com.oplus.drs.core.upload.gate.h;
import com.oplus.drs.core.upload.gate.j;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import d8.b;
import io.protostuff.runtime.e1;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.Provider;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import javax.crypto.Cipher;
import kotlin.text.c;
import l7.m;
import okhttp3.MediaType;
import okhttp3.a0;
import okhttp3.h0;
import u9.e;
import v8.k;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements d, i, ToLongFunction, Supplier, j, b, i4.b, io.protostuff.runtime.a, m, okhttp3.m, me.a, Callback, Converter, com.google.android.datatransport.runtime.dagger.internal.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f13202b;
    public static a c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13203a;

    public /* synthetic */ a(int i9) {
        this.f13203a = i9;
    }

    public static final RuntimeShader j(ShadowEdge$CornerType cornerType) {
        String[] strArr = p2.b.f12500a;
        kotlin.jvm.internal.j.g(cornerType, "cornerType");
        int iOrdinal = cornerType.ordinal();
        String[] strArr2 = p2.b.f12500a;
        String string = strArr2[iOrdinal];
        if (string == null) {
            StringBuilder sb2 = new StringBuilder("\n       uniform float u_commonArray[12];\n        uniform float u_shadow;\n        uniform float u_shadowArray[16];\n        uniform float u_edge;\n        uniform float u_edgeArray[16];\n    \n       const float EPS = 1e-6;\n       const float EFFECT_PARAM_THRESHOLD = 0.001;\n    \n       struct CommonDataRect{\n            vec2 halfResolution;\n            vec2 pos;\n            vec2 halfSize;\n            float coner;\n            float weight;\n            float preCalcMinC;\n        };\n    \n        float getQuadrantValue(vec2 pos, vec4 values){\n            vec2 s = step(vec2(0.0), pos);\n            float valueTop = mix(values.x, values.y, s.x);\n            float valueBot = mix(values.w, values.z, s.x);\n            float value = mix(valueTop, valueBot, s.y);\n            return value;\n        }\n\n        float noise(vec2 p){\n            return fract(sin(dot(p.yx,vec2(79.1214,78.233)))*43760.5453);\n        }\n        \n        float softLight(float A,float B){\n            float l=B-(1.-2.*A)*B*(1.-B);\n            float h=B+(2.*A-1.)*(sqrt(B)-B);\n            return mix(l,h,step(.5,A));\n        }\n    ");
            int[] iArr = p2.a.$EnumSwitchMapping$0;
            int i9 = iArr[cornerType.ordinal()];
            if (i9 == 1) {
                sb2.append("\n        float RBoxConer(vec2 p,vec2 b, float r){\n            vec2 q=abs(p)-b+r;\n            return min(max(q.x,q.y),0.)+length(max(q,0.))-r;\n        }\n    ");
            } else if (i9 == 2) {
                sb2.append("\n        float RBoxConer(vec2 p,vec2 b, float r){\n            vec2 q=abs(p)-b+r;\n            return min(max(q.x,q.y),0.)+length(max(q,0.))-r;\n        }\n    \n        float cubicBezierDistance(vec2 p, vec2 p0, vec2 p1, vec2 p2, vec2 p3) {\n            // 将贝塞尔转换为幂基形式：B(t) = c0 + c1 t + c2 t^2 + c3 t^3\n            vec2 c0 = p0;\n            vec2 c1 = 3.0 * (p1 - p0);\n            vec2 c2 = 3.0 * (p2 - 2.0 * p1 + p0);\n            vec2 c3 = p3 - 3.0 * p2 + 3.0 * p1 - p0;\n        \n            float t = 0.5; // 初始值\n            for (int i = 0; i < 10; i++) {\n                vec2 Bt   = ((c3 * t + c2) * t + c1) * t + c0;\n                vec2 dBt  = (3.0 * c3 * t + 2.0 * c2) * t + c1;\n                vec2 ddBt = 6.0 * c3 * t + 2.0 * c2;\n                vec2 r    = Bt - p;\n                // E(t) = |B(t)-p|^2 的一阶、二阶导\n                float f1 = dot(dBt, r);\n                float f2 = dot(ddBt, r) + dot(dBt, dBt);\n                // 避免除零\n                float denom = max(f2, 1e-4);\n                t = clamp(t - f1 / denom, 0.0, 1.0);\n            }\n            vec2 Bt = ((c3 * t + c2) * t + c1) * t + c0;\n            vec2 re = Bt - p;\n        \n            // 计算曲线在最近点处的切线向量\n            vec2 tangent = (3.0 * c3 * t + 2.0 * c2) * t + c1;\n        \n            // 计算法向量（切线逆时针旋转90度）\n            vec2 normal = vec2(-tangent.y, tangent.x);\n        \n            // 归一化法向量\n            vec2 normalizedNormal = normalize(normal);\n        \n            // 计算有符号距离\n            float dis = length(re);\n            float signedDistance = dot(re, normalizedNormal) > 0.0 ? dis : -dis;\n        \n            return signedDistance ;\n        }\n\n        // 圆角矩形的 SDF（圆角由三次贝塞尔近似四分之一圆）\n        float sdBezierDistance(vec2 p, vec2 b, float coner, float weight) {\n            float sdf = 0.0;\n            float cc = coner;\n        \n            if(any(lessThanEqual(abs(p), b - cc)) || cc <= 0.01) {\n                sdf =  RBoxConer(p, b, cc);\n            }else{\n                float point  = max(cc*weight*0.5, EFFECT_PARAM_THRESHOLD);\n                sdf = cubicBezierDistance(abs(p)-b+cc,\n                                                vec2(cc, 0.0),\n                                                vec2(cc, point),\n                                                vec2(point, cc),\n                                                vec2(0.0, cc));\n            }\n            return sdf;\n        }\n    ");
            } else if (i9 == 3) {
                sb2.append("\n        const float DEFAULT_TRANSITION_PIXELS = 4.0;\n        const float kAbs = 1.0;\n        const float rRef = 80.0;\n        const float kMax = 26.6;\n        const float junctionXBand = 70.0;\n        const float junctionYBand = 60.0;\n        const float junctionPower = 1.0;\n        \n        float smoothAbs(float x, float k) {\n            return sqrt(x * x + k * k);\n        }\n\n        float smoothMaxSqrt(float a, float b, float k) {\n            float d = a - b;\n            return 0.5 * (a + b + sqrt(d * d + k * k));\n        }\n\n        float sdCapsule(vec2 pLocal, vec2 halfSize, inout float zoneCap, inout float transitionPixels) {\n            bool isVertical = halfSize.x < halfSize.y;\n            vec2 hs = isVertical ? halfSize.yx : halfSize;\n            vec2 pl = isVertical ? pLocal.yx : pLocal;\n\n            vec2 q = vec2(smoothAbs(pl.x, kAbs), smoothAbs(pl.y, kAbs));\n            float r = hs.y;\n            float a = max(hs.x - r, 0.0);\n\n            zoneCap = abs(pl.x) - a;\n\n            // float scale = r / max(rRef, 1e-3);\n            float scale = r * 0.0125;\n            float kMaxEff = kMax * scale;\n            float xBandEff = junctionXBand * scale;\n            float yBandEff = junctionYBand * scale;\n\n            transitionPixels = max(DEFAULT_TRANSITION_PIXELS, xBandEff);\n\n            float s = q.x - a;\n            float xHard = max(s, 0.0);\n            float xSoft = (kMaxEff > 0.0) ? smoothMaxSqrt(s, 0.0, kMaxEff) : xHard;\n            float wx = 1.0 - smoothstep(0.0, max(xBandEff, 1e-3), abs(s));\n            float wy = smoothstep(r - max(yBandEff, 1e-3), r, q.y);\n            // float w = pow(clamp(wx * wy, 0.0, 1.0), junctionPower);\n            float w = clamp(wx * wy, 0.0, 1.0);\n            float x = mix(xHard, xSoft, w);\n            return length(vec2(x, q.y)) - r;\n        }\n\n        float powFast(float x, float n) {\n            // 保护极小值，防止 log2(0)\n            x = max(x, 1e-8);\n            return exp2(log2(x) * n);\n        }\n\n        float lpNorm(vec2 v, float n) {\n            v = abs(v);\n            float m = max(v.x, v.y);\n            if (m < 1e-8) return 0.0;\n            vec2 u = v / m;\n            float s = powFast(u.x, n) + powFast(u.y, n);\n            return m * exp2(log2(max(s, EPS)) / n);\n        }\n\n        float lpNorm4(vec2 v) {\n            v = abs(v);\n            vec2 v2 = v * v;\n            vec2 v4 = v2 * v2;\n            return sqrt(sqrt(max(v4.x + v4.y, 0.0)));\n        }\n\n        float sdRoundRect(vec2 p, vec2 halfSize, float r, float n, inout vec2 q) {\n            q = abs(p) - halfSize + vec2(r);\n            float nClamped = max(n, 2.0);\n            float dCorner = (abs(nClamped - 4.0) < 1e-3) ? lpNorm4(max(q, 0.0)) : lpNorm(max(q, 0.0), nClamped);\n            if (q.x > 0.0 && q.y > 0.0) return dCorner - r;\n            else return max(q.x, q.y) - r;\n        }\n\n\n        float smoothSDF_D(vec2 p, vec2 b, float corner, float weight, inout float aaFactor){\n            float rectSdf = 0.0;\n            float d_corner_zone = 0.0;\n            vec2 q_rect = vec2(0.0, 0.0);\n            float transitionPixels = DEFAULT_TRANSITION_PIXELS; // 默认过渡像素\n\n            if (weight  < 2.0) {\n                float zoneCap = 0.0;\n                if(weight  > 1.005){\n                    float t = smoothstep(2.0, 1.0, weight);\n                    float d_G2 = sdRoundRect( p, b, corner, 2.0, q_rect);\n                    float zone_G2 = min(q_rect.x, q_rect.y);\n\n                    float d_Capsule = sdCapsule( p, b, zoneCap, transitionPixels);\n                    rectSdf = mix(d_G2, d_Capsule, t);\n                    d_corner_zone = mix(zone_G2, zoneCap, t);\n                }\n                else\n                {\n                    rectSdf = sdCapsule( p, b, zoneCap, transitionPixels);\n                    d_corner_zone = zoneCap;\n                }\n            } else {\n                rectSdf = sdRoundRect( p, b, corner, weight, q_rect);\n                d_corner_zone = min(q_rect.x, q_rect.y);\n            }\n            // 计算抗锯齿因子 (注意区间：从直线区走向圆角区)\n            aaFactor = smoothstep(-transitionPixels - 2.0, -transitionPixels * 0.2, d_corner_zone);\n            return rectSdf;\n        }\n    ");
            } else if (i9 == 4) {
                sb2.append("\n        float RBoxConer(vec2 p,vec2 b, float r){\n            vec2 q=abs(p)-b+r;\n            return min(max(q.x,q.y),0.)+length(max(q,0.))-r;\n        }\n    \n        float approx_sdSquircle(vec2 p, float n){\n            // symmetries\n            p = abs(p); // if( p.y>p.x ) p=p.yx;\n            float w = pow(p.x,n) + pow(p.y,n);\n        \n            // linearlized implicit (taylor)\n            float b = 2.0*n-2.0;\n            float a = 1.0-1.0/n;\n            return (w-pow(w,a)) * inversesqrt(pow(p.x,b)+pow(p.y,b));\n        }\n        \n        float opSmoothIntersectionOne(float d1,float d2){\n            float h=clamp(.5-.5*(d2-d1),0.,1.);\n            return mix(d2,d1,h) + h*(1.-h);\n        }\n        \n        vec2 sdRoundedBoxMerge(vec2 p,  vec2 b,  float cr){\n            vec2 q1 = abs(p)-b;\n            float r1 = min(max(q1.x,q1.y),0.0) + length(max(q1,0.0));\n            vec2 q2 = q1 + cr;\n            float r2 = min(max(q2.x,q2.y),0.0) + length(max(q2,0.0)) - cr;\n            float h=clamp(.5-.5*(r2-r1),0.,1.);\n            return vec2(mix(r2,r1,h)+h*(1.-h), r2);\n        }\n        \n        vec2 getPreCalcMA(vec2 halfSize) {\n            float halfSizeX = halfSize.x;\n            float halfSizeY = halfSize.y;\n            float maX = 0.0;\n            float maY = 0.0;\n            if (halfSizeX > halfSizeY) {\n                maX = halfSizeX;\n                maY = halfSizeY * 0.5;\n            } else {\n                maX = halfSizeX * 0.5;\n                maY = halfSizeY;\n            }\n            return vec2(maX, maY);\n        }\n        \n        float sdSquircle(vec2 p, vec2 b, float cc, float corner, float weight) {\n            float sdf = 0.0;\n            float sc =  cc + weight * cc;\n            float rbRes = 0.0;\n        \n            if(any(lessThanEqual(abs(p), b - sc)) || cc <= 0.01) {\n                vec2 res = sdRoundedBoxMerge(p, b, cc);\n                sdf = res.x;\n                rbRes = res.y;\n            } else {\n                vec2 sp = (abs(p) - b + sc) / sc;\n                float angle = abs(atan(sp.y, sp.x) - 0.785398); // 0.785398 for 45 degree\n                float preCalcN1Delta = 3.02 + weight * 2.44;\n                float preCalcN2Delta = 2.05 + weight * 2.44;\n                // Convert angle from radians to degrees: 22.0 degrees = 0.383972 radians, 0.0 degrees = 0.0 radians\n                float sn = mix(preCalcN1Delta, preCalcN2Delta, smoothstep(0.383972, 0.0, angle));\n                sdf = approx_sdSquircle(sp, sn) * sc;\n                rbRes = RBoxConer(p, b, cc);\n                sdf = opSmoothIntersectionOne(sdf, rbRes);\n            }\n            if((corner) == min(b.x, b.y)) {\n                float sdfRect = RBoxConer(p, getPreCalcMA(b), 0.0);\n                sdf = min(max(sdfRect, rbRes), sdf);\n            }\n            // return smoothstep(0.0, -antiAliasing, sdf);\n            return sdf;\n        }\n    ");
            }
            sb2.append("\n        vec4 blendShadowColor(CommonDataRect rectData, vec4 color, float d, vec2 fragCoord){\n        \n            vec3 uFadeColor = vec3(u_shadowArray[0], u_shadowArray[1], u_shadowArray[2]);\n                vec3 uFadeAlpha = vec3(u_shadowArray[3], u_shadowArray[4], u_shadowArray[5]);\n                float uFadeIn = u_shadowArray[6];\n                vec2 uFadeOffset = vec2(u_shadowArray[7], u_shadowArray[8]);\n                vec2 uFadeScale = vec2(u_shadowArray[9], u_shadowArray[10]);\n                float uFadeInPara1 =  u_shadowArray[11];\n                float uFadeInPara2 =  u_shadowArray[12];\n                float uFadeOut = u_shadowArray[13];\n                float uFadeOutPara1 =  u_shadowArray[14];\n                float uFadeOutPara2 = u_shadowArray[15];\n        \n                vec2 fadeConer;\n                fadeConer.y = min(rectData.preCalcMinC, max(uFadeOut*1.2, rectData.coner));\n                float fadeAlpha = 0.0;\n    ");
            int i10 = iArr[cornerType.ordinal()];
            if (i10 == 1) {
                sb2.append("\n                if(any(greaterThan(uFadeAlpha.xy, vec2(EFFECT_PARAM_THRESHOLD)))){\n                    vec2 pos_new = (rectData.pos-uFadeOffset);\n                    fadeConer.x = getQuadrantValue(pos_new, vec4(u_commonArray[6],u_commonArray[7],u_commonArray[8],u_commonArray[9]));\n                    float fadeLine = uFadeIn*-1.0;\n                    float fadeSdf = fadeLine;\n                    vec2 halfSizeFade = rectData.halfSize*uFadeScale;\n                    fadeConer.x = min(min(halfSizeFade.x, halfSizeFade.y), max(uFadeIn*1.2, fadeConer.x));\n                    if(any(greaterThan(abs(pos_new), halfSizeFade - vec2(fadeConer.x)))){\n                        fadeSdf = RBoxConer(pos_new, halfSizeFade, fadeConer.x);\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeInPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeInPara1)*uFadeInPara2+(1.0-uFadeInPara2)*alpha;\n                        }\n                        alpha = alpha*(uFadeAlpha.x-uFadeAlpha.y) + uFadeAlpha.y;\n                        fadeAlpha = alpha;\n                    }else{\n                        fadeAlpha = uFadeAlpha.y;\n                    }\n                }\n    \n                if(uFadeAlpha.z>EFFECT_PARAM_THRESHOLD){\n                    float fadeLine =  uFadeOut *-1.0;\n                    float fadeSdf = fadeLine;\n                    if(any(greaterThan(abs(rectData.pos), rectData.halfSize - vec2(fadeConer.y)))){\n                        if(abs(fadeConer.y - rectData.coner) < EFFECT_PARAM_THRESHOLD){\n                            fadeSdf = d;\n                        }else{\n                            fadeSdf = RBoxConer(rectData.pos, rectData.halfSize, fadeConer.y);\n                        }\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeOutPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeOutPara1)*uFadeOutPara2+(1.0-uFadeOutPara2)*alpha;\n                        }\n                        alpha *= uFadeAlpha.z;\n                        fadeAlpha = mix(fadeAlpha, 1.0,alpha);\n                    }\n                }\n    ");
            } else if (i10 == 2) {
                sb2.append("\n                if(any(greaterThan(uFadeAlpha.xy, vec2(EFFECT_PARAM_THRESHOLD)))){\n                    vec2 pos_new = (rectData.pos-uFadeOffset);\n                    fadeConer.x = getQuadrantValue(pos_new, vec4(u_commonArray[6],u_commonArray[7],u_commonArray[8],u_commonArray[9]));\n                    float fadeLine = uFadeIn*-1.0;\n                    float fadeSdf = fadeLine;\n                    vec2 halfSizeFade = rectData.halfSize*uFadeScale;\n                    fadeConer.x = min(min(halfSizeFade.x, halfSizeFade.y), max(uFadeIn*1.2, fadeConer.x));\n                    if(any(greaterThan(abs(pos_new), halfSizeFade - vec2(fadeConer.x)))){\n                        fadeSdf = sdBezierDistance(pos_new, halfSizeFade, fadeConer.x, rectData.weight);\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeInPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeInPara1)*uFadeInPara2+(1.0-uFadeInPara2)*alpha;\n                        }\n                        alpha = alpha*(uFadeAlpha.x-uFadeAlpha.y) + uFadeAlpha.y;\n                        fadeAlpha = alpha;\n                    }else{\n                        fadeAlpha = uFadeAlpha.y;\n                    }\n                }\n    \n                if(uFadeAlpha.z>EFFECT_PARAM_THRESHOLD){\n                    float fadeLine =  uFadeOut *-1.0;\n                    float fadeSdf = fadeLine;\n                    if(any(greaterThan(abs(rectData.pos), rectData.halfSize - vec2(fadeConer.y)))){\n                        if(abs(fadeConer.y - rectData.coner) < EFFECT_PARAM_THRESHOLD){\n                            fadeSdf = d;\n                        }else{\n                            fadeSdf = sdBezierDistance(rectData.pos, rectData.halfSize, fadeConer.y, rectData.weight);\n                        }\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeOutPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeOutPara1)*uFadeOutPara2+(1.0-uFadeOutPara2)*alpha;\n                        }\n                        alpha *= uFadeAlpha.z;\n                        fadeAlpha = mix(fadeAlpha, 1.0,alpha);\n                    }\n                }\n    ");
            } else if (i10 == 3) {
                sb2.append("\n                if(any(greaterThan(uFadeAlpha.xy, vec2(EFFECT_PARAM_THRESHOLD)))){\n                    vec2 pos_new = (rectData.pos-uFadeOffset);\n                    fadeConer.x = getQuadrantValue(pos_new, vec4(u_commonArray[6],u_commonArray[7],u_commonArray[8],u_commonArray[9]));\n                    float fadeLine = uFadeIn*-1.0;\n                    float fadeSdf = fadeLine;\n                    vec2 halfSizeFade = rectData.halfSize*uFadeScale;\n                    fadeConer.x = min(min(halfSizeFade.x, halfSizeFade.y), max(uFadeIn*1.2, fadeConer.x));\n                    if(rectData.weight<2.0 || any(greaterThan(abs(pos_new), halfSizeFade - vec2(fadeConer.x)))){\n                        float aaFactor = 1.0;\n                        fadeSdf = smoothSDF_D(pos_new, halfSizeFade, fadeConer.x, rectData.weight, aaFactor);\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeInPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeInPara1)*uFadeInPara2+(1.0-uFadeInPara2)*alpha;\n                        }\n                        alpha = alpha*(uFadeAlpha.x-uFadeAlpha.y) + uFadeAlpha.y;\n                        fadeAlpha = alpha;\n                    }else{\n                        fadeAlpha = uFadeAlpha.y;\n                    }\n                }\n    \n                if(uFadeAlpha.z>EFFECT_PARAM_THRESHOLD){\n                    float fadeLine =  uFadeOut *-1.0;\n                    float fadeSdf = fadeLine;\n                    if(rectData.weight<2.0 || any(greaterThan(abs(rectData.pos), rectData.halfSize - vec2(fadeConer.y)))){\n                        if(abs(fadeConer.y - rectData.coner) < EFFECT_PARAM_THRESHOLD){\n                            fadeSdf = d;\n                        }else{\n                            float aaFactor = 1.0;\n                            fadeSdf = smoothSDF_D(rectData.pos, rectData.halfSize, fadeConer.y, rectData.weight, aaFactor);\n                        }\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeOutPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeOutPara1)*uFadeOutPara2+(1.0-uFadeOutPara2)*alpha;\n                        }\n                        alpha *= uFadeAlpha.z;\n                        fadeAlpha = mix(fadeAlpha, 1.0,alpha);\n                    }\n                }\n    ");
            } else if (i10 == 4) {
                sb2.append("\n                if(any(greaterThan(uFadeAlpha.xy, vec2(EFFECT_PARAM_THRESHOLD)))){\n                    vec2 pos_new = (rectData.pos-uFadeOffset);\n                    fadeConer.x = getQuadrantValue(pos_new, vec4(u_commonArray[6],u_commonArray[7],u_commonArray[8],u_commonArray[9]));\n                    float fadeLine = uFadeIn*-1.0;\n                    float fadeSdf = fadeLine;\n                    vec2 halfSizeFade = rectData.halfSize*uFadeScale;\n                    fadeConer.x = min(min(halfSizeFade.x, halfSizeFade.y), max(uFadeIn*1.2, fadeConer.x));\n                    if(any(greaterThan(abs(pos_new), halfSizeFade - vec2(fadeConer.x)))){\n                        float corner_min = min(fadeConer.x, rectData.preCalcMinC);\n                        fadeSdf = sdSquircle(pos_new, halfSizeFade, corner_min, fadeConer.x, rectData.weight);\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeInPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeInPara1)*uFadeInPara2+(1.0-uFadeInPara2)*alpha;\n                        }\n                        alpha = alpha*(uFadeAlpha.x-uFadeAlpha.y) + uFadeAlpha.y;\n                        fadeAlpha = alpha;\n                    }else{\n                        fadeAlpha = uFadeAlpha.y;\n                    }\n                }\n    \n                if(uFadeAlpha.z>EFFECT_PARAM_THRESHOLD){\n                    float fadeLine =  uFadeOut *-1.0;\n                    float fadeSdf = fadeLine;\n                    if(any(greaterThan(abs(rectData.pos), rectData.halfSize - vec2(fadeConer.y)))){\n                        if(abs(fadeConer.y - rectData.coner) < EFFECT_PARAM_THRESHOLD){\n                            fadeSdf = d;\n                        }else{\n                            float corner_min = min(fadeConer.y, rectData.preCalcMinC);\n                            fadeSdf = sdSquircle(rectData.pos, rectData.halfSize, corner_min, fadeConer.y, rectData.weight);\n                        }\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeOutPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeOutPara1)*uFadeOutPara2+(1.0-uFadeOutPara2)*alpha;\n                        }\n                        alpha *= uFadeAlpha.z;\n                        fadeAlpha = mix(fadeAlpha, 1.0,alpha);\n                    }\n                }\n    ");
            }
            sb2.append("\n                vec2 uv_pos=fragCoord.xy*0.013;\n                float n=clamp((noise(uv_pos)-.5)*0.01+.5,0.,1.);\n                fadeAlpha=clamp(softLight(n,fadeAlpha),0.0,1.0);\n\n                vec4 fadeColor = vec4(uFadeColor, fadeAlpha);\n                fadeColor.rgb *= fadeColor.a;\n\n                vec4 reColor = vec4(0.0);\n                reColor.rgb = color.rgb*(1.0 - fadeColor.a)+fadeColor.rgb;\n                reColor.a = color.a*(1.0 - fadeColor.a)+fadeColor.a;\n                return reColor;\n        }\n    \n    float getDis(vec2 pos,vec2 halfsize){\n            vec2 rect=abs(pos-halfsize);\n            return rect.x+rect.y;\n        }\n\n    vec4 blendEdge(CommonDataRect rectData, vec4 color, float d){\n        \n            vec3 uRectLineColor = vec3(u_edgeArray[0], u_edgeArray[1], u_edgeArray[2]);\n            vec2 uRectLineNear = vec2(u_edgeArray[3], u_edgeArray[4]);\n//                        vec2 uRectLineNear = vec2(0.0, 1.0);\n            vec2 uRectLineFar = vec2(u_edgeArray[5], u_edgeArray[6]);\n//                        vec2 uRectLineFar = vec2(0.0, 1.0);\n            vec2 uRectLineAlpha = vec2(u_edgeArray[7], u_edgeArray[8]);\n            vec4 uRectLineFade = vec4(u_edgeArray[9], u_edgeArray[10], u_edgeArray[11], u_edgeArray[12]);\n            float uAngle = u_edgeArray[13];\n            float uRectLinePara1 = u_edgeArray[14];\n            float uRectLinePara2 = u_edgeArray[15];\n        \n            vec2 rectLineNear=uRectLineNear;\n            vec2 rectLineFar=uRectLineFar;\n            vec4 rectLineFade=uRectLineFade;\n        \n            if(d<-max(rectLineNear.y, rectLineFar.y)){\n                return color;\n            }\n        \n            float distanceAll = (rectData.halfSize.x+rectData.halfSize.y)*2.0;\n            vec2 halfSize = rectData.halfSize;\n        \n            float ratio = mod(uAngle+rectData.halfSize.x/distanceAll*0.5+0.5,1.0);\n            vec2 dir_pos= normalize(rectData.pos);\n            vec2 dirAbs_pos = abs(dir_pos);\n            vec2 pos_n = min(vec2(dirAbs_pos.xy*halfSize.yx/max(vec2(EFFECT_PARAM_THRESHOLD),dirAbs_pos.yx)),halfSize)*sign(dir_pos);\n            vec2 halfSize_symobol = vec2(-halfSize.y,halfSize.x);\n            float flag = mix(-1.0,1.0, step(ratio,0.5))*dot(halfSize_symobol,pos_n);\n            float dis_point = distanceAll*min(ratio,1.0-ratio)*2.0;\n            float dis_pos = getDis(pos_n,halfSize);\n            float distance_near = mix(dis_point+dis_pos,abs(dis_point-dis_pos),step(0.,flag));\n            distance_near=min(2.*distanceAll-distance_near,distance_near);\n            float lineNearAlpha = uRectLineAlpha.x*smoothstep(rectLineFade.y*distanceAll, rectLineFade.x*distanceAll, distance_near);\n            float lineFarAlpha = uRectLineAlpha.y*smoothstep(rectLineFade.w*distanceAll, rectLineFade.z*distanceAll, distanceAll-distance_near);\n        \n            float lineNearSdf=smoothstep(-rectLineNear.y,-rectLineNear.x,d);\n            float lineFarSdf=smoothstep(-rectLineFar.y,-rectLineFar.x,d);\n        \n            if(uRectLinePara2 > EFFECT_PARAM_THRESHOLD){\n                lineNearSdf = pow(lineNearSdf, uRectLinePara1)*uRectLinePara2+(1.0-uRectLinePara2)*lineNearSdf;\n                lineFarSdf = pow(lineFarSdf, uRectLinePara1)*uRectLinePara2+(1.0-uRectLinePara2)*lineFarSdf;\n            }\n        \n            lineNearAlpha*=lineNearSdf;\n            lineFarAlpha*=lineFarSdf;\n        \n            float lineAlpha = clamp(lineNearAlpha+lineFarAlpha,0.,1.);\n        \n            vec4 rectLineColor = vec4(uRectLineColor, lineAlpha);\n            rectLineColor.rgb *= rectLineColor.a;\n        \n            vec4 reColor = vec4(0.0);\n            reColor.rgb = color.rgb*(1.0 - rectLineColor.a)+rectLineColor.rgb;\n            reColor.a = color.a*(1.0 - rectLineColor.a)+rectLineColor.a;\n            return reColor;\n        }\n    \n        vec4 main(vec2 fragCoord) {\n            //数据准备\n            float antiAliasing = u_commonArray[11];\n            CommonDataRect rectData;\n            rectData.halfResolution = vec2(u_commonArray[0], u_commonArray[1])*0.5;\n            // 将fragCoord转换为以矩形中心为原点的坐标系统\n            rectData.pos = vec2(fragCoord.x, u_commonArray[1]-fragCoord.y) - vec2(u_commonArray[2], u_commonArray[3]) - rectData.halfResolution;\n            rectData.halfSize =  vec2(u_commonArray[4], u_commonArray[5])*0.5;\n        \n            vec2 s = step(vec2(0.0), rectData.pos);\n            float rTop = mix(u_commonArray[6], u_commonArray[7], s.x);\n            float rBot = mix(u_commonArray[9], u_commonArray[8], s.x);\n            float r = mix(rTop, rBot, s.y);\n            rectData.coner =  r;\n        \n            rectData.weight = u_commonArray[10];\n            rectData.preCalcMinC = min(rectData.halfSize.x, rectData.halfSize.y);\n        \n            //形状计算\n            float d = 0.0;\n            float aaFactor = 1.0;\n    ");
            int i11 = iArr[cornerType.ordinal()];
            if (i11 == 1) {
                sb2.append("\n        d = RBoxConer(rectData.pos, rectData.halfSize, rectData.coner);\n    ");
            } else if (i11 == 2) {
                sb2.append("\n        d = sdBezierDistance(rectData.pos, rectData.halfSize, rectData.coner, rectData.weight);\n    ");
            } else if (i11 == 3) {
                sb2.append("\n        d = smoothSDF_D(rectData.pos, rectData.halfSize, rectData.coner, rectData.weight, aaFactor);\n    ");
            } else if (i11 == 4) {
                sb2.append("\n        float corner_min = min(rectData.coner, rectData.preCalcMinC);\n        d = sdSquircle(rectData.pos, rectData.halfSize, corner_min, rectData.coner, rectData.weight);\n    ");
            }
            sb2.append("\n         float aa = 1.0;\n            aa = mix(EPS, aa, aaFactor);\n            \n            float shape = 1.0 - smoothstep(-aa, aa, d);\n\n            if(shape<EFFECT_PARAM_THRESHOLD){\n                return vec4(0.0);\n            }\n        \n            //基础颜色\n            vec4 color = vec4(0.0);\n        \n            //内阴影\n            if(u_shadow>0.5){\n                color = blendShadowColor(rectData, color, d, fragCoord);\n            }\n           \n            //描边\n            if(u_edge>0.5){\n                color = blendEdge(rectData, color, d);\n            }\n        \n            return color*shape;\n        }\n    ");
            string = sb2.toString();
            kotlin.jvm.internal.j.f(string, "toString(...)");
            strArr2[iOrdinal] = string;
        }
        return new RuntimeShader(string);
    }

    public static h k(boolean z10) {
        IMonitor$RestrictionLevel iMonitor$RestrictionLevelR;
        boolean z11 = q8.a.c != ChannelMode.STANDALONE;
        h hVar = h.d;
        if (!z11 || (iMonitor$RestrictionLevelR = r(z10)) == IMonitor$RestrictionLevel.LOW) {
            return hVar;
        }
        return h.a("Performance", "restrictionLevel=" + iMonitor$RestrictionLevelR + ", skipBattery=" + z10 + ", details=" + q());
    }

    public static h0 m(int i9, int i10, MediaType mediaType, byte[] bArr) {
        kotlin.jvm.internal.j.g(bArr, "<this>");
        cg.b.c(bArr.length, i9, i10);
        return new h0(i10, i9, mediaType, bArr);
    }

    public static h0 n(String str, MediaType mediaType) {
        kotlin.jvm.internal.j.g(str, "<this>");
        Charset charset = c.f10965a;
        if (mediaType != null) {
            Charset charsetCharset$default = MediaType.charset$default(mediaType, null, 1, null);
            if (charsetCharset$default == null) {
                MediaType.Companion.getClass();
                mediaType = a0.b(mediaType + "; charset=utf-8");
            } else {
                charset = charsetCharset$default;
            }
        }
        byte[] bytes = str.getBytes(charset);
        kotlin.jvm.internal.j.f(bytes, "this as java.lang.String).getBytes(charset)");
        return m(0, bytes.length, mediaType, bytes);
    }

    public static Font o(FontFamily fontFamily, int i9) {
        FontStyle fontStyle = new FontStyle((i9 & 1) != 0 ? 700 : 400, (i9 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iP = p(fontStyle, font.getStyle());
        for (int i10 = 1; i10 < fontFamily.getSize(); i10++) {
            Font font2 = fontFamily.getFont(i10);
            int iP2 = p(fontStyle, font2.getStyle());
            if (iP2 < iP) {
                font = font2;
                iP = iP2;
            }
        }
        return font;
    }

    public static int p(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    public static String q() {
        u9.c cVar = x8.b.f13585e;
        return cVar != null ? cVar.d() : "unknown";
    }

    public static IMonitor$RestrictionLevel r(boolean z10) {
        e eVar;
        u9.c cVar = x8.b.f13585e;
        if (cVar == null) {
            return IMonitor$RestrictionLevel.LOW;
        }
        if (!z10) {
            return cVar.e();
        }
        if (q8.a.c == ChannelMode.STANDALONE) {
            return IMonitor$RestrictionLevel.LOW;
        }
        return (!cVar.d || (eVar = cVar.c) == null) ? cVar.f13295b.b() : eVar.d();
    }

    @Override // i4.b
    public /* bridge */ /* synthetic */ Object a(l lVar) {
        return null;
    }

    @Override // com.oplus.drs.base.util.ToLongFunction
    public long applyAsLong(Object obj) {
        int iIntValue;
        b9.e eVar = x8.b.c;
        MinCommonConfig minCommonConfig = eVar != null ? eVar.f2627g : null;
        if (minCommonConfig == null || (iIntValue = minCommonConfig.getPseudoPeriodMinutes().intValue()) <= 0) {
            return 300000L;
        }
        return ((long) iIntValue) * 60000;
    }

    @Override // l7.m
    public Object b(String str, Provider provider) {
        return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
    }

    @Override // com.oplus.drs.core.upload.gate.j
    public com.oplus.drs.core.upload.gate.b c(com.oplus.drs.core.upload.gate.b bVar) {
        int i9 = bVar.f7575b;
        if (i9 <= 0) {
            return null;
        }
        return new com.oplus.drs.core.upload.gate.b(bVar.f7574a, Math.max(0, i9 - 1));
    }

    @Override // com.heytap.msp.okipc.client.Converter
    public Object convert(Object obj) {
        byte[] bArr = (byte[]) obj;
        if (bArr == null) {
            return null;
        }
        return new String(bArr, StandardCharsets.UTF_8);
    }

    @Override // d8.b
    public float d() {
        return 1.0f;
    }

    @Override // d8.b
    public boolean e(float f3) {
        throw new IllegalStateException("not implemented");
    }

    @Override // me.a
    public String extApp() {
        StringBuilder sb2 = new StringBuilder("/");
        Context context = ke.a.f10835a;
        int i9 = com.platform.account.net.utils.a.f8410a;
        sb2.append(com.platform.account.net.utils.a.a(context, context.getPackageName()));
        sb2.append("/");
        sb2.append(ke.a.f10835a.getPackageName());
        return sb2.toString();
    }

    @Override // d8.b
    public float f() {
        return 0.0f;
    }

    @Override // me.a
    public String fromPkg(Context context) {
        return context.getPackageName();
    }

    @Override // me.a
    public int fromPkgVersion(Context context, String str) {
        return com.platform.account.net.utils.a.a(context, str);
    }

    @Override // d8.b
    public m8.b g() {
        throw new IllegalStateException("not implemented");
    }

    @Override // com.oplus.drs.base.util.Supplier, lf.a
    public Object get() {
        switch (this.f13203a) {
            case 11:
                return k.d() ? com.oplus.drs.core.schduler.d.c : com.oplus.drs.core.schduler.d.f7537b;
            default:
                List list = v3.j.c;
                return 4;
        }
    }

    @Override // io.protostuff.runtime.a
    public g h(Field field) {
        e1 e1Var = new e1(field, 4);
        field.setAccessible(true);
        return e1Var;
    }

    @Override // d8.b
    public boolean i(float f3) {
        return false;
    }

    @Override // me.a
    public String instantVerson() {
        return "";
    }

    @Override // d8.b
    public boolean isEmpty() {
        return true;
    }

    @Override // com.google.gson.internal.i
    public Object l() {
        switch (this.f13203a) {
            case 6:
                return new LinkedHashSet();
            case 7:
                return new ConcurrentSkipListMap();
            default:
                return new LinkedHashMap();
        }
    }

    @Override // com.heytap.msp.okipc.client.Callback
    public void onFailure(ICall iCall, Throwable th) {
        com.oplus.drs.rom.sdk.comm.log.c.c("IPCClientManager", "reportException: IPC call failed", th, new Object[0]);
    }

    @Override // com.heytap.msp.okipc.client.Callback
    public void onResponse(ICall iCall, Response response) {
        com.oplus.drs.rom.sdk.comm.log.c.e("IPCClientManager", "reportException: IPC call success", new Object[0]);
    }

    @Override // me.a
    public String pushId() {
        return null;
    }

    public void s(aa.g gVar, float f3) {
        q1.a aVar = (q1.a) ((Drawable) gVar.f195b);
        COUICardView cOUICardView = (COUICardView) gVar.c;
        boolean useCompatPadding = cOUICardView.getUseCompatPadding();
        boolean preventCornerOverlap = cOUICardView.getPreventCornerOverlap();
        if (f3 != aVar.f12615g || aVar.f12616h != useCompatPadding || aVar.f12617i != preventCornerOverlap) {
            aVar.f12615g = f3;
            aVar.f12616h = useCompatPadding;
            aVar.f12617i = preventCornerOverlap;
            aVar.b(null);
            aVar.invalidateSelf();
        }
        if (!cOUICardView.getUseCompatPadding()) {
            gVar.t(0, 0, 0, 0);
            return;
        }
        q1.a aVar2 = (q1.a) ((Drawable) gVar.f195b);
        float f10 = aVar2.f12615g;
        float f11 = aVar2.f12612b;
        int iCeil = (int) Math.ceil(q1.b.a(f10, f11, cOUICardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(q1.b.b(f10, f11, cOUICardView.getPreventCornerOverlap()));
        gVar.t(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // me.a
    public String userDeviceID() {
        return null;
    }

    public a() {
        this.f13203a = 28;
        new ConcurrentHashMap();
    }
}
