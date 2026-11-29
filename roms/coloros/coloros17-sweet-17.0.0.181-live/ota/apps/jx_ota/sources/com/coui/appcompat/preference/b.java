package com.coui.appcompat.preference;

import android.view.View;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.support.dialog.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4307b;
    public final /* synthetic */ BaseAdapter c;

    public /* synthetic */ b(BaseAdapter baseAdapter, int i9, int i10) {
        this.f4306a = i10;
        this.c = baseAdapter;
        this.f4307b = i9;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4306a) {
            case 0:
                c cVar = (c) this.c;
                d dVar = cVar.c;
                dVar.A0 = this.f4307b;
                dVar.v0 = -1;
                cVar.f4309b.dismiss();
                break;
            default:
                View viewFindViewById = view.findViewById(R$id.checkbox);
                boolean z10 = viewFindViewById instanceof COUICheckBox;
                x1.d dVar2 = (x1.d) this.c;
                if (z10) {
                    COUICheckBox cOUICheckBox = (COUICheckBox) viewFindViewById;
                    int state = cOUICheckBox.getState();
                    int i9 = this.f4307b;
                    if (state == 2) {
                        cOUICheckBox.setState(0);
                        dVar2.f13560f[i9] = false;
                    } else {
                        dVar2.getClass();
                        cOUICheckBox.setState(2);
                        dVar2.f13560f[i9] = true;
                    }
                    dVar2.getClass();
                } else if (viewFindViewById instanceof CheckBox) {
                    CheckBox checkBox = (CheckBox) viewFindViewById;
                    checkBox.setChecked(!checkBox.isChecked());
                    dVar2.getClass();
                }
                break;
        }
    }
}
