package j0;

import android.R;
import android.view.accessibility.AccessibilityNodeInfo;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.harmony.unpack200.IcTuple;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f6393e = new b(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f6394f = new b(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f6395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f6396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f6397i;
    public static final b j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f6398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f6399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f6400m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f6401n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f6402o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f6405c;
    public final r d;

    static {
        new b(4);
        new b(8);
        f6395g = new b(16);
        new b(32);
        new b(64);
        new b(128);
        new b(CpioConstants.C_IRUSR, k.class);
        new b(512, k.class);
        new b(1024, l.class);
        new b(2048, l.class);
        f6396h = new b(4096);
        f6397i = new b(8192);
        new b(16384);
        new b(32768);
        new b(IcTuple.NESTED_CLASS_FLAG);
        new b(131072, p.class);
        j = new b(262144);
        f6398k = new b(524288);
        f6399l = new b(1048576);
        new b(2097152, q.class);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, n.class);
        f6400m = new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        f6401n = new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP, R.id.accessibilityActionPageUp, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN, R.id.accessibilityActionPageDown, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT, R.id.accessibilityActionPageLeft, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT, R.id.accessibilityActionPageRight, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        f6402o = new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, o.class);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, m.class);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD, R.id.accessibilityActionPressAndHold, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER, R.id.accessibilityActionImeEnter, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START, R.id.accessibilityActionDragStart, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP, R.id.accessibilityActionDragDrop, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL, R.id.accessibilityActionDragCancel, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new b(e.a(), R.id.accessibilityActionScrollInDirection, null, null, null);
    }

    public b(int i7) {
        this(null, i7, null, null, null);
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f6403a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        Object obj2 = ((b) obj).f6403a;
        Object obj3 = this.f6403a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f6403a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strD = g.d(this.f6404b);
        if (strD.equals("ACTION_UNKNOWN")) {
            Object obj = this.f6403a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strD = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(strD);
        return sb.toString();
    }

    public b(int i7, Class cls) {
        this(null, i7, null, null, cls);
    }

    public b(Object obj, int i7, String str, r rVar, Class cls) {
        this.f6404b = i7;
        this.d = rVar;
        if (obj == null) {
            this.f6403a = new AccessibilityNodeInfo.AccessibilityAction(i7, str);
        } else {
            this.f6403a = obj;
        }
        this.f6405c = cls;
    }
}
