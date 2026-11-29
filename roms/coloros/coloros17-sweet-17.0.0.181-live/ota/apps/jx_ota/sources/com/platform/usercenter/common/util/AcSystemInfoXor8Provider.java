package com.platform.usercenter.common.util;

/* JADX INFO: loaded from: classes2.dex */
public class AcSystemInfoXor8Provider {
    private static final String CLASS_NAME_COLOR_SYS_BUILD_XOR8 = "kge&kgdgz&g{&KgdgzJ}adl";
    private static final String METHOD_NAME_GET_OS_VERSION_XOR8 = "om|KgdgzG[^MZ[AGF";
    private static final String CLASS_NAME_COLOR_SYS_BUILD_ON_RED = AcXORUtils.encrypt("kge&gxd}{&g{&Gxd}{J}adl", 8);
    private static final String METHOD_NAME_GET_OS_VERSION_ON_RED = AcXORUtils.encrypt("om|Gxd}{G[^MZ[AGF", 8);
    private static final String PROPERTY_SYSTEM_REGION_MARK_12_1 = AcCommonXor8Provider.getNormalStrByDecryptXOR8("zg&gxd}{&xaxmdafm&zmoagf");
    private static final String PROPERTY_SYSTEM_REGION_MARK_GREEN_RED = AcCommonXor8Provider.getNormalStrByDecryptXOR8("zg&~mflgz&gxd}{&zmoagfeizc");
    private static final String PROPERTY_SYSTEM_REGION_MARK_GREEN = AcCommonXor8Provider.getNormalStrByDecryptXOR8("zg&gxxg&zmoagfeizc");
    private static final String PROPERTY_SYSTEM_REGION_MARK_GREEN_OLD = AcCommonXor8Provider.getNormalStrByDecryptXOR8("zg&gxxg&in|mz{idm&zmoagf");

    public static String clazzColorSysBuild() {
        return CLASS_NAME_COLOR_SYS_BUILD_ON_RED;
    }

    public static String methodColorSysVersion() {
        return METHOD_NAME_GET_OS_VERSION_ON_RED;
    }

    public static String regionMarkGreenOldSystemName() {
        return PROPERTY_SYSTEM_REGION_MARK_GREEN_OLD;
    }

    public static String regionMarkGreenSystemName() {
        return AcOSVersionUtil.getOSVersionCode() >= 24 ? PROPERTY_SYSTEM_REGION_MARK_12_1 : PROPERTY_SYSTEM_REGION_MARK_GREEN_RED;
    }
}
