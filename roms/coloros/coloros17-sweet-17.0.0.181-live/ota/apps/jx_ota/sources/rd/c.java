package rd;

import a8.e;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.t0;
import androidx.recyclerview.widget.w1;
import com.oplus.ota.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f12804a;

    @Override // androidx.recyclerview.widget.t0
    public final int getItemCount() {
        ArrayList arrayList = this.f12804a;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onBindViewHolder(w1 w1Var, int i9) {
        b bVar = (b) w1Var;
        String[] strArr = (String[]) this.f12804a.get(i9);
        if (strArr != null) {
            int i10 = 2;
            if (strArr.length == 2) {
                View view = bVar.itemView;
                int itemCount = getItemCount();
                if (itemCount == 1) {
                    i10 = 4;
                } else if (i9 == 0) {
                    i10 = 1;
                } else if (i9 == itemCount - 1) {
                    i10 = 3;
                }
                e.K(view, i10);
                String str = strArr[0];
                String str2 = strArr[1];
                if (str == null || str2 == null) {
                    return;
                }
                bVar.f12802a.setText(str);
                bVar.f12803b.setText(str2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.t0
    public final w1 onCreateViewHolder(ViewGroup viewGroup, int i9) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.enterprise_info_item_layout, viewGroup, false);
        b bVar = new b(viewInflate);
        bVar.f12802a = (TextView) viewInflate.findViewById(R.id.legal_name);
        bVar.f12803b = (TextView) viewInflate.findViewById(R.id.legal_name_content);
        return bVar;
    }
}
