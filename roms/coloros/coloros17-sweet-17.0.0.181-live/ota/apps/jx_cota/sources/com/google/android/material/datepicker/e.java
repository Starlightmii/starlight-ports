package com.google.android.material.datepicker;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e implements g {
    @Override // com.google.android.material.datepicker.g
    public final boolean a(ArrayList arrayList, long j) {
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            CalendarConstraints.DateValidator dateValidator = (CalendarConstraints.DateValidator) obj;
            if (dateValidator != null && !dateValidator.e(j)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.material.datepicker.g
    public final int getId() {
        return 2;
    }
}
