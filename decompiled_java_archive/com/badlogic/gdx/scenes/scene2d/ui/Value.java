package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.Layout;
/* JADX INFO: loaded from: classes3.dex */
public abstract class Value {
    public static final Fixed zero = new Fixed(0.0f);
    public static Value minWidth = new b();
    public static Value minHeight = new c();
    public static Value prefWidth = new d();
    public static Value prefHeight = new e();
    public static Value maxWidth = new f();
    public static Value maxHeight = new g();

    public static class Fixed extends Value {
        static final Fixed[] cache = new Fixed[111];
        private final float value;

        public Fixed(float f10) {
            this.value = f10;
        }

        public static Fixed valueOf(float f10) {
            if (f10 == 0.0f) {
                return Value.zero;
            }
            if (f10 >= -10.0f && f10 <= 100.0f) {
                int i10 = (int) f10;
                if (f10 == i10) {
                    Fixed[] fixedArr = cache;
                    int i11 = i10 + 10;
                    Fixed fixed = fixedArr[i11];
                    if (fixed != null) {
                        return fixed;
                    }
                    Fixed fixed2 = new Fixed(f10);
                    fixedArr[i11] = fixed2;
                    return fixed2;
                }
            }
            return new Fixed(f10);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            return this.value;
        }

        public String toString() {
            return Float.toString(this.value);
        }
    }

    public class a extends Value {
        final /* synthetic */ Actor val$actor;
        final /* synthetic */ float val$percent;

        public a(Actor actor, float f10) {
            this.val$actor = actor;
            this.val$percent = f10;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            return this.val$actor.getHeight() * this.val$percent;
        }
    }

    public class b extends Value {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            if (actor instanceof Layout) {
                return ((Layout) actor).getMinWidth();
            }
            return actor == 0 ? 0.0f : actor.getWidth();
        }
    }

    public class c extends Value {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            if (actor instanceof Layout) {
                return ((Layout) actor).getMinHeight();
            }
            return actor == 0 ? 0.0f : actor.getHeight();
        }
    }

    public class d extends Value {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            if (actor instanceof Layout) {
                return ((Layout) actor).getPrefWidth();
            }
            return actor == 0 ? 0.0f : actor.getWidth();
        }
    }

    public class e extends Value {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            if (actor instanceof Layout) {
                return ((Layout) actor).getPrefHeight();
            }
            return actor == 0 ? 0.0f : actor.getHeight();
        }
    }

    public class f extends Value {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            if (actor instanceof Layout) {
                return ((Layout) actor).getMaxWidth();
            }
            return actor == 0 ? 0.0f : actor.getWidth();
        }
    }

    public class g extends Value {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            if (actor instanceof Layout) {
                return ((Layout) actor).getMaxHeight();
            }
            return actor == 0 ? 0.0f : actor.getHeight();
        }
    }

    public class h extends Value {
        final /* synthetic */ float val$percent;

        public h(float f10) {
            this.val$percent = f10;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            return actor.getWidth() * this.val$percent;
        }
    }

    public class i extends Value {
        final /* synthetic */ float val$percent;

        public i(float f10) {
            this.val$percent = f10;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            return actor.getHeight() * this.val$percent;
        }
    }

    public class j extends Value {
        final /* synthetic */ Actor val$actor;
        final /* synthetic */ float val$percent;

        public j(Actor actor, float f10) {
            this.val$actor = actor;
            this.val$percent = f10;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            return this.val$actor.getWidth() * this.val$percent;
        }
    }

    public static Value percentHeight(float f10) {
        return new i(f10);
    }

    public static Value percentWidth(float f10) {
        return new h(f10);
    }

    public float get() {
        return get(null);
    }

    public abstract float get(Actor actor);

    public static Value percentHeight(float f10, Actor actor) {
        if (actor != null) {
            return new a(actor, f10);
        }
        throw new IllegalArgumentException("actor cannot be null.");
    }

    public static Value percentWidth(float f10, Actor actor) {
        if (actor != null) {
            return new j(actor, f10);
        }
        throw new IllegalArgumentException("actor cannot be null.");
    }
}
