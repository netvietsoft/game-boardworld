package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.utils.b;
import com.badlogic.gdx.utils.c0;

/* JADX INFO: loaded from: classes3.dex */
public class ArraySelection<T> extends Selection<T> {
    private b<T> array;
    private boolean rangeSelect = true;
    private T rangeStart;

    public ArraySelection(b<T> bVar) {
        this.array = bVar;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Selection
    public void changed() {
        this.rangeStart = null;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Selection
    public void choose(T t10) {
        if (t10 == null) {
            throw new IllegalArgumentException("item cannot be null.");
        }
        if (this.isDisabled) {
            return;
        }
        if (!this.rangeSelect || !this.multiple) {
            super.choose(t10);
            return;
        }
        if (this.selected.f33575a > 0 && UIUtils.shift()) {
            T t11 = this.rangeStart;
            int iL = t11 == null ? -1 : this.array.l(t11, false);
            if (iL != -1) {
                T t12 = this.rangeStart;
                snapshot();
                int iL2 = this.array.l(t10, false);
                if (iL > iL2) {
                    int i10 = iL;
                    iL = iL2;
                    iL2 = i10;
                }
                if (!UIUtils.ctrl()) {
                    this.selected.d(8);
                }
                while (iL <= iL2) {
                    this.selected.add(this.array.get(iL));
                    iL++;
                }
                if (fireChangeEvent()) {
                    revert();
                } else {
                    changed();
                }
                this.rangeStart = t12;
                cleanup();
                return;
            }
        }
        super.choose(t10);
        this.rangeStart = t10;
    }

    public boolean getRangeSelect() {
        return this.rangeSelect;
    }

    public void setRangeSelect(boolean z10) {
        this.rangeSelect = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void validate() {
        b<T> bVar = this.array;
        if (bVar.f33589b == 0) {
            clear();
            return;
        }
        c0.a<T> it = items().iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (!bVar.f(it.next(), false)) {
                it.remove();
                z10 = true;
            }
        }
        if (this.required && this.selected.f33575a == 0) {
            set(bVar.first());
        } else if (z10) {
            changed();
        }
    }
}
