package org.apache.commons.io;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class IOExceptionList extends IOException implements Iterable<Throwable> {
    private static final long serialVersionUID = 1;
    private final List<? extends Throwable> causeList;

    /* JADX WARN: Illegal instructions before constructor call */
    public IOExceptionList(String str, List<? extends Throwable> list) {
        if (str == null) {
            str = String.format("%,d exception(s): %s", Integer.valueOf(list != null ? list.size() : 0), list);
        }
        super(str, (list != null ? list.size() : 0) == 0 ? null : list.get(0));
        this.causeList = list == null ? Collections.emptyList() : list;
    }

    public static void checkEmpty(List<? extends Throwable> list, Object obj) throws IOExceptionList {
        if (!((list != null ? list.size() : 0) == 0)) {
            throw new IOExceptionList(Objects.toString(obj, null), list);
        }
    }

    public <T extends Throwable> T getCause(int i9) {
        return (T) this.causeList.get(i9);
    }

    public <T extends Throwable> List<T> getCauseList() {
        return new ArrayList(this.causeList);
    }

    @Override // java.lang.Iterable
    public Iterator<Throwable> iterator() {
        return getCauseList().iterator();
    }

    public <T extends Throwable> T getCause(int i9, Class<T> cls) {
        return cls.cast(getCause(i9));
    }

    public <T extends Throwable> List<T> getCauseList(Class<T> cls) {
        return new ArrayList(this.causeList);
    }

    public IOExceptionList(List<? extends Throwable> list) {
        this(String.format("%,d exception(s): %s", Integer.valueOf(list != null ? list.size() : 0), list), list);
    }
}
