package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CompactHashMap f6385g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i1(CompactHashMap compactHashMap, int i9) {
        super(compactHashMap);
        this.f6384f = i9;
        this.f6385g = compactHashMap;
    }

    @Override // com.google.common.collect.x
    public final Object a(int i9) {
        switch (this.f6384f) {
            case 0:
                return CompactHashMap.access$100(this.f6385g, i9);
            case 1:
                return new o2(this.f6385g, i9);
            default:
                return CompactHashMap.access$800(this.f6385g, i9);
        }
    }
}
