package com.bumptech.glide;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.operator.OplusOperatorManager;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.oplus.cota.CotaApplication;
import com.oplus.wrapper.os.SystemProperties;
import i0.o0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.WeakHashMap;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import r8.g0;
import r8.h0;
import r8.y;
import sa.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f2902a = -2;

    public static float a(float f2) {
        return f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float b(float f2) {
        return f2 <= 0.0031308f ? f2 * 12.92f : (float) ((Math.pow(f2, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static void c(StringBuilder sb, Object obj, ja.l lVar) {
        if (lVar != null) {
            sb.append((CharSequence) lVar.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    public static void d(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                b0.a.h(drawable, colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                b0.a.h(drawable, ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                b0.a.i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static int g(int i7, int i10, float f2) {
        if (i7 == i10) {
            return i7;
        }
        float f10 = ((i7 >> 24) & 255) / 255.0f;
        float f11 = ((i10 >> 24) & 255) / 255.0f;
        float fA = a(((i7 >> 16) & 255) / 255.0f);
        float fA2 = a(((i7 >> 8) & 255) / 255.0f);
        float fA3 = a((i7 & 255) / 255.0f);
        float fA4 = a(((i10 >> 16) & 255) / 255.0f);
        float fA5 = a(((i10 >> 8) & 255) / 255.0f);
        float fA6 = a((i10 & 255) / 255.0f);
        float fC = okio.a.c(f11, f10, f2, f10);
        float fC2 = okio.a.c(fA4, fA, f2, fA);
        float fC3 = okio.a.c(fA5, fA2, f2, fA2);
        float fC4 = okio.a.c(fA6, fA3, f2, fA3);
        float fB = b(fC2) * 255.0f;
        float fB2 = b(fC3) * 255.0f;
        return Math.round(b(fC4) * 255.0f) | (Math.round(fB) << 16) | (Math.round(fC * 255.0f) << 24) | (Math.round(fB2) << 8);
    }

    public static final Boolean h(Intent intent, String str) {
        Object objA;
        Object obj;
        Boolean bool = Boolean.FALSE;
        if (m.E(str)) {
            return bool;
        }
        try {
            objA = Boolean.valueOf(intent.getBooleanExtra(str, false));
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA == null) {
            obj = objA;
        } else {
            okio.a.p("getBooleanExtraSafe, got an exception: ", thA.getMessage(), "IntentExt");
            obj = bool;
        }
        Boolean bool2 = (Boolean) obj;
        pa.d.b("IntentExt", "getBooleanExtraSafe, key: " + str + ", value: " + bool2.booleanValue());
        return bool2;
    }

    public static float i(String[] strArr, int i7) {
        float f2 = Float.parseFloat(strArr[i7]);
        if (f2 >= 0.0f && f2 <= 1.0f) {
            return f2;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f2);
    }

    public static float j(int i7, int i10, boolean z10, ja.l lVar) {
        int i11 = i7 * i10;
        a4.a aVar = z10 ? new a4.a(120, 120, 0.0f, 0.15f, 0.1f, 0.4f, 0.1f, 0.15f, 0.25f) : new a4.a(120, 120, 0.1f, 0.2f, 0.1f, 0.2f, 0.1f, 0.4f, 0.3f);
        a4.a aVar2 = z10 ? new a4.a(280, 120, 0.1f, 0.15f, 0.1f, 0.3f, 0.1f, 0.18f, 0.2f) : new a4.a(280, 120, 0.1f, 0.2f, 0.1f, 0.2f, 0.1f, 0.3f, 0.25f);
        a4.a aVar3 = z10 ? new a4.a(200, 300, 0.0f, 0.15f, 0.1f, 0.25f, 0.1f, 0.17f, 0.2f) : new a4.a(200, 300, 0.1f, 0.15f, 0.1f, 0.15f, 0.1f, 0.25f, 0.2f);
        a4.a aVar4 = z10 ? new a4.a(350, 350, 0.1f, 0.18f, 0.1f, 0.35f, 0.1f, 0.18f, 0.28f) : new a4.a(350, 350, 0.1f, 0.2f, 0.1f, 0.2f, 0.1f, 0.3f, 0.3f);
        if (i11 <= aVar.a()) {
            return ((Number) lVar.invoke(aVar)).floatValue();
        }
        if (i11 >= aVar4.a()) {
            return ((Number) lVar.invoke(aVar4)).floatValue();
        }
        if (i7 >= i10) {
            return i11 <= aVar2.a() ? o(i11, aVar.a(), aVar2.a(), ((Number) lVar.invoke(aVar)).floatValue(), ((Number) lVar.invoke(aVar2)).floatValue()) : o(i11, aVar2.a(), aVar4.a(), ((Number) lVar.invoke(aVar2)).floatValue(), ((Number) lVar.invoke(aVar4)).floatValue());
        }
        return i11 <= aVar3.a() ? o(i11, aVar.a(), aVar3.a(), ((Number) lVar.invoke(aVar)).floatValue(), ((Number) lVar.invoke(aVar3)).floatValue()) : o(i11, aVar3.a(), aVar4.a(), ((Number) lVar.invoke(aVar3)).floatValue(), ((Number) lVar.invoke(aVar4)).floatValue());
    }

    public static float k(int i7, int i10, boolean z10, ja.l lVar) {
        int i11 = i7 * i10;
        a4.a aVar = z10 ? new a4.a(120, 120, 0.1f, 0.3f, 0.1f, 0.12f, 0.1f, 0.25f, 0.15f) : new a4.a(120, 120, 0.1f, 0.25f, 0.0f, 0.2f, 0.0f, 0.1f, 0.15f);
        a4.a aVar2 = z10 ? new a4.a(280, 120, 0.1f, 0.3f, 0.1f, 0.15f, 0.1f, 0.25f, 0.2f) : new a4.a(280, 120, 0.1f, 0.35f, 0.1f, 0.33f, 0.1f, 0.1f, 0.17f);
        a4.a aVar3 = z10 ? new a4.a(200, 300, 0.1f, 0.3f, 0.1f, 0.12f, 0.1f, 0.28f, 0.2f) : new a4.a(200, 300, 0.1f, 0.3f, 0.1f, 0.3f, 0.1f, 0.12f, 0.2f);
        a4.a aVar4 = z10 ? new a4.a(350, 350, 0.1f, 0.3f, 0.1f, 0.12f, 0.1f, 0.28f, 0.25f) : new a4.a(350, 350, 0.1f, 0.3f, 0.1f, 0.3f, 0.1f, 0.1f, 0.2f);
        if (i11 <= aVar.a()) {
            return ((Number) lVar.invoke(aVar)).floatValue();
        }
        if (i11 >= aVar4.a()) {
            return ((Number) lVar.invoke(aVar4)).floatValue();
        }
        if (i7 >= i10) {
            return i11 <= aVar2.a() ? o(i11, aVar.a(), aVar2.a(), ((Number) lVar.invoke(aVar)).floatValue(), ((Number) lVar.invoke(aVar2)).floatValue()) : o(i11, aVar2.a(), aVar4.a(), ((Number) lVar.invoke(aVar2)).floatValue(), ((Number) lVar.invoke(aVar4)).floatValue());
        }
        return i11 <= aVar3.a() ? o(i11, aVar.a(), aVar3.a(), ((Number) lVar.invoke(aVar)).floatValue(), ((Number) lVar.invoke(aVar3)).floatValue()) : o(i11, aVar3.a(), aVar4.a(), ((Number) lVar.invoke(aVar3)).floatValue(), ((Number) lVar.invoke(aVar4)).floatValue());
    }

    public static int l(Context context) {
        Request requestBuild;
        JSONObject jSONObject;
        g0.a("RSAClientIdUtil", "getRSAQueryResult");
        String strConcat = r8.a.W(context).concat("/rsa/search");
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("certifiedModel", SystemProperties.get("ro.product.model", ""));
        } catch (Exception e10) {
            g0.b("QueryRSABody", "build RSA body json error: " + e10);
        }
        g0.a("RequestBuilder", "buildRSACloudControlRq body = " + jSONObject2.toString() + "uri: " + strConcat);
        Response responseExecute = null;
        try {
            MediaType mediaType = MediaType.parse("application/json; charset=utf-8");
            y yVarG = y.g(context);
            String string = jSONObject2.toString();
            yVarG.getClass();
            RequestBody requestBodyCreate = RequestBody.create(mediaType, y.b(string).toString());
            Request.Builder builder = new Request.Builder();
            for (Map.Entry entry : j8.a.a(context).entrySet()) {
                builder.addHeader((String) entry.getKey(), (String) entry.getValue());
            }
            requestBuild = builder.url(strConcat).post(requestBodyCreate).build();
        } catch (Exception e11) {
            z2.i.a(e11, new StringBuilder(" buildQueryOperatorRq Exception."), "RequestBuilder");
            requestBuild = null;
        }
        if (requestBuild != null) {
            try {
                OkHttpClient okHttpClientB = ((CotaApplication) context.getApplicationContext()).b();
                if (okHttpClientB == null) {
                    g0.b("RSAClientIdUtil", "getQueryResult.OkHttpClient is null");
                } else {
                    responseExecute = okHttpClientB.newCall(requestBuild).execute();
                }
            } catch (Exception e12) {
                g0.b("RSAClientIdUtil", "getQueryResult IOException: " + e12);
            }
        }
        if (responseExecute == null) {
            g0.a("RSAClientIdUtil", " response is null");
            return -1;
        }
        int iCode = responseExecute.code();
        a0.c.w(" response is ", iCode, "RSAClientIdUtil");
        if (iCode == 200) {
            try {
                JSONObject jSONObject3 = new JSONObject(responseExecute.body().string());
                int iOptInt = jSONObject3.optInt(com.heytap.mcssdk.constant.b.f5054x, -1);
                g0.a("RSAClientIdUtil", "RSAQueryResponse code: " + iOptInt + ", msg = " + jSONObject3.optString("msg"));
                if (iOptInt != -1 && (jSONObject = jSONObject3.getJSONObject("data")) != null) {
                    String strOptString = jSONObject.optString("pipeline");
                    String str = SystemProperties.get("ro.oplus.pipeline.carrier");
                    if (TextUtils.isEmpty(str)) {
                        str = SystemProperties.get("ro.oplus.pipeline.region");
                    }
                    if (!strOptString.equals(str)) {
                        g0.a("RSAClientIdUtil", "pipeline is not match, do not continue query.");
                    } else if (jSONObject.optString("model").equals(SystemProperties.get("ro.product.name", ""))) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dataList");
                        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                            g0.a("RSAClientIdUtil", "dataListArray is null, do not continue query.");
                        } else {
                            g0.a("RSAClientIdUtil", "dataListArray = " + jSONArrayOptJSONArray.toString() + "length = " + jSONArrayOptJSONArray.length());
                            String strOptString2 = jSONObject.optString("rsaVersion");
                            if (strOptString2.isEmpty()) {
                                g0.a("RSAClientIdUtil", "RSA version is null, do not continue query.");
                            } else {
                                Settings.Global.putString(context.getContentResolver(), "rsa_version", strOptString2);
                                Settings.Global.putString(context.getContentResolver(), "rsa_strategy_version", jSONObject.optString("strategyVersion"));
                                x(context, jSONArrayOptJSONArray);
                            }
                        }
                    } else {
                        g0.a("RSAClientIdUtil", "model is not match, do not continue query.");
                    }
                }
            } catch (Exception e13) {
                g0.b("RSAClientIdUtil", "parseRSAQueryResult Exception: " + e13);
            }
        }
        try {
            responseExecute.close();
        } catch (Exception e14) {
            z2.i.a(e14, new StringBuilder("getRSAQueryResult response close exception:"), "RSAClientIdUtil");
        }
        return iCode;
    }

    public static final String m(Intent intent, String str) {
        Object objA;
        Object obj = "";
        if (m.E(str)) {
            return "";
        }
        try {
            objA = intent.getStringExtra(str);
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA == null) {
            obj = objA;
        } else {
            okio.a.p("getStringExtraSafe, got an exception: ", thA.getMessage(), "IntentExt");
        }
        String str2 = (String) obj;
        pa.d.b("IntentExt", "getStringExtraSafe, key: " + str + ", value: " + str2);
        return str2;
    }

    public static boolean n(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static float o(int i7, int i10, int i11, float f2, float f10) {
        return i11 == i10 ? f2 : okio.a.c(f10, f2, (i7 - i10) / (i11 - i10), f2);
    }

    public static r0.b p(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i7 = byteBufferDuplicate.getShort() & 65535;
        if (i7 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i10 = 0;
        while (true) {
            if (i10 >= i7) {
                j = -1;
                break;
            }
            int i11 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i11) {
                break;
            }
            i10++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i12 = 0; i12 < j3; i12++) {
                int i13 = byteBufferDuplicate.getInt();
                long j4 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i13 || 1701669481 == i13) {
                    byteBufferDuplicate.position((int) (j4 + j));
                    r0.b bVar = new r0.b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.d = byteBufferDuplicate;
                    bVar.f6300a = iPosition;
                    int i14 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f6301b = i14;
                    bVar.f6302c = ((ByteBuffer) bVar.d).getShort(i14);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static void q(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        b0.a.h(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static void r(Context context, boolean z10) {
        String str = SystemProperties.get("ro.product.model", "");
        String string = Settings.Global.getString(context.getContentResolver(), "rsa_strategy_version");
        ArrayMap arrayMap = new ArrayMap();
        String str2 = SystemProperties.get("ro.com.google.clientidbase.ms", "");
        String str3 = SystemProperties.get("ro.com.google.clientidbase.pg", "");
        arrayMap.put("ro.com.google.clientidbase.ms", str2);
        arrayMap.put("ro.com.google.clientidbase.pg", str3);
        ArrayMap arrayMap2 = new ArrayMap();
        arrayMap2.put("propList", String.valueOf(new JSONObject(arrayMap)));
        arrayMap2.put("strategyVersion", string);
        arrayMap2.put("updateFlag", String.valueOf(z10));
        arrayMap2.put("certifiedModel", str);
        a0.c.u(arrayMap2, new StringBuilder("report sendRSAClientIdEvent : "), "StatisticsUtil");
        r8.a.Z0(context, "rsa_feature", arrayMap2);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:55:0x0109  */
    /* JADX WARN: Code duplicated, block: B:60:0x0115 A[Catch: NumberFormatException -> 0x0123, TryCatch #1 {NumberFormatException -> 0x0123, blocks: (B:36:0x00ca, B:39:0x00df, B:41:0x00e5, B:45:0x00f1, B:58:0x010f, B:60:0x0115, B:66:0x012a, B:68:0x012f, B:70:0x0132, B:71:0x013e, B:72:0x0143, B:73:0x0144, B:74:0x0149), top: B:100:0x00ca }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0127  */
    /* JADX WARN: Code duplicated, block: B:66:0x012a A[Catch: NumberFormatException -> 0x0123, TryCatch #1 {NumberFormatException -> 0x0123, blocks: (B:36:0x00ca, B:39:0x00df, B:41:0x00e5, B:45:0x00f1, B:58:0x010f, B:60:0x0115, B:66:0x012a, B:68:0x012f, B:70:0x0132, B:71:0x013e, B:72:0x0143, B:73:0x0144, B:74:0x0149), top: B:100:0x00ca }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0158  */
    public static TimeInterpolator s(Context context, int i7, v0.a aVar) {
        int i10;
        String strTrim;
        float[] fArr;
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i7, typedValue, true)) {
            return aVar;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be a string");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (n(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return k0.a.b(i(strArrSplit, 0), i(strArrSplit, 1), i(strArrSplit, 2), i(strArrSplit, 3));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
        }
        if (!n(strValueOf, "path")) {
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
        }
        String strH = okio.a.h(strValueOf, 1, 5);
        Path path = new Path();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        int i13 = 1;
        while (i13 < strH.length()) {
            while (i13 < strH.length()) {
                char cCharAt = strH.charAt(i13);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = strH.substring(i12, i13).trim();
                        if (strTrim.isEmpty()) {
                            if (strTrim.charAt(i11) != 'z' || strTrim.charAt(i11) == 'Z') {
                                fArr = new float[i11];
                            } else {
                                try {
                                    float[] fArr2 = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i14 = i11;
                                    int i15 = 1;
                                    while (i15 < length) {
                                        int i16 = i11;
                                        int i17 = i16;
                                        int i18 = i17;
                                        int i19 = i18;
                                        for (int i20 = i15; i20 < strTrim.length(); i20++) {
                                            char cCharAt2 = strTrim.charAt(i20);
                                            if (cCharAt2 == ' ') {
                                                i16 = 0;
                                                i18 = 1;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        i16 = 0;
                                                        i18 = 1;
                                                        break;
                                                    case '-':
                                                        if (i20 == i15 || i16 != 0) {
                                                            i16 = 0;
                                                        } else {
                                                            i16 = 0;
                                                            i18 = 1;
                                                            i19 = 1;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i17 == 0) {
                                                            i16 = 0;
                                                            i17 = 1;
                                                        } else {
                                                            i16 = 0;
                                                            i18 = 1;
                                                            i19 = 1;
                                                        }
                                                        break;
                                                    default:
                                                        i16 = 0;
                                                        break;
                                                }
                                            } else {
                                                i16 = 1;
                                            }
                                            if (i18 != 0) {
                                                if (i15 < i20) {
                                                    fArr2[i14] = Float.parseFloat(strTrim.substring(i15, i20));
                                                    i14++;
                                                }
                                                if (i19 != 0) {
                                                    i15 = i20;
                                                } else {
                                                    i15 = i20 + 1;
                                                }
                                                i11 = 0;
                                            }
                                        }
                                        if (i15 < i20) {
                                            fArr2[i14] = Float.parseFloat(strTrim.substring(i15, i20));
                                            i14++;
                                        }
                                        if (i19 != 0) {
                                            i15 = i20;
                                        } else {
                                            i15 = i20 + 1;
                                        }
                                        i11 = 0;
                                    }
                                    if (i14 < 0) {
                                        throw new IllegalArgumentException();
                                    }
                                    int length2 = fArr2.length;
                                    if (length2 < 0) {
                                        throw new ArrayIndexOutOfBoundsException();
                                    }
                                    fArr = new float[i14];
                                    System.arraycopy(fArr2, 0, fArr, 0, Math.min(i14, length2));
                                    i11 = 0;
                                } catch (NumberFormatException e10) {
                                    throw new RuntimeException(a0.c.o("error in parsing \"", strTrim, "\""), e10);
                                }
                            }
                            arrayList.add(new a0.j(fArr, strTrim.charAt(i11)));
                        }
                        i12 = i13;
                        i13++;
                        i11 = 0;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i13++;
            }
            strTrim = strH.substring(i12, i13).trim();
            if (strTrim.isEmpty()) {
                if (strTrim.charAt(i11) != 'z') {
                    fArr = new float[i11];
                } else {
                    fArr = new float[i11];
                }
                arrayList.add(new a0.j(fArr, strTrim.charAt(i11)));
            }
            i12 = i13;
            i13++;
            i11 = 0;
        }
        if (i13 - i12 != 1 || i12 >= strH.length()) {
            i10 = 0;
        } else {
            i10 = 0;
            arrayList.add(new a0.j(new float[0], strH.charAt(i12)));
        }
        try {
            a0.j.b((a0.j[]) arrayList.toArray(new a0.j[i10]), path);
            return k0.a.c(path);
        } catch (RuntimeException e11) {
            throw new RuntimeException("Error in parsing ".concat(strH), e11);
        }
    }

    public static void t(String str, Exception exc) {
        StringBuilder sbB = n.f.b(str, ":");
        sbB.append(exc.getMessage() != null ? exc.getMessage() : exc.getLocalizedMessage());
        Log.e("IDHelper", sbB.toString());
    }

    public static final void u(View view, z0.f fVar) {
        ka.i.e(view, "<this>");
        view.setTag(androidx.savedstate.R$id.view_tree_saved_state_registry_owner, fVar);
    }

    public static void v(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = o0.f6329a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z10 = onLongClickListener != null;
        boolean z11 = zHasOnClickListeners || z10;
        checkableImageButton.setFocusable(z11);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z10);
        checkableImageButton.setImportantForAccessibility(z11 ? 1 : 2);
    }

    public static void w(Context context, String str) {
        if (context == null) {
            g0.a("RSAClientIdUtil", "startQuery parameter is null, no need to query");
            return;
        }
        if (str == null || !str.contains("AlarmReceiver")) {
            l(context);
            return;
        }
        g0.a("RSAClientIdUtil", "startQuery retryCount = " + f2902a);
        int i7 = f2902a;
        if (i7 >= 0 && i7 <= 6) {
            int iL = l(context);
            if (iL == 200) {
                g0.a("RSAClientIdUtil", "connect is success");
                return;
            } else if (iL == -1) {
                a0.c.w("Connection Exception , result = ", iL, "RSAClientIdUtil");
                return;
            } else {
                f2902a++;
                Settings.Global.putInt(context.getContentResolver(), "rsa_retry_count", f2902a);
            }
        }
        if (f2902a > 6) {
            g0.a("RSAClientIdUtil", "startQuery retryCountCurrent = " + f2902a + "Retry limit reached, do not retry");
            Settings.Global.putInt(context.getContentResolver(), "rsa_retry_count", -1);
            f2902a = -1;
        }
    }

    public static void x(Context context, JSONArray jSONArray) {
        if (jSONArray.length() == 0) {
            g0.a("RSAClientIdUtil", "updateRSAConfig list is null");
            return;
        }
        g0.a("RSAClientIdUtil", "updateRSAConfig dataListArray = " + jSONArray.toString());
        Bundle bundle = new Bundle();
        bundle.putString("dataList", jSONArray.toString());
        ArrayMap arrayMap = h0.f8558a;
        try {
            g0.a("OplusOperatorInterface", "updateRSAConfig");
            bundle.putString("action", "update_rsa_config");
            OplusOperatorManager.getInstance().handleCotaCmd(bundle);
        } catch (Exception e10) {
            g0.b("OplusOperatorInterface", e10.getMessage());
        }
        Settings.Global.putInt(context.getContentResolver(), "rsa_retry_count", -1);
        f2902a = -1;
        r(context, SystemProperties.getInt("persist.sys.clientid_config", 0) < 2);
    }

    public abstract byte[] e(byte[] bArr, o2.a aVar);

    public abstract o2.a f(byte[] bArr, byte[] bArr2);
}
