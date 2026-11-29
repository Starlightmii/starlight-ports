package com.google.common.base;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Suppliers$SupplierFunctionImpl implements o {
    public static final Suppliers$SupplierFunctionImpl INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Suppliers$SupplierFunctionImpl[] f6011a;

    static {
        Suppliers$SupplierFunctionImpl suppliers$SupplierFunctionImpl = new Suppliers$SupplierFunctionImpl("INSTANCE", 0);
        INSTANCE = suppliers$SupplierFunctionImpl;
        f6011a = new Suppliers$SupplierFunctionImpl[]{suppliers$SupplierFunctionImpl};
    }

    public static Suppliers$SupplierFunctionImpl valueOf(String str) {
        return (Suppliers$SupplierFunctionImpl) Enum.valueOf(Suppliers$SupplierFunctionImpl.class, str);
    }

    public static Suppliers$SupplierFunctionImpl[] values() {
        return (Suppliers$SupplierFunctionImpl[]) f6011a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Suppliers.supplierFunction()";
    }

    @Override // com.google.common.base.o
    public Object apply(e0 e0Var) {
        return e0Var.get();
    }
}
