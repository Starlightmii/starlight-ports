package com.platform.usercenter.tools.ui;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;

/* JADX INFO: loaded from: classes2.dex */
public class CustomToast extends Toast {
    private static CustomToast mToast;

    public CustomToast(Context context) {
        super(context);
    }

    public static void cancelToast() {
        CustomToast customToast = mToast;
        if (customToast != null) {
            customToast.cancel();
            mToast = null;
        }
    }

    public static void showHttpErrorToast(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Toast.makeText(context.getApplicationContext(), str, 0).show();
    }

    public static void showToast(Context context, int i9) {
        if (i9 > 0) {
            Toast.makeText(context.getApplicationContext(), i9, 0).show();
        }
    }

    public static void showToast(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Toast.makeText(context.getApplicationContext(), str, 0).show();
    }

    public static void showHttpErrorToast(Context context, int i9, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Toast toastMakeText = Toast.makeText(context.getApplicationContext(), str, 0);
        toastMakeText.setGravity(i9, 0, 0);
        toastMakeText.show();
    }

    public static void showToast(Context context, int i9, int i10) {
        if (i10 > 0) {
            Toast toastMakeText = Toast.makeText(context.getApplicationContext(), i10, 0);
            toastMakeText.setGravity(i9, 0, 0);
            toastMakeText.show();
        }
    }

    public static void showToast(Context context, int i9, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Toast toastMakeText = Toast.makeText(context.getApplicationContext(), str, 0);
        toastMakeText.setGravity(i9, 0, 0);
        toastMakeText.show();
    }
}
