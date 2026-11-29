package com.coui.component.responsiveui;

import android.util.Log;
import ka.i;
import sa.f;

/* JADX INFO: loaded from: classes.dex */
public final class ResponsiveUILog {
    public static final ResponsiveUILog INSTANCE = new ResponsiveUILog();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f4129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f4130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f4131c;
    public static final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f4132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f4133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f4134g;

    static {
        boolean zIsLoggable = Log.isLoggable("COUI", 2);
        f4129a = zIsLoggable;
        boolean zIsLoggable2 = Log.isLoggable("COUI", 3);
        f4130b = zIsLoggable2;
        boolean zIsLoggable3 = Log.isLoggable("COUI", 4);
        f4131c = zIsLoggable3;
        boolean zIsLoggable4 = Log.isLoggable("COUI", 5);
        d = zIsLoggable4;
        boolean zIsLoggable5 = Log.isLoggable("COUI", 6);
        f4132e = zIsLoggable5;
        boolean zIsLoggable6 = Log.isLoggable("COUI", 7);
        f4133f = zIsLoggable6;
        f4134g = (zIsLoggable || zIsLoggable2 || zIsLoggable3 || zIsLoggable4 || zIsLoggable5 || zIsLoggable6) ? false : true;
    }

    public final boolean getLOG_ASSERT() {
        return f4133f;
    }

    public final boolean getLOG_DEBUG() {
        return f4130b;
    }

    public final boolean getLOG_ERROR() {
        return f4132e;
    }

    public final boolean getLOG_INFO() {
        return f4131c;
    }

    public final boolean getLOG_SILENT() {
        return f4134g;
    }

    public final boolean getLOG_VERBOSE() {
        return f4129a;
    }

    public final boolean getLOG_WARN() {
        return d;
    }

    public final boolean isLoggable(String str, int i7) {
        return Log.isLoggable(str, i7);
    }

    public final void logStatus() {
        logStatus("COUI");
    }

    public final void logStatus(String str) {
        boolean z10;
        i.e(str, "tag");
        boolean zIsLoggable = str.equals("COUI") ? f4129a : Log.isLoggable(str, 2);
        boolean zIsLoggable2 = str.equals("COUI") ? f4130b : Log.isLoggable(str, 3);
        boolean zIsLoggable3 = str.equals("COUI") ? f4131c : Log.isLoggable(str, 2);
        boolean zIsLoggable4 = str.equals("COUI") ? d : Log.isLoggable(str, 2);
        boolean zIsLoggable5 = str.equals("COUI") ? f4132e : Log.isLoggable(str, 2);
        boolean zIsLoggable6 = str.equals("COUI") ? f4133f : Log.isLoggable(str, 2);
        if (str.equals("COUI")) {
            z10 = f4134g;
        } else {
            z10 = (zIsLoggable || zIsLoggable2 || zIsLoggable3 || zIsLoggable4 || zIsLoggable5 || zIsLoggable6) ? false : true;
        }
        Log.println(7, "COUI", f.y("\n            Log status for tag: " + str + "\n            VERBOSE: " + zIsLoggable + "\n            DEBUG: " + zIsLoggable2 + "\n            INFO: " + zIsLoggable3 + "\n            WARN: " + zIsLoggable4 + "\n            ERROR: " + zIsLoggable5 + "\n            ASSERT: " + zIsLoggable6 + "\n            SILENT: " + z10 + "\n            "));
    }
}
