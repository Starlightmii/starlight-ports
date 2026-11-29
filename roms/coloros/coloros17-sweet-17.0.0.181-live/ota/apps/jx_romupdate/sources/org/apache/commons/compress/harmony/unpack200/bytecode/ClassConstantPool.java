package org.apache.commons.compress.harmony.unpack200.bytecode;

import defpackage.g4;
import defpackage.k3;
import defpackage.l3;
import defpackage.o4;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.apache.commons.compress.harmony.unpack200.Segment;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ClassConstantPool {
    protected Map<ClassFileEntry, Integer> indexCache;
    private boolean resolved;
    protected HashSet<ClassFileEntry> entriesContainsSet = new HashSet<>();
    protected HashSet<ClassFileEntry> othersContainsSet = new HashSet<>();
    private final HashSet<ClassFileEntry> mustStartClassPool = new HashSet<>();
    private final List<ClassFileEntry> others = new ArrayList(500);
    private final List<ClassFileEntry> entries = new ArrayList(500);

    private void initialSort() {
        TreeSet treeSet = new TreeSet(Comparator.comparingInt(new l3(3)));
        TreeSet treeSet2 = new TreeSet(Comparator.comparing(new g4(4)));
        TreeSet treeSet3 = new TreeSet(Comparator.comparing(new g4(5)));
        Iterator<ClassFileEntry> it = this.entries.iterator();
        while (it.hasNext()) {
            ConstantPoolEntry constantPoolEntry = (ConstantPoolEntry) it.next();
            if (constantPoolEntry.getGlobalIndex() != -1) {
                treeSet.add(constantPoolEntry);
            } else if (constantPoolEntry instanceof CPUTF8) {
                treeSet2.add(constantPoolEntry);
            } else {
                if (!(constantPoolEntry instanceof CPClass)) {
                    k3.A("error");
                    return;
                }
                treeSet3.add(constantPoolEntry);
            }
        }
        this.entries.clear();
        this.entries.addAll(treeSet);
        this.entries.addAll(treeSet2);
        this.entries.addAll(treeSet3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$initialSort$0(ClassFileEntry classFileEntry) {
        return ((ConstantPoolEntry) classFileEntry).getGlobalIndex();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$initialSort$1(ClassFileEntry classFileEntry) {
        return ((CPUTF8) classFileEntry).underlyingString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$initialSort$2(ClassFileEntry classFileEntry) {
        return ((CPClass) classFileEntry).getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resolve$3(ClassFileEntry classFileEntry) {
        classFileEntry.resolve(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resolve$4(ClassFileEntry classFileEntry) {
        classFileEntry.resolve(this);
    }

    public ClassFileEntry add(ClassFileEntry classFileEntry) {
        if (classFileEntry instanceof ByteCode) {
            return null;
        }
        if (classFileEntry instanceof ConstantPoolEntry) {
            if (this.entriesContainsSet.add(classFileEntry)) {
                this.entries.add(classFileEntry);
                return classFileEntry;
            }
        } else if (this.othersContainsSet.add(classFileEntry)) {
            this.others.add(classFileEntry);
        }
        return classFileEntry;
    }

    public void addNestedEntries() {
        ArrayList arrayList = new ArrayList(512);
        ArrayList arrayList2 = new ArrayList(512);
        arrayList.addAll(this.entries);
        arrayList.addAll(this.others);
        boolean z = true;
        while (true) {
            if (!z && arrayList.size() <= 0) {
                return;
            }
            arrayList2.clear();
            int size = this.entries.size();
            int size2 = this.others.size();
            for (int i = 0; i < arrayList.size(); i++) {
                ClassFileEntry classFileEntry = (ClassFileEntry) arrayList.get(i);
                ClassFileEntry[] nestedClassFileEntries = classFileEntry.getNestedClassFileEntries();
                arrayList2.addAll(Arrays.asList(nestedClassFileEntries));
                if ((classFileEntry instanceof ByteCode) && ((ByteCode) classFileEntry).nestedMustStartClassPool()) {
                    this.mustStartClassPool.addAll(Arrays.asList(nestedClassFileEntries));
                }
                add(classFileEntry);
            }
            z = (this.entries.size() == size && this.others.size() == size2) ? false : true;
            arrayList.clear();
            arrayList.addAll(arrayList2);
        }
    }

    public ClassFileEntry addWithNestedEntries(ClassFileEntry classFileEntry) {
        add(classFileEntry);
        for (ClassFileEntry classFileEntry2 : classFileEntry.getNestedClassFileEntries()) {
            addWithNestedEntries(classFileEntry2);
        }
        return classFileEntry;
    }

    public List<ClassFileEntry> entries() {
        return Collections.unmodifiableList(this.entries);
    }

    public ClassFileEntry get(int i) {
        if (this.resolved) {
            return this.entries.get(i - 1);
        }
        k3.k("Constant pool is not yet resolved; this does not make any sense");
        return null;
    }

    public int indexOf(ClassFileEntry classFileEntry) {
        if (!this.resolved) {
            k3.k("Constant pool is not yet resolved; this does not make any sense");
            return 0;
        }
        Map<ClassFileEntry, Integer> map = this.indexCache;
        if (map == null) {
            k3.k("Index cache is not initialized!");
            return 0;
        }
        Integer num = map.get(classFileEntry);
        if (num != null) {
            return num.intValue() + 1;
        }
        return -1;
    }

    public void resolve(Segment segment) {
        initialSort();
        sortClassPool();
        this.resolved = true;
        List<ClassFileEntry> list = this.entries;
        o4 o4Var = new o4(1);
        o4Var.b = this;
        VarHandle.storeStoreFence();
        list.forEach(o4Var);
        List<ClassFileEntry> list2 = this.others;
        o4 o4Var2 = new o4(2);
        o4Var2.b = this;
        VarHandle.storeStoreFence();
        list2.forEach(o4Var2);
    }

    public int size() {
        return this.entries.size();
    }

    public void sortClassPool() {
        ArrayList arrayList = new ArrayList(this.entries.size());
        ArrayList arrayList2 = new ArrayList(this.entries.size());
        for (ClassFileEntry classFileEntry : this.entries) {
            if (this.mustStartClassPool.contains(classFileEntry)) {
                arrayList.add(classFileEntry);
            } else {
                arrayList2.add(classFileEntry);
            }
        }
        this.indexCache = new HashMap(this.entries.size());
        this.entries.clear();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ClassFileEntry classFileEntry2 = (ClassFileEntry) obj;
            this.indexCache.put(classFileEntry2, Integer.valueOf(i2));
            if ((classFileEntry2 instanceof CPLong) || (classFileEntry2 instanceof CPDouble)) {
                this.entries.add(classFileEntry2);
                this.entries.add(classFileEntry2);
                i2 += 2;
            } else {
                this.entries.add(classFileEntry2);
                i2++;
            }
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            ClassFileEntry classFileEntry3 = (ClassFileEntry) obj2;
            this.indexCache.put(classFileEntry3, Integer.valueOf(i2));
            if ((classFileEntry3 instanceof CPLong) || (classFileEntry3 instanceof CPDouble)) {
                this.entries.add(classFileEntry3);
                this.entries.add(classFileEntry3);
                i2 += 2;
            } else {
                this.entries.add(classFileEntry3);
                i2++;
            }
        }
    }
}
