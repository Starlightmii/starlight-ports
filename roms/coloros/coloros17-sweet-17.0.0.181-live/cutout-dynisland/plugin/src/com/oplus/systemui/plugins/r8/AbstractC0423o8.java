package com.oplus.systemui.plugins.r8;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Base64;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.util.Xml;
import android.view.ContextThemeWrapper;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.os.OplusBuild;
import com.oplus.seedling.sdk.plugin.SeedlingConstants;
import com.oplus.utrace.lib.HLogConst;
import com.oplus.wrapper.os.SystemProperties;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Typography;
import kotlinx.coroutines.internal.DiagnosticCoroutineContextException;
import org.xmlpull.v1.XmlPullParserException;
import pantanal.internal.datachannel.CardAction;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.o8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0423o8 {
    public static final C0248i0 J0;
    public static final C0248i0 S0;
    public static final C0248i0 T0;
    public static volatile Context U0 = null;
    public static String V0 = null;
    public static float W0 = 0.008333334f;
    public static float X0 = 0.1f;
    public static float Y0 = 160.0f;
    public static String Z0;
    public static final Continuation[] a = new Continuation[0];
    public static final C0670x4 b = new C0670x4(0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    public static final C0670x4 c = new C0670x4(1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    public static final C0670x4 d = new C0670x4(2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    public static final C0670x4 e = new C0670x4(1, 0.2f, 2.2f, 0.1f, 1.0f, 1.15f);
    public static final C0670x4 f = new C0670x4(1, 0.09f, 2.2f, 0.003f, 0.3f, 1.15f);
    public static final C0670x4 g = new C0670x4(1, 0.2f, 2.0f, 0.1f, 1.0f, 1.0f);
    public static final C0670x4 h = new C0670x4(1, 0.06f, 2.0f, 0.03f, 0.3f, 1.0f);
    public static final C0670x4 i = new C0670x4(1, 0.25f, 2.5f, 0.1f, 1.0f, 1.0f);
    public static final C0670x4 j = new C0670x4(1, 0.075f, 2.5f, 0.03f, 0.3f, 1.0f);
    public static final C0670x4 k = new C0670x4(1, 0.2f, 2.2f, 0.15f, 1.0f, 1.0f);
    public static final C0670x4 l = new C0670x4(1, 0.06f, 2.2f, 0.045f, 0.3f, 1.0f);
    public static final C0670x4 m = new C0670x4(1, 0.2f, 2.3f, 0.1f, 1.0f, 1.0f);
    public static final C0670x4 n = new C0670x4(1, 0.075f, 2.5f, 0.03f, 0.3f, 1.0f);
    public static final C0670x4 o = new C0670x4(1, 0.6f, 2.5f, 0.15f, 1.0f, 1.15f);
    public static final C0670x4 p = new C0670x4(1, 0.024f, 2.5f, 0.03f, 0.3f, 1.15f);
    public static final C0670x4 q = new C0670x4(2, 0.2f, 1.9f, 0.15f, 1.0f, 1.0f);
    public static final C0670x4 r = new C0670x4(2, 0.06f, 1.9f, 0.045f, 0.3f, 1.0f);
    public static final C0670x4 s = new C0670x4(2, 0.25f, 2.5f, 0.3f, 1.0f, 1.0f);
    public static final C0670x4 t = new C0670x4(2, 0.075f, 2.5f, 0.09f, 0.3f, 2.0f);
    public static final C0670x4 u = new C0670x4(2, 0.5f, 2.0f, 0.01f, 1.0f, 1.15f);
    public static final C0670x4 v = new C0670x4(2, 0.8f, 1.8f, 0.1f, 0.0f, 1.0f);
    public static final C0670x4 w = new C0670x4(2, 0.28f, 2.5f, 0.01f, 0.0f, 1.0f);
    public static final C0670x4 x = new C0670x4(1, 0.4f, 2.8f, 0.1f, 1.0f, 1.0f);
    public static final C0670x4 y = new C0670x4(1, 0.12f, 2.8f, 0.03f, 0.3f, 1.0f);
    public static final C0670x4 z = new C0670x4(1, 0.5f, 2.8f, 0.1f, 1.0f, 1.0f);
    public static final C0670x4 A = new C0670x4(1, 0.15f, 2.8f, 0.03f, 0.3f, 1.0f);
    public static final C0670x4 B = new C0670x4(1, 0.5f, 2.8f, 0.05f, 1.0f, 1.0f);
    public static final C0670x4 C = new C0670x4(1, 0.15f, 2.8f, 0.015f, 0.3f, 1.0f);
    public static final C0670x4 D = new C0670x4(1, 0.3f, 2.5f, 0.04f, 0.0f, 1.0f);
    public static final C0670x4 E = new C0670x4(1, 0.3f, 2.5f, 0.04f, 0.0f, 1.0f);
    public static final C0670x4 F = new C0670x4(1, 0.8f, 3.0f, 0.05f, 0.0f, 1.0f);
    public static final C0670x4 G = new C0670x4(1, 0.24f, 3.0f, 0.05f, 0.0f, 1.0f);
    public static final C0670x4 H = new C0670x4(1, 0.5f, 3.0f, 0.01f, 0.0f, 1.0f);
    public static final C0670x4 I = new C0670x4(1, 0.15f, 3.0f, 0.01f, 0.0f, 1.0f);
    public static final C0670x4 J = new C0670x4(1, 0.8f, 1.8f, 0.1f, 0.0f, 1.0f);
    public static final C0670x4 K = new C0670x4(1, 0.18f, 2.5f, 0.01f, 0.0f, 1.0f);
    public static final C0670x4 L = new C0670x4(1, 0.8f, 1.8f, 0.05f, 0.0f, 1.0f);
    public static final C0670x4 M = new C0670x4(1, 0.45f, 2.5f, 0.15f, 0.0f, 1.0f);
    public static final C0670x4 N = new C0670x4(1, 0.8f, 2.0f, 0.1f, 0.0f, 1.0f);
    public static final C0670x4 O = new C0670x4(1, 0.6f, 2.2f, 0.01f, 1.0f, 1.0f);
    public static final C0670x4 P = new C0670x4(1, 0.18f, 2.2f, 0.003f, 0.3f, 1.0f);
    public static final C0670x4 Q = new C0670x4(1, 0.6f, 2.0f, 0.02f, 1.0f, 1.0f);
    public static final C0670x4 R = new C0670x4(1, 0.18f, 2.0f, 0.006f, 0.3f, 1.0f);
    public static final C0670x4 S = new C0670x4(1, 0.8f, 2.5f, 0.03f, 1.0f, 1.0f);
    public static final C0670x4 T = new C0670x4(1, 0.24f, 2.5f, 0.009f, 0.3f, 1.0f);
    public static final C0670x4 U = new C0670x4(1, 0.6f, 2.2f, 0.1f, 1.0f, 1.0f);
    public static final C0670x4 V = new C0670x4(1, 0.18f, 2.2f, 0.03f, 0.3f, 1.0f);
    public static final C0670x4 W = new C0670x4(1, 0.8f, 2.5f, 0.03f, 1.0f, 1.0f);
    public static final C0670x4 X = new C0670x4(1, 0.24f, 2.5f, 0.09f, 0.3f, 1.0f);
    public static final C0670x4 Y = new C0670x4(1, 0.8f, 2.5f, 0.05f, 1.0f, 1.0f);
    public static final C0670x4 Z = new C0670x4(1, 0.18f, 2.5f, 0.015f, 0.3f, 1.0f);
    public static final C0670x4 a0 = new C0670x4(1, 0.5f, 2.5f, 0.05f, 1.0f, 1.0f);
    public static final C0670x4 b0 = new C0670x4(2, 0.6f, 1.9f, 0.1f, 1.0f, 1.0f);
    public static final C0670x4 c0 = new C0670x4(2, 0.18f, 1.9f, 0.03f, 0.3f, 1.0f);
    public static final C0670x4 d0 = new C0670x4(2, 0.25f, 2.5f, 0.3f, 1.0f, 1.0f);
    public static final C0670x4 e0 = new C0670x4(2, 0.12f, 2.5f, 0.09f, 0.3f, 2.0f);
    public static final C0670x4 f0 = new C0670x4(2, 0.15f, 1.8f, 0.01f, 0.0f, 1.0f);
    public static final C0670x4 g0 = new C0670x4(1, 0.6f, 2.8f, 0.08f, 1.0f, 0.8f);
    public static final C0670x4 h0 = new C0670x4(1, 0.18f, 2.8f, 0.024f, 0.3f, 0.8f);
    public static final C0670x4 i0 = new C0670x4(1, 0.5f, 2.8f, 0.05f, 1.0f, 1.0f);
    public static final C0670x4 j0 = new C0670x4(1, 0.15f, 2.8f, 0.015f, 0.3f, 1.0f);
    public static final C0670x4 k0 = new C0670x4(1, 0.5f, 2.8f, 0.05f, 1.0f, 1.0f);
    public static final C0670x4 l0 = new C0670x4(1, 0.15f, 2.8f, 0.015f, 0.3f, 1.0f);
    public static final C0670x4 m0 = new C0670x4(1, 0.25f, 2.5f, 0.06f, 0.0f, 1.0f);
    public static final C0670x4 n0 = new C0670x4(1, 0.05f, 2.5f, 0.06f, 0.0f, 1.0f);
    public static final C0670x4 o0 = new C0670x4(1, 0.1f, 3.0f, 0.01f, 0.0f, 1.0f);
    public static final C0670x4 p0 = new C0670x4(1, 0.03f, 3.0f, 0.01f, 0.0f, 1.0f);
    public static final C0670x4 q0 = new C0670x4(1, 0.15f, 3.0f, 0.01f, 0.0f, 1.0f);
    public static final C0670x4 r0 = new C0670x4(1, 0.045f, 3.0f, 0.01f, 0.0f, 1.0f);
    public static final C0670x4 s0 = new C0670x4(1, 0.15f, 1.8f, 0.01f, 0.0f, 1.0f);
    public static final C0670x4 t0 = new C0670x4(1, 0.15f, 1.8f, 0.02f, 0.0f, 1.0f);
    public static final C0670x4 u0 = new C0670x4(1, 0.1f, 2.5f, 0.03f, 0.0f, 1.0f);
    public static final C0670x4 v0 = new C0670x4(1, 0.15f, 2.0f, 0.01f, 0.0f, 1.0f);
    public static final C0670x4 w0 = new C0670x4(1, 0.25f, 1.8f, 0.03f, 0.0f, 1.0f);
    public static final C0670x4 x0 = new C0670x4(1, 0.08f, 1.8f, 0.01f, 0.0f, 1.0f);
    public static final C0670x4 y0 = new C0670x4(1, 0.25f, 1.8f, 0.03f, 0.0f, 1.0f);
    public static final C0670x4 z0 = new C0670x4(1, 0.08f, 1.8f, 0.01f, 0.0f, 1.0f);
    public static final float[][] A0 = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] B0 = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] C0 = {95.047f, 100.0f, 108.883f};
    public static final float[][] D0 = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final int[] E0 = new int[0];
    public static final long[] F0 = new long[0];
    public static final Object[] G0 = new Object[0];
    public static final String[] H0 = {SeedlingConstants.PluginFilePath.FOLDER_SDK_STANDARD, "accelerate", "decelerate", "linear"};
    public static final Za I0 = new Za(0);
    public static final boolean[] K0 = new boolean[3];
    public static final byte[] L0 = {48, 49, 53, 0};
    public static final byte[] M0 = {48, 49, 48, 0};
    public static final byte[] N0 = {48, 48, 57, 0};
    public static final byte[] O0 = {48, 48, 53, 0};
    public static final byte[] P0 = {48, 48, 49, 0};
    public static final byte[] Q0 = {48, 48, 49, 0};
    public static final byte[] R0 = {48, 48, 50, 0};

    static {
        int i2 = 12;
        J0 = new C0248i0(i2, "CONDITION_FALSE");
        S0 = new C0248i0(i2, "NONE");
        T0 = new C0248i0(i2, "PENDING");
    }

    public static final void A(CoroutineContext coroutineContext, Throwable th) throws IllegalAccessException, InvocationTargetException {
        Throwable runtimeException;
        Iterator it = AbstractC0061b8.a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC0033a8) it.next()).handleException(coroutineContext, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    AbstractC0324kl.f(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            AbstractC0324kl.f(th, new DiagnosticCoroutineContextException(coroutineContext));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static int B(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z2 = f5 > 0.008856452f;
        float f6 = z2 ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z2) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = C0;
        return Q6.b(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static final boolean C(ContextThemeWrapper contextThemeWrapper) {
        String str;
        boolean z2 = false;
        if (contextThemeWrapper.getTheme() == null) {
            if (AbstractC0614v4.a) {
                Log.e("COUIMaterialEffect", "isCOUIDarkThemeOrNightMode: context/theme null -> false");
            }
            return false;
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.getTheme().obtainStyledAttributes(AbstractC0155ej.a);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        boolean z5 = (contextThemeWrapper.getResources().getConfiguration().uiMode & 48) == 32;
        if (z3) {
            z2 = true;
        } else if (!z4) {
            z2 = z5;
        }
        if (AbstractC0614v4.a) {
            if (z3) {
                str = "isCOUIDarkTheme";
            } else {
                str = z4 ? "isCOUILightTheme" : "uiModeNight";
            }
            StringBuilder sb = new StringBuilder("isCOUIDarkThemeOrNightMode: ");
            sb.append(z2);
            sb.append(" (");
            sb.append(str);
            sb.append(") dark=");
            com.heytap.log.a.A(sb, z3, " light=", z4, " night=");
            sb.append(z5);
            sb.append(" ctx=");
            sb.append(contextThemeWrapper.getClass().getSimpleName());
            Log.d("COUIMaterialEffect", sb.toString());
        }
        return z2;
    }

    public static float D(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static InterfaceC0231hb G(XmlResourceParser xmlResourceParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            K(xmlResourceParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), Zi.b);
        String string = typedArrayObtainAttributes.getString(0);
        String string2 = typedArrayObtainAttributes.getString(4);
        String string3 = typedArrayObtainAttributes.getString(5);
        int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
        int integer = typedArrayObtainAttributes.getInteger(2, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(3, HLogConst.DEFAULT_MAX_LOG_FILES_MB);
        String string4 = typedArrayObtainAttributes.getString(6);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlResourceParser.next() != 3) {
                K(xmlResourceParser);
            }
            return new C0314kb(new N6(string, I(resources, resourceId), string2, string3), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlResourceParser.next() != 3) {
            if (xmlResourceParser.getEventType() == 2) {
                if (xmlResourceParser.getName().equals("font")) {
                    TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), Zi.c);
                    int i2 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, VibrateUtils.STRENGTH_OFFSET);
                    boolean z2 = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                    int i3 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                    String string5 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                    int i4 = typedArrayObtainAttributes2.getInt(i3, 0);
                    int i5 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                    int resourceId2 = typedArrayObtainAttributes2.getResourceId(i5, 0);
                    String string6 = typedArrayObtainAttributes2.getString(i5);
                    typedArrayObtainAttributes2.recycle();
                    while (xmlResourceParser.next() != 3) {
                        K(xmlResourceParser);
                    }
                    arrayList.add(new C0286jb(string6, i2, string5, i4, resourceId2, z2));
                } else {
                    K(xmlResourceParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C0259ib((C0286jb[]) arrayList.toArray(new C0286jb[0]));
    }

    public static String H(BufferedReader bufferedReader) {
        StringBuilder sb = new StringBuilder();
        try {
            try {
                String line = bufferedReader.readLine();
                while (line != null) {
                    sb.append(line);
                    sb.append('\n');
                    line = bufferedReader.readLine();
                }
            } catch (Exception e2) {
                Ze.e("FileReadUtils", e2.toString());
            }
            fr.h(bufferedReader);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            return string;
        } catch (Throwable th) {
            fr.h(bufferedReader);
            throw th;
        }
    }

    public static List I(Resources resources, int i2) {
        if (i2 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i2);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (AbstractC0203gb.a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i3 = 0; i3 < typedArrayObtainTypedArray.length(); i3++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static final String J(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            Intrinsics.checkNotNullParameter(file, "file");
            return H(new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8)));
        } catch (Exception e2) {
            Ze.d("FileReadUtils", Intrinsics.stringPlus("readFile error, file:", file.getPath()), e2);
            return null;
        }
    }

    public static void K(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int i2 = 1;
        while (i2 > 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    public static final String L(Continuation continuation) {
        Object objA;
        if (continuation instanceof O8) {
            return continuation.toString();
        }
        try {
            objA = continuation + '@' + t(continuation);
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        if (Result.a(objA) != null) {
            objA = continuation.getClass().getName() + '@' + t(continuation);
        }
        return (String) objA;
    }

    public static final Object M(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, Continuation continuation) {
        Object objC = kotlinx.coroutines.internal.b.c(coroutineContext, obj2);
        try {
            Object objInvoke = ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(obj, new C0744zm(continuation, coroutineContext));
            kotlinx.coroutines.internal.b.a(coroutineContext, objC);
            if (objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objInvoke;
        } catch (Throwable th) {
            kotlinx.coroutines.internal.b.a(coroutineContext, objC);
            throw th;
        }
    }

    public static float N() {
        return ((float) Math.pow((((double) 50.0f) + 16.0d) / 116.0d, 3.0d)) * 100.0f;
    }

    public static final kotlinx.coroutines.flow.p a(Object obj) {
        if (obj == null) {
            obj = fr.p;
        }
        return new kotlinx.coroutines.flow.p(obj);
    }

    public static List b(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        Intrinsics.checkNotNullExpressionValue(listAsList, "asList(...)");
        return listAsList;
    }

    public static final int c(int i2, int i3, int[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = array[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    public static final int d(long[] array, int i2, long j2) {
        Intrinsics.checkNotNullParameter(array, "array");
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = array[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final Bundle e(Pair... pairArr) {
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair pair : pairArr) {
            String str = (String) pair.a();
            Object objB = pair.b();
            if (objB == null) {
                bundle.putString(str, null);
            } else if (objB instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) objB).booleanValue());
            } else if (objB instanceof Byte) {
                bundle.putByte(str, ((Number) objB).byteValue());
            } else if (objB instanceof Character) {
                bundle.putChar(str, ((Character) objB).charValue());
            } else if (objB instanceof Double) {
                bundle.putDouble(str, ((Number) objB).doubleValue());
            } else if (objB instanceof Float) {
                bundle.putFloat(str, ((Number) objB).floatValue());
            } else if (objB instanceof Integer) {
                bundle.putInt(str, ((Number) objB).intValue());
            } else if (objB instanceof Long) {
                bundle.putLong(str, ((Number) objB).longValue());
            } else if (objB instanceof Short) {
                bundle.putShort(str, ((Number) objB).shortValue());
            } else if (objB instanceof Bundle) {
                bundle.putBundle(str, (Bundle) objB);
            } else if (objB instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) objB);
            } else if (objB instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) objB);
            } else if (objB instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) objB);
            } else if (objB instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) objB);
            } else if (objB instanceof char[]) {
                bundle.putCharArray(str, (char[]) objB);
            } else if (objB instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) objB);
            } else if (objB instanceof float[]) {
                bundle.putFloatArray(str, (float[]) objB);
            } else if (objB instanceof int[]) {
                bundle.putIntArray(str, (int[]) objB);
            } else if (objB instanceof long[]) {
                bundle.putLongArray(str, (long[]) objB);
            } else if (objB instanceof short[]) {
                bundle.putShortArray(str, (short[]) objB);
            } else if (objB instanceof Object[]) {
                Class<?> componentType = objB.getClass().getComponentType();
                Intrinsics.checkNotNull(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Intrinsics.checkNotNull(objB, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    bundle.putParcelableArray(str, (Parcelable[]) objB);
                } else if (String.class.isAssignableFrom(componentType)) {
                    Intrinsics.checkNotNull(objB, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    bundle.putStringArray(str, (String[]) objB);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    Intrinsics.checkNotNull(objB, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    bundle.putCharSequenceArray(str, (CharSequence[]) objB);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + Typography.quote);
                    }
                    bundle.putSerializable(str, (Serializable) objB);
                }
            } else if (objB instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) objB);
            } else if (objB instanceof IBinder) {
                bundle.putBinder(str, (IBinder) objB);
            } else if (objB instanceof Size) {
                AbstractC0585u3.a(bundle, str, (Size) objB);
            } else {
                if (!(objB instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + objB.getClass().getCanonicalName() + " for key \"" + str + Typography.quote);
                }
                AbstractC0585u3.b(bundle, str, (SizeF) objB);
            }
        }
        return bundle;
    }

    public static boolean f(int i2, int i3) {
        int i4;
        if (v() > i2) {
            return true;
        }
        if (v() == i2) {
            try {
                i4 = OplusBuild.VERSION.SDK_SUB_VERSION;
            } catch (Throwable unused) {
                i4 = 0;
            }
            if (i4 >= i3) {
                return true;
            }
        }
        return false;
    }

    public static final void g(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AbstractC0324kl.f(th, th2);
            }
        }
    }

    public static String h(Object[] objArr) {
        if (objArr == null) {
            return "null";
        }
        int length = objArr.length;
        if (length > 429496729) {
            length = 429496729;
        }
        StringBuilder sb = new StringBuilder((length * 5) + 2);
        i(objArr, sb, new ArrayList());
        return sb.toString();
    }

    public static final void i(Object[] objArr, StringBuilder sb, ArrayList arrayList) {
        if (arrayList.contains(objArr)) {
            sb.append("[...]");
            return;
        }
        arrayList.add(objArr);
        sb.append('[');
        int length = objArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i2 != 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2];
            if (obj == null) {
                sb.append("null");
            } else if (obj instanceof Object[]) {
                i((Object[]) obj, sb, arrayList);
                Unit unit = Unit.a;
            } else if (obj instanceof byte[]) {
                String string = Arrays.toString((byte[]) obj);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb.append(string);
            } else if (obj instanceof short[]) {
                String string2 = Arrays.toString((short[]) obj);
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                sb.append(string2);
            } else if (obj instanceof int[]) {
                String string3 = Arrays.toString((int[]) obj);
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                sb.append(string3);
            } else if (obj instanceof long[]) {
                String string4 = Arrays.toString((long[]) obj);
                Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                sb.append(string4);
            } else if (obj instanceof float[]) {
                String string5 = Arrays.toString((float[]) obj);
                Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                sb.append(string5);
            } else if (obj instanceof double[]) {
                String string6 = Arrays.toString((double[]) obj);
                Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
                sb.append(string6);
            } else if (obj instanceof char[]) {
                String string7 = Arrays.toString((char[]) obj);
                Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
                sb.append(string7);
            } else if (obj instanceof boolean[]) {
                String string8 = Arrays.toString((boolean[]) obj);
                Intrinsics.checkNotNullExpressionValue(string8, "toString(...)");
                sb.append(string8);
            } else {
                if (obj instanceof Ko) {
                    throw null;
                }
                if (obj instanceof Ro) {
                    throw null;
                }
                if (obj instanceof No) {
                    throw null;
                }
                if (obj instanceof Po) {
                    throw null;
                }
                sb.append(obj.toString());
            }
        }
        sb.append(']');
        arrayList.remove(H6.R(arrayList));
    }

    public static void j(int i2, int i3, int[] iArr, int[] destination, int i4) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(iArr, i3, destination, i2, i4 - i3);
    }

    public static void k(Object[] objArr, Object[] destination, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(objArr, i3, destination, i2, i4 - i3);
    }

    public static void l(float[] fArr, float[] destination) {
        int length = fArr.length;
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(fArr, 0, destination, 0, length);
    }

    public static /* synthetic */ void m(Object[] objArr, Object[] objArr2, int i2, int i3, int i4) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        k(objArr, objArr2, 0, i2, i3);
    }

    public static Object[] n(Object[] objArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        int length = objArr.length;
        if (i3 <= length) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i2, i3);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + length + ").");
    }

    public static final defpackage.a o(float f2, float f3, float f4) {
        defpackage.a aVar = new defpackage.a();
        aVar.a = null;
        defpackage.b force = new defpackage.b(100.0f);
        force.c = 1 - f2;
        force.d = false;
        force.b = (float) Math.sqrt(Math.pow(6.283185307179586d / ((double) f3), 2.0d));
        force.d = false;
        aVar.c = f4;
        aVar.e = f4;
        aVar.b = 0.0f;
        Intrinsics.checkNotNullParameter(force, "force");
        aVar.a = force;
        aVar.a();
        return aVar;
    }

    public static final void p(Object[] objArr, C0248i0 c0248i0, int i2, int i3) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Arrays.fill(objArr, i2, i3, c0248i0);
    }

    public static C0093cc q(C0093cc c0093cc) {
        return (((((double) Math.round(c0093cc.a)) > 90.0d ? 1 : (((double) Math.round(c0093cc.a)) == 90.0d ? 0 : -1)) >= 0 && (((double) Math.round(c0093cc.a)) > 111.0d ? 1 : (((double) Math.round(c0093cc.a)) == 111.0d ? 0 : -1)) <= 0) && ((((double) Math.round(c0093cc.b)) > 16.0d ? 1 : (((double) Math.round(c0093cc.b)) == 16.0d ? 0 : -1)) > 0) && (((double) Math.round(c0093cc.c)) < 65.0d)) ? C0093cc.a(c0093cc.a, c0093cc.b, 70.0d) : c0093cc;
    }

    public static String r(Context context) {
        ApplicationInfo applicationInfo;
        CharSequence charSequenceLoadLabel;
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            return (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (charSequenceLoadLabel = applicationInfo.loadLabel(packageManager)) == null) ? "0" : charSequenceLoadLabel.toString();
        } catch (Exception e2) {
            AbstractC0594uc.h("ApkInfoUtil", e2.toString());
            return "0";
        }
    }

    public static C0108d s(Context context, N6 n6) throws PackageManager.NameNotFoundException {
        Cursor cursorQuery;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String str = (String) n6.b;
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException(com.heytap.log.a.B("No package found for authority: ", str));
        }
        String str2 = providerInfoResolveContentProvider.packageName;
        String str3 = (String) n6.c;
        if (!str2.equals(str3)) {
            throw new PackageManager.NameNotFoundException(com.heytap.log.a.h("Found content provider ", str, ", but package was not ", str3));
        }
        Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        Za za = I0;
        Collections.sort(arrayList, za);
        List listI = (List) n6.e;
        if (listI == null) {
            listI = I(resources, 0);
        }
        int i2 = 0;
        loop1: while (true) {
            cursorQuery = null;
            if (i2 >= listI.size()) {
                providerInfoResolveContentProvider = null;
                break;
            }
            ArrayList arrayList2 = new ArrayList((Collection) listI.get(i2));
            Collections.sort(arrayList2, za);
            if (arrayList.size() == arrayList2.size()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break loop1;
                    }
                    if (!Arrays.equals((byte[]) arrayList.get(i3), (byte[]) arrayList2.get(i3))) {
                        break;
                    }
                    i3++;
                }
            }
            i2++;
        }
        if (providerInfoResolveContentProvider == null) {
            return new C0108d(1, (C0342lb[]) null);
        }
        String str4 = providerInfoResolveContentProvider.authority;
        ArrayList arrayList3 = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str4).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str4).appendPath("file").build();
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
        try {
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            String[] strArr2 = {(String) n6.d};
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, strArr, "query = ?", strArr2, null, null);
                } catch (RemoteException e2) {
                    Log.w("FontsProvider", "Unable to query the content provider", e2);
                }
            }
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                int columnIndex = cursorQuery.getColumnIndex("result_code");
                arrayList3 = new ArrayList();
                int columnIndex2 = cursorQuery.getColumnIndex("_id");
                int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                while (cursorQuery.moveToNext()) {
                    arrayList3.add(new C0342lb(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3)), columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : VibrateUtils.STRENGTH_OFFSET, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0));
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            return new C0108d(0, (C0342lb[]) arrayList3.toArray(new C0342lb[0]));
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            throw th;
        }
    }

    public static final String t(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int u(CardAction cardAction) {
        Intrinsics.checkNotNullParameter(cardAction, "<this>");
        if (cardAction.getAction() == 2) {
            ConcurrentHashMap<String, String> param = cardAction.getParam();
            String str = param != null ? param.get("life_circle") : null;
            if (str != null) {
                switch (str.hashCode()) {
                    case -1352294148:
                        if (str.equals(CardAction.LIFE_CIRCLE_VALUE_CREATE)) {
                            return 300;
                        }
                        break;
                    case -1219769254:
                        if (str.equals("subscribed")) {
                            return 200;
                        }
                        break;
                    case -934426579:
                        if (str.equals(CardAction.LIFE_CIRCLE_VALUE_RESUME)) {
                            return 600;
                        }
                        break;
                    case -573930144:
                        if (str.equals(CardAction.LIFE_CIRCLE_VALUE_UPDATE_DATA)) {
                            return 300;
                        }
                        break;
                    case 3202370:
                        if (str.equals(CardAction.LIFE_CIRCLE_VALUE_HIDE)) {
                            return 700;
                        }
                        break;
                    case 3529469:
                        if (str.equals(CardAction.LIFE_CIRCLE_VALUE_SHOW)) {
                            return 600;
                        }
                        break;
                    case 106440182:
                        if (str.equals("pause")) {
                            return 700;
                        }
                        break;
                    case 901853107:
                        if (str.equals("unsubscribed")) {
                            return 900;
                        }
                        break;
                    case 1557372922:
                        if (str.equals("destroy")) {
                            return 1000;
                        }
                        break;
                }
            }
        }
        return 0;
    }

    public static int v() {
        boolean z2;
        String strValueOf;
        try {
            Class.forName("com.oplus.os.OplusBuild");
            z2 = true;
        } catch (Exception unused) {
            z2 = false;
        }
        char[] cArr = P3.d;
        if (z2) {
            strValueOf = "com.oplus.os.OplusBuild";
        } else {
            P3.p().getClass();
            char[] cArr2 = new char[23];
            for (int i2 = 0; i2 < 23; i2++) {
                cArr2[i2] = cArr[P3.f[i2]];
            }
            strValueOf = String.valueOf(cArr2);
        }
        V0 = strValueOf;
        try {
            Class.forName("com.oplus.os.OplusBuild");
        } catch (Exception unused2) {
            P3.p().getClass();
            char[] cArr3 = new char[17];
            for (int i3 = 0; i3 < 17; i3++) {
                cArr3[i3] = cArr[P3.g[i3]];
            }
            String.valueOf(cArr3);
        }
        try {
            Class.forName(V0);
            return OplusBuild.VERSION.SDK_VERSION;
        } catch (Throwable th) {
            Log.e("COUIVersionUtil", "getOSVersionCode failed. error = " + th.getMessage());
            return 0;
        }
    }

    public static String w(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (Exception e2) {
            AbstractC0594uc.h("ApkInfoUtil", e2.toString());
            return "0";
        }
    }

    public static final String x() {
        if (Z0 == null) {
            String brand = SystemProperties.get("ro.product.brand");
            Intrinsics.checkNotNullExpressionValue(brand, "brand");
            if (brand.length() == 0) {
                brand = SystemProperties.get("ro.product.brand.sub");
            }
            if (brand.length() == 0) {
                Ze.c("DeviceBrandUtils", "getPhoneBrand: get brand error, brand is null or empty");
                brand = "REALME";
            }
            Z0 = brand;
        }
        String str = Z0;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sBrand");
            str = null;
        }
        Ze.a("DeviceBrandUtils", Intrinsics.stringPlus("getPhoneBrand: brand: ", str));
        String str2 = Z0;
        if (str2 != null) {
            return str2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sBrand");
        return null;
    }

    public static int y(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception e2) {
            AbstractC0594uc.h("ApkInfoUtil", e2.toString());
            return 0;
        }
    }

    public static String z(Context context) {
        String str;
        String str2 = "0";
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (packageInfo == null || (str = packageInfo.versionName) == null) {
                return "0";
            }
            try {
                AbstractC0594uc.m("ApkInfoUtil", "versionName=" + packageInfo.versionName);
                return str;
            } catch (Exception e2) {
                e = e2;
                str2 = str;
                AbstractC0594uc.h("ApkInfoUtil", e.toString());
                return str2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public abstract void E(Throwable th);

    public abstract void F(R7 r7);
}
