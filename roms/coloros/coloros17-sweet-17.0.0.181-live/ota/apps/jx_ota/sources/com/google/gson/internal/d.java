package com.google.gson.internal;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f7066a;

    static {
        int i9;
        String property = System.getProperty("java.version");
        try {
            String[] strArrSplit = property.split("[._]");
            i9 = Integer.parseInt(strArrSplit[0]);
            if (i9 == 1 && strArrSplit.length > 1) {
                i9 = Integer.parseInt(strArrSplit[1]);
            }
        } catch (NumberFormatException unused) {
            i9 = -1;
        }
        if (i9 == -1) {
            try {
                StringBuilder sb2 = new StringBuilder();
                for (int i10 = 0; i10 < property.length(); i10++) {
                    char cCharAt = property.charAt(i10);
                    if (!Character.isDigit(cCharAt)) {
                        break;
                    }
                    sb2.append(cCharAt);
                }
                i9 = Integer.parseInt(sb2.toString());
            } catch (NumberFormatException unused2) {
                i9 = -1;
            }
        }
        if (i9 == -1) {
            i9 = 6;
        }
        f7066a = i9;
    }
}
