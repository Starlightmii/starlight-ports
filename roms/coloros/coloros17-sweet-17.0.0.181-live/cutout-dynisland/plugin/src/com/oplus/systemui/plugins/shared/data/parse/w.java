package com.oplus.systemui.plugins.shared.data.parse;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import com.oplus.systemui.plugins.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class w implements p {
    public final Context a;

    public w(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @Override // com.oplus.systemui.plugins.shared.data.parse.p
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final com.oplus.systemui.plugins.shared.data.model.h a(Bundle data) {
        Intrinsics.checkNotNullParameter(data, "data");
        boolean z = data.getBoolean("needDisplayStroke", false);
        boolean z2 = data.getBoolean("maskSensitiveInformation", false);
        boolean z3 = data.getBoolean("drawRadius", true);
        RectF rectF = (RectF) data.getParcelable("cameraConfig", RectF.class);
        if (rectF == null) {
            rectF = new RectF();
        }
        float f = data.getFloat("capsuleMiddleBlankWidth", 0.0f);
        boolean z4 = data.getBoolean("blockViewUpdate", false);
        boolean z5 = data.getBoolean("canStartAnimation", true);
        boolean z6 = data.getBoolean("notifyCanStartPreAnimation", true);
        boolean z7 = data.getBoolean("isAlwaysOnDisplayMode", false);
        boolean z8 = data.getBoolean("isScreenOn", true);
        boolean z9 = data.getBoolean("isFullScreen", false);
        Context context = this.a;
        int i = data.getInt("maxHeight", com.heytap.log.core.bean.b.r(context));
        boolean z10 = z;
        boolean z11 = data.getBoolean("supportMultiCard", false);
        boolean z12 = data.getBoolean("middleOrHigh", true);
        int i2 = data.getInt("cornerType", 0);
        int i3 = data.getInt("lockscreenCapsuleTextColor", -1);
        boolean z13 = data.getBoolean("isDark", false);
        boolean z14 = data.getBoolean("lockImmersiveEnable", false);
        boolean z15 = data.getBoolean("keyguardShowing", false);
        int i4 = data.getInt("keyguardState", 0);
        boolean z16 = data.getBoolean("isNotificationCard", false);
        ArrayList<String> stringArrayList = data.getStringArrayList("immersiveDefaultAppList");
        if (stringArrayList == null) {
            stringArrayList = new ArrayList<>();
        }
        ArrayList<String> arrayList = stringArrayList;
        boolean z17 = z16;
        int i5 = data.getInt("toState", -1);
        String string = data.getString("cardStyle", "");
        boolean z18 = context.getResources().getBoolean(R.bool.config_qs_large_screen);
        int i6 = context.getResources().getConfiguration().orientation;
        boolean z19 = z18;
        int i7 = data.getInt("enableLight", 0);
        int i8 = i6;
        boolean z20 = data.getBoolean("disableBgColor", false);
        if ((18612224 & 1) != 0) {
            z10 = false;
        }
        if ((18612224 & 2) != 0) {
            z2 = false;
        }
        if ((18612224 & 4) != 0) {
            z3 = true;
        }
        if ((18612224 & 8) != 0) {
            rectF = new RectF();
        }
        if ((18612224 & 16) != 0) {
            f = 20.0f;
        }
        if ((18612224 & 32) != 0) {
            z4 = false;
        }
        if ((18612224 & 64) != 0) {
            z5 = true;
        }
        if ((18612224 & 128) != 0) {
            z6 = true;
        }
        if ((18612224 & 256) != 0) {
            z7 = false;
        }
        if ((18612224 & 512) != 0) {
            z8 = true;
        }
        if ((18612224 & 1024) != 0) {
            z9 = false;
        }
        if ((18612224 & 2048) != 0) {
            i = 0;
        }
        if ((18612224 & 4096) != 0) {
            z11 = false;
        }
        boolean z21 = (18612224 & 8192) == 0 ? z12 : true;
        int i9 = (18612224 & 16384) != 0 ? 0 : i2;
        if ((18612224 & 32768) != 0) {
            i3 = -1;
        }
        if ((18612224 & 65536) != 0) {
            z13 = false;
        }
        if ((18612224 & 131072) != 0) {
            z14 = false;
        }
        if ((18612224 & 2097152) != 0) {
            z15 = false;
        }
        if ((18612224 & 4194304) != 0) {
            i4 = 0;
        }
        if ((18612224 & 8388608) != 0) {
            z17 = false;
        }
        ArrayList<String> arrayList2 = (18612224 & 33554432) != 0 ? new ArrayList<>() : arrayList;
        int i10 = (18612224 & 67108864) == 0 ? i5 : -1;
        String str = (18612224 & 134217728) != 0 ? null : string;
        if ((18612224 & 268435456) != 0) {
            z19 = false;
        }
        if ((18612224 & 536870912) != 0) {
            i8 = 0;
        }
        return new com.oplus.systemui.plugins.shared.data.model.h(z10, z2, z3, rectF, f, z4, z5, z6, z7, z8, z9, i, z11, z21, i9, i3, z13, z14, false, false, 0, z15, i4, z17, true, arrayList2, i10, str, z19, i8, (18612224 & 1073741824) != 0 ? 0 : i7, (18612224 & Integer.MIN_VALUE) != 0 ? false : z20);
    }
}
