package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RuntimeShader;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Log;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.coui.appcompat.shadowedge.agsl.ShadowEdge$CornerType;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.R;
import java.io.IOException;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.SharingCommand;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.z8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0730z8 implements Qa, InterfaceC0371mc, Li, Tl, CoroutineContext.Key {
    public static C0730z8 c;
    public static C0730z8 d;
    public final /* synthetic */ int b;

    public /* synthetic */ C0730z8(int i) {
        this.b = i;
    }

    public static final RuntimeShader d(ShadowEdge$CornerType cornerType) {
        String[] strArr = Al.a;
        Intrinsics.checkNotNullParameter(cornerType, "cornerType");
        int iOrdinal = cornerType.ordinal();
        String[] strArr2 = Al.a;
        String string = strArr2[iOrdinal];
        if (string == null) {
            StringBuilder sb = new StringBuilder("\n       uniform float u_commonArray[12];\n        uniform float u_shadow;\n        uniform float u_shadowArray[16];\n        uniform float u_edge;\n        uniform float u_edgeArray[16];\n    \n       const float EPS = 1e-6;\n       const float EFFECT_PARAM_THRESHOLD = 0.001;\n    \n       struct CommonDataRect{\n            vec2 halfResolution;\n            vec2 pos;\n            vec2 halfSize;\n            float coner;\n            float weight;\n            float preCalcMinC;\n        };\n    \n        float getQuadrantValue(vec2 pos, vec4 values){\n            vec2 s = step(vec2(0.0), pos);\n            float valueTop = mix(values.x, values.y, s.x);\n            float valueBot = mix(values.w, values.z, s.x);\n            float value = mix(valueTop, valueBot, s.y);\n            return value;\n        }\n\n        float noise(vec2 p){\n            return fract(sin(dot(p.yx,vec2(79.1214,78.233)))*43760.5453);\n        }\n        \n        float softLight(float A,float B){\n            float l=B-(1.-2.*A)*B*(1.-B);\n            float h=B+(2.*A-1.)*(sqrt(B)-B);\n            return mix(l,h,step(.5,A));\n        }\n    ");
            int iOrdinal2 = cornerType.ordinal();
            if (iOrdinal2 == 0) {
                sb.append("\n        float RBoxConer(vec2 p,vec2 b, float r){\n            vec2 q=abs(p)-b+r;\n            return min(max(q.x,q.y),0.)+length(max(q,0.))-r;\n        }\n    ");
            } else if (iOrdinal2 == 1) {
                sb.append("\n        float RBoxConer(vec2 p,vec2 b, float r){\n            vec2 q=abs(p)-b+r;\n            return min(max(q.x,q.y),0.)+length(max(q,0.))-r;\n        }\n    \n        float cubicBezierDistance(vec2 p, vec2 p0, vec2 p1, vec2 p2, vec2 p3) {\n            // 将贝塞尔转换为幂基形式：B(t) = c0 + c1 t + c2 t^2 + c3 t^3\n            vec2 c0 = p0;\n            vec2 c1 = 3.0 * (p1 - p0);\n            vec2 c2 = 3.0 * (p2 - 2.0 * p1 + p0);\n            vec2 c3 = p3 - 3.0 * p2 + 3.0 * p1 - p0;\n        \n            float t = 0.5; // 初始值\n            for (int i = 0; i < 10; i++) {\n                vec2 Bt   = ((c3 * t + c2) * t + c1) * t + c0;\n                vec2 dBt  = (3.0 * c3 * t + 2.0 * c2) * t + c1;\n                vec2 ddBt = 6.0 * c3 * t + 2.0 * c2;\n                vec2 r    = Bt - p;\n                // E(t) = |B(t)-p|^2 的一阶、二阶导\n                float f1 = dot(dBt, r);\n                float f2 = dot(ddBt, r) + dot(dBt, dBt);\n                // 避免除零\n                float denom = max(f2, 1e-4);\n                t = clamp(t - f1 / denom, 0.0, 1.0);\n            }\n            vec2 Bt = ((c3 * t + c2) * t + c1) * t + c0;\n            vec2 re = Bt - p;\n        \n            // 计算曲线在最近点处的切线向量\n            vec2 tangent = (3.0 * c3 * t + 2.0 * c2) * t + c1;\n        \n            // 计算法向量（切线逆时针旋转90度）\n            vec2 normal = vec2(-tangent.y, tangent.x);\n        \n            // 归一化法向量\n            vec2 normalizedNormal = normalize(normal);\n        \n            // 计算有符号距离\n            float dis = length(re);\n            float signedDistance = dot(re, normalizedNormal) > 0.0 ? dis : -dis;\n        \n            return signedDistance ;\n        }\n\n        // 圆角矩形的 SDF（圆角由三次贝塞尔近似四分之一圆）\n        float sdBezierDistance(vec2 p, vec2 b, float coner, float weight) {\n            float sdf = 0.0;\n            float cc = coner;\n        \n            if(any(lessThanEqual(abs(p), b - cc)) || cc <= 0.01) {\n                sdf =  RBoxConer(p, b, cc);\n            }else{\n                float point  = max(cc*weight*0.5, EFFECT_PARAM_THRESHOLD);\n                sdf = cubicBezierDistance(abs(p)-b+cc,\n                                                vec2(cc, 0.0),\n                                                vec2(cc, point),\n                                                vec2(point, cc),\n                                                vec2(0.0, cc));\n            }\n            return sdf;\n        }\n    ");
            } else if (iOrdinal2 == 2) {
                sb.append("\n        const float DEFAULT_TRANSITION_PIXELS = 4.0;\n        const float kAbs = 1.0;\n        const float rRef = 80.0;\n        const float kMax = 26.6;\n        const float junctionXBand = 70.0;\n        const float junctionYBand = 60.0;\n        const float junctionPower = 1.0;\n        \n        float smoothAbs(float x, float k) {\n            return sqrt(x * x + k * k);\n        }\n\n        float smoothMaxSqrt(float a, float b, float k) {\n            float d = a - b;\n            return 0.5 * (a + b + sqrt(d * d + k * k));\n        }\n\n        float sdCapsule(vec2 pLocal, vec2 halfSize, inout float zoneCap, inout float transitionPixels) {\n            bool isVertical = halfSize.x < halfSize.y;\n            vec2 hs = isVertical ? halfSize.yx : halfSize;\n            vec2 pl = isVertical ? pLocal.yx : pLocal;\n\n            vec2 q = vec2(smoothAbs(pl.x, kAbs), smoothAbs(pl.y, kAbs));\n            float r = hs.y;\n            float a = max(hs.x - r, 0.0);\n\n            zoneCap = abs(pl.x) - a;\n\n            // float scale = r / max(rRef, 1e-3);\n            float scale = r * 0.0125;\n            float kMaxEff = kMax * scale;\n            float xBandEff = junctionXBand * scale;\n            float yBandEff = junctionYBand * scale;\n\n            transitionPixels = max(DEFAULT_TRANSITION_PIXELS, xBandEff);\n\n            float s = q.x - a;\n            float xHard = max(s, 0.0);\n            float xSoft = (kMaxEff > 0.0) ? smoothMaxSqrt(s, 0.0, kMaxEff) : xHard;\n            float wx = 1.0 - smoothstep(0.0, max(xBandEff, 1e-3), abs(s));\n            float wy = smoothstep(r - max(yBandEff, 1e-3), r, q.y);\n            // float w = pow(clamp(wx * wy, 0.0, 1.0), junctionPower);\n            float w = clamp(wx * wy, 0.0, 1.0);\n            float x = mix(xHard, xSoft, w);\n            return length(vec2(x, q.y)) - r;\n        }\n\n        float powFast(float x, float n) {\n            // 保护极小值，防止 log2(0)\n            x = max(x, 1e-8);\n            return exp2(log2(x) * n);\n        }\n\n        float lpNorm(vec2 v, float n) {\n            v = abs(v);\n            float m = max(v.x, v.y);\n            if (m < 1e-8) return 0.0;\n            vec2 u = v / m;\n            float s = powFast(u.x, n) + powFast(u.y, n);\n            return m * exp2(log2(max(s, EPS)) / n);\n        }\n\n        float lpNorm4(vec2 v) {\n            v = abs(v);\n            vec2 v2 = v * v;\n            vec2 v4 = v2 * v2;\n            return sqrt(sqrt(max(v4.x + v4.y, 0.0)));\n        }\n\n        float sdRoundRect(vec2 p, vec2 halfSize, float r, float n, inout vec2 q) {\n            q = abs(p) - halfSize + vec2(r);\n            float nClamped = max(n, 2.0);\n            float dCorner = (abs(nClamped - 4.0) < 1e-3) ? lpNorm4(max(q, 0.0)) : lpNorm(max(q, 0.0), nClamped);\n            if (q.x > 0.0 && q.y > 0.0) return dCorner - r;\n            else return max(q.x, q.y) - r;\n        }\n\n\n        float smoothSDF_D(vec2 p, vec2 b, float corner, float weight, inout float aaFactor){\n            float rectSdf = 0.0;\n            float d_corner_zone = 0.0;\n            vec2 q_rect = vec2(0.0, 0.0);\n            float transitionPixels = DEFAULT_TRANSITION_PIXELS; // 默认过渡像素\n\n            if (weight  < 2.0) {\n                float zoneCap = 0.0;\n                if(weight  > 1.005){\n                    float t = smoothstep(2.0, 1.0, weight);\n                    float d_G2 = sdRoundRect( p, b, corner, 2.0, q_rect);\n                    float zone_G2 = min(q_rect.x, q_rect.y);\n\n                    float d_Capsule = sdCapsule( p, b, zoneCap, transitionPixels);\n                    rectSdf = mix(d_G2, d_Capsule, t);\n                    d_corner_zone = mix(zone_G2, zoneCap, t);\n                }\n                else\n                {\n                    rectSdf = sdCapsule( p, b, zoneCap, transitionPixels);\n                    d_corner_zone = zoneCap;\n                }\n            } else {\n                rectSdf = sdRoundRect( p, b, corner, weight, q_rect);\n                d_corner_zone = min(q_rect.x, q_rect.y);\n            }\n            // 计算抗锯齿因子 (注意区间：从直线区走向圆角区)\n            aaFactor = smoothstep(-transitionPixels - 2.0, -transitionPixels * 0.2, d_corner_zone);\n            return rectSdf;\n        }\n    ");
            } else if (iOrdinal2 == 3) {
                sb.append("\n        float RBoxConer(vec2 p,vec2 b, float r){\n            vec2 q=abs(p)-b+r;\n            return min(max(q.x,q.y),0.)+length(max(q,0.))-r;\n        }\n    \n        float approx_sdSquircle(vec2 p, float n){\n            // symmetries\n            p = abs(p); // if( p.y>p.x ) p=p.yx;\n            float w = pow(p.x,n) + pow(p.y,n);\n        \n            // linearlized implicit (taylor)\n            float b = 2.0*n-2.0;\n            float a = 1.0-1.0/n;\n            return (w-pow(w,a)) * inversesqrt(pow(p.x,b)+pow(p.y,b));\n        }\n        \n        float opSmoothIntersectionOne(float d1,float d2){\n            float h=clamp(.5-.5*(d2-d1),0.,1.);\n            return mix(d2,d1,h) + h*(1.-h);\n        }\n        \n        vec2 sdRoundedBoxMerge(vec2 p,  vec2 b,  float cr){\n            vec2 q1 = abs(p)-b;\n            float r1 = min(max(q1.x,q1.y),0.0) + length(max(q1,0.0));\n            vec2 q2 = q1 + cr;\n            float r2 = min(max(q2.x,q2.y),0.0) + length(max(q2,0.0)) - cr;\n            float h=clamp(.5-.5*(r2-r1),0.,1.);\n            return vec2(mix(r2,r1,h)+h*(1.-h), r2);\n        }\n        \n        vec2 getPreCalcMA(vec2 halfSize) {\n            float halfSizeX = halfSize.x;\n            float halfSizeY = halfSize.y;\n            float maX = 0.0;\n            float maY = 0.0;\n            if (halfSizeX > halfSizeY) {\n                maX = halfSizeX;\n                maY = halfSizeY * 0.5;\n            } else {\n                maX = halfSizeX * 0.5;\n                maY = halfSizeY;\n            }\n            return vec2(maX, maY);\n        }\n        \n        float sdSquircle(vec2 p, vec2 b, float cc, float corner, float weight) {\n            float sdf = 0.0;\n            float sc =  cc + weight * cc;\n            float rbRes = 0.0;\n        \n            if(any(lessThanEqual(abs(p), b - sc)) || cc <= 0.01) {\n                vec2 res = sdRoundedBoxMerge(p, b, cc);\n                sdf = res.x;\n                rbRes = res.y;\n            } else {\n                vec2 sp = (abs(p) - b + sc) / sc;\n                float angle = abs(atan(sp.y, sp.x) - 0.785398); // 0.785398 for 45 degree\n                float preCalcN1Delta = 3.02 + weight * 2.44;\n                float preCalcN2Delta = 2.05 + weight * 2.44;\n                // Convert angle from radians to degrees: 22.0 degrees = 0.383972 radians, 0.0 degrees = 0.0 radians\n                float sn = mix(preCalcN1Delta, preCalcN2Delta, smoothstep(0.383972, 0.0, angle));\n                sdf = approx_sdSquircle(sp, sn) * sc;\n                rbRes = RBoxConer(p, b, cc);\n                sdf = opSmoothIntersectionOne(sdf, rbRes);\n            }\n            if((corner) == min(b.x, b.y)) {\n                float sdfRect = RBoxConer(p, getPreCalcMA(b), 0.0);\n                sdf = min(max(sdfRect, rbRes), sdf);\n            }\n            // return smoothstep(0.0, -antiAliasing, sdf);\n            return sdf;\n        }\n    ");
            }
            sb.append("\n        vec4 blendShadowColor(CommonDataRect rectData, vec4 color, float d, vec2 fragCoord){\n        \n            vec3 uFadeColor = vec3(u_shadowArray[0], u_shadowArray[1], u_shadowArray[2]);\n                vec3 uFadeAlpha = vec3(u_shadowArray[3], u_shadowArray[4], u_shadowArray[5]);\n                float uFadeIn = u_shadowArray[6];\n                vec2 uFadeOffset = vec2(u_shadowArray[7], u_shadowArray[8]);\n                vec2 uFadeScale = vec2(u_shadowArray[9], u_shadowArray[10]);\n                float uFadeInPara1 =  u_shadowArray[11];\n                float uFadeInPara2 =  u_shadowArray[12];\n                float uFadeOut = u_shadowArray[13];\n                float uFadeOutPara1 =  u_shadowArray[14];\n                float uFadeOutPara2 = u_shadowArray[15];\n        \n                vec2 fadeConer;\n                fadeConer.y = min(rectData.preCalcMinC, max(uFadeOut*1.2, rectData.coner));\n                float fadeAlpha = 0.0;\n    ");
            int iOrdinal3 = cornerType.ordinal();
            if (iOrdinal3 == 0) {
                sb.append("\n                if(any(greaterThan(uFadeAlpha.xy, vec2(EFFECT_PARAM_THRESHOLD)))){\n                    vec2 pos_new = (rectData.pos-uFadeOffset);\n                    fadeConer.x = getQuadrantValue(pos_new, vec4(u_commonArray[6],u_commonArray[7],u_commonArray[8],u_commonArray[9]));\n                    float fadeLine = uFadeIn*-1.0;\n                    float fadeSdf = fadeLine;\n                    vec2 halfSizeFade = rectData.halfSize*uFadeScale;\n                    fadeConer.x = min(min(halfSizeFade.x, halfSizeFade.y), max(uFadeIn*1.2, fadeConer.x));\n                    if(any(greaterThan(abs(pos_new), halfSizeFade - vec2(fadeConer.x)))){\n                        fadeSdf = RBoxConer(pos_new, halfSizeFade, fadeConer.x);\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeInPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeInPara1)*uFadeInPara2+(1.0-uFadeInPara2)*alpha;\n                        }\n                        alpha = alpha*(uFadeAlpha.x-uFadeAlpha.y) + uFadeAlpha.y;\n                        fadeAlpha = alpha;\n                    }else{\n                        fadeAlpha = uFadeAlpha.y;\n                    }\n                }\n    \n                if(uFadeAlpha.z>EFFECT_PARAM_THRESHOLD){\n                    float fadeLine =  uFadeOut *-1.0;\n                    float fadeSdf = fadeLine;\n                    if(any(greaterThan(abs(rectData.pos), rectData.halfSize - vec2(fadeConer.y)))){\n                        if(abs(fadeConer.y - rectData.coner) < EFFECT_PARAM_THRESHOLD){\n                            fadeSdf = d;\n                        }else{\n                            fadeSdf = RBoxConer(rectData.pos, rectData.halfSize, fadeConer.y);\n                        }\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeOutPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeOutPara1)*uFadeOutPara2+(1.0-uFadeOutPara2)*alpha;\n                        }\n                        alpha *= uFadeAlpha.z;\n                        fadeAlpha = mix(fadeAlpha, 1.0,alpha);\n                    }\n                }\n    ");
            } else if (iOrdinal3 == 1) {
                sb.append("\n                if(any(greaterThan(uFadeAlpha.xy, vec2(EFFECT_PARAM_THRESHOLD)))){\n                    vec2 pos_new = (rectData.pos-uFadeOffset);\n                    fadeConer.x = getQuadrantValue(pos_new, vec4(u_commonArray[6],u_commonArray[7],u_commonArray[8],u_commonArray[9]));\n                    float fadeLine = uFadeIn*-1.0;\n                    float fadeSdf = fadeLine;\n                    vec2 halfSizeFade = rectData.halfSize*uFadeScale;\n                    fadeConer.x = min(min(halfSizeFade.x, halfSizeFade.y), max(uFadeIn*1.2, fadeConer.x));\n                    if(any(greaterThan(abs(pos_new), halfSizeFade - vec2(fadeConer.x)))){\n                        fadeSdf = sdBezierDistance(pos_new, halfSizeFade, fadeConer.x, rectData.weight);\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeInPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeInPara1)*uFadeInPara2+(1.0-uFadeInPara2)*alpha;\n                        }\n                        alpha = alpha*(uFadeAlpha.x-uFadeAlpha.y) + uFadeAlpha.y;\n                        fadeAlpha = alpha;\n                    }else{\n                        fadeAlpha = uFadeAlpha.y;\n                    }\n                }\n    \n                if(uFadeAlpha.z>EFFECT_PARAM_THRESHOLD){\n                    float fadeLine =  uFadeOut *-1.0;\n                    float fadeSdf = fadeLine;\n                    if(any(greaterThan(abs(rectData.pos), rectData.halfSize - vec2(fadeConer.y)))){\n                        if(abs(fadeConer.y - rectData.coner) < EFFECT_PARAM_THRESHOLD){\n                            fadeSdf = d;\n                        }else{\n                            fadeSdf = sdBezierDistance(rectData.pos, rectData.halfSize, fadeConer.y, rectData.weight);\n                        }\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeOutPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeOutPara1)*uFadeOutPara2+(1.0-uFadeOutPara2)*alpha;\n                        }\n                        alpha *= uFadeAlpha.z;\n                        fadeAlpha = mix(fadeAlpha, 1.0,alpha);\n                    }\n                }\n    ");
            } else if (iOrdinal3 == 2) {
                sb.append("\n                if(any(greaterThan(uFadeAlpha.xy, vec2(EFFECT_PARAM_THRESHOLD)))){\n                    vec2 pos_new = (rectData.pos-uFadeOffset);\n                    fadeConer.x = getQuadrantValue(pos_new, vec4(u_commonArray[6],u_commonArray[7],u_commonArray[8],u_commonArray[9]));\n                    float fadeLine = uFadeIn*-1.0;\n                    float fadeSdf = fadeLine;\n                    vec2 halfSizeFade = rectData.halfSize*uFadeScale;\n                    fadeConer.x = min(min(halfSizeFade.x, halfSizeFade.y), max(uFadeIn*1.2, fadeConer.x));\n                    if(rectData.weight<2.0 || any(greaterThan(abs(pos_new), halfSizeFade - vec2(fadeConer.x)))){\n                        float aaFactor = 1.0;\n                        fadeSdf = smoothSDF_D(pos_new, halfSizeFade, fadeConer.x, rectData.weight, aaFactor);\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeInPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeInPara1)*uFadeInPara2+(1.0-uFadeInPara2)*alpha;\n                        }\n                        alpha = alpha*(uFadeAlpha.x-uFadeAlpha.y) + uFadeAlpha.y;\n                        fadeAlpha = alpha;\n                    }else{\n                        fadeAlpha = uFadeAlpha.y;\n                    }\n                }\n    \n                if(uFadeAlpha.z>EFFECT_PARAM_THRESHOLD){\n                    float fadeLine =  uFadeOut *-1.0;\n                    float fadeSdf = fadeLine;\n                    if(rectData.weight<2.0 || any(greaterThan(abs(rectData.pos), rectData.halfSize - vec2(fadeConer.y)))){\n                        if(abs(fadeConer.y - rectData.coner) < EFFECT_PARAM_THRESHOLD){\n                            fadeSdf = d;\n                        }else{\n                            float aaFactor = 1.0;\n                            fadeSdf = smoothSDF_D(rectData.pos, rectData.halfSize, fadeConer.y, rectData.weight, aaFactor);\n                        }\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeOutPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeOutPara1)*uFadeOutPara2+(1.0-uFadeOutPara2)*alpha;\n                        }\n                        alpha *= uFadeAlpha.z;\n                        fadeAlpha = mix(fadeAlpha, 1.0,alpha);\n                    }\n                }\n    ");
            } else if (iOrdinal3 == 3) {
                sb.append("\n                if(any(greaterThan(uFadeAlpha.xy, vec2(EFFECT_PARAM_THRESHOLD)))){\n                    vec2 pos_new = (rectData.pos-uFadeOffset);\n                    fadeConer.x = getQuadrantValue(pos_new, vec4(u_commonArray[6],u_commonArray[7],u_commonArray[8],u_commonArray[9]));\n                    float fadeLine = uFadeIn*-1.0;\n                    float fadeSdf = fadeLine;\n                    vec2 halfSizeFade = rectData.halfSize*uFadeScale;\n                    fadeConer.x = min(min(halfSizeFade.x, halfSizeFade.y), max(uFadeIn*1.2, fadeConer.x));\n                    if(any(greaterThan(abs(pos_new), halfSizeFade - vec2(fadeConer.x)))){\n                        float corner_min = min(fadeConer.x, rectData.preCalcMinC);\n                        fadeSdf = sdSquircle(pos_new, halfSizeFade, corner_min, fadeConer.x, rectData.weight);\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeInPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeInPara1)*uFadeInPara2+(1.0-uFadeInPara2)*alpha;\n                        }\n                        alpha = alpha*(uFadeAlpha.x-uFadeAlpha.y) + uFadeAlpha.y;\n                        fadeAlpha = alpha;\n                    }else{\n                        fadeAlpha = uFadeAlpha.y;\n                    }\n                }\n    \n                if(uFadeAlpha.z>EFFECT_PARAM_THRESHOLD){\n                    float fadeLine =  uFadeOut *-1.0;\n                    float fadeSdf = fadeLine;\n                    if(any(greaterThan(abs(rectData.pos), rectData.halfSize - vec2(fadeConer.y)))){\n                        if(abs(fadeConer.y - rectData.coner) < EFFECT_PARAM_THRESHOLD){\n                            fadeSdf = d;\n                        }else{\n                            float corner_min = min(fadeConer.y, rectData.preCalcMinC);\n                            fadeSdf = sdSquircle(rectData.pos, rectData.halfSize, corner_min, fadeConer.y, rectData.weight);\n                        }\n                        float alpha = smoothstep(fadeLine,0.0,fadeSdf);\n                        if(uFadeOutPara2>EFFECT_PARAM_THRESHOLD){\n                            alpha = pow(alpha, uFadeOutPara1)*uFadeOutPara2+(1.0-uFadeOutPara2)*alpha;\n                        }\n                        alpha *= uFadeAlpha.z;\n                        fadeAlpha = mix(fadeAlpha, 1.0,alpha);\n                    }\n                }\n    ");
            }
            sb.append("\n                vec2 uv_pos=fragCoord.xy*0.013;\n                float n=clamp((noise(uv_pos)-.5)*0.01+.5,0.,1.);\n                fadeAlpha=clamp(softLight(n,fadeAlpha),0.0,1.0);\n\n                vec4 fadeColor = vec4(uFadeColor, fadeAlpha);\n                fadeColor.rgb *= fadeColor.a;\n\n                vec4 reColor = vec4(0.0);\n                reColor.rgb = color.rgb*(1.0 - fadeColor.a)+fadeColor.rgb;\n                reColor.a = color.a*(1.0 - fadeColor.a)+fadeColor.a;\n                return reColor;\n        }\n    \n    float getDis(vec2 pos,vec2 halfsize){\n            vec2 rect=abs(pos-halfsize);\n            return rect.x+rect.y;\n        }\n\n    vec4 blendEdge(CommonDataRect rectData, vec4 color, float d){\n        \n            vec3 uRectLineColor = vec3(u_edgeArray[0], u_edgeArray[1], u_edgeArray[2]);\n            vec2 uRectLineNear = vec2(u_edgeArray[3], u_edgeArray[4]);\n//                        vec2 uRectLineNear = vec2(0.0, 1.0);\n            vec2 uRectLineFar = vec2(u_edgeArray[5], u_edgeArray[6]);\n//                        vec2 uRectLineFar = vec2(0.0, 1.0);\n            vec2 uRectLineAlpha = vec2(u_edgeArray[7], u_edgeArray[8]);\n            vec4 uRectLineFade = vec4(u_edgeArray[9], u_edgeArray[10], u_edgeArray[11], u_edgeArray[12]);\n            float uAngle = u_edgeArray[13];\n            float uRectLinePara1 = u_edgeArray[14];\n            float uRectLinePara2 = u_edgeArray[15];\n        \n            vec2 rectLineNear=uRectLineNear;\n            vec2 rectLineFar=uRectLineFar;\n            vec4 rectLineFade=uRectLineFade;\n        \n            if(d<-max(rectLineNear.y, rectLineFar.y)){\n                return color;\n            }\n        \n            float distanceAll = (rectData.halfSize.x+rectData.halfSize.y)*2.0;\n            vec2 halfSize = rectData.halfSize;\n        \n            float ratio = mod(uAngle+rectData.halfSize.x/distanceAll*0.5+0.5,1.0);\n            vec2 dir_pos= normalize(rectData.pos);\n            vec2 dirAbs_pos = abs(dir_pos);\n            vec2 pos_n = min(vec2(dirAbs_pos.xy*halfSize.yx/max(vec2(EFFECT_PARAM_THRESHOLD),dirAbs_pos.yx)),halfSize)*sign(dir_pos);\n            vec2 halfSize_symobol = vec2(-halfSize.y,halfSize.x);\n            float flag = mix(-1.0,1.0, step(ratio,0.5))*dot(halfSize_symobol,pos_n);\n            float dis_point = distanceAll*min(ratio,1.0-ratio)*2.0;\n            float dis_pos = getDis(pos_n,halfSize);\n            float distance_near = mix(dis_point+dis_pos,abs(dis_point-dis_pos),step(0.,flag));\n            distance_near=min(2.*distanceAll-distance_near,distance_near);\n            float lineNearAlpha = uRectLineAlpha.x*smoothstep(rectLineFade.y*distanceAll, rectLineFade.x*distanceAll, distance_near);\n            float lineFarAlpha = uRectLineAlpha.y*smoothstep(rectLineFade.w*distanceAll, rectLineFade.z*distanceAll, distanceAll-distance_near);\n        \n            float lineNearSdf=smoothstep(-rectLineNear.y,-rectLineNear.x,d);\n            float lineFarSdf=smoothstep(-rectLineFar.y,-rectLineFar.x,d);\n        \n            if(uRectLinePara2 > EFFECT_PARAM_THRESHOLD){\n                lineNearSdf = pow(lineNearSdf, uRectLinePara1)*uRectLinePara2+(1.0-uRectLinePara2)*lineNearSdf;\n                lineFarSdf = pow(lineFarSdf, uRectLinePara1)*uRectLinePara2+(1.0-uRectLinePara2)*lineFarSdf;\n            }\n        \n            lineNearAlpha*=lineNearSdf;\n            lineFarAlpha*=lineFarSdf;\n        \n            float lineAlpha = clamp(lineNearAlpha+lineFarAlpha,0.,1.);\n        \n            vec4 rectLineColor = vec4(uRectLineColor, lineAlpha);\n            rectLineColor.rgb *= rectLineColor.a;\n        \n            vec4 reColor = vec4(0.0);\n            reColor.rgb = color.rgb*(1.0 - rectLineColor.a)+rectLineColor.rgb;\n            reColor.a = color.a*(1.0 - rectLineColor.a)+rectLineColor.a;\n            return reColor;\n        }\n    \n        vec4 main(vec2 fragCoord) {\n            //数据准备\n            float antiAliasing = u_commonArray[11];\n            CommonDataRect rectData;\n            rectData.halfResolution = vec2(u_commonArray[0], u_commonArray[1])*0.5;\n            // 将fragCoord转换为以矩形中心为原点的坐标系统\n            rectData.pos = vec2(fragCoord.x, u_commonArray[1]-fragCoord.y) - vec2(u_commonArray[2], u_commonArray[3]) - rectData.halfResolution;\n            rectData.halfSize =  vec2(u_commonArray[4], u_commonArray[5])*0.5;\n        \n            vec2 s = step(vec2(0.0), rectData.pos);\n            float rTop = mix(u_commonArray[6], u_commonArray[7], s.x);\n            float rBot = mix(u_commonArray[9], u_commonArray[8], s.x);\n            float r = mix(rTop, rBot, s.y);\n            rectData.coner =  r;\n        \n            rectData.weight = u_commonArray[10];\n            rectData.preCalcMinC = min(rectData.halfSize.x, rectData.halfSize.y);\n        \n            //形状计算\n            float d = 0.0;\n            float aaFactor = 1.0;\n    ");
            int iOrdinal4 = cornerType.ordinal();
            if (iOrdinal4 == 0) {
                sb.append("\n        d = RBoxConer(rectData.pos, rectData.halfSize, rectData.coner);\n    ");
            } else if (iOrdinal4 == 1) {
                sb.append("\n        d = sdBezierDistance(rectData.pos, rectData.halfSize, rectData.coner, rectData.weight);\n    ");
            } else if (iOrdinal4 == 2) {
                sb.append("\n        d = smoothSDF_D(rectData.pos, rectData.halfSize, rectData.coner, rectData.weight, aaFactor);\n    ");
            } else if (iOrdinal4 == 3) {
                sb.append("\n        float corner_min = min(rectData.coner, rectData.preCalcMinC);\n        d = sdSquircle(rectData.pos, rectData.halfSize, corner_min, rectData.coner, rectData.weight);\n    ");
            }
            sb.append("\n         float aa = 1.0;\n            aa = mix(EPS, aa, aaFactor);\n            \n            float shape = 1.0 - smoothstep(-aa, aa, d);\n\n            if(shape<EFFECT_PARAM_THRESHOLD){\n                return vec4(0.0);\n            }\n        \n            //基础颜色\n            vec4 color = vec4(0.0);\n        \n            //内阴影\n            if(u_shadow>0.5){\n                color = blendShadowColor(rectData, color, d, fragCoord);\n            }\n           \n            //描边\n            if(u_edge>0.5){\n                color = blendEdge(rectData, color, d);\n            }\n        \n            return color*shape;\n        }\n    ");
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            strArr2[iOrdinal] = string;
        }
        return new RuntimeShader(string);
    }

    public static C0702y8 f(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new C0702y8(httpURLConnection);
    }

    public static Font g(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : VibrateUtils.STRENGTH_OFFSET, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iK = k(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int iK2 = k(fontStyle, font2.getStyle());
            if (iK2 < iK) {
                font = font2;
                iK = iK2;
            }
        }
        return font;
    }

    public static int k(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    public static Path m(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return path;
    }

    public static boolean q(C9 c9, Editable editable, int i, int i2, boolean z) {
        int iMin;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int iMax = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z2) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z2) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z2 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i2, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z3) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    iMin = Math.min(selectionEnd + i2, editable.length());
                }
                Io[] ioArr = (Io[]) editable.getSpans(selectionStart, iMin, Io.class);
                if (ioArr != null && ioArr.length > 0) {
                    for (Io io : ioArr) {
                        int spanStart = editable.getSpanStart(io);
                        int spanEnd = editable.getSpanEnd(io);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    c9.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    c9.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    private final void r() {
    }

    private final void s(int i, Serializable serializable) {
    }

    @Override // com.oplus.systemui.plugins.r8.Li
    public void a(int i, Serializable serializable) {
        String str;
        switch (this.b) {
            case 16:
                break;
            default:
                switch (i) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case 3:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case 6:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i == 6 || i == 7 || i == 8) {
                    Log.e("ProfileInstaller", str, (Throwable) serializable);
                } else {
                    Log.d("ProfileInstaller", str);
                }
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Li
    public void b() {
        switch (this.b) {
            case 16:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Tl
    public Qa c(Rm rm) {
        return new C0730z8(6);
    }

    public void e(RectF rect, C0241hl state) {
        float fA;
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(state, "state");
        com.coui.appcompat.seekbar.core.b seekBar = state.U;
        if (seekBar == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        float seekBarWidth = seekBar.getSeekBarWidth();
        float fP = p(seekBar);
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        int seekBarCenterY = seekBar.getSeekBarCenterY();
        float fD = AbstractC0594uc.d(state.o, 0.0f, 1.0f);
        if (state.O) {
            fP = seekBar.getWidth() / 2;
            if (state.H) {
                fD -= 0.5f;
                f = fP - (fD * seekBarWidth);
                fA = fP;
                fP = f;
            } else {
                fA = com.heytap.log.a.a(fD, 0.5f, seekBarWidth, fP);
                f = fA;
            }
        } else if (state.H) {
            fP += seekBarWidth;
            f = fP - (fD * seekBarWidth);
            fA = fP;
            fP = f;
        } else {
            fA = (fD * seekBarWidth) + fP;
            f = fA;
        }
        state.G = f;
        Intrinsics.checkNotNullParameter(state, "state");
        float f3 = seekBarCenterY;
        float f4 = 2;
        float f5 = (state.z / f4) - 0.0f;
        float f6 = f3 - f5;
        float f7 = f3 + f5;
        if (state.O && fP > fA) {
            if (state.H) {
                if (state.M) {
                    fA = (fA - 0.0f) + 0.0f;
                    fP = (fP - 0.0f) + 0.0f;
                }
            } else if (state.M) {
                fA = (fA - 0.0f) + 0.0f;
                fP = (fP + 0.0f) - 0.0f;
            }
            f2 = fP;
            fP = fA;
        } else if (!state.M) {
            f2 = fA;
        } else if (state.H) {
            fP = (fP - 0.0f) + 0.0f;
            f2 = (fA - 0.0f) + 0.0f;
        } else {
            fP = (fP - 0.0f) + 0.0f;
            f2 = (fA + 0.0f) - 0.0f;
        }
        if (state.P) {
            float f8 = state.r / f4;
            fP -= f8;
            f2 += f8;
        }
        if (state.M) {
            state.G = f + (state.H ? -0.0f : 0.0f);
        }
        rect.set(fP, f6, f2, f7);
    }

    public Context h() {
        Context context = j().a;
        if (context != null) {
            return context;
        }
        throw new NullPointerException("Static sdk not init");
    }

    public com.pantanal.fundation.internal.track.a i() {
        com.pantanal.fundation.internal.track.a aVar;
        com.pantanal.fundation.internal.track.a aVar2 = com.pantanal.fundation.internal.track.a.g;
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (this) {
            aVar = com.pantanal.fundation.internal.track.a.g;
            if (aVar == null) {
                aVar = new com.pantanal.fundation.internal.track.a();
                com.pantanal.fundation.internal.track.a.g = aVar;
            }
        }
        return aVar;
    }

    public com.pantanal.server.content.sdk.a j() {
        com.pantanal.server.content.sdk.a aVar;
        com.pantanal.server.content.sdk.a aVar2 = com.pantanal.server.content.sdk.a.k;
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (this) {
            aVar = com.pantanal.server.content.sdk.a.k;
            if (aVar == null) {
                aVar = new com.pantanal.server.content.sdk.a();
                com.pantanal.server.content.sdk.a.k = aVar;
            }
        }
        return aVar;
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public Object l(Ra ra, Continuation continuation) {
        Object objA = ra.a(SharingCommand.b, continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.a;
    }

    public float p(com.coui.appcompat.seekbar.core.b seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        return seekBar.getStart() + seekBar.getState().E;
    }

    public CharSequence t(Preference preference) {
        switch (this.b) {
            case 1:
                EditTextPreference editTextPreference = (EditTextPreference) preference;
                editTextPreference.getClass();
                if (TextUtils.isEmpty(null)) {
                    return editTextPreference.b.getString(R.string.not_set);
                }
                return null;
            default:
                ListPreference listPreference = (ListPreference) preference;
                listPreference.getClass();
                if (TextUtils.isEmpty(null)) {
                    return listPreference.b.getString(R.string.not_set);
                }
                return null;
        }
    }

    public String toString() {
        switch (this.b) {
            case 22:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }

    public C0730z8() {
        this.b = 29;
        new ConcurrentHashMap();
    }
}
