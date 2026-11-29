package org.apache.commons.codec.language;

import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class DoubleMetaphone implements StringEncoder {
    private static final String VOWELS = "AEIOUY";
    private int maxCodeLen = 4;
    private static final String[] SILENT_START = {"GN", "KN", "PN", "WR", "PS"};
    private static final String[] L_R_N_M_B_H_F_V_W_SPACE = {"L", "R", "N", "M", "B", "H", "F", "V", "W", StringUtils.SPACE};
    private static final String[] ES_EP_EB_EL_EY_IB_IL_IN_IE_EI_ER = {"ES", "EP", "EB", "EL", "EY", "IB", "IL", "IN", "IE", "EI", "ER"};
    private static final String[] L_T_K_S_N_M_B_Z = {"L", "T", "K", "S", "N", "M", "B", "Z"};

    private String cleanInput(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return null;
        }
        return strTrim.toUpperCase(Locale.ENGLISH);
    }

    private boolean conditionC0(String str, int i7) {
        if (contains(str, i7, 4, "CHIA")) {
            return true;
        }
        if (i7 <= 1) {
            return false;
        }
        int i10 = i7 - 2;
        if (isVowel(charAt(str, i10)) || !contains(str, i7 - 1, 3, "ACH")) {
            return false;
        }
        char cCharAt = charAt(str, i7 + 2);
        return !(cCharAt == 'I' || cCharAt == 'E') || contains(str, i10, 6, "BACHER", "MACHER");
    }

    private boolean conditionCH0(String str, int i7) {
        String str2;
        if (i7 != 0) {
            return false;
        }
        int i10 = i7 + 1;
        if (contains(str, i10, 5, "HARAC", "HARIS")) {
            str2 = str;
        } else {
            str2 = str;
            if (!contains(str2, i10, 3, "HOR", "HYM", "HIA", "HEM")) {
                return false;
            }
        }
        return !contains(str2, 0, 5, "CHORE");
    }

    private boolean conditionCH1(String str, int i7) {
        if (!contains(str, 0, 4, "VAN ", "VON ") && !contains(str, 0, 3, "SCH") && !contains(str, i7 - 2, 6, "ORCHES", "ARCHIT", "ORCHID")) {
            int i10 = i7 + 2;
            if (!contains(str, i10, 1, "T", "S") && ((!contains(str, i7 - 1, 1, "A", "O", "U", "E") && i7 != 0) || (!contains(str, i10, 1, L_R_N_M_B_H_F_V_W_SPACE) && i7 + 1 != str.length() - 1))) {
                return false;
            }
        }
        return true;
    }

    private boolean conditionL0(String str, int i7) {
        String str2;
        if (i7 == str.length() - 3) {
            str2 = str;
            if (contains(str2, i7 - 1, 4, "ILLO", "ILLA", "ALLE")) {
                return true;
            }
        } else {
            str2 = str;
        }
        return (contains(str2, str2.length() - 2, 2, "AS", "OS") || contains(str2, str2.length() - 1, 1, "A", "O")) && contains(str2, i7 - 1, 4, "ALLE");
    }

    private boolean conditionM0(String str, int i7) {
        int i10 = i7 + 1;
        if (charAt(str, i10) == 'M') {
            return true;
        }
        if (contains(str, i7 - 1, 3, "UMB")) {
            return i10 == str.length() - 1 || contains(str, i7 + 2, 2, "ER");
        }
        return false;
    }

    private static boolean contains(String str, int i7, int i10, String str2) {
        return contains(str, i7, i10, new String[]{str2});
    }

    private int handleAEIOUY(DoubleMetaphoneResult doubleMetaphoneResult, int i7) {
        if (i7 == 0) {
            doubleMetaphoneResult.append('A');
        }
        return i7 + 1;
    }

    private int handleC(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7) {
        if (conditionC0(str, i7)) {
            doubleMetaphoneResult.append('K');
            return i7 + 2;
        }
        if (i7 == 0 && contains(str, i7, 6, "CAESAR")) {
            doubleMetaphoneResult.append('S');
            return i7 + 2;
        }
        if (contains(str, i7, 2, "CH")) {
            return handleCH(str, doubleMetaphoneResult, i7);
        }
        if (contains(str, i7, 2, "CZ") && !contains(str, i7 - 2, 4, "WICZ")) {
            doubleMetaphoneResult.append('S', 'X');
            return i7 + 2;
        }
        int i10 = i7 + 1;
        if (contains(str, i10, 3, "CIA")) {
            doubleMetaphoneResult.append('X');
            return i7 + 3;
        }
        if (contains(str, i7, 2, "CC") && (i7 != 1 || charAt(str, 0) != 'M')) {
            return handleCC(str, doubleMetaphoneResult, i7);
        }
        if (contains(str, i7, 2, "CK", "CG", "CQ")) {
            doubleMetaphoneResult.append('K');
            return i7 + 2;
        }
        if (contains(str, i7, 2, "CI", "CE", "CY")) {
            if (contains(str, i7, 3, "CIO", "CIE", "CIA")) {
                doubleMetaphoneResult.append('S', 'X');
            } else {
                doubleMetaphoneResult.append('S');
            }
            return i7 + 2;
        }
        doubleMetaphoneResult.append('K');
        if (contains(str, i10, 2, " C", " Q", " G")) {
            return i7 + 3;
        }
        return (!contains(str, i10, 1, "C", "K", "Q") || contains(str, i10, 2, "CE", "CI")) ? i10 : i7 + 2;
    }

    private int handleCC(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7) {
        int i10 = i7 + 2;
        if (!contains(str, i10, 1, "I", "E", "H") || contains(str, i10, 2, "HU")) {
            doubleMetaphoneResult.append('K');
            return i10;
        }
        if ((i7 == 1 && charAt(str, i7 - 1) == 'A') || contains(str, i7 - 1, 5, "UCCEE", "UCCES")) {
            doubleMetaphoneResult.append("KS");
        } else {
            doubleMetaphoneResult.append('X');
        }
        return i7 + 3;
    }

    private int handleCH(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7) {
        if (i7 > 0 && contains(str, i7, 4, "CHAE")) {
            doubleMetaphoneResult.append('K', 'X');
        } else {
            if (!conditionCH0(str, i7) && !conditionCH1(str, i7)) {
                if (i7 <= 0) {
                    doubleMetaphoneResult.append('X');
                } else if (contains(str, 0, 2, "MC")) {
                    doubleMetaphoneResult.append('K');
                } else {
                    doubleMetaphoneResult.append('X', 'K');
                }
                return i7 + 2;
            }
            doubleMetaphoneResult.append('K');
        }
        return i7 + 2;
    }

    private int handleD(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7) {
        if (!contains(str, i7, 2, "DG")) {
            if (contains(str, i7, 2, "DT", "DD")) {
                doubleMetaphoneResult.append('T');
                return i7 + 2;
            }
            doubleMetaphoneResult.append('T');
            return i7 + 1;
        }
        int i10 = i7 + 2;
        if (contains(str, i10, 1, "I", "E", "Y")) {
            doubleMetaphoneResult.append('J');
            return i7 + 3;
        }
        doubleMetaphoneResult.append("TK");
        return i10;
    }

    private int handleG(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7, boolean z10) {
        int i10 = i7 + 1;
        if (charAt(str, i10) == 'H') {
            return handleGH(str, doubleMetaphoneResult, i7);
        }
        if (charAt(str, i10) == 'N') {
            if (i7 == 1 && isVowel(charAt(str, 0)) && !z10) {
                doubleMetaphoneResult.append("KN", "N");
            } else if (contains(str, i7 + 2, 2, "EY") || charAt(str, i10) == 'Y' || z10) {
                doubleMetaphoneResult.append("KN");
            } else {
                doubleMetaphoneResult.append("N", "KN");
            }
            return i7 + 2;
        }
        if (contains(str, i10, 2, "LI") && !z10) {
            doubleMetaphoneResult.append("KL", "L");
            return i7 + 2;
        }
        if (i7 == 0 && (charAt(str, i10) == 'Y' || contains(str, i10, 2, ES_EP_EB_EL_EY_IB_IL_IN_IE_EI_ER))) {
            doubleMetaphoneResult.append('K', 'J');
            return i7 + 2;
        }
        if ((contains(str, i10, 2, "ER") || charAt(str, i10) == 'Y') && !contains(str, 0, 6, "DANGER", "RANGER", "MANGER")) {
            int i11 = i7 - 1;
            if (!contains(str, i11, 1, "E", "I") && !contains(str, i11, 3, "RGY", "OGY")) {
                doubleMetaphoneResult.append('K', 'J');
                return i7 + 2;
            }
        }
        if (!contains(str, i10, 1, "E", "I", "Y") && !contains(str, i7 - 1, 4, "AGGI", "OGGI")) {
            if (charAt(str, i10) != 'G') {
                doubleMetaphoneResult.append('K');
                return i10;
            }
            int i12 = i7 + 2;
            doubleMetaphoneResult.append('K');
            return i12;
        }
        if (contains(str, 0, 4, "VAN ", "VON ") || contains(str, 0, 3, "SCH") || contains(str, i10, 2, "ET")) {
            doubleMetaphoneResult.append('K');
        } else if (contains(str, i10, 3, "IER")) {
            doubleMetaphoneResult.append('J');
        } else {
            doubleMetaphoneResult.append('J', 'K');
        }
        return i7 + 2;
    }

    private int handleGH(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7) {
        String str2;
        if (i7 > 0 && !isVowel(charAt(str, i7 - 1))) {
            doubleMetaphoneResult.append('K');
            return i7 + 2;
        }
        if (i7 == 0) {
            int i10 = i7 + 2;
            if (charAt(str, i10) == 'I') {
                doubleMetaphoneResult.append('J');
            } else {
                doubleMetaphoneResult.append('K');
            }
            return i10;
        }
        if (i7 > 1) {
            str2 = str;
            if (!contains(str2, i7 - 2, 1, "B", "H", "D")) {
            }
            return i7 + 2;
        }
        str2 = str;
        if ((i7 <= 2 || !contains(str2, i7 - 3, 1, "B", "H", "D")) && (i7 <= 3 || !contains(str2, i7 - 4, 1, "B", "H"))) {
            if (i7 > 2 && charAt(str2, i7 - 1) == 'U' && contains(str2, i7 - 3, 1, "C", "G", "L", "R", "T")) {
                doubleMetaphoneResult.append('F');
            } else if (i7 > 0 && charAt(str2, i7 - 1) != 'I') {
                doubleMetaphoneResult.append('K');
            }
            return i7 + 2;
        }
        return i7 + 2;
    }

    private int handleH(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7) {
        if ((i7 != 0 && !isVowel(charAt(str, i7 - 1))) || !isVowel(charAt(str, i7 + 1))) {
            return i7 + 1;
        }
        doubleMetaphoneResult.append('H');
        return i7 + 2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    private int handleJ(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7, boolean z10) {
        if (contains(str, i7, 4, "JOSE") || contains(str, 0, 4, "SAN ")) {
            if ((i7 == 0 && charAt(str, i7 + 4) == ' ') || str.length() == 4 || contains(str, 0, 4, "SAN ")) {
                doubleMetaphoneResult.append('H');
            } else {
                doubleMetaphoneResult.append('J', 'H');
            }
            return i7 + 1;
        }
        if (i7 != 0 || contains(str, i7, 4, "JOSE")) {
            int i10 = i7 - 1;
            if (isVowel(charAt(str, i10)) && !z10) {
                int i11 = i7 + 1;
                if (charAt(str, i11) == 'A' || charAt(str, i11) == 'O') {
                    doubleMetaphoneResult.append('J', 'H');
                } else if (i7 == str.length() - 1) {
                    doubleMetaphoneResult.append('J', ' ');
                } else if (!contains(str, i7 + 1, 1, L_T_K_S_N_M_B_Z)) {
                    doubleMetaphoneResult.append('J');
                }
            } else if (i7 == str.length() - 1) {
                doubleMetaphoneResult.append('J', ' ');
            } else if (!contains(str, i7 + 1, 1, L_T_K_S_N_M_B_Z) && !contains(str, i10, 1, "S", "K", "L")) {
                doubleMetaphoneResult.append('J');
            }
        } else {
            doubleMetaphoneResult.append('J', 'A');
        }
        int i12 = i7 + 1;
        return charAt(str, i12) == 'J' ? i7 + 2 : i12;
    }

    private int handleL(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7) {
        int i10 = i7 + 1;
        if (charAt(str, i10) != 'L') {
            doubleMetaphoneResult.append('L');
            return i10;
        }
        if (conditionL0(str, i7)) {
            doubleMetaphoneResult.appendPrimary('L');
        } else {
            doubleMetaphoneResult.append('L');
        }
        return i7 + 2;
    }

    private int handleP(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7) {
        int i10 = i7 + 1;
        if (charAt(str, i10) == 'H') {
            doubleMetaphoneResult.append('F');
            return i7 + 2;
        }
        doubleMetaphoneResult.append('P');
        return contains(str, i10, 1, "P", "B") ? i7 + 2 : i10;
    }

    private int handleR(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7, boolean z10) {
        if (i7 != str.length() - 1 || z10 || !contains(str, i7 - 2, 2, "IE") || contains(str, i7 - 4, 2, "ME", "MA")) {
            doubleMetaphoneResult.append('R');
        } else {
            doubleMetaphoneResult.appendAlternate('R');
        }
        int i10 = i7 + 1;
        return charAt(str, i10) == 'R' ? i7 + 2 : i10;
    }

    private int handleS(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7, boolean z10) {
        if (contains(str, i7 - 1, 3, "ISL", "YSL")) {
            return i7 + 1;
        }
        if (i7 == 0 && contains(str, i7, 5, "SUGAR")) {
            doubleMetaphoneResult.append('X', 'S');
            return i7 + 1;
        }
        if (contains(str, i7, 2, "SH")) {
            if (contains(str, i7 + 1, 4, "HEIM", "HOEK", "HOLM", "HOLZ")) {
                doubleMetaphoneResult.append('S');
            } else {
                doubleMetaphoneResult.append('X');
            }
            return i7 + 2;
        }
        if (contains(str, i7, 3, "SIO", "SIA") || contains(str, i7, 4, "SIAN")) {
            if (z10) {
                doubleMetaphoneResult.append('S');
            } else {
                doubleMetaphoneResult.append('S', 'X');
            }
            return i7 + 3;
        }
        if (i7 != 0 || !contains(str, i7 + 1, 1, "M", "N", "L", "W")) {
            int i10 = i7 + 1;
            if (!contains(str, i10, 1, "Z")) {
                if (contains(str, i7, 2, "SC")) {
                    return handleSC(str, doubleMetaphoneResult, i7);
                }
                if (i7 == str.length() - 1 && contains(str, i7 - 2, 2, "AI", "OI")) {
                    doubleMetaphoneResult.appendAlternate('S');
                } else {
                    doubleMetaphoneResult.append('S');
                }
                return contains(str, i10, 1, "S", "Z") ? i7 + 2 : i10;
            }
        }
        doubleMetaphoneResult.append('S', 'X');
        int i11 = i7 + 1;
        return contains(str, i11, 1, "Z") ? i7 + 2 : i11;
    }

    private int handleSC(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7) {
        int i10 = i7 + 2;
        if (charAt(str, i10) == 'H') {
            int i11 = i7 + 3;
            if (contains(str, i11, 2, "OO", "ER", "EN", "UY", "ED", "EM")) {
                if (contains(str, i11, 2, "ER", "EN")) {
                    doubleMetaphoneResult.append("X", "SK");
                } else {
                    doubleMetaphoneResult.append("SK");
                }
            } else if (i7 != 0 || isVowel(charAt(str, 3)) || charAt(str, 3) == 'W') {
                doubleMetaphoneResult.append('X');
            } else {
                doubleMetaphoneResult.append('X', 'S');
            }
        } else if (contains(str, i10, 1, "I", "E", "Y")) {
            doubleMetaphoneResult.append('S');
        } else {
            doubleMetaphoneResult.append("SK");
        }
        return i7 + 3;
    }

    private int handleT(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7) {
        if (contains(str, i7, 4, "TION") || contains(str, i7, 3, "TIA", "TCH")) {
            doubleMetaphoneResult.append('X');
            return i7 + 3;
        }
        if (!contains(str, i7, 2, "TH") && !contains(str, i7, 3, "TTH")) {
            doubleMetaphoneResult.append('T');
            int i10 = i7 + 1;
            return contains(str, i10, 1, "T", "D") ? i7 + 2 : i10;
        }
        int i11 = i7 + 2;
        if (contains(str, i11, 2, "OM", "AM") || contains(str, 0, 4, "VAN ", "VON ") || contains(str, 0, 3, "SCH")) {
            doubleMetaphoneResult.append('T');
        } else {
            doubleMetaphoneResult.append('0', 'T');
        }
        return i11;
    }

    private int handleW(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7) {
        if (contains(str, i7, 2, "WR")) {
            doubleMetaphoneResult.append('R');
            return i7 + 2;
        }
        if (i7 == 0) {
            int i10 = i7 + 1;
            if (isVowel(charAt(str, i10)) || contains(str, i7, 2, "WH")) {
                if (isVowel(charAt(str, i10))) {
                    doubleMetaphoneResult.append('A', 'F');
                } else {
                    doubleMetaphoneResult.append('A');
                }
                return i10;
            }
        }
        if ((i7 == str.length() - 1 && isVowel(charAt(str, i7 - 1))) || contains(str, i7 - 1, 5, "EWSKI", "EWSKY", "OWSKI", "OWSKY") || contains(str, 0, 3, "SCH")) {
            doubleMetaphoneResult.appendAlternate('F');
            return i7 + 1;
        }
        if (!contains(str, i7, 4, "WICZ", "WITZ")) {
            return i7 + 1;
        }
        doubleMetaphoneResult.append("TS", "FX");
        return i7 + 4;
    }

    private int handleX(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7) {
        if (i7 == 0) {
            doubleMetaphoneResult.append('S');
            return i7 + 1;
        }
        if (i7 != str.length() - 1 || (!contains(str, i7 - 3, 3, "IAU", "EAU") && !contains(str, i7 - 2, 2, "AU", "OU"))) {
            doubleMetaphoneResult.append("KS");
        }
        int i10 = i7 + 1;
        return contains(str, i10, 1, "C", "X") ? i7 + 2 : i10;
    }

    private int handleZ(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i7, boolean z10) {
        int i10 = i7 + 1;
        if (charAt(str, i10) == 'H') {
            doubleMetaphoneResult.append('J');
            return i7 + 2;
        }
        if (contains(str, i10, 2, "ZO", "ZI", "ZA") || (z10 && i7 > 0 && charAt(str, i7 - 1) != 'T')) {
            doubleMetaphoneResult.append("S", "TS");
        } else {
            doubleMetaphoneResult.append('S');
        }
        return charAt(str, i10) == 'Z' ? i7 + 2 : i10;
    }

    private boolean isSilentStart(String str) {
        for (String str2 : SILENT_START) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    private boolean isSlavoGermanic(String str) {
        return str.indexOf(87) > -1 || str.indexOf(75) > -1 || str.indexOf("CZ") > -1 || str.indexOf("WITZ") > -1;
    }

    private boolean isVowel(char c5) {
        return VOWELS.indexOf(c5) != -1;
    }

    public char charAt(String str, int i7) {
        if (i7 < 0 || i7 >= str.length()) {
            return (char) 0;
        }
        return str.charAt(i7);
    }

    public String doubleMetaphone(String str) {
        return doubleMetaphone(str, false);
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return doubleMetaphone((String) obj);
        }
        throw new EncoderException("DoubleMetaphone encode parameter is not of type String");
    }

    public int getMaxCodeLen() {
        return this.maxCodeLen;
    }

    public boolean isDoubleMetaphoneEqual(String str, String str2) {
        return isDoubleMetaphoneEqual(str, str2, false);
    }

    public void setMaxCodeLen(int i7) {
        this.maxCodeLen = i7;
    }

    public class DoubleMetaphoneResult {
        private final StringBuffer alternate;
        private final int maxLength;
        private final StringBuffer primary;

        public DoubleMetaphoneResult(int i7) {
            this.primary = new StringBuffer(DoubleMetaphone.this.getMaxCodeLen());
            this.alternate = new StringBuffer(DoubleMetaphone.this.getMaxCodeLen());
            this.maxLength = i7;
        }

        public void append(char c5) {
            appendPrimary(c5);
            appendAlternate(c5);
        }

        public void appendAlternate(char c5) {
            if (this.alternate.length() < this.maxLength) {
                this.alternate.append(c5);
            }
        }

        public void appendPrimary(char c5) {
            if (this.primary.length() < this.maxLength) {
                this.primary.append(c5);
            }
        }

        public String getAlternate() {
            return this.alternate.toString();
        }

        public String getPrimary() {
            return this.primary.toString();
        }

        public boolean isComplete() {
            return this.primary.length() >= this.maxLength && this.alternate.length() >= this.maxLength;
        }

        public void append(char c5, char c10) {
            appendPrimary(c5);
            appendAlternate(c10);
        }

        public void appendAlternate(String str) {
            int length = this.maxLength - this.alternate.length();
            if (str.length() <= length) {
                this.alternate.append(str);
            } else {
                this.alternate.append(str.substring(0, length));
            }
        }

        public void appendPrimary(String str) {
            int length = this.maxLength - this.primary.length();
            if (str.length() <= length) {
                this.primary.append(str);
            } else {
                this.primary.append(str.substring(0, length));
            }
        }

        public void append(String str) {
            appendPrimary(str);
            appendAlternate(str);
        }

        public void append(String str, String str2) {
            appendPrimary(str);
            appendAlternate(str2);
        }
    }

    private static boolean contains(String str, int i7, int i10, String str2, String str3) {
        return contains(str, i7, i10, new String[]{str2, str3});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r7v0, types: [org.apache.commons.codec.language.DoubleMetaphone] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.String] */
    public String doubleMetaphone(String str, boolean z10) {
        int i7;
        ?? CleanInput = cleanInput(str);
        if (CleanInput == 0) {
            return null;
        }
        boolean zIsSlavoGermanic = isSlavoGermanic(CleanInput);
        ?? IsSilentStart = isSilentStart(CleanInput);
        DoubleMetaphoneResult doubleMetaphoneResult = new DoubleMetaphoneResult(getMaxCodeLen());
        while (!doubleMetaphoneResult.isComplete() && IsSilentStart <= CleanInput.length() - 1) {
            char cCharAt = CleanInput.charAt(IsSilentStart);
            if (cCharAt == 199) {
                doubleMetaphoneResult.append('S');
            } else if (cCharAt != 209) {
                switch (cCharAt) {
                    case 'A':
                    case 'E':
                    case 'I':
                    case 'O':
                    case 'U':
                    case 'Y':
                        IsSilentStart = handleAEIOUY(doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'B':
                        doubleMetaphoneResult.append('P');
                        i7 = IsSilentStart + 1;
                        IsSilentStart = charAt(CleanInput, i7) != 'B' ? i7 : IsSilentStart + 2;
                        break;
                    case 'C':
                        IsSilentStart = handleC(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'D':
                        IsSilentStart = handleD(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'F':
                        doubleMetaphoneResult.append('F');
                        i7 = IsSilentStart + 1;
                        if (charAt(CleanInput, i7) != 'F') {
                        }
                        break;
                    case 'G':
                        IsSilentStart = handleG(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                    case 'H':
                        IsSilentStart = handleH(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'J':
                        IsSilentStart = handleJ(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                    case 'K':
                        doubleMetaphoneResult.append('K');
                        i7 = IsSilentStart + 1;
                        if (charAt(CleanInput, i7) != 'K') {
                        }
                        break;
                    case 'L':
                        IsSilentStart = handleL(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'M':
                        doubleMetaphoneResult.append('M');
                        if (!conditionM0(CleanInput, IsSilentStart)) {
                        }
                        break;
                    case 'N':
                        doubleMetaphoneResult.append('N');
                        i7 = IsSilentStart + 1;
                        if (charAt(CleanInput, i7) != 'N') {
                        }
                        break;
                    case 'P':
                        IsSilentStart = handleP(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'Q':
                        doubleMetaphoneResult.append('K');
                        i7 = IsSilentStart + 1;
                        if (charAt(CleanInput, i7) != 'Q') {
                        }
                        break;
                    case 'R':
                        IsSilentStart = handleR(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                    case 'S':
                        IsSilentStart = handleS(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                    case 'T':
                        IsSilentStart = handleT(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'V':
                        doubleMetaphoneResult.append('F');
                        i7 = IsSilentStart + 1;
                        if (charAt(CleanInput, i7) != 'V') {
                        }
                        break;
                    case 'W':
                        IsSilentStart = handleW(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'X':
                        IsSilentStart = handleX(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'Z':
                        IsSilentStart = handleZ(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                    default:
                        break;
                }
            } else {
                doubleMetaphoneResult.append('N');
            }
            IsSilentStart++;
        }
        return z10 ? doubleMetaphoneResult.getAlternate() : doubleMetaphoneResult.getPrimary();
    }

    public boolean isDoubleMetaphoneEqual(String str, String str2, boolean z10) {
        return doubleMetaphone(str, z10).equals(doubleMetaphone(str2, z10));
    }

    private static boolean contains(String str, int i7, int i10, String str2, String str3, String str4) {
        return contains(str, i7, i10, new String[]{str2, str3, str4});
    }

    private static boolean contains(String str, int i7, int i10, String str2, String str3, String str4, String str5) {
        return contains(str, i7, i10, new String[]{str2, str3, str4, str5});
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return doubleMetaphone(str);
    }

    private static boolean contains(String str, int i7, int i10, String str2, String str3, String str4, String str5, String str6) {
        return contains(str, i7, i10, new String[]{str2, str3, str4, str5, str6});
    }

    private static boolean contains(String str, int i7, int i10, String str2, String str3, String str4, String str5, String str6, String str7) {
        return contains(str, i7, i10, new String[]{str2, str3, str4, str5, str6, str7});
    }

    public static boolean contains(String str, int i7, int i10, String[] strArr) {
        int i11;
        if (i7 >= 0 && (i11 = i10 + i7) <= str.length()) {
            String strSubstring = str.substring(i7, i11);
            for (String str2 : strArr) {
                if (strSubstring.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
