package android.support.v7.graphics;

import android.graphics.Color;
import android.support.annotation.Nullable;
import android.support.v4.graphics.ColorUtils;
import android.util.TimingLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
final class ColorCutQuantizer {
    static final int COMPONENT_BLUE = -1;
    static final int COMPONENT_GREEN = -2;
    static final int COMPONENT_RED = -3;
    private static final String LOG_TAG = "ColorCutQuantizer";
    private static final boolean LOG_TIMINGS = false;
    private static final int QUANTIZE_WORD_MASK = 31;
    private static final int QUANTIZE_WORD_WIDTH = 5;
    private static final Comparator<Vbox> VBOX_COMPARATOR_VOLUME = new Comparator<Vbox>() { // from class: android.support.v7.graphics.ColorCutQuantizer.1
        @Override // java.util.Comparator
        public int compare(Vbox vbox, Vbox vbox2) {
            return vbox2.getVolume() - vbox.getVolume();
        }
    };
    final int[] mColors;
    final Palette.Filter[] mFilters;
    final int[] mHistogram;
    final List<Palette.Swatch> mQuantizedColors;
    private final float[] mTempHsl = new float[3];

    @Nullable
    final TimingLogger mTimingLogger = null;

    public class Vbox {
        private int mLowerIndex;
        private int mMaxBlue;
        private int mMaxGreen;
        private int mMaxRed;
        private int mMinBlue;
        private int mMinGreen;
        private int mMinRed;
        private int mPopulation;
        private int mUpperIndex;

        public Vbox(int i7, int i10) {
            this.mLowerIndex = i7;
            this.mUpperIndex = i10;
            fitBox();
        }

        public final boolean canSplit() {
            return getColorCount() > 1;
        }

        public final int findSplitPoint() {
            int longestColorDimension = getLongestColorDimension();
            ColorCutQuantizer colorCutQuantizer = ColorCutQuantizer.this;
            int[] iArr = colorCutQuantizer.mColors;
            int[] iArr2 = colorCutQuantizer.mHistogram;
            ColorCutQuantizer.modifySignificantOctet(iArr, longestColorDimension, this.mLowerIndex, this.mUpperIndex);
            Arrays.sort(iArr, this.mLowerIndex, this.mUpperIndex + 1);
            ColorCutQuantizer.modifySignificantOctet(iArr, longestColorDimension, this.mLowerIndex, this.mUpperIndex);
            int i7 = this.mPopulation / 2;
            int i10 = this.mLowerIndex;
            int i11 = 0;
            while (true) {
                int i12 = this.mUpperIndex;
                if (i10 > i12) {
                    return this.mLowerIndex;
                }
                i11 += iArr2[iArr[i10]];
                if (i11 >= i7) {
                    return Math.min(i12 - 1, i10);
                }
                i10++;
            }
        }

        public final void fitBox() {
            ColorCutQuantizer colorCutQuantizer = ColorCutQuantizer.this;
            int[] iArr = colorCutQuantizer.mColors;
            int[] iArr2 = colorCutQuantizer.mHistogram;
            int i7 = Integer.MAX_VALUE;
            int i10 = Integer.MIN_VALUE;
            int i11 = Integer.MIN_VALUE;
            int i12 = Integer.MIN_VALUE;
            int i13 = 0;
            int i14 = Integer.MAX_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = this.mLowerIndex; i16 <= this.mUpperIndex; i16++) {
                int i17 = iArr[i16];
                i13 += iArr2[i17];
                int iQuantizedRed = ColorCutQuantizer.quantizedRed(i17);
                int iQuantizedGreen = ColorCutQuantizer.quantizedGreen(i17);
                int iQuantizedBlue = ColorCutQuantizer.quantizedBlue(i17);
                if (iQuantizedRed > i10) {
                    i10 = iQuantizedRed;
                }
                if (iQuantizedRed < i7) {
                    i7 = iQuantizedRed;
                }
                if (iQuantizedGreen > i11) {
                    i11 = iQuantizedGreen;
                }
                if (iQuantizedGreen < i14) {
                    i14 = iQuantizedGreen;
                }
                if (iQuantizedBlue > i12) {
                    i12 = iQuantizedBlue;
                }
                if (iQuantizedBlue < i15) {
                    i15 = iQuantizedBlue;
                }
            }
            this.mMinRed = i7;
            this.mMaxRed = i10;
            this.mMinGreen = i14;
            this.mMaxGreen = i11;
            this.mMinBlue = i15;
            this.mMaxBlue = i12;
            this.mPopulation = i13;
        }

        public final Palette.Swatch getAverageColor() {
            ColorCutQuantizer colorCutQuantizer = ColorCutQuantizer.this;
            int[] iArr = colorCutQuantizer.mColors;
            int[] iArr2 = colorCutQuantizer.mHistogram;
            int iQuantizedRed = 0;
            int i7 = 0;
            int iQuantizedGreen = 0;
            int iQuantizedBlue = 0;
            for (int i10 = this.mLowerIndex; i10 <= this.mUpperIndex; i10++) {
                int i11 = iArr[i10];
                int i12 = iArr2[i11];
                i7 += i12;
                iQuantizedRed += ColorCutQuantizer.quantizedRed(i11) * i12;
                iQuantizedGreen += ColorCutQuantizer.quantizedGreen(i11) * i12;
                iQuantizedBlue += i12 * ColorCutQuantizer.quantizedBlue(i11);
            }
            float f2 = i7;
            return new Palette.Swatch(ColorCutQuantizer.approximateToRgb888(Math.round(iQuantizedRed / f2), Math.round(iQuantizedGreen / f2), Math.round(iQuantizedBlue / f2)), i7);
        }

        public final int getColorCount() {
            return (this.mUpperIndex + 1) - this.mLowerIndex;
        }

        public final int getLongestColorDimension() {
            int i7 = this.mMaxRed - this.mMinRed;
            int i10 = this.mMaxGreen - this.mMinGreen;
            int i11 = this.mMaxBlue - this.mMinBlue;
            if (i7 < i10 || i7 < i11) {
                return (i10 < i7 || i10 < i11) ? -1 : -2;
            }
            return -3;
        }

        public final int getVolume() {
            return ((this.mMaxBlue - this.mMinBlue) + 1) * ((this.mMaxGreen - this.mMinGreen) + 1) * ((this.mMaxRed - this.mMinRed) + 1);
        }

        public final Vbox splitBox() {
            if (!canSplit()) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int iFindSplitPoint = findSplitPoint();
            Vbox vbox = ColorCutQuantizer.this.new Vbox(iFindSplitPoint + 1, this.mUpperIndex);
            this.mUpperIndex = iFindSplitPoint;
            fitBox();
            return vbox;
        }
    }

    public ColorCutQuantizer(int[] iArr, int i7, Palette.Filter[] filterArr) {
        this.mFilters = filterArr;
        int[] iArr2 = new int[32768];
        this.mHistogram = iArr2;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            int iQuantizeFromRgb888 = quantizeFromRgb888(iArr[i10]);
            iArr[i10] = iQuantizeFromRgb888;
            iArr2[iQuantizeFromRgb888] = iArr2[iQuantizeFromRgb888] + 1;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < 32768; i12++) {
            if (iArr2[i12] > 0 && shouldIgnoreColor(i12)) {
                iArr2[i12] = 0;
            }
            if (iArr2[i12] > 0) {
                i11++;
            }
        }
        int[] iArr3 = new int[i11];
        this.mColors = iArr3;
        int i13 = 0;
        for (int i14 = 0; i14 < 32768; i14++) {
            if (iArr2[i14] > 0) {
                iArr3[i13] = i14;
                i13++;
            }
        }
        if (i11 > i7) {
            this.mQuantizedColors = quantizePixels(i7);
            return;
        }
        this.mQuantizedColors = new ArrayList();
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = iArr3[i15];
            this.mQuantizedColors.add(new Palette.Swatch(approximateToRgb888(i16), iArr2[i16]));
        }
    }

    public static int approximateToRgb888(int i7, int i10, int i11) {
        return Color.rgb(modifyWordWidth(i7, 5, 8), modifyWordWidth(i10, 5, 8), modifyWordWidth(i11, 5, 8));
    }

    private List<Palette.Swatch> generateAverageColors(Collection<Vbox> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<Vbox> it = collection.iterator();
        while (it.hasNext()) {
            Palette.Swatch averageColor = it.next().getAverageColor();
            if (!shouldIgnoreColor(averageColor)) {
                arrayList.add(averageColor);
            }
        }
        return arrayList;
    }

    public static void modifySignificantOctet(int[] iArr, int i7, int i10, int i11) {
        if (i7 == -2) {
            while (i10 <= i11) {
                int i12 = iArr[i10];
                iArr[i10] = quantizedBlue(i12) | (quantizedGreen(i12) << 10) | (quantizedRed(i12) << 5);
                i10++;
            }
            return;
        }
        if (i7 != -1) {
            return;
        }
        while (i10 <= i11) {
            int i13 = iArr[i10];
            iArr[i10] = quantizedRed(i13) | (quantizedBlue(i13) << 10) | (quantizedGreen(i13) << 5);
            i10++;
        }
    }

    private static int modifyWordWidth(int i7, int i10, int i11) {
        return (i11 > i10 ? i7 << (i11 - i10) : i7 >> (i10 - i11)) & ((1 << i11) - 1);
    }

    private static int quantizeFromRgb888(int i7) {
        return modifyWordWidth(Color.blue(i7), 8, 5) | (modifyWordWidth(Color.red(i7), 8, 5) << 10) | (modifyWordWidth(Color.green(i7), 8, 5) << 5);
    }

    private List<Palette.Swatch> quantizePixels(int i7) {
        PriorityQueue<Vbox> priorityQueue = new PriorityQueue<>(i7, VBOX_COMPARATOR_VOLUME);
        priorityQueue.offer(new Vbox(0, this.mColors.length - 1));
        splitBoxes(priorityQueue, i7);
        return generateAverageColors(priorityQueue);
    }

    public static int quantizedBlue(int i7) {
        return i7 & 31;
    }

    public static int quantizedGreen(int i7) {
        return (i7 >> 5) & 31;
    }

    public static int quantizedRed(int i7) {
        return (i7 >> 10) & 31;
    }

    private boolean shouldIgnoreColor(int i7) {
        int iApproximateToRgb888 = approximateToRgb888(i7);
        ColorUtils.colorToHSL(iApproximateToRgb888, this.mTempHsl);
        return shouldIgnoreColor(iApproximateToRgb888, this.mTempHsl);
    }

    private void splitBoxes(PriorityQueue<Vbox> priorityQueue, int i7) {
        Vbox vboxPoll;
        while (priorityQueue.size() < i7 && (vboxPoll = priorityQueue.poll()) != null && vboxPoll.canSplit()) {
            priorityQueue.offer(vboxPoll.splitBox());
            priorityQueue.offer(vboxPoll);
        }
    }

    public List<Palette.Swatch> getQuantizedColors() {
        return this.mQuantizedColors;
    }

    private boolean shouldIgnoreColor(Palette.Swatch swatch) {
        return shouldIgnoreColor(swatch.getRgb(), swatch.getHsl());
    }

    private static int approximateToRgb888(int i7) {
        return approximateToRgb888(quantizedRed(i7), quantizedGreen(i7), quantizedBlue(i7));
    }

    private boolean shouldIgnoreColor(int i7, float[] fArr) {
        Palette.Filter[] filterArr = this.mFilters;
        if (filterArr != null && filterArr.length > 0) {
            int length = filterArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (!this.mFilters[i10].isAllowed(i7, fArr)) {
                    return true;
                }
            }
        }
        return false;
    }
}
