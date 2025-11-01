package com.corrodinggames.rts.a.a;

import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.PerformanceProfiler;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.e.CustomPathFileLoader;
import com.corrodinggames.rts.gameFramework.e.MergedFileLoader;
import com.corrodinggames.rts.gameFramework.i.ModManager;
import com.corrodinggames.rts.gameFramework.utility.AssetInputStream;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import com.corrodinggames.rts.gameFramework.utility.ag;
import com.corrodinggames.rts.gameFramework.utility.al;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.regex.Pattern;

/* renamed from: com.corrodinggames.rts.a.a.e */
/* loaded from: game-lib.jar:com/corrodinggames/rts/a/a/e.class */
public class UtilityTests extends Test {

    /* renamed from: a */
    int dummyValue = 1;

    /* renamed from: a */
    public void runAllTests() {
        GameEngine.logInfo("separator regex test");
        "first".split(Pattern.quote(File.separator));
        Assert.assertEquals("first\\second".split(Pattern.quote("\\"))[0], "first");
        Assert.assertEquals("first/second".split(Pattern.quote("/"))[0], "first");
        GameEngine.logInfo("Test for dis sq ranges");
        Assert.assertTrue(50 < 850000 * 850000);
        Assert.assertTrue(50.0f < ((float) (850000 * 850000)));
        Assert.assertTrue(50 < 8500000 * 8500000);
        Assert.assertTrue(50.0f < ((float) (8500000 * 8500000)));
        Random random = new Random();
        float[] fArr = new float[10000];
        for (int i = 1; i < 5; i++) {
            int iSqrt = 0;
            for (int i2 = 0; i2 < fArr.length; i2++) {
                fArr[i2] = random.nextFloat() * 50.0f;
            }
            long jA = PerformanceProfiler.a();
            for (int i3 = 0; i3 < 1000; i3++) {
                for (float f : fArr) {
                    iSqrt += Utility.sqrt((int) f);
                }
            }
            GameEngine.logInfo("sum:" + iSqrt);
            GameEngine.logInfo("fastSquareRootInt took:" + PerformanceProfiler.a(PerformanceProfiler.a(jA)));
            for (int i4 = 0; i4 < fArr.length; i4++) {
                fArr[i4] = random.nextFloat() * 50.0f;
            }
            long jA2 = PerformanceProfiler.a();
            int iSortRect = 0;
            for (int i5 = 0; i5 < 1000; i5++) {
                for (float f2 : fArr) {
                    iSortRect = (int) (iSortRect + Utility.sortRect((int) f2));
                }
            }
            GameEngine.logInfo("sum:" + iSortRect);
            GameEngine.logInfo("squareRoot took:" + PerformanceProfiler.a(PerformanceProfiler.a(jA2)));
        }
        GameEngine.logInfo("CommonUtils.fastSplit");
        String[] strArrSplitByChar = Utility.splitByChar("testA|testB", '|');
        Assert.assertEquals(strArrSplitByChar.length, 2);
        Assert.assertEquals(strArrSplitByChar[0], "testA");
        Assert.assertEquals(strArrSplitByChar[1], "testB");
        String[] strArrSplitByChar2 = Utility.splitByChar("test|", '|');
        Assert.assertEquals(strArrSplitByChar2.length, "test|".split("\\|").length);
        Assert.assertEquals(strArrSplitByChar2[0], "test");
        String[] strArrSplitByChar3 = Utility.splitByChar("|test", '|');
        Assert.assertEquals(strArrSplitByChar3.length, 2);
        Assert.assertEquals(strArrSplitByChar3[0], VariableScope.nullOrMissingString);
        Assert.assertEquals(strArrSplitByChar3[1], "test");
        Assert.assertEquals(Utility.splitByChar("|", '|').length, 0);
        GameEngine.logInfo("VariableReplacement");
        com.corrodinggames.rts.game.units.custom.f.b bVar = new com.corrodinggames.rts.game.units.custom.f.b();
        bVar.b.a("a", "5");
        bVar.b.a("b", "10");
        bVar.b.a("abc_foo", "7");
        CustomUnitConfig customUnitConfig = CustomUnitConfig.instance;
        try {
            IniFile iniFile = new IniFile("assets/" + customUnitConfig.configPath);
            try {
                Assert.assertEquals(bVar.a(customUnitConfig, iniFile, "core", "123"), "123");
                Assert.assertEquals(bVar.a(customUnitConfig, iniFile, "core", "1+1"), "2");
                Assert.assertEquals(bVar.a(customUnitConfig, iniFile, "core", "(1+1)*2"), "4");
                Assert.assertEquals(bVar.a(customUnitConfig, iniFile, "core", "a+b"), "15");
                Assert.assertEquals(bVar.a(customUnitConfig, iniFile, "core", "a+a+abc_foo"), "17");
                Assert.assertEquals(bVar.a(customUnitConfig, iniFile, "core", "(2+2)*(2+2)"), "16");
                Assert.assertEquals(bVar.a(customUnitConfig, iniFile, "core", "10/5"), "2");
                Assert.assertEquals(bVar.a(customUnitConfig, iniFile, "core", "10-5"), "5");
                Assert.assertEqualsFloat(bVar.a(customUnitConfig, iniFile, "core", "cos(60)"), "0.5");
                Assert.assertEqualsFloat(bVar.a(customUnitConfig, iniFile, "core", "sin(b+20+(2-2)+(5*0))"), "0.5");
                GameEngine.logInfo("PassthroughZipReader");
                Assert.assertEquals(ag.l("/first/second/zip.rwmod/test1/test2"), "test1/test2");
                Assert.assertEquals(ag.l("\\first\\second\\zip.rwmod\\test1\\test2"), "test1/test2");
                assertKeyValueEquals("A", "B");
                assertKeyValueEquals("AA=11", "BB=22");
                assertKeyValueEquals("AA='11'", "BB='22'");
                assertKeyValueEquals("AA=(11)", "BB=22");
                assertKeyValueEquals("(AA)=(11)", "BB=22");
                assertKeyValueEquals("(AA)=('11')", "BB=22");
                assertKeyValueEquals("(AA)=('11')", "BB=((22))");
                assertKeyValueEquals("(A,A)=('1,1')", "BB=((2,2))");
                assertKeyValueEquals("(A,A)=('1,,1')", "BB=((2,2))");
                GameEngine.logInfo("splitWithEscaping");
                assertStringArrayEquals(al.b("hello world", ' '), "hello", "world");
                assertStringArrayEquals(al.b("hello world", 'X'), "hello world");
                assertStringArrayEquals(al.b("hello,world", ','), "hello", "world");
                assertStringArrayEquals(al.b("he\\,llo,world", ','), "he,llo", "world");
                assertStringArrayEquals(VariableScope.nullOrMissingString.split(" "), VariableScope.nullOrMissingString);
                assertStringArrayEquals(al.b(VariableScope.nullOrMissingString, ' '), VariableScope.nullOrMissingString);
                assertStringArrayEquals(al.b("hello\\\\,World", ','), "hello\\", "World");
                assertStringArrayEquals(al.b("Hello\\A,world", ','), "HelloA", "world");
                assertStringArrayEquals(al.b("h\\ello\\,world", ','), "hello,world");
                assertStringArrayEquals(al.b("h\\ello\\,w,orld", ','), "hello,w", "orld");
                assertStringArrayEquals(al.b("h\\ello\\,w,orld", ','), "hello,w", "orld");
                Assert.assertEquals(al.a(new String[]{"Hello"}), "Hello");
                Assert.assertEquals(al.a(new String[]{"Hello", "World"}), "Hello,World");
                Assert.assertEquals(al.a(new String[]{"Hel,lo", "World"}), "Hel\\,lo,World");
                Assert.assertEquals(al.a(new String[]{"Hel,lo,", "Wor,ld"}), "Hel\\,lo\\,,Wor\\,ld");
                Assert.assertEquals(al.a(new String[]{"Hel\\,lo,", "Wor,ld"}), "Hel\\\\\\,lo\\,,Wor\\,ld");
                Assert.assertEquals(al.a(new String[]{"H\\el\\,lo,", "Wor,ld"}), "H\\\\el\\\\\\,lo\\,,Wor\\,ld");
                GameEngine.logInfo("FileLoaderBackend");
                CustomPathFileLoader customPathFileLoader = new CustomPathFileLoader("/tmp/rustedWarfareTests/", "test1");
                customPathFileLoader.TAG = "fileLoader1: ";
                customPathFileLoader.debug = true;
                CustomPathFileLoader customPathFileLoader2 = new CustomPathFileLoader("/tmp/rustedWarfareTestsSec2/", "test2");
                customPathFileLoader2.TAG = "fileLoader2: ";
                customPathFileLoader2.debug = true;
                MergedFileLoader mergedFileLoader = new MergedFileLoader(customPathFileLoader, "primary-PATH/", customPathFileLoader2, "[ALT-PATH]/");
                mergedFileLoader.TAG = "mergedFileLoader: ";
                mergedFileLoader.debug = true;
                Assert.assertEqualsDebug(customPathFileLoader.convertAbstractPath("/SD/rustedWarfare/"), "/tmp/rustedWarfareTests/");
                Assert.assertEqualsDebug(customPathFileLoader.convertAbstractPath("/SD/rustedWarfare/maps/coolMap.tmx"), "/tmp/rustedWarfareTests/mods/maps/coolMap.tmx");
                Assert.assertEqualsDebug(customPathFileLoader.convertAbstractPath("/SD/rustedWarfare/maps/coolMap.tmx"), "/tmp/rustedWarfareTests/mods/maps/coolMap.tmx");
                Assert.assertEqualsDebug(customPathFileLoader.convertAbstractPath("units/test.ini"), "assets/units/test.ini");
                GameEngine.logInfo("FileLoaderBackend - merged");
                Assert.assertEqualsDebug(mergedFileLoader.convertAbstractPath("/SD/rustedWarfare/"), "/tmp/rustedWarfareTests/");
                Assert.assertEqualsDebug(mergedFileLoader.convertAbstractPath("/SD/rustedWarfare/maps/coolMap.tmx"), "/tmp/rustedWarfareTests/mods/maps/coolMap.tmx");
                GameEngine.logInfo("FileLoaderBackend - android fake");
                boolean z = GameEngine.isPausedStatic2;
                GameEngine.isPausedStatic2 = false;
                try {
                    Assert.assertEqualsDebug(customPathFileLoader.convertAbstractPath("/SD/rustedWarfare/"), "/tmp/rustedWarfareTests/");
                    Assert.assertEqualsDebug(customPathFileLoader.convertAbstractPath("/SD/rustedWarfare/maps/coolMap.tmx"), "/tmp/rustedWarfareTests/maps/coolMap.tmx");
                    Assert.assertEqualsDebug(customPathFileLoader.convertAbstractPath("/SD/rustedWarfare/maps/coolMap.tmx"), "/tmp/rustedWarfareTests/maps/coolMap.tmx");
                    Assert.assertEqualsDebug(customPathFileLoader.convertAbstractPath("units/test.ini"), "units/test.ini");
                    GameEngine.isPausedStatic2 = z;
                    if (1 != 0) {
                        GameEngine.logInfo("FileLoaderBackend - real file tests");
                        File file = new File(customPathFileLoader.convertAbstractPath("/SD/rustedWarfare/testDir"));
                        file.mkdirs();
                        new File(customPathFileLoader2.convertAbstractPath("/SD/rustedWarfare/testDir")).mkdirs();
                        try {
                            try {
                                File file2 = new File(customPathFileLoader.convertAbstractPath("/SD/rustedWarfare/testDir/map1.tmx"));
                                file2.createNewFile();
                                FileWriter fileWriter = new FileWriter(file2);
                                fileWriter.write("map1");
                                fileWriter.close();
                                new File(customPathFileLoader.convertAbstractPath("/SD/rustedWarfare/testDir/map2.tmx")).createNewFile();
                                File file3 = new File(customPathFileLoader2.convertAbstractPath("/SD/rustedWarfare/testDir/map3.tmx"));
                                file3.createNewFile();
                                FileWriter fileWriter2 = new FileWriter(file3);
                                fileWriter2.write("map3");
                                fileWriter2.close();
                                String[] strArrB = customPathFileLoader.listDir("/SD/rustedWarfare/testDir", false);
                                Assert.assertEquals(strArrB.length, 2);
                                Assert.assertEqualsDebug(strArrB[0], "map1.tmx");
                                Assert.assertEqualsDebug(strArrB[1], "map2.tmx");
                                String[] strArrListDir = mergedFileLoader.listDir("/SD/rustedWarfare/testDir", false);
                                Assert.assertEquals(strArrListDir.length, 3);
                                Assert.assertEqualsDebug(strArrListDir[0], "primary-PATH/map1.tmx");
                                Assert.assertEqualsDebug(strArrListDir[1], "primary-PATH/map2.tmx");
                                Assert.assertEqualsDebug(strArrListDir[2], "[ALT-PATH]/map3.tmx");
                                String str = strArrListDir[2];
                                AssetInputStream assetInputStreamOpenAssetSteam = mergedFileLoader.openAssetSteam("/SD/rustedWarfare/testDir/" + str);
                                if (assetInputStreamOpenAssetSteam == null) {
                                    throw new RuntimeException("Null for: /SD/rustedWarfare/testDir/" + str);
                                }
                                Assert.assertEqualsDebug(Utility.endsWith(assetInputStreamOpenAssetSteam), "map3");
                                GameEngine.logInfo("FileLoaderBackend - clean up");
                                for (String str2 : file.list()) {
                                    new File(file.getPath(), str2).delete();
                                }
                                file.delete();
                                GameEngine.logInfo("isSameOrHigherVersion..");
                                assertVersionComparison("v1.13", "v1.14", true);
                                assertVersionComparison("v1.13", "v2.14", true);
                                assertVersionComparison("v1.13", "v2.11", true);
                                assertVersionComparison("v1.13", "v1.13p5", false);
                                assertVersionComparison("v1.13", "v1.13.2", true);
                                assertVersionComparison("v1.13.2", "v1.13", false);
                                assertVersionComparison("v1.13", "v1.13b", true);
                                assertVersionComparison("v1.13", "v1.13.2p6", true);
                                assertVersionComparison("v1.13", "v1.14.2p6", true);
                                assertVersionComparison("v1.13p9", "v1.14.2p6", true);
                                assertVersionComparison("v1.13p9", "v1.14p6", true);
                                assertVersionComparison("v1.14p3", "v1.14p6", true);
                                assertVersionComparison("v1.14p3", "v1.14p6b", true);
                                assertVersionComparison("v1.14p8", "v1.14p3", false);
                                assertVersionComparison("v1", "v2", true);
                                assertVersionComparison("v1.5", "v2", true);
                                assertVersionComparison("v2", "v1.15", false);
                                assertVersionComparison("v2.0.5", "v1.15", false);
                                assertVersionComparison("v1.15", "v2.0.5", true);
                                assertVersionComparison("v1.15.6", "v2.0.5", true);
                                assertVersionComparison("v1.15.6", "v1.16.5", true);
                                assertVersionComparison("v1.13", "v1.13.2p5", true);
                                assertVersionComparison("v1.14", "v1.14p3", false);
                                assertVersionComparison("v1.14b", "v1.14p3", false);
                                assertVersionComparison("v1.14.2", "v1.14p3", false);
                                assertVersionComparison("v1.14.2b", "v1.14p3", false);
                                try {
                                    ModManager.checkMinVersion("v1.11p1");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("10000", com.corrodinggames.rts.game.units.custom.e.b.none), "10000");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a(VariableScope.nullOrMissingString, com.corrodinggames.rts.game.units.custom.e.b.space), VariableScope.nullOrMissingString);
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("1", com.corrodinggames.rts.game.units.custom.e.b.comma), "1");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("10", com.corrodinggames.rts.game.units.custom.e.b.comma), "10");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("100", com.corrodinggames.rts.game.units.custom.e.b.comma), "100");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("1000", com.corrodinggames.rts.game.units.custom.e.b.comma), "1,000");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a(".", com.corrodinggames.rts.game.units.custom.e.b.comma), ".");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a(".2", com.corrodinggames.rts.game.units.custom.e.b.comma), ".2");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a(".22", com.corrodinggames.rts.game.units.custom.e.b.comma), ".22");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a(".223", com.corrodinggames.rts.game.units.custom.e.b.comma), ".223");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a(".2234", com.corrodinggames.rts.game.units.custom.e.b.comma), ".2234");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("100.2234", com.corrodinggames.rts.game.units.custom.e.b.comma), "100.2234");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("1000.2234", com.corrodinggames.rts.game.units.custom.e.b.comma), "1,000.2234");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("10000", com.corrodinggames.rts.game.units.custom.e.b.comma), "10,000");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("9800000", com.corrodinggames.rts.game.units.custom.e.b.comma), "9,800,000");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("9800000.67", com.corrodinggames.rts.game.units.custom.e.b.comma), "9,800,000.67");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("98000000.67", com.corrodinggames.rts.game.units.custom.e.b.comma), "98,000,000.67");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("980000000.67", com.corrodinggames.rts.game.units.custom.e.b.comma), "980,000,000.67");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("9800000001.67", com.corrodinggames.rts.game.units.custom.e.b.comma), "9,800,000,001.67");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("9800000001.6", com.corrodinggames.rts.game.units.custom.e.b.comma), "9,800,000,001.6");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("9800000001.", com.corrodinggames.rts.game.units.custom.e.b.comma), "9,800,000,001.");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a("9800000001", com.corrodinggames.rts.game.units.custom.e.b.comma), "9,800,000,001");
                                    Assert.assertEquals(com.corrodinggames.rts.game.units.custom.e.a.a(9800000L, com.corrodinggames.rts.game.units.custom.e.b.comma), "9,800,000");
                                } catch (bo e) {
                                    throw new RuntimeException(e);
                                }
                            } catch (IOException e2) {
                                throw new RuntimeException(e2);
                            }
                        } catch (Throwable th) {
                            GameEngine.logInfo("FileLoaderBackend - clean up");
                            for (String str3 : file.list()) {
                                new File(file.getPath(), str3).delete();
                            }
                            file.delete();
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    GameEngine.isPausedStatic2 = z;
                    throw th2;
                }
            } catch (bo e3) {
                throw new RuntimeException(e3);
            }
        } catch (IOException e4) {
            throw new RuntimeException(e4);
        }
    }

    /* renamed from: a */
    public void assertKeyValueEquals(String str, String str2) {
        ArrayList arrayListA = al.a(str + "," + str2, ",", false, false);
        Assert.assertEquals((String) arrayListA.get(0), str);
        Assert.assertEquals((String) arrayListA.get(1), str2);
    }

    /* renamed from: a */
    public void assertStringArrayEquals(String[] strArr, String str) {
        Assert.assertEquals(strArr.length, 1);
        Assert.assertEquals(strArr[0], str);
    }

    /* renamed from: a */
    public void assertStringArrayEquals(String[] strArr, String str, String str2) {
        Assert.assertEquals(strArr.length, 2);
        Assert.assertEquals(strArr[0], str);
        Assert.assertEquals(strArr[1], str2);
    }

    /* renamed from: a */
    public void assertVersionComparison(String str, String str2, boolean z) {
        boolean z2;
        try {
            ModManager.checkVersion(str, str2);
            z2 = true;
        } catch (bo e) {
            if (z) {
                GameEngine.getScaledValue(e.getMessage());
            }
            z2 = false;
        }
        if (z2 != z) {
            throw new RuntimeException("isSameOrHigherVersion(" + str + "," + str2 + "): Asset failed got: " + z2);
        }
    }
}
