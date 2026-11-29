package defpackage;

import android.R;
import android.view.accessibility.AccessibilityNodeInfo;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.harmony.unpack200.IcTuple;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {
    public static final e0 b = new e0(null, 1, null);
    public static final e0 c = new e0(null, 2, null);
    public static final e0 d;
    public static final e0 e;
    public static final e0 f;
    public static final e0 g;
    public final Object a;

    static {
        new e0(null, 4, null);
        new e0(null, 8, null);
        new e0(null, 16, null);
        new e0(null, 32, null);
        new e0(null, 64, null);
        new e0(null, CpioConstants.C_IWUSR, null);
        new e0(null, CpioConstants.C_IRUSR, i0.class);
        new e0(null, 512, i0.class);
        new e0(null, 1024, j0.class);
        new e0(null, 2048, j0.class);
        d = new e0(null, 4096, null);
        e = new e0(null, CpioConstants.C_ISCHR, null);
        new e0(null, 16384, null);
        new e0(null, 32768, null);
        new e0(null, IcTuple.NESTED_CLASS_FLAG, null);
        new e0(null, 131072, n0.class);
        new e0(null, 262144, null);
        new e0(null, 524288, null);
        new e0(null, 1048576, null);
        new e0(null, 2097152, o0.class);
        new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null);
        new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, l0.class);
        f = new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null);
        new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null);
        g = new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null);
        new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null);
        new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP, R.id.accessibilityActionPageUp, null);
        new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN, R.id.accessibilityActionPageDown, null);
        new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT, R.id.accessibilityActionPageLeft, null);
        new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT, R.id.accessibilityActionPageRight, null);
        new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null);
        new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, m0.class);
        new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, k0.class);
        new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip, null);
        new e0(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip, null);
    }

    public e0(Object obj, int i, Class cls) {
        if (obj == null) {
            this.a = new AccessibilityNodeInfo.AccessibilityAction(i, null);
        } else {
            this.a = obj;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof e0)) {
            return false;
        }
        Object obj2 = ((e0) obj).a;
        Object obj3 = this.a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }
}
