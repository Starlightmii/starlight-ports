package r2;

import android.graphics.RuntimeShader;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f12742f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f12747k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f12748l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RuntimeShader f12739a = new RuntimeShader("\n        // ═════════════════════════════════════════════════════════════════════════════════\n        // UNIFORMS - Vec4 打包优化\n        // ═════════════════════════════════════════════════════════════════════════════════\n\n        // Group 1: 光源位置、半径和强度 (lightPos.x, lightPos.y, lightRadius, intensity)\n        // 动画时只更新这个 vec4（位置、半径、强度都会变化）\n        uniform vec4 u_lightPosAndHeight;\n\n        // Group 2: 光源颜色和环境光 (lightColor.r, lightColor.g, lightColor.b, ambientStrength)\n        uniform vec4 u_lightColorAndAmbient;\n\n        // Group 3: 光照与效果参数 (diffuseStrength, lightHeight, noise_exp, ditherN)\n        uniform vec4 u_lightingParams;\n\n        // Group 4: 分辨率（保持 vec2）\n        uniform vec2 resolution;\n        float luminance(vec3 c) { return dot(c, vec3(0.299, 0.587, 0.114)); }\n\n        float max3(vec3 v) { return max(max(v.r, v.g), v.b); }\n\n        // 简化的噪声函数\n        float noise(vec2 p) {\n            return fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453);\n        }\n\n        float softLight(float A, float B) {\n            float l = B - (1.0 - 2.0 * A) * B * (1.0 - B);\n            float h = B + (2.0 * A - 1.0) * (sqrt(B) - B);\n            return mix(l, h, step(0.5, A));\n        }\n\n        // 优化的 dither 函数（保留原始双哈希算法）\n        float dither(vec2 coord, float ditherN) {\n            float n1 = fract(sin(dot(coord, vec2(12.9898, 78.233))) * 43758.5453);\n            float n2 = fract(sin(dot(coord + vec2(1.0), vec2(12.9898, 78.233))) * 43758.5453);\n            return (n1 + n2 - 1.0) * ditherN / 255.0;  // 范围 [-1/255, +1/255]\n        }\n\n        // ═════════════════════════════════════════════════════════════════════════════════\n        // MAIN SHADER - 完全内联优化\n        // ═════════════════════════════════════════════════════════════════════════════════\n        half4 main(float2 fragCoord) {\n            // ─────────────────────────────────────────────────────────────────────────────\n            // 1. 提取 uniform 参数（减少重复访问）\n            // ─────────────────────────────────────────────────────────────────────────────\n            float2 lightP = u_lightPosAndHeight.xy;\n            float radius = u_lightPosAndHeight.z;\n            float intensity = u_lightPosAndHeight.w;\n\n            vec3 lightCol = u_lightColorAndAmbient.rgb;\n            float ambientStr = u_lightColorAndAmbient.w;\n\n            float diffuseStr = u_lightingParams.x;\n            float lightH = u_lightingParams.y;\n            float noise_exp = u_lightingParams.z;\n            float ditherN = u_lightingParams.w;\n\n            const float lightIntensity = 1.5;\n\n            // ─────────────────────────────────────────────────────────────────────────────\n            // 2. 距离计算和提前退出优化（避免 sqrt）\n            // ─────────────────────────────────────────────────────────────────────────────\n            vec2 delta = fragCoord - lightP;\n            vec3 L = vec3(delta, lightH);\n            float dist = length(L);\n            L = normalize(L);\n\n            vec3 N = vec3(0.0, 0.0, 1.0);\n            float diff = max(dot(N, L), 0.0);\n            vec3 lighting = (ambientStr + diffuseStr * diff) * lightCol;\n\n            if(dist >= radius) {\n                return half4(0.0, 0.0, 0.0, 0.0);\n            }\n\n            float att = smoothstep(1.0, 0.0, dist / radius) * step(dist, radius);\n\n            lighting *= att * lightIntensity * intensity;\n            float alpha = clamp(luminance(lighting), 0.0, 1.0);\n\n            // 后处理总开关（step 替代提前返回分支，避免 warp divergence）\n            float postOn = max(step(0.001, noise_exp), step(0.001, ditherN));\n            vec3 postLighting = lighting;\n            float postAlpha = alpha;\n\n            // 噪声处理（step 替代分支）\n            float noiseOn = step(0.001, noise_exp);\n            vec2 uv_pos = fragCoord * 9.259e-4;  // 1.0 / 1080.0 预计算\n            float n = clamp((noise(uv_pos) - 0.5) * noise_exp + 0.5, 0.0, 1.0);\n            float mask = max3(postLighting);\n            float fadeAlpha = clamp(softLight(n, mask), 0.0, 1.0);\n            float noiseDelta = clamp(abs(fadeAlpha - mask), 0.0, 1.0);\n            postLighting += vec3(noiseDelta) * noiseOn;\n\n            // 抖动处理（step + mix 替代分支）\n            float ditherOn = step(0.001, ditherN);\n            float d = dither(fragCoord, ditherN);\n            postLighting += vec3(d) * ditherOn;\n            postAlpha = mix(postAlpha, clamp(postAlpha + d, 0.0, 1.0), ditherOn);\n\n            lighting = mix(lighting, postLighting, postOn);\n            alpha = mix(alpha, postAlpha, postOn);\n\n            return half4(lighting, alpha);\n        }\n    ");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f12740b = {200.0f, 200.0f};
    public final float[] c = {1.0f, 1.0f, 1.0f};
    public final float[] d = {0.5f, 0.5f};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12741e = 200.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f12743g = 0.1f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f12744h = 0.5f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12745i = 200.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f12746j = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f12749m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12750n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12751o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f12752p = true;

    public e() {
        a();
    }

    public final void a() {
        boolean z10 = this.f12749m;
        RuntimeShader runtimeShader = this.f12739a;
        float[] fArr = this.f12740b;
        if (z10) {
            runtimeShader.setFloatUniform("resolution", fArr[0], fArr[1]);
            this.f12749m = false;
            this.f12750n = true;
        }
        if (this.f12750n) {
            float[] fArr2 = this.d;
            float f3 = fArr[0] * fArr2[0];
            float f10 = fArr2[1] * fArr[1];
            float f11 = this.f12745i;
            float f12 = this.f12746j;
            runtimeShader.setFloatUniform("u_lightPosAndHeight", f3, f10, f11 * f12, this.f12742f * f12);
            this.f12750n = false;
        }
        if (this.f12751o) {
            float[] fArr3 = this.c;
            runtimeShader.setFloatUniform("u_lightColorAndAmbient", fArr3[0], fArr3[1], fArr3[2], this.f12743g);
            this.f12751o = false;
        }
        if (this.f12752p) {
            runtimeShader.setFloatUniform("u_lightingParams", this.f12744h, this.f12741e, this.f12747k, this.f12748l);
            this.f12752p = false;
        }
    }
}
