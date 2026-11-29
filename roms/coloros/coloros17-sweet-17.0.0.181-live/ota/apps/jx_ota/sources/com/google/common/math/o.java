package com.google.common.math;

import java.lang.reflect.Field;
import java.nio.file.Path;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import org.apache.commons.compress.archivers.zip.ZipMethod;
import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6651a;

    public /* synthetic */ o(int i9) {
        this.f6651a = i9;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f6651a) {
            case 0:
                return ((p) obj).d();
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                return ((String) entry.getKey()) + "=" + ((String) entry.getValue());
            case 2:
                return Integer.valueOf(((ZipMethod) obj).getCode());
            case 3:
                return ((Field) obj).getName();
            case 4:
                return new char[((Integer) obj).intValue()];
            case 5:
                return new char[((Integer) obj).intValue()];
            case 6:
                return Objects.toString((Path) obj);
            case 7:
                return ((Pair) obj).getValue();
            default:
                return (String) ((Pair) obj).getKey();
        }
    }
}
