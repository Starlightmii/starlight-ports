package x4;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.d2;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public final class g implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10538b;

    public /* synthetic */ g(int i7, Object obj) {
        this.f10537a = i7;
        this.f10538b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j) {
        View selectedView;
        int selectedItemPosition;
        long selectedItemId;
        Object obj = this.f10538b;
        switch (this.f10537a) {
            case 0:
                int[] iArr = u.f10632t;
                if (i7 % 2 == 0) {
                    int i10 = i7 / 2;
                    j jVar = (j) obj;
                    AdapterView.OnItemClickListener onItemClickListener = jVar.f10572y;
                    if (onItemClickListener != null) {
                        onItemClickListener.onItemClick(adapterView, view, i10, j);
                    }
                    if (jVar.f10559l.getParent() == null || jVar.I == i10) {
                        jVar.r(view, i10);
                    } else {
                        jVar.f10570w.c(false);
                        jVar.f10570w.f3400b = new f(this, view, i10);
                    }
                }
                break;
            case 1:
                int[] iArr2 = u.f10632t;
                int i11 = i7 / 2;
                j jVar2 = (j) obj;
                if (jVar2.f10571x.c()) {
                    i11--;
                }
                if (i11 >= 0) {
                    AdapterView.OnItemClickListener onItemClickListener2 = jVar2.f10573z;
                    if (onItemClickListener2 != null) {
                        onItemClickListener2.onItemClick(adapterView, view, i11, j);
                    }
                    break;
                } else {
                    COUIPopupMenuRootView cOUIPopupMenuRootView = jVar2.f10570w;
                    View.OnClickListener onClickListener = cOUIPopupMenuRootView.f3404g;
                    if (onClickListener != null) {
                        View view2 = view != null ? view : cOUIPopupMenuRootView.f3407k;
                        if (view2 != null) {
                            onClickListener.onClick(view2);
                            break;
                        }
                    }
                }
                break;
            default:
                MaterialAutoCompleteTextView materialAutoCompleteTextView = (MaterialAutoCompleteTextView) obj;
                d2 d2Var = materialAutoCompleteTextView.f4760e;
                MaterialAutoCompleteTextView.a(materialAutoCompleteTextView, i7 < 0 ? !d2Var.f706y.isShowing() ? null : d2Var.f686c.getSelectedItem() : materialAutoCompleteTextView.getAdapter().getItem(i7));
                AdapterView.OnItemClickListener onItemClickListener3 = materialAutoCompleteTextView.getOnItemClickListener();
                if (onItemClickListener3 != null) {
                    if (view == null || i7 < 0) {
                        selectedView = d2Var.f706y.isShowing() ? d2Var.f686c.getSelectedView() : null;
                        selectedItemPosition = !d2Var.f706y.isShowing() ? -1 : d2Var.f686c.getSelectedItemPosition();
                        selectedItemId = !d2Var.f706y.isShowing() ? Long.MIN_VALUE : d2Var.f686c.getSelectedItemId();
                    } else {
                        selectedView = view;
                        selectedItemPosition = i7;
                        selectedItemId = j;
                    }
                    onItemClickListener3.onItemClick(d2Var.f686c, selectedView, selectedItemPosition, selectedItemId);
                }
                d2Var.dismiss();
                break;
        }
    }
}
