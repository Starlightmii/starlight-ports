package b3;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import r8.n0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2536c;

    public g(f fVar) {
        Context context = (Context) fVar.f2532c;
        ActivityManager activityManager = (ActivityManager) fVar.d;
        int i7 = activityManager.isLowRamDevice() ? 2097152 : 4194304;
        this.f2536c = i7;
        int iRound = Math.round(activityManager.getMemoryClass() * 1048576 * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = (DisplayMetrics) ((n0) fVar.f2533e).f8585a;
        float f2 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        float f10 = fVar.f2531b;
        int iRound2 = Math.round(f2 * f10);
        int iRound3 = Math.round(f2 * 2.0f);
        int i10 = iRound - i7;
        int i11 = iRound3 + iRound2;
        if (i11 <= i10) {
            this.f2535b = iRound3;
            this.f2534a = iRound2;
        } else {
            float f11 = i10 / (f10 + 2.0f);
            this.f2535b = Math.round(2.0f * f11);
            this.f2534a = Math.round(f11 * f10);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder("Calculation complete, Calculated memory cache size: ");
            sb.append(Formatter.formatFileSize(context, this.f2535b));
            sb.append(", pool size: ");
            sb.append(Formatter.formatFileSize(context, this.f2534a));
            sb.append(", byte array size: ");
            sb.append(Formatter.formatFileSize(context, i7));
            sb.append(", memory class limited? ");
            sb.append(i11 > iRound);
            sb.append(", max size: ");
            sb.append(Formatter.formatFileSize(context, iRound));
            sb.append(", memoryClass: ");
            sb.append(activityManager.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(activityManager.isLowRamDevice());
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }
}
