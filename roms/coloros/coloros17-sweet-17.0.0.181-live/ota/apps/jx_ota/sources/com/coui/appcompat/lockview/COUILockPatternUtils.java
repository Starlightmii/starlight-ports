package com.coui.appcompat.lockview;

import android.content.Context;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class COUILockPatternUtils {
    private static final int COLUMNS = 3;
    private static final boolean DEBUG = false;
    private static final int ROWS = 3;
    private static final String TAG = "COUILockPatternUtils";
    private static final String UTF_8 = "UTF-8";
    private final Context mContext;

    public COUILockPatternUtils(Context context) {
        this.mContext = context;
    }

    public static String patternToString(List<COUILockPatternView.Cell> list) {
        if (list == null) {
            return "";
        }
        int size = list.size();
        byte[] bArr = new byte[size];
        for (int i9 = 0; i9 < size; i9++) {
            COUILockPatternView.Cell cell = list.get(i9);
            bArr[i9] = (byte) (cell.getColumn() + (cell.getRow() * 3) + 49);
        }
        try {
            return new String(bArr, UTF_8);
        } catch (UnsupportedEncodingException e3) {
            Log.e(TAG, "patternToString e:" + e3.getMessage());
            e3.printStackTrace();
            return null;
        }
    }

    public static List<COUILockPatternView.Cell> stringToPattern(String str) {
        byte[] bytes = null;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            bytes = str.getBytes(UTF_8);
        } catch (UnsupportedEncodingException e3) {
            Log.e(TAG, "stringToPattern e:" + e3.getMessage());
            e3.printStackTrace();
        }
        for (byte b4 : bytes) {
            byte b6 = (byte) (b4 - 49);
            arrayList.add(COUILockPatternView.Cell.of(b6 / 3, b6 % 3));
        }
        return arrayList;
    }
}
