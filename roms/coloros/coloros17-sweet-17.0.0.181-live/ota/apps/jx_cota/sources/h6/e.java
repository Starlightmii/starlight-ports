package h6;

import com.google.android.material.chip.ChipGroup;
import com.google.android.material.internal.CheckableGroup;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e implements CheckableGroup.OnCheckedStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChipGroup f6269a;

    public e(ChipGroup chipGroup) {
        this.f6269a = chipGroup;
    }

    @Override // com.google.android.material.internal.CheckableGroup.OnCheckedStateChangeListener
    public final void onCheckedStateChanged(Set set) {
        ChipGroup chipGroup = this.f6269a;
        h hVar = chipGroup.f4386c;
        if (hVar != null) {
            chipGroup.d.getCheckedIdsSortedByChildOrder(chipGroup);
            ChipGroup chipGroup2 = (ChipGroup) ((n1.c) hVar).f7222b;
            if (chipGroup2.d.isSingleSelection()) {
                chipGroup2.getCheckedChipId();
                throw null;
            }
        }
    }
}
