package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
abstract class Res {
    private static final int SPLIT_LIMIT = 2;

    public static Res from(String str) {
        ResType resType;
        String[] strArrSplit = str.split("/", 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Invalid resource format: ".concat(str));
        }
        int i9 = 0;
        String str2 = strArrSplit[0];
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            throw new IllegalArgumentException("Invalid resource format: ".concat(str));
        }
        ResType[] resTypeArrValues = ResType.values();
        int length = resTypeArrValues.length;
        while (true) {
            if (i9 >= length) {
                resType = null;
                break;
            }
            resType = resTypeArrValues[i9];
            if (resType.getTypeName().equals(str2)) {
                break;
            }
            i9++;
        }
        if (resType == null) {
            throw new IllegalArgumentException(androidx.view.e.D("Unknown resource type: ", str2));
        }
        switch (g.f8200a[resType.ordinal()]) {
            case 1:
            case 2:
                return new PicRes(resType, str3);
            case 3:
            case 4:
            case 5:
            case 6:
                return new AnimRes(resType, str3);
            case 7:
            case 8:
                return new ColorRes(resType, str3);
            case 9:
            case 10:
                return new IntentRes(resType, str3);
            case 11:
                return new StateListRes(str3);
            case 12:
            case 13:
            case 14:
                return new GradientRes(resType, str3);
            default:
                throw new IllegalArgumentException(androidx.view.e.D("Unknown resource type: ", str2));
        }
    }

    public String getFormatted() {
        return getType().getTypeName() + "/" + getValue();
    }

    public abstract ResType getType();

    public abstract String getValue();
}
