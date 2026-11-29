package com.pantanal.server.content.utils;

/* JADX INFO: loaded from: classes2.dex */
public enum UTraceCode {
    KEY_TRACE_NODE_INFO_4_000(64000, "query"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_INFO_6_000(66000, "call updateToLatestVersion"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_001(660001, "call updateToLatestVersion, serviceId is null"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_101(660101, "call checkUpkValid, serviceId is null"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_INFO_6_010(66010, "call checkUpkValid"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_INFO_6_011(66011, "call isUpkFileExist"),
    KEY_TRACE_NODE_INFO_6_012(66012, "call deleteUPK"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_INFO_6_020(66020, "call getVersionByServiceId"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_INFO_6_030(66030, "call getUpkInfoFromUms"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_INFO_6_040(66040, "call isAlwaysUseUmsUpk"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_INFO_6_003(66003, "call copyAndUnzipUpk"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_INFO_6_013(66013, "call onUpkUnzipToLocal"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_INFO_6_050(66050, "call safelyCopyFile"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_INFO_6_051(66051, "call copyFile"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_INFO_6_004(66004, "call parseCardConfig"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_111(660111, "isUpkExist, serviceId is null"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_002(660002, "getUpkEntity exception"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_301(660301, "query error, cursor is null"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_302(660302, "query error"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_401(660401, "last hash is null, need to copy from ums"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_501(660501, "safelyCopyFile, copyUri is null"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_502(660502, "copyFile error,SecurityException info"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_503(660503, "copyFile error"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_003(660003, "upkInfo is null,return"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_004(660004, "copy failed"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_005(660005, "local hash is empty or not correct localHash"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_006(660006, "unzip failed"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_007(660007, "serviceId is null"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_008(660008, "parseCardConfig error"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_009(660009, "parseConfig error"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_TRACE_NODE_ERROR_6_010(660010, "copyAndUnzipUpk failed");

    private final int code;
    private final String desc;

    UTraceCode(int i, String str) {
        this.code = i;
        this.desc = str;
    }

    public final int a() {
        return this.code;
    }
}
