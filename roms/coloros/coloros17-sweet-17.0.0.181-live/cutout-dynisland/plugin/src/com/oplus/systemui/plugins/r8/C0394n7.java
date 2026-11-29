package com.oplus.systemui.plugins.r8;

import android.graphics.RuntimeShader;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.n7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0394n7 {
    public float C;
    public final RuntimeShader a = new RuntimeShader("\n         // @Vec2(u_resolution, 1.0) = [800, 600]\n         uniform float2 u_resolution;\n \n         // @Vec3(u_startColor, 0.01) = [1.0, 1.0, 1.0]\n         uniform float3 u_startColor;\n         // @Vec3(u_endColor, 0.01) = [1.0, 1.0, 1.0]\n         uniform float3 u_endColor;\n \n         // Group 1: Progress & Height Parameters\n         // @Vec4(u_progressHeightParams) = [process, rectWidth, height, heightFalloff]\n         uniform float4 u_progressHeightParams;\n \n         // Group 2: Basic Parameters\n         // @Vec4(u_basicParams) = [density, alpha, anti, threshold]\n         uniform float4 u_basicParams;\n \n         // Group 3: Alpha & Spot Parameters\n         // @Vec4(u_alphaParams) = [alpha1, alpha2, w0, spotRadius]\n         uniform float4 u_alphaParams;\n \n         // Group 4: Cone & Falloff Parameters\n         // @Vec4(u_coneParams) = [coneK, second_coneK, axialFalloff, radialFalloff]\n         uniform float4 u_coneParams;\n \n         // Group 5: Misc Parameters\n         // @Vec4(u_miscParams) = [lightBlendMode, is_RTL, reserved, reserved]\n         uniform float4 u_miscParams;\n \n         const float TO_POINT = 0.003921;  // 1.0 / 255.0\n \n         float3 blendPlusLighter(float3 base, float3 blend) {\n             return min(float3(1.0), base + blend);\n         }\n         float4 getBloom(float2 q, float coneK, float alpha1, float2 fragCoord) {\n             // 4. 光轴距离和圆形衰减计算（提前计算共用值）\n             float u_height = u_progressHeightParams.z;\n             float u_heightFalloff = u_progressHeightParams.w;\n             float u_alpha = u_basicParams.y;\n             float w0 = u_alphaParams.z;\n             float u_spotRadius = u_alphaParams.w;\n             float radialFalloff = u_coneParams.w;\n             float axialFalloff = u_coneParams.z;\n             float u_rectWidth = u_progressHeightParams.y;\n             float u_process = u_progressHeightParams.x;\n \n             float xp = max(-q.x, 0.0);\n             float feather = u_spotRadius;\n             float w0_px = w0 * feather;\n \n             // 5. 光锥宽度（去除不必要的 step + mix 分支）\n             float wCone = coneK * xp + w0_px;\n             float w = mix(w0_px, wCone, step(0.0, xp));  // 简化条件分支\n \n             // 6. 边缘遮罩\n             float abs_y = abs(q.y);\n             float d = abs_y - w;\n             float edgeMask = 1.0 - smoothstep(0.0, feather * 2.0, d);\n \n             // 7. 径向衰减（合并除法和 exp）\n             float rNorm = abs_y / (w + 1e-4);\n             float radial = exp(-radialFalloff * rNorm * rNorm);\n \n             // 轴向衰减（基于像素距离，使用 spotRadius 归一化）\n             float xpNorm = xp / feather;  // 归一化到 0-1 范围\n             float axial = exp(-axialFalloff * xpNorm);\n \n             // 8. 高度衰减（预计算公共部分）\n             // float2 lightCenter = float2(u_rectWidth * u_process + feather * 0.5, u_resolution.y * 0.5);   // check it\n             // float circDist = length(fragCoord - lightCenter);\n \n             // float circFactor = circDist / (feather * u_height + 1e-4);\n             // float heightAttenuation = exp(-u_heightFalloff * circFactor * circFactor);\n \n             float maxHeight = feather * u_height;\n             float heightFactor = clamp(xp / (maxHeight + 1e-4), 0.0, 1.0);\n             float heightAttenuation = 1.0 - pow(heightFactor, u_heightFalloff);\n             float cond = step(maxHeight, xp);\n             float overDistance = (xp - maxHeight) / feather * cond;\n             heightAttenuation *= exp(-overDistance * 3.0);\n \n             // 9. 强度计算（合并多次乘法）\n             float intensity = edgeMask * radial * heightAttenuation * axial;\n             intensity *= smoothstep(0.0, 0.03 * feather, xp);\n \n             float3 glowColor = mix(u_startColor, u_endColor, heightFactor) * TO_POINT;\n             return half4(glowColor* intensity, intensity * alpha1 * u_alpha);\n         }\n \n         float max3(float3 v) {\n             return max(max(v.r, v.g), v.b);\n         }\n \n           // 给 BlendMode.PLUS 使用：保留光能量，同时保证 rgb <= alpha\n         float4 premulForAdditiveBlend(float4 c) {\n             c.rgb = clamp(c.rgb, 0.0, 1.0);\n             c.a = clamp(max(c.a, max3(c.rgb)), 0.0, 1.0);\n             return c;\n         }\n \n         half4 main(float2 fragCoord) {\n             // 1. 提前读取所有 uniform，减少重复访问\n             float u_process = u_progressHeightParams.x;\n             float u_rectWidth = u_progressHeightParams.y;\n \n             float u_alpha1 = u_alphaParams.x;\n             float u_alpha2 = u_alphaParams.y;\n \n             float coneK = u_coneParams.x;\n             float second_coneK = u_coneParams.y;\n \n             float u_lightBlendMode = u_miscParams.x;\n             float is_RTL = u_miscParams.y;\n \n             // 2. 计算像素坐标和光源位置\n             float2 pixelPos = fragCoord - u_resolution * 0.5;\n             float spotX = (u_process - 0.5) * u_rectWidth;\n             float2 q = pixelPos - float2(spotX, 0.0);\n \n             // 3. RTL 处理：合并到一次计算\n             q.x *= 1.0 - 2.0 * is_RTL;  // 替代 mix(q.x, -q.x, is_RTL)\n \n \n             float4 blend_color = float4(0.0);\n             float4 bloom_color = getBloom(q, coneK, u_alpha1, fragCoord);\n             // vec4 bloom_color2 = bloom_color;\n             float4 bloom_color2 = getBloom(q, second_coneK, u_alpha2, fragCoord);\n \n             float4 base = bloom_color;\n             float4 blend = bloom_color2;\n             blend_color.rgb = blendPlusLighter(base.rgb, blend.rgb);\n             blend_color.a = base.a * (1.0 - blend.a) + blend.a;\n \n             float percent = abs(blend.a - base.a) / blend_color.a;\n             float mix_bg = step(blend.a, base.a) * percent;\n             float mix_fg = step(base.a, blend.a) * percent;\n             blend_color.rgb = mix(blend_color.rgb, base.rgb, mix_bg);\n             blend_color.rgb = mix(blend_color.rgb, blend.rgb, mix_fg);\n \n             float4 final_color = mix(blend_color, float4(0.0), step(0.0,q.x));\n \n             // premultiplied alpha\n             return premulForAdditiveBlend(final_color);\n         }\n         ");
    public final float[] b = {800.0f, 600.0f};
    public boolean c = true;
    public final float d = 3.0f;
    public float e = 0.1f;
    public final float f = 2.0f;
    public float g = 0.5f;
    public boolean h = true;
    public float i = 0.5f;
    public float j = 624.0f;
    public float k = 1.0f;
    public float l = 1.0f;
    public boolean m = true;
    public float n = 1.0f;
    public float o = 1.0f;
    public float p = 0.001f;
    public float q = 600.0f;
    public boolean r = true;
    public final float[] s = {255.0f, 255.0f, 255.0f};
    public boolean t = true;
    public final float[] u = {255.0f, 255.0f, 255.0f};
    public boolean v = true;
    public float w = 0.31f;
    public float x = 0.31f;
    public float y = 1.05f;
    public float z = 1.25f;
    public boolean A = true;
    public float B = 1.0f;
    public boolean D = true;

    public C0394n7() {
        a(true);
    }

    public final void a(boolean z) {
        RuntimeShader runtimeShader = this.a;
        if (z || this.c) {
            float[] fArr = this.b;
            runtimeShader.setFloatUniform("u_resolution", fArr[0], fArr[1]);
            this.c = false;
        }
        if (z || this.t) {
            float[] fArr2 = this.s;
            runtimeShader.setFloatUniform("u_startColor", fArr2[0], fArr2[1], fArr2[2]);
            this.t = false;
        }
        if (z || this.v) {
            float[] fArr3 = this.u;
            runtimeShader.setFloatUniform("u_endColor", fArr3[0], fArr3[1], fArr3[2]);
            this.v = false;
        }
        if (z || this.m) {
            runtimeShader.setFloatUniform("u_progressHeightParams", this.i, this.j, this.k, this.l);
            this.m = false;
        }
        if (z || this.h) {
            runtimeShader.setFloatUniform("u_basicParams", this.d, this.e, this.f, this.g);
            this.h = false;
        }
        if (z || this.r) {
            runtimeShader.setFloatUniform("u_alphaParams", this.n, this.o, this.p, this.q);
            this.r = false;
        }
        if (z || this.A) {
            runtimeShader.setFloatUniform("u_coneParams", this.w, this.x, this.y, this.z);
            this.A = false;
        }
        if (z || this.D) {
            runtimeShader.setFloatUniform("u_miscParams", this.B, this.C, 0.0f, 0.0f);
            this.D = false;
        }
    }
}
