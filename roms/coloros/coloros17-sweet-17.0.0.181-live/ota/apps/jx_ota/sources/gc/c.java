package gc;

import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.oplus.ota.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ContextWrapper f9217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f9218b;

    @Override // android.widget.Adapter
    public final int getCount() {
        List list = this.f9218b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i9) {
        return (a) this.f9218b.get(i9);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        return i9;
    }

    @Override // android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            view = LayoutInflater.from(this.f9217a).inflate(R.layout.compatibility_item, viewGroup, false);
            bVar = new b();
            bVar.f9215a = (ImageView) view.findViewById(R.id.iv_compatibility_item_icon);
            bVar.f9216b = (TextView) view.findViewById(R.id.tv_compatibility_item_label);
            bVar.c = view.findViewById(R.id.view_compatibility_item_divider);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        a aVar = (a) this.f9218b.get(i9);
        bVar.f9215a.setImageDrawable(aVar.f9213a);
        bVar.f9216b.setText(aVar.f9214b);
        if (i9 == getCount() - 1) {
            bVar.c.setVisibility(8);
        } else {
            bVar.c.setVisibility(0);
        }
        return view;
    }
}
