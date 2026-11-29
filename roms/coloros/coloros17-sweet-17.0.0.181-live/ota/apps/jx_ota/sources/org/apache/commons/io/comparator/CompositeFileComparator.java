package org.apache.commons.io.comparator;

import com.oplus.account.netrequest.intercepter.g;
import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/* JADX INFO: loaded from: classes2.dex */
public class CompositeFileComparator extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator[] f12325a = new Comparator[0];
    private static final long serialVersionUID = -2224170307287243428L;
    private final Comparator<File>[] delegates;

    public CompositeFileComparator(Comparator<File>... comparatorArr) {
        this.delegates = comparatorArr == null ? f12325a : (Comparator[]) comparatorArr.clone();
    }

    @Override // org.apache.commons.io.comparator.a
    public /* bridge */ /* synthetic */ List sort(List list) {
        return super.sort((List<File>) list);
    }

    @Override // org.apache.commons.io.comparator.a
    public String toString() {
        return super.toString() + Arrays.toString(this.delegates);
    }

    @Override // java.util.Comparator
    public int compare(File file, File file2) {
        return ((Integer) Stream.of((Object[]) this.delegates).map(new c(file, file2, 0)).filter(new g(7)).findFirst().orElse(0)).intValue();
    }

    @Override // org.apache.commons.io.comparator.a
    public /* bridge */ /* synthetic */ File[] sort(File[] fileArr) {
        return super.sort(fileArr);
    }

    public CompositeFileComparator(Iterable<Comparator<File>> iterable) {
        Comparator<File>[] comparatorArr;
        if (iterable == null) {
            comparatorArr = f12325a;
        } else {
            comparatorArr = (Comparator[]) StreamSupport.stream(iterable.spliterator(), false).toArray(new b(0));
        }
        this.delegates = comparatorArr;
    }
}
