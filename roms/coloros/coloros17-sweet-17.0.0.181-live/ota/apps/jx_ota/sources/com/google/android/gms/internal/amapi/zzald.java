package com.google.android.gms.internal.amapi;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
final class zzald extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Object initialValue() {
        return new Random();
    }
}
