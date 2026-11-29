package qd;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.ViewRootImpl;
import androidx.fragment.app.FragmentActivity;
import com.android.internal.widget.LockPatternUtils;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.oplus.os.OplusLockPatternUtils;
import com.oplus.otaui.activity.OtaInstallCheckBaseActivity;
import com.oplus.otaui.util.LockScreenUtil$SecurityMode;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static int a(FragmentActivity fragmentActivity, int i9) {
        try {
            return SystemProperties.getBoolean("persist.sys.ls.ui_type", false) ? new OplusLockPatternUtils().getLockPasswordMinLength(0, i9) : Settings.System.getIntForUser(fragmentActivity.getContentResolver(), "PASSWORD_LENGTH", i9);
        } catch (Exception e3) {
            l.e("LockScreenUtil", "Failed to get numeric password length, using default: 0", e3);
            return 0;
        }
    }

    public static LockScreenUtil$SecurityMode b(OtaInstallCheckBaseActivity otaInstallCheckBaseActivity, LockPatternUtils lockPatternUtils) {
        LockScreenUtil$SecurityMode lockScreenUtil$SecurityMode = LockScreenUtil$SecurityMode.None;
        int iMyUserId = UserHandle.myUserId();
        int keyguardStoredPasswordQuality = lockPatternUtils.getKeyguardStoredPasswordQuality(iMyUserId);
        if (keyguardStoredPasswordQuality == 0 || keyguardStoredPasswordQuality == 65536) {
            return lockPatternUtils.isLockPatternEnabled(iMyUserId) ? LockScreenUtil$SecurityMode.Pattern : lockScreenUtil$SecurityMode;
        }
        if (keyguardStoredPasswordQuality != 131072 && keyguardStoredPasswordQuality != 196608) {
            return ((keyguardStoredPasswordQuality == 262144 || keyguardStoredPasswordQuality == 327680 || keyguardStoredPasswordQuality == 393216) && lockPatternUtils.isLockPasswordEnabled(iMyUserId)) ? LockScreenUtil$SecurityMode.Password : lockScreenUtil$SecurityMode;
        }
        if (!lockPatternUtils.isLockPasswordEnabled(iMyUserId)) {
            return lockScreenUtil$SecurityMode;
        }
        int iA = a(otaInstallCheckBaseActivity, iMyUserId);
        if (iA == 4) {
            return LockScreenUtil$SecurityMode.PIN;
        }
        return iA == 6 ? LockScreenUtil$SecurityMode.PINSix : LockScreenUtil$SecurityMode.Numeric;
    }

    public static boolean c(Context context) {
        KeyguardManager keyguardManager;
        if (context == null || (keyguardManager = (KeyguardManager) context.getSystemService("keyguard")) == null || !keyguardManager.isKeyguardLocked()) {
            return false;
        }
        l.c("LockScreenUtil", "keyguard locked");
        return true;
    }

    public static boolean d(Context context) {
        return context == null || Settings.System.getIntForUser(context.getContentResolver(), "haptic_feedback_enabled", 1, -2) != 0;
    }

    public static void e(COUINumericKeyboard cOUINumericKeyboard, int i9) {
        if (cOUINumericKeyboard == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        ViewRootImpl viewRootImpl = cOUINumericKeyboard.getViewRootImpl();
        if (viewRootImpl != null) {
            viewRootImpl.dispatchKeyFromIme(new KeyEvent(jUptimeMillis, jUptimeMillis, 0, i9, 0, 0, -1, 0, 6));
            viewRootImpl.dispatchKeyFromIme(new KeyEvent(jUptimeMillis, jUptimeMillis, 1, i9, 0, 0, -1, 0, 6));
        }
    }
}
