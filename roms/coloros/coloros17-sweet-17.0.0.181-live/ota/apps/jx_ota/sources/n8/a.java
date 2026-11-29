package n8;

import android.app.Activity;
import android.os.SystemProperties;
import com.oplus.util.OplusLog;
import com.oplus.util.OplusPlatformLevelUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static int a(Activity activity) {
        int i9 = SystemProperties.getInt("persist.sys.oplus.anim_level", -1);
        OplusLog.d("AnimationLevelUtils", "NewAnimationLevel: " + i9);
        if (i9 != -1) {
            return i9;
        }
        int platformAnimationLevel = OplusPlatformLevelUtils.getInstance(activity.getApplicationContext()).getPlatformAnimationLevel();
        OplusLog.d("AnimationLevelUtils", "OldAnimationLevel: " + platformAnimationLevel);
        return platformAnimationLevel;
    }

    public static boolean b(Activity activity) {
        int i9 = SystemProperties.getInt("persist.sys.oplus.anim_level", -1);
        OplusLog.d("AnimationLevelUtils", "NewAnimationLevel: " + i9);
        if (i9 != -1) {
            return i9 == 1 || i9 == 2;
        }
        int platformAnimationLevel = OplusPlatformLevelUtils.getInstance(activity.getApplicationContext()).getPlatformAnimationLevel();
        OplusLog.d("AnimationLevelUtils", "OldAnimationLevel: " + platformAnimationLevel);
        boolean z10 = platformAnimationLevel == 3;
        OplusLog.d("AnimationLevelUtils", "isHighLevelAnimation: " + z10);
        return z10;
    }
}
