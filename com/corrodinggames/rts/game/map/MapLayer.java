package com.corrodinggames.rts.game.map;

import android.graphics.Color;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.m.GraphicsEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.m.ag;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Properties;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/* renamed from: com.corrodinggames.rts.game.b.e */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/b/e.class */
public class MapLayer {

    /* renamed from: x */
    private static byte[] base64DecodeTable = new byte[SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_CONTENTS_MENU];

    /* renamed from: a */
    static ag paintFillBlack;

    /* renamed from: b */
    static ag[] alphaFillPaints;

    /* renamed from: c */
    static ag dynamicAlphaFillPaint;

    /* renamed from: d */
    static ag groundTexturePaint;

    /* renamed from: e */
    static ag groundScaledTexturePaint;

    /* renamed from: f */
    static ag objectsTexturePaint;

    /* renamed from: g */
    static ag objectsScaledTexturePaint;

    /* renamed from: h */
    static ag[] lightingPaints;

    /* renamed from: i */
    public TileMap tileMap;

    /* renamed from: j */
    public int layerIndex;

    /* renamed from: k */
    public String name;

    /* renamed from: l */
    public String lowerName;

    /* renamed from: m */
    public boolean isItemsLayer;

    /* renamed from: n */
    public int widthTiles;

    /* renamed from: o */
    public int heightTiles;

    /* renamed from: p */
    public Properties properties;

    /* renamed from: q */
    public short[] tileIds;

    /* renamed from: r */
    public boolean isGroundLayer;

    /* renamed from: s */
    public boolean isTerrainLayer;

    /* renamed from: t */
    final Rect tempRect = new Rect();

    /* renamed from: u */
    final Rect tempRect2 = new Rect();

    /* renamed from: v */
    final RectF tempRectF = new RectF();

    /* renamed from: w */
    public boolean hasAlpha;

    static {
        for (int i = 0; i < 256; i++) {
            base64DecodeTable[i] = -1;
        }
        for (int i2 = 65; i2 <= 90; i2++) {
            base64DecodeTable[i2] = (byte) (i2 - 65);
        }
        for (int i3 = 97; i3 <= 122; i3++) {
            base64DecodeTable[i3] = (byte) ((26 + i3) - 97);
        }
        for (int i4 = 48; i4 <= 57; i4++) {
            base64DecodeTable[i4] = (byte) ((52 + i4) - 48);
        }
        base64DecodeTable[43] = 62;
        base64DecodeTable[47] = 63;
        paintFillBlack = new ag();
        paintFillBlack.b(-16777216);
        paintFillBlack.a(Paint.Style.FILL);
        alphaFillPaints = new ag[11];
        for (int i5 = 0; i5 <= 10; i5++) {
            alphaFillPaints[i5] = new ag();
            alphaFillPaints[i5].b(-16777216);
            alphaFillPaints[i5].a(Paint.Style.FILL);
            alphaFillPaints[i5].c(i5 * 25);
        }
        dynamicAlphaFillPaint = new ag();
        dynamicAlphaFillPaint.b(-16777216);
        dynamicAlphaFillPaint.a(Paint.Style.FILL);
        groundTexturePaint = new ag();
        groundTexturePaint.a(false);
        groundTexturePaint.d(false);
        groundTexturePaint.b(false);
        groundScaledTexturePaint = new ag();
        groundScaledTexturePaint.a(true);
        objectsTexturePaint = new ag();
        objectsTexturePaint.a(false);
        objectsTexturePaint.d(false);
        objectsTexturePaint.b(false);
        objectsScaledTexturePaint = new ag();
        objectsScaledTexturePaint.a(true);
        lightingPaints = new ag[11];
        for (int i6 = 0; i6 <= 10; i6++) {
            ag agVar = new ag();
            agVar.a(new LightingColorFilter(Color.a(255 - (i6 * 25), 255 - (i6 * 25), 255 - (i6 * 25)), 0));
            lightingPaints[i6] = agVar;
        }
    }

    /* renamed from: a */
    public final MapTile getTileAt(int i, int i2) {
        if (this.tileIds == null) {
            this.tileIds = new short[this.widthTiles * this.heightTiles];
        }
        return this.tileMap.getUniqueTile(this.tileIds[(i * this.heightTiles) + i2]);
    }

    /* renamed from: a */
    public short[] getTileIds() {
        if (this.tileIds == null) {
            this.tileIds = new short[this.widthTiles * this.heightTiles];
        }
        return this.tileIds;
    }

    /* renamed from: a */
    public void setTileAt(int i, int i2, MapTile mapTile, boolean z) {
        if (this.tileIds == null) {
            this.tileIds = new short[this.widthTiles * this.heightTiles];
        }
        if (mapTile == null) {
            this.tileIds[(i * this.heightTiles) + i2] = 0;
            return;
        }
        if (z) {
            mapTile = this.tileMap.getTileVariant(mapTile, i, i2);
        }
        if (mapTile.isResourcePool) {
            boolean z2 = false;
            Iterator it = this.tileMap.unitObjects.iterator();
            while (it.hasNext()) {
                Point point = (Point) it.next();
                if (point.worldX == i && point.worldY == i2) {
                    GameEngine.logInfo("resPools point:" + i + ", " + i2 + " already exists");
                    z2 = true;
                }
            }
            if (!z2) {
                this.tileMap.unitObjects.add(new Point(i, i2));
            }
        }
        if (mapTile.uniqueTileId == -1) {
            mapTile.uniqueTileId = this.tileMap.registerUniqueTile(mapTile);
        }
        this.tileIds[(i * this.heightTiles) + i2] = mapTile.uniqueTileId;
    }

    /* renamed from: a */
    public void renderLayerRegion(GraphicsEngine graphicsEngine, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z, boolean z2, boolean z3) {
        ag agVar;
        TileAtlasCache tileAtlasCache;
        ag agVar2;
        GameEngine gameEngine = GameEngine.getInstance();
        TileMap tileMap = this.tileMap;
        int i = (int) (f3 * tileMap.tileScaleX);
        if (i < 0) {
            i = 0;
        }
        int i2 = (int) (f4 * tileMap.tileScaleY);
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = (int) ((f3 + f5) * tileMap.tileScaleX);
        if (i3 > this.widthTiles - 1) {
            i3 = this.widthTiles - 1;
        }
        int i4 = (int) ((f4 + f6) * tileMap.tileScaleY);
        if (i4 > this.heightTiles - 1) {
            i4 = this.heightTiles - 1;
        }
        byte[][] bArr = gameEngine.playerTeam.fogOfWarData;
        float f9 = f * f7;
        float f10 = f2 * f8;
        float f11 = tileMap.tileWorldSizeX * f7;
        float f12 = tileMap.tileWorldSizeY * f8;
        byte b = 15;
        if (!z2) {
            b = 10;
        }
        boolean z4 = tileMap.fogRenderActive;
        if (z4) {
            b = 15;
        }
        if (z && bArr == null) {
            z = false;
        }
        ag agVar3 = alphaFillPaints[5];
        ag agVar4 = paintFillBlack;
        ag agVar5 = dynamicAlphaFillPaint;
        agVar5.c(255);
        if (z4) {
            agVar4 = alphaFillPaints[7];
            agVar5.c((int) ((1.0f - ((1.0f - (agVar3.f() / 255.0f)) * (1.0f - (agVar4.f() / 255.0f)))) * 255.0f));
        }
        boolean z5 = false;
        if (GameEngine.isPCVersion() && f7 < 1.0f && f8 < 1.0f) {
            z5 = true;
        }
        if (z3) {
        }
        if (!this.isGroundLayer) {
            agVar = objectsTexturePaint;
            if (z5) {
                agVar = objectsScaledTexturePaint;
            }
        } else {
            agVar = groundTexturePaint;
            if (z5) {
                agVar = groundScaledTexturePaint;
            }
        }
        ag agVar6 = agVar;
        float f13 = 0.0f;
        boolean z6 = false;
        if (!GameEngine.isPCVersion()) {
            z6 = true;
        } else if (z3) {
            if (f7 < 1.0f || f8 >= 1.0f) {
            }
        } else if (f7 < 1.0f || f8 < 1.0f) {
            f13 = 0.5f * f7;
        }
        if (f7 < 0.5f) {
            tileAtlasCache = TileMap.fogTileAtlasCacheHalfScale;
        } else {
            tileAtlasCache = TileMap.fogTileAtlasCacheFullScale;
        }
        short[] tileIds = getTileIds();
        MapTile[] mapTileArr = tileMap.uniqueTiles;
        RectF rectF = this.tempRectF;
        Rect rect = this.tempRect2;
        int i5 = this.heightTiles;
        boolean z7 = this.isGroundLayer;
        Rect rect2 = this.tempRect;
        tileMap.ensureFogCacheAllocated();
        byte[][] bArr2 = tileMap.fogOfWarCurrent;
        byte[][] bArr3 = tileMap.fogOfWarNext;
        Texture texture = TileMap.fogSmoothAtlasTexture;
        for (int i6 = i; i6 < i3 + 1; i6++) {
            int i7 = i2;
            while (i7 < i4 + 1) {
                MapTile mapTile = mapTileArr[tileIds[(i6 * i5) + i7]];
                if (mapTile != null) {
                    byte b2 = 0;
                    if (z) {
                        b2 = bArr[i6][i7];
                    }
                    if (b2 != b) {
                        float f14 = (i6 * f11) + 0.0f;
                        float f15 = (i7 * f12) + 0.0f;
                        float f16 = ((i6 + 1) * f11) + f13;
                        float f17 = ((i7 + 1) * f12) + f13;
                        rectF.a(f14 - f9, f15 - f10, f16 - f9, f17 - f10);
                        if (z5 && !z3) {
                            rectF.b = (int) rectF.b;
                            rectF.a = (int) rectF.a;
                        }
                        if (!z3) {
                            Tileset tileset = mapTile.tileset;
                            if (!z6) {
                                if (mapTile.atlasSlotIndex >= 0) {
                                    graphicsEngine.a(tileAtlasCache.getAtlasTextureForIndex(mapTile.atlasSlotIndex), tileAtlasCache.getRectForIndex(mapTile.atlasSlotIndex), rectF, agVar6);
                                } else {
                                    mapTile.renderTile(graphicsEngine, rectF, f7, agVar6);
                                }
                            } else {
                                rect.a((int) (f14 - f9), (int) (f15 - f10), (int) (f16 - f9), (int) (f17 - f10));
                                if (mapTile.atlasSlotIndex >= 0) {
                                    graphicsEngine.b(tileAtlasCache.getAtlasTextureForIndex(mapTile.atlasSlotIndex), tileAtlasCache.getRectForIndex(mapTile.atlasSlotIndex), rect, agVar6);
                                } else {
                                    graphicsEngine.a(tileset.tilesetBitmap, tileset.freeUnusedImages(mapTile.tilesetLocalIndex), rect, agVar6);
                                }
                            }
                        }
                        if (z && z7 && z2 && (b2 != 0 || bArr3[i6][i7] != 0 || bArr2[i6][i7] != 0)) {
                            if (b2 >= 5) {
                                if (z3 && (b2 == 10 || bArr2[i6][i7] == 0)) {
                                    int i8 = i7 + 1;
                                    while (i8 < i4) {
                                        if (b2 != bArr[i6][i8] || (b2 != 10 && bArr2[i6][i8] != 0)) {
                                            break;
                                        } else {
                                            i8++;
                                        }
                                    }
                                    int i9 = i8 - 1;
                                    if (i9 > i7) {
                                        rectF.d += (i9 - i7) * f12;
                                        i7 = i9;
                                    }
                                }
                                if (b2 == 10) {
                                    agVar2 = agVar5;
                                } else {
                                    agVar2 = agVar3;
                                }
                                rect.a = (int) rectF.a;
                                rect.c = (int) rectF.c;
                                rect.b = (int) rectF.b;
                                rect.d = (int) rectF.d;
                                graphicsEngine.a(rect, agVar2);
                            } else {
                                byte bClampWorldX = bArr3[i6][i7];
                                if (bClampWorldX == 127) {
                                    bClampWorldX = tileMap.clampWorldX(i6, i7, bArr, (byte) 5);
                                    bArr3[i6][i7] = bClampWorldX;
                                }
                                if (bClampWorldX != 0) {
                                    int i10 = bClampWorldX + 128;
                                    if (texture != null) {
                                        TileMap.computeFogAtlasTileRect(i10, rect2);
                                        rect.a((int) (f14 - f9), (int) (f15 - f10), (int) (f16 - f9), (int) (f17 - f10));
                                        graphicsEngine.b(texture, rect2, rect, agVar3);
                                    } else if (!tileMap.androidKeyStates[bClampWorldX + 128]) {
                                        GameEngine.logInfo("SmoothFog, missing: " + ((int) bClampWorldX));
                                        tileMap.androidKeyStates[bClampWorldX + 128] = true;
                                    }
                                }
                            }
                            if (b2 != 10) {
                                byte bClampWorldX2 = bArr2[i6][i7];
                                if (bClampWorldX2 == 127) {
                                    bClampWorldX2 = tileMap.clampWorldX(i6, i7, bArr, (byte) 10);
                                    bArr2[i6][i7] = bClampWorldX2;
                                }
                                if (bClampWorldX2 != 0) {
                                    int i11 = bClampWorldX2 + 128;
                                    if (texture != null) {
                                        TileMap.computeFogAtlasTileRect(i11, rect2);
                                        rect.a((int) (f14 - f9), (int) (f15 - f10), (int) (f16 - f9), (int) (f17 - f10));
                                        graphicsEngine.b(texture, rect2, rect, agVar4);
                                    } else if (!tileMap.androidKeyStates[bClampWorldX2 + 128]) {
                                        GameEngine.logInfo("SmoothFog, missing: " + ((int) bClampWorldX2));
                                        tileMap.androidKeyStates[bClampWorldX2 + 128] = true;
                                    }
                                }
                            }
                        }
                    }
                }
                i7++;
            }
        }
    }

    /* renamed from: b */
    public void resetLayer() {
        this.tileIds = null;
        this.properties = null;
        this.tileMap = null;
    }

    public MapLayer(TileMap tileMap, String str, int i, int i2) {
        this.tileMap = tileMap;
        initNameAndFlags(str);
        this.widthTiles = i;
        this.heightTiles = i2;
        getTileIds();
    }

    /* renamed from: a */
    void initNameAndFlags(String str) {
        this.name = str;
        Log.d("RustedWarfare", "MapLayer create: " + str);
        if (str != null) {
            this.lowerName = str.toLowerCase(Locale.ENGLISH);
        }
        this.isItemsLayer = this.lowerName.contains("items");
        this.isGroundLayer = this.lowerName.equalsIgnoreCase("ground");
        if (this.isItemsLayer || this.isGroundLayer) {
            this.isTerrainLayer = true;
        }
        if (str != null && str.equalsIgnoreCase("grounddetails")) {
            this.isTerrainLayer = true;
        }
    }

    public MapLayer(TileMap tileMap, Element element) throws MapLoadException, IOException {
        NodeList elementsByTagName;
        this.tileMap = tileMap;
        initNameAndFlags(element.getAttribute("name"));
        this.widthTiles = Short.parseShort(element.getAttribute("width"));
        this.heightTiles = Short.parseShort(element.getAttribute("height"));
        Element element2 = (Element) element.getElementsByTagName("properties").item(0);
        if (element2 != null && (elementsByTagName = element2.getElementsByTagName("property")) != null) {
            this.properties = new Properties();
            for (int i = 0; i < elementsByTagName.getLength(); i++) {
                Element element3 = (Element) elementsByTagName.item(i);
                this.properties.setProperty(element3.getAttribute("name"), element3.getAttribute("value"));
            }
        }
        Element element4 = (Element) element.getElementsByTagName("data").item(0);
        if (element4 == null) {
            throw new MapLoadException("Map is missing <data> element");
        }
        try {
            InputStream inputStreamDecodeCompressedBase64Stream = decodeCompressedBase64Stream(element4.getFirstChild().getNodeValue(), element4.getAttribute("encoding"), element4.getAttribute("compression"));
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStreamDecodeCompressedBase64Stream);
            parseTileDataStream(bufferedInputStream);
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
            if (inputStreamDecodeCompressedBase64Stream != null) {
                inputStreamDecodeCompressedBase64Stream.close();
            }
        } catch (IOException e) {
            throw new MapLoadException("Unable to decompress base64 block", e);
        }
    }

    /* renamed from: a */
    void parseTileDataStream(InputStream inputStream) throws MapLoadException {
        TileMap tileMap = this.tileMap;
        MapTile mapTileCreateTile = null;
        int i = -1;
        boolean z = this.isTerrainLayer;
        HashMap map = new HashMap();
        short s = 0;
        while (true) {
            short s2 = s;
            if (s2 < this.heightTiles) {
                short s3 = 0;
                while (true) {
                    short s4 = s3;
                    if (s4 < this.widthTiles) {
                        int i2 = 0 | inputStream.read() | (inputStream.read() << 8) | (inputStream.read() << 16) | (inputStream.read() << 24);
                        boolean z2 = (i2 & Integer.MIN_VALUE) != 0;
                        boolean z3 = (i2 & 1073741824) != 0;
                        boolean z4 = (i2 & 536870912) != 0;
                        int i3 = i2 & 536870911;
                        if (z2 || z3 || z4) {
                        }
                        if (i3 != 0) {
                            if (i == i3 && mapTileCreateTile != null) {
                                setTileAt(s4, s2, mapTileCreateTile, true);
                            } else {
                                MapTile mapTile = (MapTile) map.get(Integer.valueOf(i3));
                                if (mapTile != null) {
                                    mapTileCreateTile = mapTile;
                                    i = i3;
                                    setTileAt(s4, s2, mapTileCreateTile, true);
                                } else {
                                    Tileset tilesetIsWorldPointVisibleForTeam = tileMap.isWorldPointVisibleForTeam(i3);
                                    if (tilesetIsWorldPointVisibleForTeam != null) {
                                        mapTileCreateTile = MapTile.createTile(tileMap, this, tilesetIsWorldPointVisibleForTeam, i3 - tilesetIsWorldPointVisibleForTeam.firstGid, s4, s2, z);
                                        if (mapTileCreateTile != null) {
                                            setTileAt(s4, s2, mapTileCreateTile, true);
                                            map.put(Integer.valueOf(i3), mapTileCreateTile);
                                        }
                                        i = i3;
                                    } else {
                                        throw new MapLoadException("Unable to decode base64 block, could not find tileId: " + i3);
                                    }
                                }
                            }
                        }
                        s3 = (short) (s4 + 1);
                    }
                }
            } else {
                return;
            }
            s = (short) (s2 + 1);
        }
    }

    /* renamed from: a */
    public static InputStream decodeCompressedBase64Stream(String str, String str2, String str3) throws MapLoadException {
        InputStream gZIPInputStream;
        if (str2.equals("base64")) {
            byte[] bArrDecodeBase64 = decodeBase64(str.toCharArray());
            if ("gzip".equals(str3)) {
                try {
                    gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArrDecodeBase64));
                } catch (IOException e) {
                    throw new MapLoadException("Unable to decode block in map", e);
                }
            } else if (VariableScope.nullOrMissingString.equals(str3)) {
                gZIPInputStream = new ByteArrayInputStream(bArrDecodeBase64);
            } else if ("zlib".equals(str3)) {
                gZIPInputStream = new InflaterInputStream(new ByteArrayInputStream(bArrDecodeBase64));
            } else {
                throw new MapLoadException("Unsupport tiled map compression: " + str2 + "," + str3 + " (only gzip base64 is supported, this can be set in Tiled's Preferences)");
            }
            return gZIPInputStream;
        }
        throw new MapLoadException("Unsupport tiled map encoding: " + str2 + "," + str3 + " (only gzip base64 is supported, this can be set in Tiled's Preferences)");
    }

    /* renamed from: a */
    public static byte[] decodeBase64(char[] cArr) {
        int length = cArr.length;
        byte[] bArr = base64DecodeTable;
        for (int i = 0; i < cArr.length; i++) {
            if (cArr[i] > 255 || bArr[cArr[i]] < 0) {
                length--;
            }
        }
        int i2 = (length / 4) * 3;
        if (length % 4 == 3) {
            i2 += 2;
        }
        if (length % 4 == 2) {
            i2++;
        }
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < cArr.length; i6++) {
            byte b = cArr[i6] > 255 ? (byte) -1 : bArr[cArr[i6]];
            if (b >= 0) {
                i3 += 6;
                i4 = (i4 << 6) | b;
                if (i3 >= 8) {
                    i3 -= 8;
                    int i7 = i5;
                    i5++;
                    bArr2[i7] = (byte) ((i4 >> i3) & 255);
                }
            }
        }
        if (i5 != bArr2.length) {
            throw new RuntimeException("Data length appears to be wrong (wrote " + i5 + " should be " + bArr2.length + ")");
        }
        return bArr2;
    }
}
