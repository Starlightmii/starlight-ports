package hd;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public abstract class y {
    public static String a(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 8) {
            return "";
        }
        int length = str.length() - 1;
        int iPow = 0;
        int iPow2 = 0;
        int i9 = 0;
        while (length >= 4) {
            iPow2 = (int) ((Math.pow(2.0d, i9) * ((double) Integer.parseInt(str.charAt(length) + ""))) + iPow2);
            length += -1;
            i9++;
        }
        String hexString = Integer.toHexString(iPow2);
        int i10 = 0;
        while (length >= 0) {
            iPow = (int) ((Math.pow(2.0d, i10) * ((double) Integer.parseInt(str.charAt(length) + ""))) + iPow);
            length += -1;
            i10++;
        }
        return androidx.view.e.l(Integer.toHexString(iPow), hexString);
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 9 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:295)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int b(android.content.Context r28, java.util.List r29, int r30, boolean r31) {
        /*
            Method dump skipped, instruction units count: 1858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hd.y.b(android.content.Context, java.util.List, int, boolean):int");
    }
}
