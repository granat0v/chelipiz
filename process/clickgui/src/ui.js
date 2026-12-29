/* Zombie ClickGUI lab — shared building blocks for the 25 layouts:
   "meter" settings (row itself is the value bar, draggable), flat settings, category chips,
   module settings popovers. */
(() => {
  const { h, W, D, iconEl } = window.Core;
  const { LW } = window;
  const U = (window.U = {});

  const pct = (s, v) => {
    const lo = Math.min(s.min, s.max), hi = Math.max(s.max, s.min);
    return Math.max(0, Math.min(100, ((v - lo) / (hi - lo || 1)) * 100));
  };

  // ---------------------------------------------------------------- category chips
  U.catChips = (state, onChange, opts = {}) => {
    const row = h('div', { style: { display: 'flex', gap: '4px', flexWrap: 'wrap' } });
    const items = [['ALL', 'Все']].concat(D.catOrder.map(c => [c, D.cats[c]]));
    const paint = () => {
      row.replaceChildren();
      items.forEach(([id, label]) => {
        const on = state.cat === id;
        const n = id === 'ALL' ? D.modules.length : D.modules.filter(m => m.cat === id).length;
        const b = h('button', { type: 'button', style: {
          height: '26px', padding: '0 9px', display: 'inline-flex', alignItems: 'center', gap: '5px', cursor: 'pointer',
          border: '1px solid ' + (on ? 'transparent' : 'var(--line)'), borderRadius: '5px',
          background: on ? 'var(--text)' : 'transparent', color: on ? 'var(--bg)' : 'var(--dim)', fontSize: '11px', fontWeight: '500',
        } }, h('span', { text: label }), opts.counts === false ? '' : h('span', { class: 'mono', style: { fontSize: '9px', opacity: '.6' }, text: String(n) }));
        b.addEventListener('click', () => { state.cat = id; paint(); onChange && onChange(); });
        row.append(b);
      });
    };
    paint();
    row.paint = paint;
    return row;
  };

  // ---------------------------------------------------------------- meter settings
  /**
   * The row IS the value: a bar filling the row by the current value.
   * num  — drag anywhere on the row (or click) to set
   * bool — click row to flip
   * mode — click cycles options, right click cycles back
   * multi — chips inside the row
   * color — click to open the system picker
   */
  U.meterSettings = (m, opts = {}) => {
    const box = h('div', { class: 'meters' });
    if (!m.settings.length) {
      box.append(h('div', { style: { padding: '18px 16px', color: 'var(--faint)', fontSize: '12px', lineHeight: '1.5' },
        text: m.name === 'Optimazer' ? 'У модуля одна кнопка — «Оптимизировать», отдельных настроек нет.' : 'У этого модуля нет настроек.' }));
      return box;
    }

    m.settings.forEach((s, i) => {
      const row = h('div', { class: 'mtr', 'data-type': s.t, 'data-name': s.n, title: s.n, style: {
        position: 'relative', display: 'flex', alignItems: 'center', gap: '10px', minHeight: s.t === 'multi' ? '0' : '34px',
        padding: s.t === 'multi' ? '8px 16px 9px' : '0 16px', borderBottom: i === m.settings.length - 1 ? '0' : '1px solid var(--line)',
        overflow: 'hidden', cursor: s.t === 'multi' ? 'default' : 'pointer', userSelect: 'none', flexDirection: s.t === 'multi' ? 'column' : 'row',
        alignItems: s.t === 'multi' ? 'stretch' : 'center',
      } });
      const fill = h('div', { style: { position: 'absolute', left: '0', top: '0', bottom: '0', width: '0%', background: 'var(--panel-2)', transition: 'width .12s', pointerEvents: 'none' } });
      const label = h('span', { class: 'ellipsis', title: s.n, style: { position: 'relative', flex: '1', minWidth: '0', fontSize: '12px', color: 'var(--dim)' }, text: s.n });
      const val = h('span', { class: 'mono ellipsis', style: { position: 'relative', flex: '0 0 auto', maxWidth: '110px', fontSize: '11px', color: 'var(--text)', textAlign: 'right' } });
      row.append(fill, label, val);

      if (s.t === 'num') {
        const paint = () => {
          const v = window.Core.getVal(m, s);
          fill.style.width = pct(s, v) + '%';
          val.textContent = window.Core.fmt(s, v);
        };
        const setFromX = (clientX) => {
          const r = row.getBoundingClientRect();
          const k = Math.max(0.0001, (clientX - r.left) / r.width);
          const lo = Math.min(s.min, s.max), hi = Math.max(s.max, s.min);
          window.Core.setVal(m, s, window.Core.clampNum(s, lo + k * (hi - lo)));
          paint();
        };
        let drag = false;
        row.addEventListener('pointerdown', (e) => { drag = true; row.setPointerCapture && row.setPointerCapture(e.pointerId); setFromX(e.clientX); opts.onChange && opts.onChange(); });
        row.addEventListener('pointermove', (e) => { if (drag) { setFromX(e.clientX); } });
        row.addEventListener('pointerup', () => { drag = false; });
        row.addEventListener('pointercancel', () => { drag = false; });
        paint();
      } else if (s.t === 'bool') {
        const paint = () => {
          const v = !!window.Core.getVal(m, s);
          fill.style.width = v ? '100%' : '0%';
          fill.style.background = v ? 'color-mix(in srgb, var(--accent) 18%, transparent)' : 'transparent';
          val.textContent = v ? 'вкл' : 'выкл';
          val.style.color = v ? 'var(--accent)' : 'var(--faint)';
          label.style.color = v ? 'var(--text)' : 'var(--dim)';
        };
        row.addEventListener('click', (e) => { e.stopPropagation(); window.Core.setVal(m, s, !window.Core.getVal(m, s)); paint(); opts.onChange && opts.onChange(); });
        paint();
      } else if (s.t === 'mode') {
        const paint = () => {
          const v = window.Core.getVal(m, s);
          const idx = Math.max(0, s.opts.indexOf(v));
          fill.style.width = (s.opts.length > 1 ? (idx / (s.opts.length - 1)) * 100 : 100) + '%';
          val.textContent = v + '  ›';
        };
        const cycle = (dir) => {
          const v = window.Core.getVal(m, s);
          const idx = s.opts.indexOf(v);
          window.Core.setVal(m, s, s.opts[(idx + dir + s.opts.length) % s.opts.length]);
          paint(); opts.onChange && opts.onChange();
        };
        row.addEventListener('click', (e) => { e.stopPropagation(); cycle(1); });
        row.addEventListener('contextmenu', (e) => { e.preventDefault(); e.stopPropagation(); cycle(-1); });
        paint();
      } else if (s.t === 'multi') {
        fill.style.display = 'none';
        label.style.flex = '0 0 auto';
        val.style.display = 'none';
        const chips = h('div', { style: { position: 'relative', display: 'flex', flexWrap: 'wrap', gap: '5px' } });
        const paint = () => {
          const v = window.Core.getVal(m, s);
          chips.replaceChildren();
          s.opts.forEach((o, k) => {
            const c = h('button', { class: 'chip' + (v[k] ? ' on' : ''), type: 'button', text: o, style: { height: '22px', fontSize: '11px', padding: '0 9px' } });
            c.addEventListener('click', (e) => { e.stopPropagation(); v[k] = !v[k]; window.Core.setVal(m, s, v); paint(); opts.onChange && opts.onChange(); });
            chips.append(c);
          });
        };
        paint();
        row.append(chips);
      } else if (s.t === 'color') {
        const sw = h('span', { style: { position: 'relative', width: '14px', height: '14px', borderRadius: '4px', flex: '0 0 14px', border: '1px solid var(--line-strong)' } });
        const input = h('input', { type: 'color', 'aria-label': s.n, style: { position: 'absolute', opacity: '0', width: '1px', height: '1px', pointerEvents: 'none' } });
        const paint = () => {
          const v = window.Core.getVal(m, s);
          sw.style.background = v;
          input.value = v;
          fill.style.width = '100%';
          fill.style.background = 'color-mix(in srgb, ' + v + ' 14%, transparent)';
          val.textContent = String(v).toUpperCase();
        };
        input.addEventListener('input', () => { window.Core.setVal(m, s, input.value); paint(); opts.onChange && opts.onChange(); });
        row.addEventListener('click', (e) => { e.stopPropagation(); input.click(); });
        val.before(sw, input);
        paint();
      } else {
        fill.style.display = 'none';
        val.textContent = String(window.Core.getVal(m, s));
      }
      box.append(row);
    });
    return box;
  };

  // ---------------------------------------------------------------- flat settings (label left, control right)
  U.flatSettings = (m, opts = {}) => {
    const box = h('div');
    if (!m.settings.length) {
      box.append(h('div', { style: { padding: '18px 16px', color: 'var(--faint)', fontSize: '12px' }, text: 'У этого модуля нет настроек.' }));
      return box;
    }
    m.settings.forEach((s, i) => {
      const row = h('div', { style: {
        display: 'flex', alignItems: 'center', gap: '12px', minHeight: '34px', padding: s.t === 'multi' ? '8px 16px 9px' : '5px 16px',
        borderBottom: i === m.settings.length - 1 ? '0' : '1px solid var(--line)', flexDirection: s.t === 'multi' ? 'column' : 'row',
        alignItems: s.t === 'multi' ? 'stretch' : 'center',
      } });
      const label = h('span', { class: 'ellipsis', title: s.n, style: { flex: '1', minWidth: '0', fontSize: '12px', color: 'var(--dim)' }, text: s.n });
      row.append(label);
      if (s.t === 'num') {
        const v = window.Core.getVal(m, s);
        const lo = Math.min(s.min, s.max), hi = Math.max(s.max, s.min);
        const valEl = h('span', { class: 'mono', style: { flex: '0 0 auto', minWidth: '46px', maxWidth: '84px', textAlign: 'right', fontSize: '11px', color: 'var(--text)' }, text: window.Core.fmt(s, v) });
        const input = h('input', { class: 'range', type: 'range', min: lo, max: hi, step: s.step || 1, value: v, 'aria-label': s.n });
        input.style.cssText = 'flex:0 0 124px;width:124px';
        input.style.setProperty('--p', pct(s, v) + '%');
        input.addEventListener('input', () => {
          const nv = window.Core.clampNum(s, Number(input.value));
          window.Core.setVal(m, s, nv);
          input.style.setProperty('--p', pct(s, nv) + '%');
          valEl.textContent = window.Core.fmt(s, nv);
          opts.onChange && opts.onChange();
        });
        row.append(input, valEl);
      } else if (s.t === 'bool') {
        const ctl = h('span', { style: { display: 'flex', flex: '0 0 auto' } });
        const paint = () => ctl.replaceChildren(W.switchEl(window.Core.getVal(m, s), (x) => { window.Core.setVal(m, s, x); label.style.color = x ? 'var(--text)' : 'var(--dim)'; opts.onChange && opts.onChange(); }));
        paint(); row.append(ctl);
      } else if (s.t === 'mode') {
        if (s.opts.length <= 3) {
          const seg = h('div', { style: { display: 'flex', flex: '0 0 auto', width: '152px', border: '1px solid var(--line)', borderRadius: '6px', overflow: 'hidden' } });
          const paint = () => {
            seg.replaceChildren();
            s.opts.forEach(o => {
              const active = window.Core.getVal(m, s) === o;
              const b = h('button', { type: 'button', style: {
                flex: '1', height: '26px', border: '0', cursor: 'pointer', fontSize: '11px', fontWeight: '500', padding: '0 4px',
                background: active ? 'var(--text)' : 'transparent', color: active ? 'var(--bg)' : 'var(--dim)',
              }, text: o });
              b.addEventListener('click', () => { window.Core.setVal(m, s, o); paint(); opts.onChange && opts.onChange(); });
              seg.append(b);
            });
          };
          paint(); row.append(seg);
        } else {
          row.append(W.select(s, m, { host: window.Core._host, width: '152px', onChange: opts.onChange }));
        }
      } else if (s.t === 'multi') {
        const v = window.Core.getVal(m, s);
        const chips = h('div', { style: { display: 'flex', flexWrap: 'wrap', gap: '5px' } });
        const paint = () => {
          chips.replaceChildren();
          s.opts.forEach((o, k) => {
            const c = h('button', { class: 'chip' + (v[k] ? ' on' : ''), type: 'button', text: o, style: { height: '22px', fontSize: '11px', padding: '0 9px' } });
            c.addEventListener('click', () => { v[k] = !v[k]; window.Core.setVal(m, s, v); paint(); opts.onChange && opts.onChange(); });
            chips.append(c);
          });
        };
        paint(); row.append(chips);
      } else if (s.t === 'color') {
        const v = window.Core.getVal(m, s);
        const sw = h('span', { style: { width: '16px', height: '16px', borderRadius: '4px', border: '1px solid var(--line-strong)', background: v, flex: '0 0 16px' } });
        const hex = h('span', { class: 'mono', style: { fontSize: '11px', color: 'var(--dim)' }, text: String(v).toUpperCase() });
        const input = h('input', { type: 'color', value: v, 'aria-label': s.n, style: { position: 'absolute', opacity: '0', width: '1px', height: '1px', pointerEvents: 'none' } });
        input.addEventListener('input', () => { window.Core.setVal(m, s, input.value); sw.style.background = input.value; hex.textContent = input.value.toUpperCase(); opts.onChange && opts.onChange(); });
        row.addEventListener('click', () => input.click());
        row.style.cursor = 'pointer';
        row.append(sw, hex, input);
      } else {
        row.append(h('span', { class: 'mono', style: { fontSize: '11px', color: 'var(--dim)' }, text: String(window.Core.getVal(m, s)) }));
      }
      box.append(row);
    });
    return box;
  };

  // ---------------------------------------------------------------- helpers
  U.sectionsBtn = (host, style) => {
    const b = h('button', { class: 'btn ghost', type: 'button', style: Object.assign({ height: '28px' }, style || {}) }, 'Разделы');
    b.addEventListener('click', () => window.R.pagesModal(host, 'configs'));
    return b;
  };

  /** Module settings inside a floating window (for layouts where settings open on demand). */
  U.openSettingsWin = (host, m, pos, onChange) => {
    const body = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto' } });
    body.append(h('div', { style: { color: 'var(--dim)', fontSize: '11px', lineHeight: '1.5', padding: '10px 16px 6px' }, text: m.desc }));
    body.append(U.meterSettings(m, { onChange }));
    return host.win({
      title: m.name, icon: W.ic(), x: (pos && pos.x) != null ? pos.x : 600, y: (pos && pos.y) != null ? pos.y : 80,
      w: (pos && pos.w) || 300, h: (pos && pos.h) || 380, bodyEl: body,
      headExtra: W.switchEl(window.Core.isOn(m), (v) => { window.Core.toggle(m, host, v); onChange && onChange(); }),
      onClose: () => { host._sw = null; },
    });
  };

  /** Stats line "N / M включено". */
  U.stats = () => window.LW.stats();

  /** Small header built from parts: [title, subtitle, ...] with right side slot. */
  U.bar = (leftNodes, rightNodes, style) => {
    const bar = h('div', { style: Object.assign({ display: 'flex', alignItems: 'center', gap: '12px', padding: '0 16px', borderBottom: '1px solid var(--line)', flex: '0 0 auto' }, style || { height: '48px' }) },
      h('div', { style: { display: 'flex', alignItems: 'center', gap: '10px', flex: '1', minWidth: '0' } }, ...[].concat(leftNodes)),
      h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', flex: '0 0 auto' } }, ...[].concat(rightNodes)));
    return bar;
  };
})();
