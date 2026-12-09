package com.badlogic.gdx.scenes.scene2d.ui;

import androidx.core.app.NotificationCompat;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.i;
import com.badlogic.gdx.graphics.g2d.k;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.SpriteDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.TiledDrawable;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.SerializationException;
import com.badlogic.gdx.utils.n;
import com.badlogic.gdx.utils.reflect.ClassReflection;
import com.badlogic.gdx.utils.reflect.Method;
import com.badlogic.gdx.utils.reflect.ReflectionException;
import com.badlogic.gdx.utils.z;
import com.ironsource.U3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import d3.g;

/* JADX INFO: loaded from: classes3.dex */
public class Skin implements n {
    private static final Class[] defaultTagClasses = {BitmapFont.class, Color.class, TintedDrawable.class, NinePatchDrawable.class, SpriteDrawable.class, TextureRegionDrawable.class, TiledDrawable.class, Button.ButtonStyle.class, CheckBox.CheckBoxStyle.class, ImageButton.ImageButtonStyle.class, ImageTextButton.ImageTextButtonStyle.class, Label.LabelStyle.class, List.ListStyle.class, ProgressBar.ProgressBarStyle.class, ScrollPane.ScrollPaneStyle.class, SelectBox.SelectBoxStyle.class, Slider.SliderStyle.class, SplitPane.SplitPaneStyle.class, TextButton.TextButtonStyle.class, TextField.TextFieldStyle.class, TextTooltip.TextTooltipStyle.class, Touchpad.TouchpadStyle.class, Tree.TreeStyle.class, Window.WindowStyle.class};
    k atlas;
    private final z<String, Class> jsonClassTags;
    z<Class, z<String, Object>> resources = new z<>();
    float scale = 1.0f;

    public static class TintedDrawable {
        public Color color;
        public String name;
    }

    public class a extends Json {
        private static final String parentFieldName = "parent";

        public a() {
        }

        @Override // com.badlogic.gdx.utils.Json
        public boolean ignoreUnknownField(Class cls, String str) {
            return str.equals(parentFieldName);
        }

        @Override // com.badlogic.gdx.utils.Json
        public void readFields(Object obj, JsonValue jsonValue) {
            if (jsonValue.has(parentFieldName)) {
                String str = (String) readValue(parentFieldName, String.class, jsonValue);
                Class<?> superclass = obj.getClass();
                do {
                    try {
                        copyFields(Skin.this.get(str, superclass), obj);
                    } catch (GdxRuntimeException unused) {
                        superclass = superclass.getSuperclass();
                    }
                } while (superclass != Object.class);
                SerializationException serializationException = new SerializationException("Unable to find parent resource with name: " + str);
                serializationException.addTrace(jsonValue.child.trace());
                throw serializationException;
            }
            super.readFields(obj, jsonValue);
        }

        @Override // com.badlogic.gdx.utils.Json
        public <T> T readValue(Class<T> cls, Class cls2, JsonValue jsonValue) {
            return (jsonValue == null || !jsonValue.isString() || ClassReflection.isAssignableFrom(CharSequence.class, cls)) ? (T) super.readValue(cls, cls2, jsonValue) : (T) Skin.this.get(jsonValue.asString(), cls);
        }
    }

    public class b extends Json.ReadOnlySerializer<Skin> {
        final /* synthetic */ Skin val$skin;

        public b(Skin skin) {
            this.val$skin = skin;
        }

        private void readNamedObjects(Json json, Class cls, JsonValue jsonValue) {
            Class cls2 = cls == TintedDrawable.class ? Drawable.class : cls;
            for (JsonValue jsonValue2 = jsonValue.child; jsonValue2 != null; jsonValue2 = jsonValue2.next) {
                Object value = json.readValue(cls, jsonValue2);
                if (value != null) {
                    try {
                        Skin.this.add(jsonValue2.name, value, cls2);
                        if (cls2 != Drawable.class && ClassReflection.isAssignableFrom(Drawable.class, cls2)) {
                            Skin.this.add(jsonValue2.name, value, Drawable.class);
                        }
                    } catch (Exception e10) {
                        throw new SerializationException("Error reading " + ClassReflection.getSimpleName(cls) + ": " + jsonValue2.name, e10);
                    }
                }
            }
        }

        @Override // com.badlogic.gdx.utils.Json.ReadOnlySerializer, com.badlogic.gdx.utils.Json.Serializer
        public Skin read(Json json, JsonValue jsonValue, Class cls) {
            for (JsonValue jsonValue2 = jsonValue.child; jsonValue2 != null; jsonValue2 = jsonValue2.next) {
                try {
                    Class clsForName = json.getClass(jsonValue2.name());
                    if (clsForName == null) {
                        clsForName = ClassReflection.forName(jsonValue2.name());
                    }
                    readNamedObjects(json, clsForName, jsonValue2);
                } catch (ReflectionException e10) {
                    throw new SerializationException(e10);
                }
            }
            return this.val$skin;
        }
    }

    public class c extends Json.ReadOnlySerializer<BitmapFont> {
        final /* synthetic */ Skin val$skin;
        final /* synthetic */ i3.a val$skinFile;

        public c(i3.a aVar, Skin skin) {
            this.val$skinFile = aVar;
            this.val$skin = skin;
        }

        @Override // com.badlogic.gdx.utils.Json.ReadOnlySerializer, com.badlogic.gdx.utils.Json.Serializer
        public BitmapFont read(Json json, JsonValue jsonValue, Class cls) {
            BitmapFont bitmapFont;
            String str = (String) json.readValue(U3.i.f49285b, String.class, jsonValue);
            float fFloatValue = ((Float) json.readValue("scaledSize", (Class<Float>) Float.TYPE, Float.valueOf(-1.0f), jsonValue)).floatValue();
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = (Boolean) json.readValue("flip", (Class<Boolean>) Boolean.class, bool, jsonValue);
            Boolean bool3 = (Boolean) json.readValue("markupEnabled", (Class<Boolean>) Boolean.class, bool, jsonValue);
            Boolean bool4 = (Boolean) json.readValue("useIntegerPositions", (Class<Boolean>) Boolean.class, Boolean.TRUE, jsonValue);
            i3.a aVarA = this.val$skinFile.j().a(str);
            if (!aVarA.c()) {
                aVarA = g.f64391e.a(str);
            }
            if (!aVarA.c()) {
                throw new SerializationException("Font file not found: " + aVarA);
            }
            String strI = aVarA.i();
            try {
                com.badlogic.gdx.utils.b<com.badlogic.gdx.graphics.g2d.n> regions = this.val$skin.getRegions(strI);
                if (regions != null) {
                    bitmapFont = new BitmapFont(new BitmapFont.a(aVarA, bool2.booleanValue()), regions, true);
                } else {
                    com.badlogic.gdx.graphics.g2d.n nVar = (com.badlogic.gdx.graphics.g2d.n) this.val$skin.optional(strI, com.badlogic.gdx.graphics.g2d.n.class);
                    if (nVar != null) {
                        bitmapFont = new BitmapFont(aVarA, nVar, bool2.booleanValue());
                    } else {
                        i3.a aVarA2 = aVarA.j().a(strI + ".png");
                        bitmapFont = aVarA2.c() ? new BitmapFont(aVarA, aVarA2, bool2.booleanValue()) : new BitmapFont(aVarA, bool2.booleanValue());
                    }
                }
                bitmapFont.getData().f32945q = bool3.booleanValue();
                bitmapFont.setUseIntegerPositions(bool4.booleanValue());
                if (fFloatValue != -1.0f) {
                    bitmapFont.getData().k(fFloatValue / bitmapFont.getCapHeight());
                }
                return bitmapFont;
            } catch (RuntimeException e10) {
                throw new SerializationException("Error loading bitmap font: " + aVarA, e10);
            }
        }
    }

    public class d extends Json.ReadOnlySerializer<Color> {
        public d() {
        }

        @Override // com.badlogic.gdx.utils.Json.ReadOnlySerializer, com.badlogic.gdx.utils.Json.Serializer
        public Color read(Json json, JsonValue jsonValue, Class cls) {
            if (jsonValue.isString()) {
                return (Color) Skin.this.get(jsonValue.asString(), Color.class);
            }
            String str = (String) json.readValue("hex", (Class<Object>) String.class, (Object) null, jsonValue);
            if (str != null) {
                return Color.valueOf(str);
            }
            Float fValueOf = Float.valueOf(0.0f);
            Class cls2 = Float.TYPE;
            return new Color(((Float) json.readValue("r", (Class<Float>) cls2, fValueOf, jsonValue)).floatValue(), ((Float) json.readValue("g", (Class<Float>) cls2, Float.valueOf(0.0f), jsonValue)).floatValue(), ((Float) json.readValue(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, (Class<Float>) cls2, Float.valueOf(0.0f), jsonValue)).floatValue(), ((Float) json.readValue("a", (Class<Float>) cls2, Float.valueOf(1.0f), jsonValue)).floatValue());
        }
    }

    public class e extends Json.ReadOnlySerializer {
        public e() {
        }

        @Override // com.badlogic.gdx.utils.Json.ReadOnlySerializer, com.badlogic.gdx.utils.Json.Serializer
        public Object read(Json json, JsonValue jsonValue, Class cls) {
            String str = (String) json.readValue("name", String.class, jsonValue);
            Color color = (Color) json.readValue("color", Color.class, jsonValue);
            if (color == null) {
                throw new SerializationException("TintedDrawable missing color: " + jsonValue);
            }
            Drawable drawableNewDrawable = Skin.this.newDrawable(str, color);
            if (drawableNewDrawable instanceof BaseDrawable) {
                ((BaseDrawable) drawableNewDrawable).setName(jsonValue.name + " (" + str + ", " + color + ")");
            }
            return drawableNewDrawable;
        }
    }

    public Skin() {
        Class[] clsArr = defaultTagClasses;
        this.jsonClassTags = new z<>(clsArr.length);
        for (Class cls : clsArr) {
            this.jsonClassTags.r(cls.getSimpleName(), cls);
        }
    }

    private static Method findMethod(Class cls, String str) {
        for (Method method : ClassReflection.getMethods(cls)) {
            if (method.getName().equals(str)) {
                return method;
            }
        }
        return null;
    }

    public void add(String str, Object obj) {
        add(str, obj, obj.getClass());
    }

    public void addRegions(k kVar) {
        com.badlogic.gdx.utils.b<k.a> bVarF = kVar.F();
        int i10 = bVarF.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            k.a aVar = bVarF.get(i11);
            String str = aVar.f33160i;
            if (aVar.f33159h != -1) {
                str = str + "_" + aVar.f33159h;
            }
            add(str, aVar, com.badlogic.gdx.graphics.g2d.n.class);
        }
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        k kVar = this.atlas;
        if (kVar != null) {
            kVar.dispose();
        }
        z.e<z<String, Object>> it = this.resources.w().iterator();
        while (it.hasNext()) {
            z.e<Object> it2 = it.next().w().iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next instanceof n) {
                    ((n) next).dispose();
                }
            }
        }
    }

    public String find(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("style cannot be null.");
        }
        z<String, Object> zVarF = this.resources.f(obj.getClass());
        if (zVarF == null) {
            return null;
        }
        return zVarF.e(obj, true);
    }

    public <T> T get(Class<T> cls) {
        return (T) get(BuildConfig.FLAVOR, cls);
    }

    public <T> z<String, T> getAll(Class<T> cls) {
        return (z) this.resources.f(cls);
    }

    public k getAtlas() {
        return this.atlas;
    }

    public Color getColor(String str) {
        return (Color) get(str, Color.class);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x0079, please report this as an issue */
    public Drawable getDrawable(String str) {
        com.badlogic.gdx.graphics.g2d.e eVar;
        i iVar;
        Drawable spriteDrawable;
        Drawable spriteDrawable2;
        Drawable drawable = (Drawable) optional(str, Drawable.class);
        if (drawable != null) {
            return drawable;
        }
        try {
            com.badlogic.gdx.graphics.g2d.n region = getRegion(str);
            if (region instanceof k.a) {
                k.a aVar = (k.a) region;
                if (aVar.o("split") == null) {
                    if (aVar.f33167p || aVar.f33163l != aVar.f33165n || aVar.f33164m != aVar.f33166o) {
                        spriteDrawable2 = new SpriteDrawable(getSprite(str));
                    }
                    if (drawable == null) {
                        eVar = (com.badlogic.gdx.graphics.g2d.e) optional(str, com.badlogic.gdx.graphics.g2d.e.class);
                        if (eVar != null) {
                            spriteDrawable = new NinePatchDrawable(eVar);
                        } else {
                            iVar = (i) optional(str, i.class);
                            if (iVar != null) {
                                throw new GdxRuntimeException("No Drawable, NinePatch, TextureRegion, Texture, or Sprite registered with name: " + str);
                            }
                            spriteDrawable = new SpriteDrawable(iVar);
                        }
                        drawable = spriteDrawable;
                    }
                    if (drawable instanceof BaseDrawable) {
                        ((BaseDrawable) drawable).setName(str);
                    }
                    add(str, drawable, Drawable.class);
                    return drawable;
                }
                spriteDrawable2 = new NinePatchDrawable(getPatch(str));
                drawable = spriteDrawable2;
            }
            if (drawable == null) {
                Drawable textureRegionDrawable = new TextureRegionDrawable(region);
                try {
                    if (this.scale != 1.0f) {
                        scale(textureRegionDrawable);
                    }
                } catch (GdxRuntimeException unused) {
                }
                drawable = textureRegionDrawable;
            }
        } catch (GdxRuntimeException unused2) {
        }
        if (drawable == null) {
            eVar = (com.badlogic.gdx.graphics.g2d.e) optional(str, com.badlogic.gdx.graphics.g2d.e.class);
            if (eVar != null) {
                spriteDrawable = new NinePatchDrawable(eVar);
            } else {
                iVar = (i) optional(str, i.class);
                if (iVar != null) {
                    throw new GdxRuntimeException("No Drawable, NinePatch, TextureRegion, Texture, or Sprite registered with name: " + str);
                }
                spriteDrawable = new SpriteDrawable(iVar);
            }
            drawable = spriteDrawable;
        }
        if (drawable instanceof BaseDrawable) {
            ((BaseDrawable) drawable).setName(str);
        }
        add(str, drawable, Drawable.class);
        return drawable;
    }

    public BitmapFont getFont(String str) {
        return (BitmapFont) get(str, BitmapFont.class);
    }

    public z<String, Class> getJsonClassTags() {
        return this.jsonClassTags;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Json getJsonLoader(i3.a aVar) {
        a aVar2 = new a();
        aVar2.setTypeName(null);
        aVar2.setUsePrototypes(false);
        aVar2.setSerializer(Skin.class, new b(this));
        aVar2.setSerializer(BitmapFont.class, new c(aVar, this));
        aVar2.setSerializer(Color.class, new d());
        aVar2.setSerializer(TintedDrawable.class, new e());
        z.a<String, Class> it = this.jsonClassTags.iterator();
        while (it.hasNext()) {
            z.b next = it.next();
            aVar2.addClassTag((String) next.f33835a, (Class) next.f33836b);
        }
        return aVar2;
    }

    public com.badlogic.gdx.graphics.g2d.e getPatch(String str) {
        int[] iArrO;
        com.badlogic.gdx.graphics.g2d.e eVar = (com.badlogic.gdx.graphics.g2d.e) optional(str, com.badlogic.gdx.graphics.g2d.e.class);
        if (eVar != null) {
            return eVar;
        }
        try {
            com.badlogic.gdx.graphics.g2d.n region = getRegion(str);
            if ((region instanceof k.a) && (iArrO = ((k.a) region).o("split")) != null) {
                com.badlogic.gdx.graphics.g2d.e eVar2 = new com.badlogic.gdx.graphics.g2d.e(region, iArrO[0], iArrO[1], iArrO[2], iArrO[3]);
                int[] iArrO2 = ((k.a) region).o("pad");
                if (iArrO2 != null) {
                    eVar2.r(iArrO2[0], iArrO2[1], iArrO2[2], iArrO2[3]);
                }
                eVar = eVar2;
            }
            if (eVar == null) {
                eVar = new com.badlogic.gdx.graphics.g2d.e(region);
            }
            float f10 = this.scale;
            if (f10 != 1.0f) {
                eVar.p(f10, f10);
            }
            add(str, eVar, com.badlogic.gdx.graphics.g2d.e.class);
            return eVar;
        } catch (GdxRuntimeException unused) {
            throw new GdxRuntimeException("No NinePatch, TextureRegion, or Texture registered with name: " + str);
        }
    }

    public com.badlogic.gdx.graphics.g2d.n getRegion(String str) {
        com.badlogic.gdx.graphics.g2d.n nVar = (com.badlogic.gdx.graphics.g2d.n) optional(str, com.badlogic.gdx.graphics.g2d.n.class);
        if (nVar != null) {
            return nVar;
        }
        Texture texture = (Texture) optional(str, Texture.class);
        if (texture != null) {
            com.badlogic.gdx.graphics.g2d.n nVar2 = new com.badlogic.gdx.graphics.g2d.n(texture);
            add(str, nVar2, com.badlogic.gdx.graphics.g2d.n.class);
            return nVar2;
        }
        throw new GdxRuntimeException("No TextureRegion or Texture registered with name: " + str);
    }

    public com.badlogic.gdx.utils.b<com.badlogic.gdx.graphics.g2d.n> getRegions(String str) {
        com.badlogic.gdx.graphics.g2d.n nVar = (com.badlogic.gdx.graphics.g2d.n) optional(str + "_0", com.badlogic.gdx.graphics.g2d.n.class);
        if (nVar == null) {
            return null;
        }
        com.badlogic.gdx.utils.b<com.badlogic.gdx.graphics.g2d.n> bVar = new com.badlogic.gdx.utils.b<>();
        int i10 = 1;
        while (nVar != null) {
            bVar.a(nVar);
            nVar = (com.badlogic.gdx.graphics.g2d.n) optional(str + "_" + i10, com.badlogic.gdx.graphics.g2d.n.class);
            i10++;
        }
        return bVar;
    }

    public i getSprite(String str) {
        i iVar = (i) optional(str, i.class);
        if (iVar != null) {
            return iVar;
        }
        try {
            com.badlogic.gdx.graphics.g2d.n region = getRegion(str);
            if (region instanceof k.a) {
                k.a aVar = (k.a) region;
                if (aVar.f33167p || aVar.f33163l != aVar.f33165n || aVar.f33164m != aVar.f33166o) {
                    iVar = new k.b(aVar);
                }
            }
            if (iVar == null) {
                iVar = new i(region);
            }
            if (this.scale != 1.0f) {
                iVar.I(iVar.v() * this.scale, iVar.q() * this.scale);
            }
            add(str, iVar, i.class);
            return iVar;
        } catch (GdxRuntimeException unused) {
            throw new GdxRuntimeException("No NinePatch, TextureRegion, or Texture registered with name: " + str);
        }
    }

    public TiledDrawable getTiledDrawable(String str) {
        TiledDrawable tiledDrawable = (TiledDrawable) optional(str, TiledDrawable.class);
        if (tiledDrawable != null) {
            return tiledDrawable;
        }
        TiledDrawable tiledDrawable2 = new TiledDrawable(getRegion(str));
        tiledDrawable2.setName(str);
        if (this.scale != 1.0f) {
            scale(tiledDrawable2);
            tiledDrawable2.setScale(this.scale);
        }
        add(str, tiledDrawable2, TiledDrawable.class);
        return tiledDrawable2;
    }

    public boolean has(String str, Class cls) {
        z<String, Object> zVarF = this.resources.f(cls);
        if (zVarF == null) {
            return false;
        }
        return zVarF.c(str);
    }

    public void load(i3.a aVar) {
        try {
            getJsonLoader(aVar).fromJson(Skin.class, aVar);
        } catch (SerializationException e10) {
            throw new SerializationException("Error reading file: " + aVar, e10);
        }
    }

    public Drawable newDrawable(String str) {
        return newDrawable(getDrawable(str));
    }

    public <T> T optional(String str, Class<T> cls) {
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        if (cls == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        z<String, Object> zVarF = this.resources.f(cls);
        if (zVarF == null) {
            return null;
        }
        return (T) zVarF.f(str);
    }

    public void remove(String str, Class cls) {
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        this.resources.f(cls).t(str);
    }

    public void scale(Drawable drawable) {
        drawable.setLeftWidth(drawable.getLeftWidth() * this.scale);
        drawable.setRightWidth(drawable.getRightWidth() * this.scale);
        drawable.setBottomHeight(drawable.getBottomHeight() * this.scale);
        drawable.setTopHeight(drawable.getTopHeight() * this.scale);
        drawable.setMinWidth(drawable.getMinWidth() * this.scale);
        drawable.setMinHeight(drawable.getMinHeight() * this.scale);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <V> void setEnabled(Styleable<V> styleable, boolean z10) {
        Object style = styleable.getStyle();
        String strFind = find(style);
        if (strFind == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strFind.replace("-disabled", ""));
        sb.append(z10 ? "" : "-disabled");
        styleable.setStyle(get(sb.toString(), style.getClass()));
    }

    @Deprecated
    public void setEnabledReflection(Actor actor, boolean z10) {
        Method methodFindMethod = findMethod(actor.getClass(), "getStyle");
        if (methodFindMethod == null) {
            return;
        }
        try {
            Object objInvoke = methodFindMethod.invoke(actor, new Object[0]);
            String strFind = find(objInvoke);
            if (strFind == null) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(strFind.replace("-disabled", ""));
            sb.append(z10 ? "" : "-disabled");
            Object obj = get(sb.toString(), objInvoke.getClass());
            Method methodFindMethod2 = findMethod(actor.getClass(), "setStyle");
            if (methodFindMethod2 == null) {
                return;
            }
            methodFindMethod2.invoke(actor, obj);
        } catch (Exception unused) {
        }
    }

    public void setScale(float f10) {
        this.scale = f10;
    }

    public void add(String str, Object obj, Class cls) {
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        if (obj == null) {
            throw new IllegalArgumentException("resource cannot be null.");
        }
        z<String, Object> zVarF = this.resources.f(cls);
        if (zVarF == null) {
            zVarF = new z<>((cls == com.badlogic.gdx.graphics.g2d.n.class || cls == Drawable.class || cls == i.class) ? NotificationCompat.FLAG_LOCAL_ONLY : 64);
            this.resources.r(cls, zVarF);
        }
        zVarF.r(str, obj);
    }

    public <T> T get(String str, Class<T> cls) {
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        if (cls == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        if (cls == Drawable.class) {
            return (T) getDrawable(str);
        }
        if (cls == com.badlogic.gdx.graphics.g2d.n.class) {
            return (T) getRegion(str);
        }
        if (cls == com.badlogic.gdx.graphics.g2d.e.class) {
            return (T) getPatch(str);
        }
        if (cls == i.class) {
            return (T) getSprite(str);
        }
        z<String, Object> zVarF = this.resources.f(cls);
        if (zVarF == null) {
            throw new GdxRuntimeException("No " + cls.getName() + " registered with name: " + str);
        }
        T t10 = (T) zVarF.f(str);
        if (t10 != null) {
            return t10;
        }
        throw new GdxRuntimeException("No " + cls.getName() + " registered with name: " + str);
    }

    public Drawable newDrawable(String str, float f10, float f11, float f12, float f13) {
        return newDrawable(getDrawable(str), new Color(f10, f11, f12, f13));
    }

    public Drawable newDrawable(String str, Color color) {
        return newDrawable(getDrawable(str), color);
    }

    public Drawable newDrawable(Drawable drawable) {
        if (drawable instanceof TiledDrawable) {
            return new TiledDrawable((TiledDrawable) drawable);
        }
        if (drawable instanceof TextureRegionDrawable) {
            return new TextureRegionDrawable((TextureRegionDrawable) drawable);
        }
        if (drawable instanceof NinePatchDrawable) {
            return new NinePatchDrawable((NinePatchDrawable) drawable);
        }
        if (drawable instanceof SpriteDrawable) {
            return new SpriteDrawable((SpriteDrawable) drawable);
        }
        throw new GdxRuntimeException("Unable to copy, unknown drawable type: " + drawable.getClass());
    }

    public Skin(i3.a aVar) {
        Class[] clsArr = defaultTagClasses;
        this.jsonClassTags = new z<>(clsArr.length);
        for (Class cls : clsArr) {
            this.jsonClassTags.r(cls.getSimpleName(), cls);
        }
        i3.a aVarQ = aVar.q(aVar.i() + ".atlas");
        if (aVarQ.c()) {
            k kVar = new k(aVarQ);
            this.atlas = kVar;
            addRegions(kVar);
        }
        load(aVar);
    }

    public Drawable newDrawable(Drawable drawable, float f10, float f11, float f12, float f13) {
        return newDrawable(drawable, new Color(f10, f11, f12, f13));
    }

    public Drawable newDrawable(Drawable drawable, Color color) {
        Drawable drawableTint;
        if (drawable instanceof TextureRegionDrawable) {
            drawableTint = ((TextureRegionDrawable) drawable).tint(color);
        } else if (drawable instanceof NinePatchDrawable) {
            drawableTint = ((NinePatchDrawable) drawable).tint(color);
        } else if (drawable instanceof SpriteDrawable) {
            drawableTint = ((SpriteDrawable) drawable).tint(color);
        } else {
            throw new GdxRuntimeException("Unable to copy, unknown drawable type: " + drawable.getClass());
        }
        if (drawableTint instanceof BaseDrawable) {
            BaseDrawable baseDrawable = (BaseDrawable) drawableTint;
            if (drawable instanceof BaseDrawable) {
                baseDrawable.setName(((BaseDrawable) drawable).getName() + " (" + color + ")");
                return drawableTint;
            }
            baseDrawable.setName(" (" + color + ")");
        }
        return drawableTint;
    }

    public Skin(i3.a aVar, k kVar) {
        Class[] clsArr = defaultTagClasses;
        this.jsonClassTags = new z<>(clsArr.length);
        for (Class cls : clsArr) {
            this.jsonClassTags.r(cls.getSimpleName(), cls);
        }
        this.atlas = kVar;
        addRegions(kVar);
        load(aVar);
    }

    public Skin(k kVar) {
        Class[] clsArr = defaultTagClasses;
        this.jsonClassTags = new z<>(clsArr.length);
        for (Class cls : clsArr) {
            this.jsonClassTags.r(cls.getSimpleName(), cls);
        }
        this.atlas = kVar;
        addRegions(kVar);
    }
}
