package com.corrodinggames.rts.gameFramework.utility;

import com.corrodinggames.rts.gameFramework.GameEngine;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/utility/al.class */
public class al {
    /* JADX WARN: Removed duplicated region for block: B:39:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList a(java.lang.String r4, java.lang.String r5, java.lang.String r6, boolean r7) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.gameFramework.utility.al.a(java.lang.String, java.lang.String, java.lang.String, boolean):java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0168 A[PHI: r8
  0x0168: PHI (r8v2 int) = (r8v1 int), (r8v5 int), (r8v5 int), (r8v5 int), (r8v5 int), (r8v5 int), (r8v5 int), (r8v5 int), (r8v5 int) binds: [B:44:0x00d9, B:52:0x00f5, B:54:0x00fc, B:68:0x0138, B:70:0x013f, B:72:0x0146, B:62:0x011e, B:64:0x012c, B:58:0x010f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList a(java.lang.String r4, java.lang.String r5, boolean r6, boolean r7) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.gameFramework.utility.al.a(java.lang.String, java.lang.String, boolean, boolean):java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList a(java.lang.String r6, java.lang.String r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.gameFramework.utility.al.a(java.lang.String, java.lang.String, boolean):java.util.ArrayList");
    }

    public static String[] b(String str, String str2, boolean z) {
        if (!str.contains(str2)) {
            return new String[]{str};
        }
        return (String[]) a(str, str2, z).toArray(new String[0]);
    }

    public static int a(String str, int i) {
        if (str.charAt(i) != '(') {
            GameEngine.getScaledValue("getBracketEnd: Did not start on a bracket");
            return -1;
        }
        if (i + 1 >= str.length()) {
            return -1;
        }
        int i2 = 1;
        for (int i3 = i + 1; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '(') {
                i2++;
            } else if (cCharAt == ')') {
                i2--;
            }
            if (i2 == 0) {
                return i3;
            }
        }
        return -1;
    }

    public static int a(String str) {
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (char c : str.toCharArray()) {
            boolean z4 = z;
            z = false;
            if (!z4) {
                if (c == '\\') {
                    z = true;
                }
                if (!z3 && c == '\'') {
                    z2 = !z2;
                }
                if (!z2 && c == '\"') {
                    z3 = !z3;
                }
            }
            if (!z2 && !z3) {
                if (c == '(') {
                    i++;
                } else if (c == ')') {
                    i--;
                }
            }
        }
        return i;
    }

    public static int b(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '(') {
                i++;
            } else if (cCharAt == ')') {
                i--;
            }
        }
        return i;
    }

    public static String[] a(String str, char c) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        StringBuilder sb = new StringBuilder();
        for (char c2 : str.toCharArray()) {
            boolean z4 = z;
            z = false;
            if (!z4) {
                if (c2 == '\\') {
                    z = true;
                }
                if (!z3 && c2 == '\'') {
                    z2 = !z2;
                }
                if (!z2 && c2 == '\"') {
                    z3 = !z3;
                }
            }
            if (c2 == c && !z2 && !z3 && !z2) {
                arrayList.add(sb.toString());
                sb.setLength(0);
            } else {
                sb.append(c2);
            }
        }
        if (sb.length() != 0) {
            arrayList.add(sb.toString());
            sb.setLength(0);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String[] b(java.lang.String r3, char r4) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = r0
            r1.<init>()
            r5 = r0
            r0 = 0
            r6 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = r0
            r1.<init>()
            r7 = r0
            r0 = r3
            char[] r0 = r0.toCharArray()
            r8 = r0
            r0 = r8
            int r0 = r0.length
            r9 = r0
            r0 = 0
            r10 = r0
        L21:
            r0 = r10
            r1 = r9
            if (r0 >= r1) goto L6c
            r0 = r8
            r1 = r10
            char r0 = r0[r1]
            r11 = r0
            r0 = r6
            r12 = r0
            r0 = 0
            r6 = r0
            r0 = r12
            if (r0 != 0) goto L5e
            r0 = r11
            r1 = 92
            if (r0 != r1) goto L45
            r0 = 1
            r6 = r0
            goto L66
        L45:
            r0 = r11
            r1 = r4
            if (r0 != r1) goto L5e
            r0 = r5
            r1 = r7
            java.lang.String r1 = r1.toString()
            boolean r0 = r0.add(r1)
            r0 = r7
            r1 = 0
            r0.setLength(r1)
            goto L66
        L5e:
            r0 = r7
            r1 = r11
            java.lang.StringBuilder r0 = r0.append(r1)
        L66:
            int r10 = r10 + 1
            goto L21
        L6c:
            r0 = r7
            int r0 = r0.length()
            if (r0 == 0) goto L84
            r0 = r5
            r1 = r7
            java.lang.String r1 = r1.toString()
            boolean r0 = r0.add(r1)
            r0 = r7
            r1 = 0
            r0.setLength(r1)
        L84:
            r0 = r5
            int r0 = r0.size()
            if (r0 != 0) goto L92
            r0 = r5
            java.lang.String r1 = ""
            boolean r0 = r0.add(r1)
        L92:
            r0 = r5
            r1 = 0
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            java.lang.String[] r0 = (java.lang.String[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.gameFramework.utility.al.b(java.lang.String, char):java.lang.String[]");
    }

    public static String a(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z = true;
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            String strReplace = strArr[i];
            if (z) {
                z = false;
            } else {
                stringBuffer.append(",");
            }
            if (strReplace.contains("\\")) {
                strReplace = strReplace.replace("\\", "\\\\");
            }
            if (strReplace.contains(",")) {
                strReplace = strReplace.replace(",", "\\,");
            }
            stringBuffer.append(strReplace);
        }
        return stringBuffer.toString();
    }

    public static int a(String str, String str2) {
        return a(str, str2, 0);
    }

    public static int a(String str, String str2, int i) {
        int i2 = 0;
        char cCharAt = str2.charAt(0);
        int length = str2.length();
        for (int i3 = i; i3 < str.length(); i3++) {
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 == '(') {
                i2++;
            } else if (cCharAt2 == ')') {
                i2--;
            }
            if (i2 == 0 && cCharAt == cCharAt2 && (length == 1 || str.indexOf(str2, i3) == i3)) {
                return i3;
            }
        }
        return -1;
    }

    public static int b(String str, String str2, int i) {
        int i2 = 0;
        char[] cArr = new char[5];
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        char cCharAt = str2.charAt(0);
        int length = str2.length();
        for (int i3 = i; i3 < str.length(); i3++) {
            char cCharAt2 = str.charAt(i3);
            boolean z4 = z;
            if (!z4) {
                z = cCharAt2 == '\\';
                if (!z3 && cCharAt2 == '\'') {
                    z2 = !z2;
                }
                if (!z2 && cCharAt2 == '\"') {
                    z3 = !z3;
                }
            }
            if (!(z2 || z3)) {
                int i4 = i2;
                char c = 0;
                char c2 = 0;
                if (cCharAt2 == '(') {
                    c = '(';
                } else if (cCharAt2 == ')') {
                    c2 = '(';
                } else if (cCharAt2 == '[') {
                    c = '[';
                } else if (cCharAt2 == ']') {
                    c2 = '[';
                }
                if (c != 0) {
                    i2++;
                    if (i2 >= cArr.length) {
                        int length2 = cArr.length;
                        char[] cArr2 = new char[length2 + 5];
                        System.arraycopy(cArr, 0, cArr2, 0, length2);
                        cArr = cArr2;
                    }
                    cArr[i2] = c;
                } else if (c2 != 0) {
                    if (cArr[i2] == c2) {
                        i2--;
                    } else {
                        GameEngine.logInfo("Bad bracket order: '" + str + "' at index:" + i3 + " got " + c2 + " type expected: " + cArr[i2]);
                    }
                }
                if ((i4 == 0 || i2 == 0) && cCharAt == cCharAt2 && (length == 1 || str.indexOf(str2, i3) == i3)) {
                    return i3;
                }
            }
        }
        return -1;
    }

    public static boolean b(String str, int i) {
        if (i < 0 || i >= str.length()) {
            return false;
        }
        char cCharAt = str.charAt(i);
        return Character.isLetter(cCharAt) || Character.isDigit(cCharAt);
    }

    public static int a(String str, String str2, String str3) {
        int iIndexOf = str.indexOf(str2);
        int iIndexOf2 = str.indexOf(str3);
        if (iIndexOf == -1) {
            return iIndexOf2;
        }
        if (iIndexOf2 != -1 && iIndexOf >= iIndexOf2) {
            return iIndexOf2;
        }
        return iIndexOf;
    }

    public static int a(String str, int i, String[] strArr) {
        int i2 = -1;
        for (String str2 : strArr) {
            int iA = a(str, str2, i);
            if (iA != -1 && (i2 > iA || i2 == -1)) {
                i2 = iA;
            }
        }
        return i2;
    }

    public static String c(String str) {
        boolean z = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '-') {
                z = !z;
            } else if (cCharAt != '+' && cCharAt != ' ') {
                if (z) {
                    return "-" + str.substring(i);
                }
                if (i == 0) {
                    return str;
                }
                return str.substring(i);
            }
        }
        return str;
    }

    public static String[] b(String str, String str2) {
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf == -1) {
            return null;
        }
        return new String[]{str.substring(0, iIndexOf), str.substring(iIndexOf + str2.length())};
    }

    public static String[] c(String str, String str2) {
        int iB = b(str, str2, 0);
        if (iB == -1) {
            return null;
        }
        return new String[]{str.substring(0, iB), str.substring(iB + str2.length())};
    }

    public static final String d(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() < 1) {
            return str.toUpperCase();
        }
        return str.substring(0, 1).toUpperCase(Locale.ROOT) + str.substring(1).toLowerCase(Locale.ROOT);
    }

    public static String[] e(String str) {
        return b(str, ',');
    }
}
