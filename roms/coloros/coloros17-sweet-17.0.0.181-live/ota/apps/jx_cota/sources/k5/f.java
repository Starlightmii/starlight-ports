package k5;

import android.graphics.RuntimeShader;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final float[] J = {200.0f, 0.1f, 0.5f, 0.4f, 0.0f, 1.5f};
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f6583f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f6586i;
    public final float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f6587k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f6588l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f6589m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f6590n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f6591o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f6592p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f6593q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f6594r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6595s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f6596t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f6597u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f6598v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f6599w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f6600x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f6601y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f6602z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RuntimeShader f6579a = new RuntimeShader("\n        uniform float2 resolution;\n        uniform float2 lightPos;\n        uniform float lightHeight;\n        uniform float intensity;\n        uniform float3 lightColor;\n        \n        // Phong 参数\n        uniform float ambientStrength;\n        uniform float diffuseStrength;\n        uniform float specularStrength;\n        uniform float shininess;\n        uniform float lightIntensity;\n        \n        // 基于半径的衰减控制\n        uniform float lightRadius;      // 光照半径 R (像素单位，不随 resolution 变化)\n        uniform float falloffType;      // 衰减类型: 0=Linear, 1=Quadratic, 2=Smooth, 3=Exponential\n        uniform float falloffExponent;  // 衰减指数\n\n        uniform float isUseHDR;\n        uniform float HDRExposure;\n        \n        // 混色模式: 0=Add, 1=Screen, 2=ColorDodge, 3=Overlay, 4=Luminosity, 5=HSV_Value\n        uniform float blendMode;\n\n        uniform float noise_exp;\n        uniform float ditherN;\n\n\n        // ─────────────────────────────────────────────────────────────────────────────────\n        // UTILITY\n        // ─────────────────────────────────────────────────────────────────────────────────\n        float luminance(vec3 c) { return dot(c, vec3(0.299, 0.587, 0.114)); }\n\n        \n        // ─────────────────────────────────────────────────────────────────────────────────\n        // ATTENUATION (基于半径的衰减)\n        // ─────────────────────────────────────────────────────────────────────────────────\n        float calcAttenuation(float dist, float radius, float type, float exponent) {\n            if (dist >= radius) return 0.0;\n            \n            float t = clamp(dist / radius, 0.0, 1.0);\n            \n            if (type < 0.5) {\n                return pow(1.0 - t, exponent);           // Linear\n            } else if (type < 1.5) {\n                return pow(1.0 - t * t, exponent);       // Quadratic\n            } else if (type < 2.5) {\n                return smoothstep(1.0, 0.0, t);          // Smooth\n            } else {\n                return exp(-exponent * t);               // Exponential\n            }\n        }\n        \n\n        vec3 calcPhongLighting(float2 fragCoord) {\n            vec2 delta = fragCoord - lightPos;\n\n            // lightHeight 也用像素单位（如果仍传归一化值，见下方转换建议）\n            vec3 L = vec3(delta, lightHeight);\n            float dist = length(L);\n            L = normalize(L);\n\n            vec3 N = vec3(0.0, 0.0, 1.0);\n            //vec3 V = vec3(0.0, 0.0, 1.0);\n            //vec3 R = reflect(-L, N);\n\n            float diff = max(dot(N, L), 0.0);\n            //float spec = pow(max(dot(V, R), 0.0), max(shininess, 1.0));\n\n            vec3 ambient = ambientStrength * lightColor;\n            vec3 diffuse = diffuseStrength * diff * lightColor;\n            //vec3 specular = specularStrength * spec * lightColor;\n            float att = calcAttenuation(dist, lightRadius, falloffType, falloffExponent);\n\n            if (att <= 0.0) return vec3(0.0);\n            //return (ambient + diffuse + specular) * att * lightIntensity * intensity;\n            return (ambient + diffuse) * att * lightIntensity * intensity;\n        }\n\n        float random(vec2 st){\n            return fract(sin(dot(st.yx,vec2(79.1214,78.233)))*43760.5453);\n        }\n\n        float softLight(float A, float B) {\n            float l = B - (1. - 2.*A) * B * (1. - B);\n            float h = B + (2.*A - 1.) * (sqrt(B) - B);\n            return mix(l, h, step(.5, A));\n        }\n\n        float noise(vec2 p){\n            vec2 i=floor(p);\n            vec2 f=fract(p);\n            return random(p); \n        }\n\n        float dither(vec2 coord) {\n            float n1 = fract(sin(dot(coord, vec2(12.9898, 78.233))) * 43758.5453);\n            float n2 = fract(sin(dot(coord + vec2(1.0), vec2(12.9898, 78.233))) * 43758.5453);\n            return (n1 + n2 - 1.0) * ditherN / 255.0;  // 范围 [-1/255, +1/255]\n        }\n\n        // ─────────────────────────────────────────────────────────────────────────────────\n        // MAIN\n        // ─────────────────────────────────────────────────────────────────────────────────\n        half4 main(float2 fragCoord) { \n            if (intensity < 0.001) return vec4(0.0, 0.0, 0.0, 0.0);\n                        \n            vec3 lighting = calcPhongLighting(fragCoord);\n            \n            // HDR 模式：不限制颜色值，允许 > 1.0 的值（需要 HDR 显示支持）\n            // SDR 模式：值会被自动 clamp 到显示器支持的范围\n            // Alpha 仍然限制在 [0, 1] 范围内\n            float alpha = clamp(luminance(lighting), 0.0, 1.0);\n\n            if(isUseHDR > 0.5)\n                lighting *= HDRExposure;\n\n            if(noise_exp > 0.001)\n            {\n                 vec2 uv_pos=fragCoord / 1080.0;\n                 float n=clamp((noise(uv_pos)-.5)*noise_exp+.5,0.,1.);\n                 float mask = max(lighting.r, max(lighting.g, lighting.b));\n                 float fadeAlpha = clamp(softLight(n, mask),0.0,1.0); \n                 float delta = clamp(abs(fadeAlpha - mask),0.0,1.0);    \n                 lighting += vec3(delta);                  \n            }\n             \n            if(ditherN > 0.001)\n            {\n                float d = dither(fragCoord);\n                lighting += vec3(d);\n                alpha = clamp(alpha +d, 0.0, 1.0);                 \n            }\n               \n\n            // 返回 HDR 扩展范围值（不 clamp RGB）\n            return half4(lighting, alpha);\n            //return half4(1.0);\n        }\n    ");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f6580b = {200.0f, 200.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f6581c = {1.0f, 1.0f, 1.0f};
    public final float[] d = {0.5f, 0.5f};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6582e = 200.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f6584g = 0.1f;

    public f() {
        float[] fArr = J;
        this.f6585h = fArr[2];
        this.f6586i = fArr[3];
        this.j = 1.5f;
        this.f6587k = 200.0f;
        this.f6588l = 2;
        this.f6589m = 5.0f;
        this.f6590n = 1.0f;
        this.f6591o = 1.0f;
        this.f6592p = 1.3f;
        this.f6595s = true;
        this.f6596t = true;
        this.f6597u = true;
        this.f6598v = true;
        this.f6599w = true;
        this.f6600x = true;
        this.f6601y = true;
        this.f6602z = true;
        this.A = true;
        this.B = true;
        this.C = true;
        this.D = true;
        this.E = true;
        this.F = true;
        this.G = true;
        this.H = true;
        this.I = true;
    }
}
