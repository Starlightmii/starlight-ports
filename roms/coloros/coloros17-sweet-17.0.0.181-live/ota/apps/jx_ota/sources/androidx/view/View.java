package androidx.view;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import sf.b;

/* JADX INFO: renamed from: androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "it", "Landroidx/activity/o;", "invoke", "(Landroid/view/View;)Landroidx/activity/o;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class View extends Lambda implements b {
    public static final View INSTANCE = new View();

    public View() {
        super(1);
    }

    @Override // sf.b
    public final o invoke(android.view.View it) {
        j.g(it, "it");
        Object tag = it.getTag(R$id.view_tree_on_back_pressed_dispatcher_owner);
        if (tag instanceof o) {
            return (o) tag;
        }
        return null;
    }
}
