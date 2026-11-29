package com.heytap.log.core.bean;

import android.R;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.graphics.drawable.VectorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.heytap.log.Settings;
import com.heytap.log.UrlProvider;
import com.heytap.log.collect.auto.d;
import com.heytap.log.strategy.f;
import com.heytap.log.uploader.h;
import com.heytap.log.uploader.k;
import com.oplus.systemui.livealert.seedling.origin.C;
import com.oplus.systemui.livealert.seedling.origin.InterfaceC0022h;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0382mn;
import com.oplus.systemui.plugins.r8.C0668x2;
import com.oplus.systemui.plugins.r8.D7;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Lh;
import com.oplus.systemui.plugins.r8.Mh;
import com.oplus.systemui.plugins.r8.N6;
import com.oplus.systemui.plugins.r8.Q6;
import com.oplus.systemui.plugins.r8.R7;
import com.oplus.systemui.plugins.r8.T7;
import com.oplus.systemui.plugins.r8.fr;
import com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0751b;
import com.oplus.systemui.plugins.seedling.common.transition.u;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.j;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.l;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.N;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.y;
import com.oplus.systemui.plugins.shared.data.media.model.n;
import com.oplus.systemui.plugins.shared.data.parse.CustomUIParseException;
import com.oplus.systemui.plugins.shared.data.protocol.q;
import com.oplus.systemui.plugins.shared.data.protocol.r;
import com.oplus.systemui.plugins.shared.template.component.model.F;
import com.oplus.systemui.plugins.shared.template.component.model.M;
import com.oplus.systemui.plugins.shared.template.component.model.PositionEnum;
import com.oplus.utrace.hlog.HLogUtils;
import com.oplus.wrapper.util.MathUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static String a = ":";
    public static String b;

    public static boolean A(int i, ArrayList progressPoints) {
        Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
        List listI = I(progressPoints);
        return listI.size() >= 3 && i > ((Number) L6.b0(listI)).intValue() && i < ((Number) L6.h0(listI)).intValue();
    }

    public static Drawable B(Icon icon, Context context) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            objA = icon.loadDrawable(context);
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            o.d("Template", "IconModel", "load drawable failed, " + thA, null, 8);
        }
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        return (Drawable) objA;
    }

    public static void C(String str, long j, long j2, String str2, String str3, String str4, long j3, d dVar) {
        long time;
        int i;
        long j4;
        ArrayList arrayList = new ArrayList();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HH");
        Log.e("FileZipper", "getFiles:" + simpleDateFormat.format(new Date(j)) + " to " + simpleDateFormat.format(new Date(j2)));
        try {
            time = simpleDateFormat.parse(simpleDateFormat.format(new Date(j))).getTime();
        } catch (ParseException unused) {
            time = j;
        }
        File fileC = com.heytap.log.util.c.c(str2);
        int i2 = 1;
        if (fileC != null) {
            j4 = 0;
            File[] fileArrListFiles = fileC.listFiles(new com.heytap.log.uploader.a());
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                i = 0;
            } else {
                for (File file : fileArrListFiles) {
                    try {
                        String[] strArrSplit = file.getName().split("\\.")[0].split("_");
                        long time2 = simpleDateFormat.parse(strArrSplit[strArrSplit.length - 4] + "-" + strArrSplit[strArrSplit.length - 3] + "-" + strArrSplit[strArrSplit.length - 2] + "-" + strArrSplit[strArrSplit.length - 1]).getTime();
                        if (j <= 0 || j2 <= 0 || (time2 >= time && time2 <= j2)) {
                            arrayList.add(file);
                        }
                    } catch (Exception unused2) {
                        Log.e("FileZipper", "zip files exception !");
                    }
                }
                try {
                    HashMap map = new HashMap();
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        File file2 = (File) obj;
                        map.put(file2, Long.valueOf(file2.lastModified()));
                    }
                    i = 0;
                    try {
                        Collections.sort(arrayList, new com.heytap.log.uploader.b(i, map));
                    } catch (Exception e) {
                        e = e;
                        Log.e("FileZipper", "sort files exception: " + e.getMessage());
                    }
                } catch (Exception e2) {
                    e = e2;
                    i = 0;
                }
            }
        } else {
            i = 0;
            j4 = 0;
        }
        if (arrayList.size() == 0) {
            dVar.K(-101, "no match file");
            return;
        }
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                File file3 = (File) it.next();
                if (file3 != null && !TextUtils.isEmpty(file3.getName())) {
                    if (!file3.getName().contains(str)) {
                        it.remove();
                    }
                }
                if (file3 != null && file3.length() > j4) {
                    i2 = i;
                }
            }
            if (i2 != 0) {
                dVar.K(-101, "no match file");
                return;
            }
        } catch (Exception unused3) {
        }
        com.heytap.log.core.a aVar = com.heytap.log.core.b.h;
        StringBuilder sbO = com.heytap.log.a.o("opluslog_", str4, "_");
        sbO.append(UUID.randomUUID());
        sbO.append(".zip");
        f(sbO.toString(), str3, arrayList, j3, dVar);
    }

    public static CustomUIParseException D(String where, String field, String str) {
        Intrinsics.checkNotNullParameter(where, "where");
        Intrinsics.checkNotNullParameter(field, "field");
        return E(where, "missing required field '" + field + "'", str);
    }

    public static CustomUIParseException E(String where, String description, String str) {
        String strC;
        Intrinsics.checkNotNullParameter(where, "where");
        Intrinsics.checkNotNullParameter(description, "description");
        if (str == null || (strC = com.heytap.log.a.C(" (", str, ")")) == null) {
            strC = "";
        }
        String message = "[" + where + "] " + description + strC;
        Intrinsics.checkNotNullParameter(message, "message");
        return new CustomUIParseException(message);
    }

    public static com.oplus.systemui.plugins.shared.data.protocol.b F(String uri, String str) {
        Object next;
        String lowerCase;
        String lowerCase2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String string = StringsKt__StringsKt.trim((CharSequence) uri).toString();
        if (StringsKt__StringsJVMKt.startsWith(string, "content://", true)) {
            return new com.oplus.systemui.plugins.shared.data.protocol.b(q.e, string, str, string);
        }
        int length = string.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (string.charAt(i) == '/') {
                break;
            }
            i++;
        }
        if (i <= 0 || i >= string.length() - 1) {
            return null;
        }
        String prefix = string.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(prefix, "substring(...)");
        String strSubstring = string.substring(i + 1, string.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        InterfaceC0206ge interfaceC0206ge = r.d;
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Iterator it = ((List) r.d.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str2 = ((r) next).a;
            Locale locale = Locale.ROOT;
            lowerCase = str2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            lowerCase2 = prefix.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        } while (!Intrinsics.areEqual(lowerCase, lowerCase2));
        r rVar = (r) next;
        if (rVar == null) {
            return null;
        }
        return new com.oplus.systemui.plugins.shared.data.protocol.b(rVar, strSubstring, str, string);
    }

    public static final Pair G(List list, int i) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((F) next).b != 4);
        F f = (F) next;
        if (f == null) {
            return new Pair(Integer.valueOf(i), Integer.valueOf(i));
        }
        int i2 = f.c;
        Integer num = f.d;
        return new Pair(Integer.valueOf(num != null ? num.intValue() : i2), Integer.valueOf(i2));
    }

    public static boolean H(C0822a c0822a) {
        if ((c0822a instanceof C0829c) || (c0822a instanceof C0832f) || (c0822a instanceof C0833g)) {
            return true;
        }
        if (AbstractC0751b.a()) {
            return (c0822a instanceof y) || (c0822a instanceof N);
        }
        return false;
    }

    public static List I(ArrayList progressPoints) {
        Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
        ArrayList arrayList = new ArrayList(I6.W(progressPoints));
        int size = progressPoints.size();
        int i = 0;
        while (i < size) {
            Object obj = progressPoints.get(i);
            i++;
            arrayList.add(Integer.valueOf(((M) obj).a));
        }
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        if (arrayList.size() <= 1) {
            return L6.r0(arrayList);
        }
        Object[] array = arrayList.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        Intrinsics.checkNotNullParameter(comparableArr, "<this>");
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return AbstractC0423o8.b(array);
    }

    public static Bitmap J(Drawable drawable) {
        Object objA;
        if (drawable != null) {
            try {
                objA = fr.O(drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
        } else {
            objA = null;
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            o.d("Template", "IconModel", "load bitmap failed, " + thA, null, 8);
        }
        return (Bitmap) (objA instanceof Result.Failure ? null : objA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final l K(com.oplus.systemui.plugins.seedling.engine.animatorengine.a fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        if (fragment instanceof l) {
            return (l) fragment;
        }
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new j(fragment);
    }

    public static final Drawable L(Drawable drawable) {
        Drawable drawableNewDrawable;
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        Drawable.ConstantState constantState = drawable.getConstantState();
        return (constantState == null || (drawableNewDrawable = constantState.newDrawable()) == null || (drawableMutate = drawableNewDrawable.mutate()) == null) ? drawable : drawableMutate;
    }

    public static final int M(int i) {
        int iA;
        int iRound;
        float[] fArr = new float[3];
        ThreadLocal threadLocal = Q6.a;
        Q6.a(Color.red(i), Color.green(i), Color.blue(i), fArr);
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        if (fArr[2] < 0.6f) {
            Intrinsics.checkNotNullParameter(fArr, "<this>");
            fArr[2] = 0.6f;
        }
        int iA2 = 0;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float fAbs = (1.0f - Math.abs((f3 * 2.0f) - 1.0f)) * f2;
        float f4 = f3 - (0.5f * fAbs);
        float fAbs2 = (1.0f - Math.abs(((f / 60.0f) % 2.0f) - 1.0f)) * fAbs;
        switch (((int) f) / 60) {
            case 0:
                iA2 = AbstractC0517rj.a(fAbs, f4, 255.0f);
                iA = AbstractC0517rj.a(fAbs2, f4, 255.0f);
                iRound = Math.round(f4 * 255.0f);
                break;
            case 1:
                iA2 = AbstractC0517rj.a(fAbs2, f4, 255.0f);
                iA = AbstractC0517rj.a(fAbs, f4, 255.0f);
                iRound = Math.round(f4 * 255.0f);
                break;
            case 2:
                iA2 = Math.round(f4 * 255.0f);
                iA = AbstractC0517rj.a(fAbs, f4, 255.0f);
                iRound = AbstractC0517rj.a(fAbs2, f4, 255.0f);
                break;
            case 3:
                iA2 = Math.round(f4 * 255.0f);
                iA = AbstractC0517rj.a(fAbs2, f4, 255.0f);
                iRound = AbstractC0517rj.a(fAbs, f4, 255.0f);
                break;
            case 4:
                iA2 = AbstractC0517rj.a(fAbs2, f4, 255.0f);
                iA = Math.round(f4 * 255.0f);
                iRound = AbstractC0517rj.a(fAbs, f4, 255.0f);
                break;
            case 5:
            case 6:
                iA2 = AbstractC0517rj.a(fAbs, f4, 255.0f);
                iA = Math.round(f4 * 255.0f);
                iRound = AbstractC0517rj.a(fAbs2, f4, 255.0f);
                break;
            default:
                iRound = 0;
                iA = 0;
                break;
        }
        return Color.rgb(Q6.i(iA2), Q6.i(iA), Q6.i(iRound));
    }

    public static final ArrayList N(ArrayList arrayList, Context hostContext, String serviceKey) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(serviceKey, "serviceKey");
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Notification.Action action = (Notification.Action) obj;
            Intrinsics.checkNotNullParameter(action, "<this>");
            Intrinsics.checkNotNullParameter(hostContext, "hostContext");
            Intrinsics.checkNotNullParameter(serviceKey, "serviceKey");
            com.oplus.systemui.plugins.shared.data.media.model.o oVarA = n.a(hostContext, serviceKey, action);
            if (oVarA != null) {
                arrayList2.add(oVarA);
            }
        }
        return arrayList2;
    }

    public static final int O(EntryType entryType) {
        Intrinsics.checkNotNullParameter(entryType, "<this>");
        if (entryType == EntryType.ENTRY_STATUS_BAR) {
            return 8;
        }
        if (entryType == EntryType.ENTRY_NOTIFICATION) {
            return 16;
        }
        return entryType == EntryType.ENTRY_AOD ? 4 : -1;
    }

    public static final int P(ViewSize viewSize) {
        Intrinsics.checkNotNullParameter(viewSize, "<this>");
        if (viewSize == ViewSize.c) {
            return 7;
        }
        if (viewSize == ViewSize.d) {
            return 8;
        }
        return (viewSize == ViewSize.e || viewSize == ViewSize.f) ? 9 : 0;
    }

    public static final String Q(Context context, long j) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long hours = timeUnit.toHours(j);
        long minutes = timeUnit.toMinutes(j) % 60;
        long j2 = j % 60;
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        String languageTag = locale != null ? locale.toLanguageTag() : null;
        if (Intrinsics.areEqual(languageTag, b)) {
            strValueOf = a;
        } else {
            Intrinsics.checkNotNullParameter(context, "context");
            DateFormat timeFormat = android.text.format.DateFormat.getTimeFormat(context);
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 13);
            calendar.set(12, 13);
            String str = timeFormat.format(calendar.getTime());
            Intrinsics.checkNotNull(str);
            int length = str.length();
            int i = 0;
            boolean z = false;
            while (true) {
                if (i >= length) {
                    strValueOf = ":";
                    break;
                }
                char cCharAt = str.charAt(i);
                if (!Character.isDigit(cCharAt)) {
                    if (z && !Character.isDigit(cCharAt) && !Character.isLetter(cCharAt) && !CharsKt.isWhitespace(cCharAt)) {
                        strValueOf = String.valueOf(cCharAt);
                        break;
                    }
                    z = false;
                } else {
                    z = true;
                }
                i++;
            }
            a = strValueOf;
            b = languageTag;
        }
        if (hours <= 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.getDefault(), com.heytap.log.a.C("%02d", strValueOf, "%02d"), Arrays.copyOf(new Object[]{Long.valueOf(minutes), Long.valueOf(j2)}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str3 = String.format(Locale.getDefault(), "%02d" + strValueOf + "%02d" + strValueOf + "%02d", Arrays.copyOf(new Object[]{Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(j2)}, 3));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    public static String R(int[]... iArr) {
        int length = iArr.length;
        int length2 = 0;
        for (int[] iArr2 : iArr) {
            length2 += iArr2.length;
        }
        byte[] bArr = new byte[length2];
        int length3 = 0;
        for (int i = 0; i < length; i++) {
            int[] iArr3 = iArr[i];
            int length4 = iArr3.length;
            byte[] bArr2 = new byte[length4];
            for (int i2 = 0; i2 < length4; i2++) {
                bArr2[i2] = (byte) (iArr3[i2] ^ 17);
            }
            System.arraycopy(bArr2, 0, bArr, length3, iArr[i].length);
            length3 += iArr[i].length;
        }
        return new String(bArr);
    }

    public static final void S(ConstraintLayout leftParent, View leftTargetView, View leftAnchorView, ConstraintLayout rightParent, View rightTargetView, View rightAnchorView, PositionEnum pos, boolean z) {
        PositionEnum positionEnum;
        Intrinsics.checkNotNullParameter(leftParent, "leftParent");
        Intrinsics.checkNotNullParameter(leftTargetView, "leftTargetView");
        Intrinsics.checkNotNullParameter(leftAnchorView, "leftAnchorView");
        Intrinsics.checkNotNullParameter(rightParent, "rightParent");
        Intrinsics.checkNotNullParameter(rightTargetView, "rightTargetView");
        Intrinsics.checkNotNullParameter(rightAnchorView, "rightAnchorView");
        Intrinsics.checkNotNullParameter(pos, "pos");
        int iOrdinal = pos.ordinal();
        if (iOrdinal != 1) {
            positionEnum = iOrdinal != 3 ? pos : PositionEnum.LEFT;
        } else {
            positionEnum = PositionEnum.RIGHT;
        }
        a(leftParent, leftTargetView, leftAnchorView, pos, z);
        a(rightParent, rightTargetView, rightAnchorView, positionEnum, z);
    }

    public static void a(ConstraintLayout constraintLayout, View view, View view2, PositionEnum positionEnum, boolean z) {
        if (Intrinsics.areEqual(view, view2)) {
            return;
        }
        D7 d7 = new D7();
        d7.e(constraintLayout);
        int iOrdinal = positionEnum.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal == 5) {
                            if (z) {
                                d7.f(view.getId(), 6, view2.getId(), 6);
                                d7.f(view.getId(), 7, view2.getId(), 7);
                                d7.o(0.5f, view.getId());
                            } else {
                                d7.f(view.getId(), 3, view2.getId(), 3);
                                d7.f(view.getId(), 4, view2.getId(), 4);
                                d7.q(0.5f, view.getId());
                            }
                        }
                    } else if (!z) {
                        d7.f(view.getId(), 3, view2.getId(), 3);
                        d7.f(view.getId(), 4, view2.getId(), 4);
                        d7.q(1.0f, view.getId());
                    }
                } else if (z) {
                    d7.d(view.getId(), 6);
                    d7.f(view.getId(), 7, view2.getId(), 7);
                    d7.o(1.0f, view.getId());
                }
            } else if (!z) {
                d7.f(view.getId(), 3, view2.getId(), 3);
                d7.f(view.getId(), 4, view2.getId(), 4);
                d7.q(0.0f, view.getId());
            }
        } else if (z) {
            d7.d(view.getId(), 7);
            d7.f(view.getId(), 6, view2.getId(), 6);
            d7.o(0.0f, view.getId());
        }
        d7.a(constraintLayout);
    }

    public static final Pair b(Context context, Drawable drawable, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        boolean z = drawable instanceof VectorDrawable;
        if (z) {
            drawable.setColorFilter(T7.a(context, R.color.white), PorterDuff.Mode.SRC_ATOP);
        }
        Bitmap bitmapD = f.d(drawable, i, i);
        if (!z) {
            Intrinsics.checkNotNull(bitmapD);
            if (x(bitmapD, context)) {
                return new Pair(f.c(drawable, i, i), Boolean.TRUE);
            }
        }
        return new Pair(bitmapD, Boolean.FALSE);
    }

    public static final String c(String key, String str, Integer num) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (num == null || num.intValue() != 3 || str == null) {
            str = "";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", key);
        jSONObject.put("task", str);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String e(int i, String key, String str, Integer num) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        if (num == null || num.intValue() != 3 || str == null) {
            str = "";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", key);
        jSONObject.put("task", str);
        jSONObject.put("jump", i);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0227  */
    public static void f(String str, String str2, ArrayList arrayList, long j, d dVar) {
        String packageName;
        String strBuildLogger$lambda$9;
        ArrayList arrayList2 = arrayList;
        File fileC = com.heytap.log.util.c.c(str2);
        String str3 = "";
        if (fileC == null || !fileC.isDirectory() || arrayList2.size() == 0) {
            dVar.K(-101, "");
            return;
        }
        try {
            int size = arrayList2.size();
            boolean z = true;
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                File file = (File) obj;
                if (file != null && file.length() > 0) {
                    z = false;
                }
            }
            if (z) {
                dVar.K(-101, "no match file");
                return;
            }
        } catch (Exception unused) {
        }
        File file2 = new File(com.heytap.log.a.j(com.heytap.log.a.m(str2), File.separator, str));
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (IOException unused2) {
                file2 = null;
            }
        }
        if (file2 == null) {
            dVar.K(-103, "");
            return;
        }
        boolean zE = com.heytap.log.util.a.e();
        byte[] bArr = new byte[1024];
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream);
                try {
                    int size2 = arrayList2.size();
                    int i2 = 100;
                    long length = 0;
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayList2.get(i3);
                        int i4 = i3 + 1;
                        File file3 = (File) obj2;
                        if (length >= j) {
                            i2 = 101;
                            break;
                        }
                        if (zE) {
                            Log.d("HLog", "准备压缩的日志文件 : " + file3.getName() + " 压缩的日志大小 : " + file3.length());
                        }
                        str3 = str3 + "upload file name : " + file3.getName() + " size : " + file3.length() + "\n";
                        length += file3.length();
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file3);
                            try {
                                zipOutputStream.putNextEntry(new ZipEntry(file3.getName()));
                                while (true) {
                                    int i5 = fileInputStream.read(bArr);
                                    if (i5 <= 0) {
                                        break;
                                    }
                                    try {
                                        zipOutputStream.write(bArr, 0, i5);
                                    } catch (Throwable th) {
                                        th = th;
                                        Throwable th2 = th;
                                        try {
                                            fileInputStream.close();
                                        } catch (Throwable th3) {
                                            th2.addSuppressed(th3);
                                        }
                                        throw th2;
                                    }
                                }
                                zipOutputStream.closeEntry();
                                try {
                                    fileInputStream.close();
                                    i2 = i2;
                                } catch (Exception unused3) {
                                    i2 = 102;
                                }
                                i3 = i4;
                                arrayList2 = arrayList;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (Throwable th5) {
                            th.addSuppressed(th5);
                            throw th;
                        }
                    }
                    zipOutputStream.close();
                    fileOutputStream.close();
                    if (file2.length() <= 0) {
                        dVar.K(-105, "zip file is empty");
                        return;
                    }
                    if (((k) dVar.d).k.l()) {
                        ((k) dVar.d).k.b("UpMgr", "FileZipper file length : " + file2.length());
                    }
                    k kVar = (k) dVar.d;
                    h hVar = (h) dVar.c;
                    synchronized (kVar) {
                        int i6 = i2;
                        kVar.k.d("UpMgr", "doMultiUpload body:" + hVar);
                        kVar.k.d("UpMgr", "doMultiUpload file:" + file2);
                        if (kVar.h == null || hVar == null) {
                            kVar.k.d("upload_log_info", "upload fail : HttpDelegate is null");
                            com.heytap.log.uploader.j jVar = kVar.e;
                            if (jVar != null) {
                                jVar.onUploaderFailed("upload fail : HttpDelegate is null");
                            }
                            return;
                        }
                        try {
                            if (TextUtils.isEmpty(kVar.b.h)) {
                                Context context = com.heytap.log.util.a.e;
                                packageName = context != null ? context.getPackageName() : "";
                            } else {
                                packageName = kVar.b.h;
                            }
                            String str4 = packageName;
                            kVar.k.d("UpMgr", "verifyId:" + k.j(kVar.b));
                            if (!k.j(kVar.b)) {
                                com.heytap.log.uploader.j jVar2 = kVar.e;
                                if (jVar2 != null) {
                                    jVar2.onUploaderFailed("校验业务提供非法ID信息，无法发起上传日志");
                                }
                                return;
                            }
                            Settings settings = kVar.b;
                            if (settings == null || settings.g == null) {
                                strBuildLogger$lambda$9 = "";
                            } else {
                                strBuildLogger$lambda$9 = HLogUtils.buildLogger$lambda$9();
                                if (TextUtils.isEmpty(strBuildLogger$lambda$9)) {
                                    strBuildLogger$lambda$9 = "";
                                }
                            }
                            kVar.n = kVar.c(strBuildLogger$lambda$9);
                            String strD = kVar.d(kVar.e(kVar.b.f));
                            kVar.o = strD;
                            if (TextUtils.isEmpty(strD) && TextUtils.isEmpty(kVar.n)) {
                                kVar.k.d("UpMgr", "业务提供非法ID信息，无法发起上传日志");
                                com.heytap.log.uploader.j jVar3 = kVar.e;
                                if (jVar3 != null) {
                                    jVar3.onUploaderFailed("业务提供非法ID信息，无法发起上传日志");
                                }
                                return;
                            }
                            String strC = UrlProvider.c(hVar.a, hVar.e, file2.getName(), i6, "", str4, kVar.b, kVar.n, kVar.o);
                            if (kVar.k.l()) {
                                kVar.k.b("UpMgr", "+doUpload Code: " + strC);
                            }
                            com.heytap.log.log.h hVar2 = new com.heytap.log.log.h(1);
                            hVar2.c = strC;
                            hVar2.e = file2;
                            kVar.h.getClass();
                            com.heytap.log.nx.http.c cVarZ = c.z(hVar2);
                            Log.d("UpMgr", "nxResponse.getCode() = " + cVarZ.a + "\n nxResponse.getMessage() = " + cVarZ.b + "\n nxResponse.getFile() = " + cVarZ.d + "\n nxResponse.getHeader() = " + cVarZ.c);
                            if (com.heytap.log.util.a.e()) {
                                StringBuilder sb = new StringBuilder("");
                                sb.append(com.heytap.log.util.c.l("uhttp:" + hVar.a + "-" + hVar.e));
                                Log.i("UpMgr", sb.toString());
                            }
                            if (kVar.k.l()) {
                                kVar.k.b("UpMgr", "+nxResponse Code: " + cVarZ.a);
                            }
                            if (cVarZ.a == 200) {
                                if (kVar.m.e(b.class, cVarZ.b) != null) {
                                    throw new ClassCastException();
                                }
                                throw null;
                            }
                            String str5 = "upload error:response code is " + cVarZ.a + ", msg is " + cVarZ.b;
                            kVar.i(hVar, -110, str5);
                            kVar.k.d("upload_log_info", "traceId : " + hVar.e + " Upload failed:" + str5);
                            if (cVarZ.a == -1) {
                                kVar.k.m.j(Long.parseLong(hVar.e));
                            }
                            kVar.h();
                        } catch (Exception e) {
                            kVar.i(hVar, -111, e.toString());
                            kVar.k.d("upload_log_info", "upload network exception:" + e.toString());
                        }
                    }
                } catch (Throwable th6) {
                    try {
                        zipOutputStream.close();
                        throw th6;
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                        throw th6;
                    }
                }
            } catch (Throwable th8) {
                fileOutputStream.close();
                throw th8;
            }
        } catch (Exception e2) {
            dVar.K(-104, e2.toString());
        }
    }

    public static final void g(String subTag, Function0 content) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(content, "content");
        if (o.a) {
            o.d("Engine", subTag, content.invoke() + " @" + Thread.currentThread().getName(), null, 8);
        }
    }

    public static void h(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return;
        }
        try {
            for (File file2 : file.listFiles()) {
                if (file2 != null) {
                    if (file2.isDirectory()) {
                        h(file2);
                    } else {
                        file2.delete();
                    }
                }
            }
        } catch (Exception unused) {
            Log.e("HLog", "delete Directory Files failure !");
        }
    }

    public static void i(String str) {
        File fileC = com.heytap.log.util.c.c(str);
        if (fileC == null) {
            return;
        }
        h(fileC);
    }

    public static final void j(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.oplus.systemui.plugins.seedling.card.data.model.a) it.next()).b());
        }
    }

    public static final Bitmap k(Drawable drawable, boolean z) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if ((drawable instanceof BitmapDrawable) && !z) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            o.d("Notification", "Notification_utils", "Turn drawable to bitmap", null, 8);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (IllegalArgumentException e) {
            o.d("Notification", "Notification_utils", com.heytap.log.a.B("drawable To Bitmap IllegalArgumentException error:", e.getMessage()), null, 8);
            return null;
        } catch (IllegalStateException e2) {
            o.d("Notification", "Notification_utils", com.heytap.log.a.B("drawable To Bitmap IllegalStateException error: ", e2.getMessage()), null, 8);
            return null;
        }
    }

    public static final void l(String subTag, Function0 content) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(content, "content");
        o.j("Engine", subTag, content.invoke() + " @" + Thread.currentThread().getName(), 8);
    }

    public static final int m(List intentList, PendingIntent pendingIntent, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intentList, "intentList");
        if (bundle == null) {
            if (pendingIntent != null) {
                return 1;
            }
            return !intentList.isEmpty() ? 3 : -1;
        }
        Intent intent = (Intent) bundle.getParcelable("baseIntent", Intent.class);
        if (bundle.getInt("taskId") > 0) {
            return 0;
        }
        return intent != null ? 2 : -1;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public static com.oplus.systemui.livealert.notification.common.a n() {
        return (com.oplus.systemui.livealert.notification.common.a) com.oplus.systemui.livealert.notification.common.a.c.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public static InterfaceC0022h o() {
        return (InterfaceC0022h) C.k.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public static com.oplus.systemui.plugins.seedling.state.h p() {
        return (com.oplus.systemui.plugins.seedling.state.h) com.oplus.systemui.plugins.seedling.state.h.j.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public static com.oplus.systemui.plugins.seedling.util.b q() {
        return (com.oplus.systemui.plugins.seedling.util.b) com.oplus.systemui.plugins.seedling.util.b.c.getValue();
    }

    public static final int r(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ((Boolean) com.oplus.systemui.plugins.common.config.a.j.getValue()).booleanValue() ? context.getResources().getDimensionPixelSize(com.oplus.systemui.plugins.R.dimen.capsule_max_height_size_high) : context.getResources().getDimensionPixelSize(com.oplus.systemui.plugins.R.dimen.capsule_max_height_size);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01c7  */
    public static final int s(Bitmap bitmap) {
        SparseBooleanArray sparseBooleanArray;
        Mh mh;
        C0668x2 c0668x2;
        int i;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (bitmap == null || bitmap.isRecycled()) {
            throw new IllegalArgumentException("Bitmap is not valid");
        }
        arrayList3.add(R7.f);
        arrayList2.add(C0382mn.d);
        arrayList2.add(C0382mn.e);
        arrayList2.add(C0382mn.f);
        arrayList2.add(C0382mn.g);
        arrayList2.add(C0382mn.h);
        arrayList2.add(C0382mn.i);
        int height = bitmap.getHeight() * bitmap.getWidth();
        double dSqrt = height > 12544 ? Math.sqrt(((double) 12544) / ((double) height)) : -1.0d;
        int i2 = 0;
        Bitmap bitmapCreateScaledBitmap = dSqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmap.getHeight()) * dSqrt), false);
        int width = bitmapCreateScaledBitmap.getWidth();
        int height2 = bitmapCreateScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        N6 n6 = new N6(iArr, arrayList3.isEmpty() ? null : (Lh[]) arrayList3.toArray(new Lh[arrayList3.size()]));
        if (bitmapCreateScaledBitmap != bitmap) {
            bitmapCreateScaledBitmap.recycle();
        }
        ArrayList arrayList4 = (ArrayList) n6.d;
        R7 r7 = new R7();
        r7.a = arrayList4;
        r7.c = new SparseBooleanArray();
        r7.b = new C0668x2(0);
        int size = arrayList4.size();
        int i3 = Integer.MIN_VALUE;
        Mh mh2 = null;
        for (int i4 = 0; i4 < size; i4++) {
            Mh mh3 = (Mh) arrayList4.get(i4);
            int i5 = mh3.e;
            if (i5 > i3) {
                mh2 = mh3;
                i3 = i5;
            }
        }
        r7.d = mh2;
        int size2 = arrayList2.size();
        int i6 = 0;
        while (true) {
            sparseBooleanArray = (SparseBooleanArray) r7.c;
            mh = (Mh) r7.d;
            c0668x2 = (C0668x2) r7.b;
            if (i6 >= size2) {
                break;
            }
            C0382mn c0382mn = (C0382mn) arrayList2.get(i6);
            float[] fArr = c0382mn.c;
            int length = fArr.length;
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i7 = i2; i7 < length; i7++) {
                float f3 = fArr[i7];
                if (f3 > 0.0f) {
                    f2 += f3;
                }
            }
            if (f2 != 0.0f) {
                int length2 = fArr.length;
                for (int i8 = i2; i8 < length2; i8++) {
                    float f4 = fArr[i8];
                    if (f4 > 0.0f) {
                        fArr[i8] = f4 / f2;
                    }
                }
            }
            ArrayList arrayList5 = (ArrayList) r7.a;
            int size3 = arrayList5.size();
            int i9 = i2;
            float f5 = 0.0f;
            Mh mh4 = null;
            while (i9 < size3) {
                int i10 = i2;
                Mh mh5 = (Mh) arrayList5.get(i9);
                float[] fArrB = mh5.b();
                float f6 = fArrB[1];
                float f7 = f;
                float[] fArr2 = c0382mn.a;
                if (f6 < fArr2[i10] || f6 > fArr2[2]) {
                    i = size2;
                    arrayList = arrayList2;
                } else {
                    float f8 = fArrB[2];
                    float[] fArr3 = c0382mn.b;
                    if (f8 < fArr3[i10] || f8 > fArr3[2]) {
                        i = size2;
                    } else {
                        i = size2;
                        if (!sparseBooleanArray.get(mh5.d)) {
                            float[] fArrB2 = mh5.b();
                            int i11 = mh != null ? mh.e : 1;
                            arrayList = arrayList2;
                            float[] fArr4 = c0382mn.c;
                            float f9 = fArr4[i10];
                            float fAbs = f9 > f7 ? (1.0f - Math.abs(fArrB2[1] - fArr2[1])) * f9 : f7;
                            float f10 = fArr4[1];
                            float fAbs2 = f10 > f7 ? (1.0f - Math.abs(fArrB2[2] - fArr3[1])) * f10 : f7;
                            float f11 = fArr4[2];
                            float f12 = fAbs + fAbs2 + (f11 > f7 ? (mh5.e / i11) * f11 : f7);
                            if (mh4 == null || f12 > f5) {
                                mh4 = mh5;
                                f5 = f12;
                            }
                        }
                    }
                    arrayList = arrayList2;
                }
                i9++;
                f = f7;
                size2 = i;
                i2 = i10;
                arrayList2 = arrayList;
            }
            int i12 = size2;
            ArrayList arrayList6 = arrayList2;
            int i13 = i2;
            if (mh4 != null) {
                sparseBooleanArray.append(mh4.d, true);
            }
            c0668x2.put(c0382mn, mh4);
            i6++;
            size2 = i12;
            i2 = i13;
            arrayList2 = arrayList6;
        }
        int i14 = i2;
        sparseBooleanArray.clear();
        Intrinsics.checkNotNullExpressionValue(r7, "generate(...)");
        int i15 = mh != null ? mh.d : i14;
        Mh mh6 = (Mh) c0668x2.get(C0382mn.e);
        return mh6 != null ? mh6.d : i15;
    }

    public static float t(u timings, float f, long j, long j2) {
        Intrinsics.checkNotNullParameter(timings, "timings");
        long j3 = timings.a;
        if (j3 == 0 || j2 == 0) {
            return 1.0f;
        }
        return MathUtils.constrain(((f * j3) - j) / j2, 0.0f, 1.0f);
    }

    public static final void u(Context context, Intent intent, PendingIntent pendingIntent, com.oplus.systemui.plugins.shared.template.action.a aVar, String tag) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        boolean z = true;
        try {
            if (intent != null) {
                o.t("Template", tag, "click: intent=" + intent);
                intent.setFlags(intent.getFlags() | 268435456);
                if (aVar == null || !aVar.u(intent)) {
                    context.startActivity(intent);
                }
            } else if (pendingIntent != null) {
                boolean zIsActivity = pendingIntent.isActivity();
                o.t("Template", tag, "click: pi=" + pendingIntent + ", " + zIsActivity);
                if (!zIsActivity || aVar == null || !aVar.f(pendingIntent)) {
                    pendingIntent.send();
                }
            } else {
                o.t("Template", tag, "click: do nothing");
                z = false;
            }
            objA = Boolean.valueOf(z);
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            o.j("Template", tag, "click: onFailure--e=" + thA + ", actionIntent=" + intent + ", pi=" + pendingIntent, 8);
        }
        Boolean bool = Boolean.FALSE;
        if (objA instanceof Result.Failure) {
            objA = bool;
        }
    }

    public static final boolean v(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((F) it.next()).b == 4) {
                return true;
            }
        }
        return false;
    }

    public static CustomUIParseException w(String where, String field, String reason, String str) {
        Intrinsics.checkNotNullParameter(where, "where");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return E(where, com.heytap.log.a.k(new StringBuilder("invalid '"), field, "': ", reason), str);
    }

    public static boolean x(Bitmap bitmap, Context context) {
        int i;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(context, "context");
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(com.oplus.systemui.plugins.R.dimen.black_bitmap_max_size);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i2 = width * height;
            int[] iArr = new int[i2];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            int iK = AbstractC0594uc.k(0, i2 - 1, 8);
            double d = 0.0d;
            if (iK >= 0) {
                int i3 = 0;
                i = 0;
                while (true) {
                    int i4 = iArr[i3];
                    if (((i4 >> 24) & 255) != 0) {
                        int i5 = ((i4 >> 8) & 255) * 587;
                        i++;
                        d = (((double) (((i4 & 255) * 114) + (i5 + (((i4 >> 16) & 255) * 299)))) / 1000.0d) + d;
                    }
                    if (i3 == iK) {
                        break;
                    }
                    i3 += 8;
                }
            } else {
                i = 0;
            }
            double d2 = d / ((double) i);
            o.d("Template", "ColorConvertUtils", "calculateAverageBrightness " + d2, null, 8);
            if (d2 < 30) {
                return true;
            }
        }
        return false;
    }

    public static boolean y(int i, ArrayList progressPoints) {
        Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
        if (progressPoints.size() >= 2) {
            Intrinsics.checkNotNullParameter(progressPoints, "points");
            if (!progressPoints.isEmpty()) {
                int size = progressPoints.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = progressPoints.get(i2);
                    i2++;
                    if (((M) obj).a == i) {
                        Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
                        Integer num = (Integer) L6.c0(I(progressPoints));
                        if (num != null && i == num.intValue()) {
                            break;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean z(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        return Intrinsics.areEqual("268451910", serviceId) || Intrinsics.areEqual("268451911", serviceId) || Intrinsics.areEqual("268452006", serviceId) || Intrinsics.areEqual("default_com.android.systemui_268452006", serviceId);
    }
}
