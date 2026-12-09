package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.utils.b;
import com.badlogic.gdx.utils.c0;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class Selection<T> implements Disableable, Iterable<T> {
    private Actor actor;
    boolean isDisabled;
    T lastSelected;
    boolean multiple;
    boolean required;
    private boolean toggle;
    final c0<T> selected = new c0<>();
    private final c0<T> old = new c0<>();
    private boolean programmaticChangeEvents = true;

    public void add(T t10) {
        if (t10 == null) {
            throw new IllegalArgumentException("item cannot be null.");
        }
        if (this.selected.add(t10)) {
            if (this.programmaticChangeEvents && fireChangeEvent()) {
                this.selected.remove(t10);
            } else {
                this.lastSelected = t10;
                changed();
            }
        }
    }

    public void addAll(b<T> bVar) {
        snapshot();
        int i10 = bVar.f33589b;
        boolean z10 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            T t10 = bVar.get(i11);
            if (t10 == null) {
                throw new IllegalArgumentException("item cannot be null.");
            }
            if (this.selected.add(t10)) {
                z10 = true;
            }
        }
        if (z10) {
            if (this.programmaticChangeEvents && fireChangeEvent()) {
                revert();
            } else {
                this.lastSelected = bVar.peek();
                changed();
            }
        }
        cleanup();
    }

    public void changed() {
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:7:0x000a, B:9:0x000f, B:23:0x0038, B:25:0x003d, B:27:0x0041, B:40:0x0065, B:45:0x0073, B:46:0x0075, B:48:0x007b, B:49:0x007f, B:29:0x0047, B:31:0x004d, B:35:0x0057, B:39:0x005f, B:14:0x0019, B:16:0x0021, B:18:0x0025, B:22:0x002f), top: B:56:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0047 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:7:0x000a, B:9:0x000f, B:23:0x0038, B:25:0x003d, B:27:0x0041, B:40:0x0065, B:45:0x0073, B:46:0x0075, B:48:0x007b, B:49:0x007f, B:29:0x0047, B:31:0x004d, B:35:0x0057, B:39:0x005f, B:14:0x0019, B:16:0x0021, B:18:0x0025, B:22:0x002f), top: B:56:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x004d A[Catch: all -> 0x0016, TRY_LEAVE, TryCatch #0 {all -> 0x0016, blocks: (B:7:0x000a, B:9:0x000f, B:23:0x0038, B:25:0x003d, B:27:0x0041, B:40:0x0065, B:45:0x0073, B:46:0x0075, B:48:0x007b, B:49:0x007f, B:29:0x0047, B:31:0x004d, B:35:0x0057, B:39:0x005f, B:14:0x0019, B:16:0x0021, B:18:0x0025, B:22:0x002f), top: B:56:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:37:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x005e  */
    public void choose(T t10) {
        boolean z10;
        c0<T> c0Var;
        c0<T> c0Var2;
        if (t10 == null) {
            throw new IllegalArgumentException("item cannot be null.");
        }
        if (this.isDisabled) {
            return;
        }
        snapshot();
        try {
            boolean z11 = true;
            if (!this.toggle && !UIUtils.ctrl()) {
                z10 = false;
                if (this.multiple) {
                    c0Var = this.selected;
                    if (c0Var.f33575a != 1) {
                    }
                    c0Var2 = this.selected;
                    if (c0Var2.f33575a <= 0) {
                        z11 = false;
                    }
                    c0Var2.d(8);
                    z10 = z11;
                } else {
                    c0Var = this.selected;
                    if (c0Var.f33575a != 1) {
                    }
                    c0Var2 = this.selected;
                    if (c0Var2.f33575a <= 0) {
                        z11 = false;
                    }
                    c0Var2.d(8);
                    z10 = z11;
                }
                if (this.selected.add(t10)) {
                }
                this.lastSelected = t10;
            } else if (!this.selected.contains(t10)) {
                z10 = false;
                if (this.multiple || (!this.toggle && !UIUtils.ctrl())) {
                    c0Var = this.selected;
                    if (c0Var.f33575a != 1 && c0Var.contains(t10)) {
                        return;
                    }
                    c0Var2 = this.selected;
                    if (c0Var2.f33575a <= 0) {
                        z11 = false;
                    }
                    c0Var2.d(8);
                    z10 = z11;
                }
                if (this.selected.add(t10) && !z10) {
                    return;
                } else {
                    this.lastSelected = t10;
                }
            } else {
                if (this.required && this.selected.f33575a == 1) {
                    return;
                }
                this.selected.remove(t10);
                this.lastSelected = null;
            }
            if (fireChangeEvent()) {
                revert();
            } else {
                changed();
            }
        } finally {
            cleanup();
        }
    }

    public void cleanup() {
        this.old.d(32);
    }

    public void clear() {
        if (this.selected.f33575a == 0) {
            this.lastSelected = null;
            return;
        }
        snapshot();
        this.selected.d(8);
        if (this.programmaticChangeEvents && fireChangeEvent()) {
            revert();
        } else {
            this.lastSelected = null;
            changed();
        }
        cleanup();
    }

    public boolean contains(T t10) {
        if (t10 == null) {
            return false;
        }
        return this.selected.contains(t10);
    }

    public boolean fireChangeEvent() {
        if (this.actor == null) {
            return false;
        }
        ChangeListener.ChangeEvent changeEvent = (ChangeListener.ChangeEvent) Actor.POOLS.f(ChangeListener.ChangeEvent.class);
        try {
            return this.actor.fire(changeEvent);
        } finally {
            Actor.POOLS.c(changeEvent);
        }
    }

    public T first() {
        c0<T> c0Var = this.selected;
        if (c0Var.f33575a == 0) {
            return null;
        }
        return c0Var.first();
    }

    public T getLastSelected() {
        T t10 = this.lastSelected;
        if (t10 != null) {
            return t10;
        }
        c0<T> c0Var = this.selected;
        if (c0Var.f33575a > 0) {
            return c0Var.first();
        }
        return null;
    }

    public boolean getMultiple() {
        return this.multiple;
    }

    public boolean getProgrammaticChangeEvents() {
        return this.programmaticChangeEvents;
    }

    public boolean getRequired() {
        return this.required;
    }

    public boolean getToggle() {
        return this.toggle;
    }

    @Deprecated
    public boolean hasItems() {
        return this.selected.f33575a > 0;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Disableable
    public boolean isDisabled() {
        return this.isDisabled;
    }

    public boolean isEmpty() {
        return this.selected.f33575a == 0;
    }

    public c0<T> items() {
        return this.selected;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return this.selected.iterator();
    }

    public boolean notEmpty() {
        return this.selected.f33575a > 0;
    }

    public void remove(T t10) {
        if (t10 == null) {
            throw new IllegalArgumentException("item cannot be null.");
        }
        if (this.selected.remove(t10)) {
            if (this.programmaticChangeEvents && fireChangeEvent()) {
                this.selected.add(t10);
            } else {
                this.lastSelected = null;
                changed();
            }
        }
    }

    public void removeAll(b<T> bVar) {
        snapshot();
        int i10 = bVar.f33589b;
        boolean z10 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            T t10 = bVar.get(i11);
            if (t10 == null) {
                throw new IllegalArgumentException("item cannot be null.");
            }
            if (this.selected.remove(t10)) {
                z10 = true;
            }
        }
        if (z10) {
            if (this.programmaticChangeEvents && fireChangeEvent()) {
                revert();
            } else {
                this.lastSelected = null;
                changed();
            }
        }
        cleanup();
    }

    public void revert() {
        this.selected.d(this.old.f33575a);
        this.selected.s(this.old);
    }

    public void set(T t10) {
        if (t10 == null) {
            throw new IllegalArgumentException("item cannot be null.");
        }
        c0<T> c0Var = this.selected;
        if (c0Var.f33575a == 1 && c0Var.first() == t10) {
            return;
        }
        snapshot();
        this.selected.d(8);
        this.selected.add(t10);
        if (this.programmaticChangeEvents && fireChangeEvent()) {
            revert();
        } else {
            this.lastSelected = t10;
            changed();
        }
        cleanup();
    }

    public void setActor(Actor actor) {
        this.actor = actor;
    }

    public void setAll(b<T> bVar) {
        snapshot();
        this.lastSelected = null;
        this.selected.d(bVar.f33589b);
        int i10 = bVar.f33589b;
        boolean z10 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            T t10 = bVar.get(i11);
            if (t10 == null) {
                throw new IllegalArgumentException("item cannot be null.");
            }
            if (this.selected.add(t10)) {
                z10 = true;
            }
        }
        if (z10) {
            if (this.programmaticChangeEvents && fireChangeEvent()) {
                revert();
            } else if (bVar.f33589b > 0) {
                this.lastSelected = bVar.peek();
                changed();
            }
        }
        cleanup();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Disableable
    public void setDisabled(boolean z10) {
        this.isDisabled = z10;
    }

    public void setMultiple(boolean z10) {
        this.multiple = z10;
    }

    public void setProgrammaticChangeEvents(boolean z10) {
        this.programmaticChangeEvents = z10;
    }

    public void setRequired(boolean z10) {
        this.required = z10;
    }

    public void setToggle(boolean z10) {
        this.toggle = z10;
    }

    public int size() {
        return this.selected.f33575a;
    }

    public void snapshot() {
        this.old.d(this.selected.f33575a);
        this.old.s(this.selected);
    }

    public b<T> toArray() {
        return this.selected.iterator().e();
    }

    public String toString() {
        return this.selected.toString();
    }

    public b<T> toArray(b<T> bVar) {
        return this.selected.iterator().f(bVar);
    }
}
