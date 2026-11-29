package a0;

import android.R;
import android.view.accessibility.AccessibilityNodeInfo;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f18e = new c(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f19f = new c(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f20g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f21h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f22i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f23j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f24k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f25l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f26m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f27n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f28o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f29a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30b;
    public final Class c;
    public final r d;

    static {
        new c(4);
        new c(8);
        f20g = new c(16);
        new c(32);
        new c(64);
        new c(128);
        new c(256, k.class);
        new c(512, k.class);
        new c(Segment.SHARE_MINIMUM, l.class);
        new c(2048, l.class);
        f21h = new c(4096);
        f22i = new c(Segment.SIZE);
        new c(16384);
        new c(32768);
        new c(65536);
        new c(131072, p.class);
        f23j = new c(262144);
        f24k = new c(524288);
        f25l = new c(1048576);
        new c(2097152, q.class);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, n.class);
        f26m = new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        f27n = new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP, R.id.accessibilityActionPageUp, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN, R.id.accessibilityActionPageDown, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT, R.id.accessibilityActionPageLeft, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT, R.id.accessibilityActionPageRight, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        f28o = new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, o.class);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, m.class);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD, R.id.accessibilityActionPressAndHold, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER, R.id.accessibilityActionImeEnter, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START, R.id.accessibilityActionDragStart, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP, R.id.accessibilityActionDragDrop, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL, R.id.accessibilityActionDragCancel, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS, R.id.accessibilityActionShowTextSuggestions, null, null, null);
    }

    public c(int i9) {
        this(null, i9, null, null, null);
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f29a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        Object obj2 = ((c) obj).f29a;
        Object obj3 = this.f29a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f29a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public c(int i9, Class cls) {
        this(null, i9, null, null, cls);
    }

    public c(Object obj, int i9, String str, r rVar, Class cls) {
        this.f30b = i9;
        this.d = rVar;
        if (obj == null) {
            this.f29a = new AccessibilityNodeInfo.AccessibilityAction(i9, str);
        } else {
            this.f29a = obj;
        }
        this.c = cls;
    }
}
