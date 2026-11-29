package com.oplus.systemui.plugins.r8;

import com.pantanal.server.content.upkmanage.entity.UpkConfig;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.fp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0189fp {
    public static int a(UpkConfig upkConfig) {
        UpkConfig.Runtime.SupportHardware supportHardware;
        UpkConfig.Runtime.SupportHardware.Device[] device;
        UpkConfig.Runtime.SupportHardware.Device device2;
        String useTemplate;
        UpkConfig.Runtime.SupportHardware supportHardware2;
        UpkConfig.Runtime.SupportHardware.Device[] device3;
        String useTemplate2;
        if (upkConfig == null) {
            return -1;
        }
        UpkConfig.Runtime runtime = upkConfig.getRuntime();
        UpkConfig.Runtime.SupportHardware.Device device4 = null;
        if (runtime == null || (supportHardware = runtime.getSupportHardware()) == null || (device = supportHardware.getDevice()) == null) {
            device2 = null;
            break;
        }
        int length = device.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                device2 = null;
                break;
            }
            device2 = device[i];
            String type = device2.getType();
            if (type != null && StringsKt__StringsJVMKt.equals(type, "car", true) && (useTemplate = device2.getUseTemplate()) != null && StringsKt__StringsKt.contains((CharSequence) useTemplate, (CharSequence) "desktop", true)) {
                break;
            }
            i++;
        }
        if (device2 != null) {
            return 0;
        }
        UpkConfig.Runtime runtime2 = upkConfig.getRuntime();
        if (runtime2 != null && (supportHardware2 = runtime2.getSupportHardware()) != null && (device3 = supportHardware2.getDevice()) != null) {
            for (UpkConfig.Runtime.SupportHardware.Device device5 : device3) {
                String type2 = device5.getType();
                if (type2 != null && StringsKt__StringsJVMKt.equals(type2, "car", true) && (useTemplate2 = device5.getUseTemplate()) != null && StringsKt__StringsKt.contains((CharSequence) useTemplate2, (CharSequence) "notification", true)) {
                    device4 = device5;
                    break;
                }
            }
        }
        return device4 != null ? 1 : -1;
    }
}
