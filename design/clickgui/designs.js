/* Дизайны ClickGUI «Папки». Каждый — самостоятельная витрина на экран 960×540:
   свои классы, своя типографика, общие только данные. */
(() => {
  const data = window.DG_DATA;
  const D = [];

  // ------------------------------------------------------------ общие мелочи
  const el = (tag, cls, text) => {
    const e = document.createElement(tag);
    if (cls) e.className = cls;
    if (text != null) e.textContent = text;
    return e;
  };
  const SVG = {
    search: '<svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.7" stroke-linecap="round"><circle cx="10.8" cy="10.8" r="6.4"/><path d="M15.6 15.6L20 20"/></svg>',
    gear: '<svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="3.1"/><path d="M19.4 15a1.7 1.7 0 0 0 .34 1.87l.06.06a2 2 0 1 1-2.83 2.83l-.06-.06a1.7 1.7 0 0 0-1.87-.34 1.7 1.7 0 0 0-1 1.56V21a2 2 0 1 1-4 0v-.1a1.7 1.7 0 0 0-1.11-1.56 1.7 1.7 0 0 0-1.87.34l-.06.06a2 2 0 1 1-2.83-2.83l.06-.06a1.7 1.7 0 0 0 .34-1.87 1.7 1.7 0 0 0-1.56-1H3a2 2 0 1 1 0-4h.1A1.7 1.7 0 0 0 4.66 8.9a1.7 1.7 0 0 0-.34-1.87l-.06-.06a2 2 0 1 1 2.83-2.83l.06.06a1.7 1.7 0 0 0 1.87.34h.08A1.7 1.7 0 0 0 10.66 3V3a2 2 0 1 1 4 0v.1a1.7 1.7 0 0 0 1 1.56 1.7 1.7 0 0 0 1.87-.34l.06-.06a2 2 0 1 1 2.83 2.83l-.06.06a1.7 1.7 0 0 0-.34 1.87v.08a1.7 1.7 0 0 0 1.56 1H21a2 2 0 1 1 0 4h-.1a1.7 1.7 0 0 0-1.5 1z"/></svg>',
    x: '<svg width="13" height="13" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round"><path d="M5 5l14 14M19 5L5 19"/></svg>',
    cats: {
      COMBAT: '<svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round"><path d="M4 4l12 12"/><path d="M20 4L8 16"/><path d="M4.5 15.5l4 4"/><path d="M19.5 15.5l-4 4"/></svg>',
      MOVEMENT: '<svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round"><path d="M5 6l6 6-6 6"/><path d="M13 6l6 6-6 6"/></svg>',
      VISUALS: '<svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round"><path d="M2.2 12s3.6-6.5 9.8-6.5S21.8 12 21.8 12s-3.6 6.5-9.8 6.5S2.2 12 2.2 12z"/><circle cx="12" cy="12" r="2.9"/></svg>',
      PLAYER: '<svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="8" r="3.6"/><path d="M4.6 20c.9-3.6 4-5.6 7.4-5.6s6.5 2 7.4 5.6"/></svg>',
      CLIENT: '<svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round"><path d="M12 3l8 4.5v9L12 21l-8-4.5v-9L12 3z"/><path d="M4 7.5l8 4.5 8-4.5"/><path d="M12 12v9"/></svg>',
    },
  };
  const bindName = (b) => !b ? '' : b === 'M2' ? 'СКМ' : b === 'M3' ? 'боковая' : b;
  const fmt = (o, v) => {
    const s = String(v);
    return s + (o.u ? (o.u === '%' || o.u === '°' ? o.u : ' ' + o.u) : '');
  };
  const pct = (o, v) => Math.max(0, Math.min(100, ((v - o.min) / ((o.max - o.min) || 1)) * 100));
  const clamp = (o, v) => Math.max(Math.min(o.min, o.max), Math.min(Math.max(o.min, o.max), v));

  /** Переключатель: класс .sw, клик не всплывает на карточку. */
  function sw(cls, on, onChange) {
    const b = el('button', 'sw' + (cls ? ' ' + cls : ''));
    b.type = 'button';
    b.setAttribute('role', 'switch');
    b.setAttribute('aria-checked', String(!!on));
    if (on) b.classList.add('on');
    b.addEventListener('click', (e) => {
      e.stopPropagation();
      const next = !b.classList.contains('on');
      b.classList.toggle('on', next);
      b.setAttribute('aria-checked', String(next));
      onChange(next);
    });
    return b;
  }

  /**
   * Строки-шкалы модуля. cb.onChange() — что обновить вокруг (не пересоздавая строки).
   * Цвета, наборы и длинные списки режимов показаны наглядно.
   */
  function meters(mod, api, cb) {
    const box = el('div', 'st');
    mod.s.forEach((o) => {
      const row = el('div', 'st-row');
      row.dataset.type = o.t;
      row.dataset.name = o.n;
      const fill = el('span', 'st-fill');
      const name = el('span', 'st-name', o.n);
      const val = el('span', 'st-val');
      row.append(fill, name, val);

      if (o.t === 'num') {
        const paint = () => { fill.style.width = pct(o, o.v) + '%'; val.textContent = fmt(o, o.v); };
        const fromX = (x) => {
          const r = row.getBoundingClientRect();
          const k = Math.max(0, Math.min(1, (x - r.left) / r.width));
          o.v = clamp(o, Math.round((o.min + k * (o.max - o.min)) * 100) / 100);
          paint(); cb.onChange && cb.onChange();
        };
        row.addEventListener('pointerdown', (e) => { if (e.button) return; row.setPointerCapture && row.setPointerCapture(e.pointerId); fromX(e.clientX); row._d = true; });
        row.addEventListener('pointermove', (e) => { if (row._d) fromX(e.clientX); });
        const stop = () => { row._d = false; };
        row.addEventListener('pointerup', stop);
        row.addEventListener('pointercancel', stop);
        paint();
      } else if (o.t === 'bool') {
        const paint = () => {
          row.classList.toggle('on', !!o.v);
          fill.style.width = o.v ? '100%' : '0%';
          val.textContent = o.v ? 'вкл' : 'выкл';
        };
        row.addEventListener('click', () => { o.v = !o.v; paint(); cb.onChange && cb.onChange(); api.toast(mod.n + ': ' + o.n + (o.v ? ' — вкл' : ' — выкл')); });
        paint();
      } else if (o.t === 'mode') {
        const paint = () => {
          const i = Math.max(0, o.opts.indexOf(o.v));
          fill.style.width = (o.opts.length > 1 ? (i / (o.opts.length - 1)) * 100 : 100) + '%';
          val.textContent = o.v;
        };
        row.addEventListener('click', () => {
          const i = o.opts.indexOf(o.v);
          o.v = o.opts[(i + 1) % o.opts.length];
          paint(); cb.onChange && cb.onChange();
        });
        paint();
      } else if (o.t === 'multi') {
        row.classList.add('is-off');
        fill.remove(); val.remove();
        name.className = 'st-name st-name-top';
        const chips = el('div', 'st-chips');
        const cur = new Set(o.v || []);
        o.opts.forEach((op) => {
          const c = el('button', 'st-chip' + (cur.has(op) ? ' on' : ''), op);
          c.type = 'button';
          c.addEventListener('click', (e) => { e.stopPropagation(); if (cur.has(op)) cur.delete(op); else cur.add(op); c.classList.toggle('on', cur.has(op)); cb.onChange && cb.onChange(); });
          chips.append(c);
        });
        row.append(chips);
      }
      box.append(row);
    });
    return box;
  }

  const listMods = (st) => {
    const q = st.q.trim().toLowerCase();
    return data.mods[st.cat].filter(m => !q || m.n.toLowerCase().includes(q) || m.d.toLowerCase().includes(q) || m.s.some(s => s.n.toLowerCase().includes(q)));
  };

  // ===================================================================== 1 · ТИХИЙ
  D.push({
    id: 'quiet', name: 'Тихий',
    about: 'Тихий: один акцент, тонкие линии вместо рамок, настройки — спокойной колонкой справа. Швейцарская сетка, минимум украшений.',
    mount(gui, api) {
      const st = api.state;
      const root = el('div', 'tq');
      const head = el('div', 'tq-head');
      head.append(el('span', 'tq-mark'));
      head.append(el('b', 'tq-brand', 'Zombie'));
      const search = el('label', 'tq-search');
      search.innerHTML = SVG.search;
      const input = el('input');
      input.type = 'search';
      input.placeholder = 'Поиск...';
      input.setAttribute('aria-label', 'Поиск');
      search.append(input);
      input.value = st.q;
      const gear = el('button', 'tq-gear');
      gear.type = 'button';
      gear.innerHTML = SVG.gear;
      gear.setAttribute('aria-label', 'Настройки');
      head.append(search, gear);

      const tabs = el('div', 'tq-tabs');
      const bg = el('div', 'tq-gridwrap');
      const cards = el('div', 'tq-cards');
      bg.append(cards);
      const side = el('aside', 'tq-side');
      root.append(head, tabs, bg, side);
      gui.append(root);

      const sideHead = el('div', 'tq-side-head');
      const sideBody = el('div', 'tq-side-body');
      side.append(sideHead, sideBody);

      const modOf = (n) => data.mods[st.cat].find(m => m.n === n) || data.mods.VISUALS.find(m => m.n === n);
      const onMods = () => data.mods[st.cat].filter(m => st.enabled.has(m.n)).length;

      function paintTabs() {
        tabs.replaceChildren();
        data.cats.forEach((c, i) => {
          const t = el('button', 'tq-tab' + (c.id === st.cat ? ' on' : ''));
          t.type = 'button';
          t.innerHTML = SVG.cats[c.id];
          t.append(document.createTextNode(c.name));
          t.title = 'Клавиша ' + (i + 1);
          t.addEventListener('click', () => { st.cat = c.id; st.open = ''; api.setOpen(''); render(); });
          tabs.append(t);
        });
      }

      function paintCards() {
        cards.replaceChildren();
        listMods(st).forEach((m) => {
          const card = el('div', 'tq-card' + (st.enabled.has(m.n) ? ' is-on' : '') + (st.open === m.n ? ' is-open' : ''));
          card.dataset.mod = m.n;
          card.tabIndex = -1;
          const top = el('div', 'tq-card-top');
          top.append(el('span', 'tq-name trunc', m.n), sw('sm', st.enabled.has(m.n), (v) => {
            if (v) st.enabled.add(m.n); else st.enabled.delete(m.n);
            card.classList.toggle('is-on', v);
            paintSideSwitch();
            api.toast(m.n + (v ? ' включён' : ' выключен'));
          }));
          card.append(top, el('span', 'tq-desc', m.d));
          const foot = el('div', 'tq-foot');
          if (m.b) foot.append(el('span', 'tq-key', bindName(m.b)));
          card.append(foot);
          card.addEventListener('click', (e) => { if (e.target.closest('.sw')) return; openMod(m.n); });
          cards.append(card);
        });
        if (!listMods(st).length) cards.append(el('div', 'tq-desc', 'Ничего не нашлось.'));
      }

      function paintSideSwitch() {
        const swEl = sideHead.querySelector('.sw');
        if (!swEl || !st.open) return;
        const on = st.enabled.has(st.open);
        swEl.classList.toggle('on', on);
        swEl.setAttribute('aria-checked', String(on));
      }

      function paintSide() {
        root.classList.remove('has-side');
        if (!st.open) { side.hidden = true; return; }
        const m = modOf(st.open);
        if (!m) { side.hidden = true; return; }
        side.hidden = false;
        root.classList.add('has-side');
        sideHead.replaceChildren();
        const top = el('div', 'tq-side-top');
        top.append(el('b', 'tq-side-name trunc', m.n), sw('sm', st.enabled.has(m.n), (v) => {
          if (v) st.enabled.add(m.n); else st.enabled.delete(m.n);
          paintCards(); api.toast(m.n + (v ? ' включён' : ' выключен'));
        }));
        const x = el('button', 'tq-x');
        x.type = 'button';
        x.innerHTML = SVG.x;
        x.setAttribute('aria-label', 'Закрыть');
        x.addEventListener('click', () => { st.open = ''; api.setOpen(''); render(); });
        top.append(x);
        const sub = el('div', 'tq-side-sub');
        sub.append(el('span', '', m.b ? 'биндится: ' + bindName(m.b) : 'без бинда'));
        sideHead.append(top, sub);
        sideBody.replaceChildren();
        sideBody.append(meters(m, api, { onChange: () => {} }));
      }

      function paint() {
        if (st.open && !listMods(st).some(m => m.n === st.open)) st.open = '';
        paintTabs(); paintCards(); paintSide();
      }
      function openMod(n) { st.open = st.open === n ? '' : n; api.setOpen(st.open); paint(); api.toast(st.open ? modOf(st.open).n + ': ' + modOf(st.open).s.length + ' настроек' : 'панель закрыта'); }
      function render() { paint(); }

      input.addEventListener('input', () => {
        st.q = input.value;
        const low = st.q.trim().toLowerCase();
        if (low && !data.mods[st.cat].some(m => m.n.toLowerCase().includes(low) || m.d.toLowerCase().includes(low) || m.s.some(s => s.n.toLowerCase().includes(low)))) {
          const other = data.cats.find(c => data.mods[c.id].some(m => m.n.toLowerCase().includes(low) || m.d.toLowerCase().includes(low) || m.s.some(s => s.n.toLowerCase().includes(low))));
          if (other) st.cat = other.id;
        }
        paint();
      });
      document.addEventListener('keydown', onKey);
      function onKey(e) {
        if (e.ctrlKey || e.metaKey || e.altKey) return;
        const tag = (e.target && e.target.tagName) || '';
        if (tag === 'INPUT' || tag === 'TEXTAREA') return;
        if (e.key === '/' ) { e.preventDefault(); input.focus(); input.select(); return; }
        const n = Number(e.key);
        if (n >= 1 && n <= data.cats.length) { st.cat = data.cats[n - 1].id; st.open = ''; render(); return; }
        if (e.key === 'Escape' && st.open) { st.open = ''; api.setOpen(''); render(); }
      }
      render();
      return () => document.removeEventListener('keydown', onKey);
    },
  });

  // ===================================================================== 2 · РЕЕСТР
  D.push({
    id: 'registry', name: 'Реестр',
    about: 'Реестр: индекс папок слева, плотный список модулей строками, машинный моно-шрифт, шкалы — тонкая линия с бегунком, ни одного закругления.',
    mount(gui, api) {
      const st = api.state;
      const root = el('div', 'rg');
      const idx = el('aside', 'rg-idx');
      const brand = el('div', 'rg-brand');
      brand.innerHTML = '<i></i>Zombie';
      idx.append(brand);
      const idxFoot = el('div', 'rg-idx-foot');
      idxFoot.innerHTML = 'clickgui<br>папки / реестр';
      idx.append(idxFoot);
      const main = el('section', 'rg-main');
      const top = el('div', 'rg-top');
      const title = el('span', 'rg-title');
      const hr = el('span', 'rg-hr');
      const search = el('label', 'rg-search');
      search.innerHTML = SVG.search;
      const input = el('input');
      input.type = 'search';
      input.placeholder = 'Поиск...';
      input.setAttribute('aria-label', 'Поиск');
      search.append(input);
      input.value = st.q;
      const gear = el('button', 'rg-gear');
      gear.type = 'button';
      gear.innerHTML = SVG.gear;
      gear.setAttribute('aria-label', 'Настройки');
      top.append(title, hr, search, gear);
      const list = el('div', 'rg-list');
      main.append(top, list);
      const ins = el('aside', 'rg-ins');
      const insHead = el('div', 'rg-ins-head');
      const insBody = el('div', 'rg-ins-body');
      ins.append(insHead, insBody);
      root.append(idx, main, ins);
      gui.append(root);

      const modOf = (n) => data.mods[st.cat].find(m => m.n === n);
      const stOf = (m) => m.s || m;

      // ---------- настройки в стиле «Реестр»: подпись моно-капсом, значение, под ним линия-шкала
      function registrySettings(mod) {
        const box = el('div', '');
        mod.s.forEach((o) => {
          if (o.t === 'multi') {
            const b = el('div', 'rg-row');
            b.dataset.type = 'multi';
            const l = el('div', 'rg-set-l');
            l.append(el('span', 'rg-set-n', o.n), el('span', 'rg-set-v', ''));
            const chips = el('div', 'rg-chips');
            const cur = new Set(o.v || []);
            o.opts.forEach((op) => {
              const c = el('button', 'rg-chip' + (cur.has(op) ? ' on' : ''), op);
              c.type = 'button';
              c.addEventListener('click', (e) => { e.stopPropagation(); if (cur.has(op)) cur.delete(op); else cur.add(op); c.classList.toggle('on', cur.has(op)); });
              chips.append(c);
            });
            b.append(l, chips);
            box.append(b);
            return;
          }
          if (o.t === 'color') {
            const b = el('div', 'rg-row');
            b.dataset.type = 'color';
            const l = el('div', 'rg-set-l');
            const v = el('span', 'rg-set-v');
            const sws = el('i', 'rg-sw');
            sws.style.background = o.v || '#7FD8FF';
            v.append(sws, document.createTextNode(String(o.v || '#7FD8FF').toUpperCase()));
            l.append(el('span', 'rg-set-n', o.n), v);
            b.append(l);
            box.append(b);
            return;
          }
          const row = el('div', 'rg-row');
          row.dataset.type = o.t;
          const l = el('div', 'rg-set-l');
          const v = el('span', 'rg-set-v');
          l.append(el('span', 'rg-set-n', o.n), v);
          row.append(l);
          if (o.t === 'num') {
            const bar = el('div', 'rg-bar');
            const fill = el('i');
            bar.append(fill);
            row.append(bar);
            const paint = () => { v.textContent = fmt(o, o.v); fill.style.width = pct(o, o.v) + '%'; };
            const fromX = (x) => {
              const r = row.getBoundingClientRect();
              const k = Math.max(0, Math.min(1, (x - r.left) / r.width));
              o.v = clamp(o, Math.round((o.min + k * (o.max - o.min)) * 100) / 100);
              paint();
            };
            row.addEventListener('pointerdown', (e) => { if (e.button) return; row.setPointerCapture && row.setPointerCapture(e.pointerId); fromX(e.clientX); row._d = true; });
            row.addEventListener('pointermove', (e) => { if (row._d) fromX(e.clientX); });
            row.addEventListener('pointerup', () => { row._d = false; });
            row.addEventListener('pointercancel', () => { row._d = false; });
            paint();
          } else if (o.t === 'bool') {
            const paint = () => { row.classList.toggle('on', !!o.v); v.textContent = o.v ? 'on' : 'off'; };
            row.addEventListener('click', () => { o.v = !o.v; paint(); api.toast(mod.n + ': ' + o.n + (o.v ? ' — вкл' : ' — выкл')); });
            paint();
          } else if (o.t === 'mode') {
            v.textContent = o.v;
            row.addEventListener('click', () => { const i = o.opts.indexOf(o.v); o.v = o.opts[(i + 1) % o.opts.length]; v.textContent = o.v; });
          }
          box.append(row);
        });
        return box;
      }

      function paintIdx() {
        idx.querySelectorAll('.rg-cat').forEach(n => n.remove());
        const first = idx.querySelector('.rg-idx-foot');
        data.cats.forEach((c, i) => {
          const b = el('button', 'rg-cat' + (c.id === st.cat ? ' on' : ''));
          b.type = 'button';
          b.append(el('b', '', '0' + (i + 1)), el('span', '', c.name));
          b.addEventListener('click', () => { st.cat = c.id; st.open = ''; api.setOpen(''); render(); });
          idx.insertBefore(b, first);
        });
      }

      function paintList() {
        list.replaceChildren();
        listMods(st).forEach((m) => {
          const row = el('div', 'rg-mod' + (st.enabled.has(m.n) ? ' is-on' : '') + (st.open === m.n ? ' is-open' : ''));
          row.dataset.mod = m.n;
          row.append(el('span', 'rg-mod-n', m.n), el('span', 'rg-mod-d', m.d));
          row.append(el('span', 'rg-mod-b', m.b ? bindName(m.b) : ''));
          row.append(sw('', st.enabled.has(m.n), (v) => {
            if (v) st.enabled.add(m.n); else st.enabled.delete(m.n);
            row.classList.toggle('is-on', v);
            paintInsHead();
            api.toast(m.n + (v ? ' включён' : ' выключен'));
          }));
          row.addEventListener('click', (e) => { if (e.target.closest('.sw')) return; openMod(m.n); });
          list.append(row);
        });
        if (!listMods(st).length) list.append(el('div', 'rg-mod-d', '  ничего не нашлось'));
      }

      function paintInsHead() {
        const m = st.open ? modOf(st.open) : null;
        if (insHead._m !== (m && m.n)) { insHead._m = m && m.n; insHead.replaceChildren(); }
        const swEl = insHead.querySelector('.sw');
        if (swEl && m) {
          swEl.classList.toggle('on', st.enabled.has(m.n));
          swEl.setAttribute('aria-checked', String(st.enabled.has(m.n)));
        }
      }

      function paintIns() {
        const m = st.open ? modOf(st.open) : null;
        if (!m) { ins.hidden = true; insHead._m = null; return; }
        ins.hidden = false;
        insHead.replaceChildren();
        insHead._m = m.n;
        const meta = el('div', 'rg-ins-meta');
        meta.append(el('span', '', data.cats.find(c => c.id === st.cat).name + ' / ' + m.n));
        const x = el('button', '', 'закрыть');
        x.type = 'button';
        x.addEventListener('click', () => { st.open = ''; api.setOpen(''); render(); });
        meta.append(x);
        const nm = el('div', 'rg-ins-name', m.n);
        insHead.append(meta, nm, el('div', 'rg-ins-desc', m.d));
        insBody.replaceChildren();
        insBody.append(registrySettings(m));
        insBody.scrollTop = 0;
      }

      function paint() {
        if (st.open && !modOf(st.open)) st.open = '';
        title.innerHTML = '';
        title.append(document.createTextNode(data.cats.find(c => c.id === st.cat).name));
        title.append(el('em', '', ' · ' + listMods(st).length));
        paintIdx(); paintList(); paintIns();
      }
      function openMod(n) { st.open = st.open === n ? '' : n; api.setOpen(st.open); paint(); }
      function render() { paint(); }

      input.addEventListener('input', () => {
        st.q = input.value;
        const low = st.q.trim().toLowerCase();
        const hitC = (c) => data.mods[c.id].some(m => m.n.toLowerCase().includes(low) || m.d.toLowerCase().includes(low) || m.s.some(x => x.n.toLowerCase().includes(low)));
        if (low && !hitC(data.cats.find(c => c.id === st.cat))) {
          const other = data.cats.find(hitC);
          if (other) st.cat = other.id;
        }
        paint();
      });
      document.addEventListener('keydown', onKey);
      function onKey(e) {
        if (e.ctrlKey || e.metaKey || e.altKey) return;
        const tag = (e.target && e.target.tagName) || '';
        if (tag === 'INPUT' || tag === 'TEXTAREA') return;
        if (e.key === '/') { e.preventDefault(); input.focus(); input.select(); return; }
        const n = Number(e.key);
        if (n >= 1 && n <= data.cats.length) { st.cat = data.cats[n - 1].id; st.open = ''; render(); return; }
        if (e.key === 'Escape' && st.open) { st.open = ''; api.setOpen(''); render(); }
      }
      render();
      return () => document.removeEventListener('keydown', onKey);
    },
  });

  // ===================================================================== 3 · ПЛИТКА
  D.push({
    id: 'tile', name: 'Плитка',
    about: 'Плитка: категории — плитки слева, модули строками, настройки раскрываются прямо под модулем и листаются вместе со списком. Настоящая аккордеон-раскладка.',
    mount(gui, api) {
      const st = api.state;
      const root = el('div', 'tl');
      const top = el('div', 'tl-top');
      const mark = el('span', 'tl-mark');
      const search = el('label', 'tl-search');
      search.innerHTML = SVG.search;
      const input = el('input');
      input.type = 'search';
      input.placeholder = 'Поиск...';
      input.setAttribute('aria-label', 'Поиск');
      search.append(input);
      input.value = st.q;
      const gear = el('button', 'tl-gear');
      gear.type = 'button';
      gear.innerHTML = SVG.gear;
      gear.setAttribute('aria-label', 'Настройки');
      top.append(mark, el('b', 'tl-brand', 'Zombie'), search, gear);
      const body = el('div', 'tl-body');
      const cats = el('aside', 'tl-cats');
      const main = el('div', 'tl-main');
      body.append(cats, main);
      root.append(top, body);
      gui.append(root);

      const modOf = (n) => data.mods[st.cat].find(m => m.n === n);

      function paintCats() {
        cats.replaceChildren();
        data.cats.forEach((c, i) => {
          const b = el('button', 'tl-cat' + (c.id === st.cat ? ' on' : ''));
          b.type = 'button';
          b.innerHTML = SVG.cats[c.id];
          const on = data.mods[c.id].filter(m => st.enabled.has(m.n)).length;
          b.append(el('span', 'n', c.name));
          if (on) b.append(el('em', '', String(on)));
          b.title = 'Клавиша ' + (i + 1);
          b.addEventListener('click', () => { st.cat = c.id; st.open = ''; api.setOpen(''); render(); });
          cats.append(b);
        });
      }

      function paintMain() {
        main.replaceChildren();
        const c = data.cats.find(x => x.id === st.cat);
        const mods = listMods(st);
        const head = el('div', 'tl-head');
        head.append(el('b', '', c.name), el('span', '', mods.length + ' модулей'));
        main.append(head);
        mods.forEach((m) => {
          const open = st.open === m.n;
          const item = el('div', 'tl-item' + (st.enabled.has(m.n) ? ' is-on' : '') + (open ? ' is-open' : ''));
          item.dataset.mod = m.n;
          const row = el('div', 'tl-item-row');
          row.append(el('span', 'tl-item-name', m.n), el('span', 'tl-item-desc', m.d));
          if (m.b) row.append(el('span', 'tl-item-key', bindName(m.b)));
          row.append(el('span', 'tl-item-dot'));
          row.append(sw('sm', st.enabled.has(m.n), (v) => {
            if (v) st.enabled.add(m.n); else st.enabled.delete(m.n);
            item.classList.toggle('is-on', v);
            paintCats();
            api.toast(m.n + (v ? ' включён' : ' выключен'));
          }));
          row.addEventListener('click', (e) => { if (e.target.closest('.sw')) return; openMod(m.n); });
          const ib = el('div', 'tl-item-body');
          if (!open) ib.hidden = true;
          else ib.append(meters(m, api, { onChange: () => {} }));
          item.append(row, ib);
          main.append(item);
        });
        if (!mods.length) main.append(el('div', 'tl-head', 'Ничего не нашлось.'));
      }

      function paint() {
        if (st.open && !modOf(st.open)) st.open = '';
        paintCats(); paintMain();
      }
      function openMod(n) { st.open = st.open === n ? '' : n; api.setOpen(st.open); paint(); }
      function render() { paint(); }

      input.addEventListener('input', () => {
        st.q = input.value;
        const low = st.q.trim().toLowerCase();
        const hitC = (c) => data.mods[c.id].some(m => m.n.toLowerCase().includes(low) || m.d.toLowerCase().includes(low) || m.s.some(x => x.n.toLowerCase().includes(low)));
        if (low && !hitC(data.cats.find(c => c.id === st.cat))) {
          const other = data.cats.find(hitC);
          if (other) st.cat = other.id;
        }
        paint();
      });
      document.addEventListener('keydown', onKey);
      function onKey(e) {
        if (e.ctrlKey || e.metaKey || e.altKey) return;
        const tag = (e.target && e.target.tagName) || '';
        if (tag === 'INPUT' || tag === 'TEXTAREA') return;
        if (e.key === '/') { e.preventDefault(); input.focus(); input.select(); return; }
        const n = Number(e.key);
        if (n >= 1 && n <= data.cats.length) { st.cat = data.cats[n - 1].id; st.open = ''; render(); return; }
        if (e.key === 'Escape' && st.open) { st.open = ''; api.setOpen(''); render(); }
      }
      render();
      return () => document.removeEventListener('keydown', onKey);
    },
  });

  // ===================================================================== 4 · ЛЁН
  D.push({
    id: 'linen', name: 'Лён',
    about: 'Лён: тёплая бумага, оглавление с отточиями и страница модуля как статья — крупный заголовок, описание в абзац, настройки строками формы. Совсем не «кодовый планшет».',
    mount(gui, api) {
      const st = api.state;
      const root = el('div', 'ln');
      const top = el('div', 'ln-top');
      const brand = el('b', 'ln-brand');
      brand.append(document.createTextNode('Zombie'), el('i', '', 'ClickGUI · папки'));
      const search = el('label', 'ln-search');
      search.innerHTML = SVG.search;
      const input = el('input');
      input.type = 'search';
      input.placeholder = 'Поиск...';
      input.setAttribute('aria-label', 'Поиск');
      search.append(input);
      input.value = st.q;
      const gear = el('button', 'ln-gear');
      gear.type = 'button';
      gear.innerHTML = SVG.gear;
      gear.setAttribute('aria-label', 'Настройки');
      top.append(brand, search, gear);
      const nav = el('nav', 'ln-nav');
      const body = el('div', 'ln-body');
      const index = el('div', 'ln-index');
      const indexH = el('div', 'ln-index-h');
      const list = el('div', 'ln-list');
      const indexF = el('div', 'ln-index-f');
      index.append(indexH, list, indexF);
      const article = el('article', 'ln-article');
      const artHead = el('div', 'ln-art-head');
      const artBody = el('div', 'ln-art-body');
      article.append(artHead, artBody);
      body.append(index, article);
      root.append(top, nav, body);
      gui.append(root);

      const modOf = (n) => data.mods[st.cat].find(m => m.n === n);

      function paintNav() {
        nav.replaceChildren();
        data.cats.forEach((c, i) => {
          const t = el('button', 'ln-tab' + (c.id === st.cat ? ' on' : ''));
          t.type = 'button';
          t.append(el('b', '', '0' + (i + 1)), document.createTextNode(c.name));
          t.title = 'Клавиша ' + (i + 1);
          t.addEventListener('click', () => { st.cat = c.id; st.open = ''; api.setOpen(''); render(); });
          nav.append(t);
        });
      }

      function paintList() {
        list.replaceChildren();
        const mods = listMods(st);
        indexH.replaceChildren(el('span', '', data.cats.find(c => c.id === st.cat).name), el('span', '', String(mods.length)));
        mods.forEach((m) => {
          const row = el('div', 'ln-row' + (st.enabled.has(m.n) ? ' is-on' : '') + (st.open === m.n ? ' is-open' : ''));
          row.dataset.mod = m.n;
          row.append(el('span', 'ln-n', m.n), el('span', 'ln-dots'), el('span', 'ln-v', st.enabled.has(m.n) ? 'вкл' : (m.b ? bindName(m.b) : '—')));
          row.addEventListener('click', () => openMod(m.n));
          list.append(row);
        });
        if (!mods.length) list.append(el('div', 'ln-row', el('span', 'ln-n', 'Ничего не нашлось')));
        indexF.textContent = 'бинды: ' + (mods.filter(m => m.b).map(m => m.n + ' — ' + bindName(m.b)).join(', ') || 'нет');
      }

      function linenSettings(mod) {
        const box = el('div', '');
        mod.s.forEach((o) => {
          const row = el('div', 'ln-set');
          row.dataset.type = o.t;
          const l = el('span', 'ln-set-l', o.n);
          row.append(l);
          if (o.t === 'multi') {
            const opts = el('div', 'ln-opts');
            const cur = new Set(o.v || []);
            o.opts.forEach((op) => {
              const c = el('button', 'ln-opt' + (cur.has(op) ? ' on' : ''), op);
              c.type = 'button';
              c.addEventListener('click', (e) => { e.stopPropagation(); if (cur.has(op)) cur.delete(op); else cur.add(op); c.classList.toggle('on', cur.has(op)); });
              opts.append(c);
            });
            row.append(opts);
          } else if (o.t === 'color') {
            const v = el('span', 'ln-set-v');
            const sw = el('i', 'ln-sw');
            sw.style.background = o.v || '#7FD8FF';
            v.append(sw, document.createTextNode(String(o.v || '#7FD8FF').toUpperCase()));
            row.append(v);
          } else if (o.t === 'num') {
            const v = el('span', 'ln-set-v');
            const paint = () => { v.textContent = fmt(o, o.v); };
            const fromX = (x) => {
              const r = row.getBoundingClientRect();
              const k = Math.max(0, Math.min(1, (x - r.left) / r.width));
              o.v = clamp(o, Math.round((o.min + k * (o.max - o.min)) * 100) / 100);
              paint();
            };
            row.addEventListener('pointerdown', (e) => { if (e.button) return; row.setPointerCapture && row.setPointerCapture(e.pointerId); fromX(e.clientX); row._d = true; });
            row.addEventListener('pointermove', (e) => { if (row._d) fromX(e.clientX); });
            row.addEventListener('pointerup', () => { row._d = false; });
            row.addEventListener('pointercancel', () => { row._d = false; });
            row.append(v);
            paint();
          } else if (o.t === 'bool') {
            const v = el('span', 'ln-set-v');
            const paint = () => { row.classList.toggle('on', !!o.v); v.textContent = o.v ? 'включено' : 'выключено'; };
            row.addEventListener('click', () => { o.v = !o.v; paint(); });
            row.append(v);
            paint();
          } else {
            const v = el('span', 'ln-set-v', o.v);
            row.append(v);
            row.addEventListener('click', () => { const i = o.opts.indexOf(o.v); o.v = o.opts[(i + 1) % o.opts.length]; v.textContent = o.v; });
          }
          box.append(row);
        });
        return box;
      }

      function paintArticle() {
        const m = st.open ? modOf(st.open) : null;
        if (!m) { article.hidden = true; return; }
        article.hidden = false;
        artHead.replaceChildren();
        artBody.replaceChildren();
        const k = el('div', 'ln-kicker');
        k.append(el('i'), document.createTextNode(data.cats.find(c => c.id === st.cat).name + ' / ' + m.n));
        const meta = el('div', 'ln-art-meta');
        meta.append(el('b', '', m.b ? bindName(m.b) : 'без бинда'), el('span', '', m.s.length + ' настроек'));
        meta.append(sw('', st.enabled.has(m.n), (v) => {
          if (v) st.enabled.add(m.n); else st.enabled.delete(m.n);
          paintList();
          api.toast(m.n + (v ? ' включён' : ' выключен'));
        }));
        artHead.append(k, el('h1', 'ln-title', m.n), el('p', 'ln-desc', m.d), meta);
        artBody.append(linenSettings(m));
        artBody.scrollTop = 0;
      }

      function paint() {
        if (st.open && !modOf(st.open)) st.open = '';
        paintNav(); paintList(); paintArticle();
      }
      function openMod(n) { st.open = st.open === n ? '' : n; api.setOpen(st.open); paint(); }
      function render() { paint(); }

      input.addEventListener('input', () => {
        st.q = input.value;
        const low = st.q.trim().toLowerCase();
        const hitC = (c) => data.mods[c.id].some(m => m.n.toLowerCase().includes(low) || m.d.toLowerCase().includes(low) || m.s.some(x => x.n.toLowerCase().includes(low)));
        if (low && !hitC(data.cats.find(c => c.id === st.cat))) {
          const other = data.cats.find(hitC);
          if (other) st.cat = other.id;
        }
        paint();
      });
      document.addEventListener('keydown', onKey);
      function onKey(e) {
        if (e.ctrlKey || e.metaKey || e.altKey) return;
        const tag = (e.target && e.target.tagName) || '';
        if (tag === 'INPUT' || tag === 'TEXTAREA') return;
        if (e.key === '/') { e.preventDefault(); input.focus(); input.select(); return; }
        const n = Number(e.key);
        if (n >= 1 && n <= data.cats.length) { st.cat = data.cats[n - 1].id; st.open = ''; render(); return; }
        if (e.key === 'Escape' && st.open) { st.open = ''; api.setOpen(''); render(); }
      }
      render();
      return () => document.removeEventListener('keydown', onKey);
    },
  });

  // ===================================================================== 5 · СТЕКЛО
  D.push({
    id: 'glass', name: 'Стекло',
    about: 'Стекло: жидкое стекло поверх живого фона, крупные радиусы, тёплый блик по кромке, акцент только на включённом. Тот самый материал Interface — «Жидкое стекло 100%».',
    mount(gui, api) {
      const st = api.state;
      const root = el('div', 'gl');
      const aur = el('div', 'gl-aurora');
      aur.innerHTML = '<i class="a1"></i><i class="a2"></i><i class="a3"></i>';
      root.append(aur);
      const win = el('div', 'gl-win gl-glass');
      const side = el('aside', 'gl-side');
      const brand = el('div', 'gl-brand');
      brand.innerHTML = '<i></i>Zombie';
      const gear = el('button', 'gl-gear');
      gear.type = 'button';
      gear.innerHTML = SVG.gear;
      gear.setAttribute('aria-label', 'Настройки');
      side.append(brand, gear);
      const main = el('div', 'gl-main');
      const top = el('div', 'gl-top');
      const search = el('label', 'gl-search');
      search.innerHTML = SVG.search;
      const input = el('input');
      input.type = 'search';
      input.placeholder = 'Поиск...';
      input.setAttribute('aria-label', 'Поиск');
      search.append(input);
      input.value = st.q;
      top.append(search);
      const gridwrap = el('div', 'gl-gridwrap');
      const cards = el('div', 'gl-cards');
      gridwrap.append(cards);
      main.append(top, gridwrap);
      win.append(side, main);
      const sheet = el('aside', 'gl-sheet gl-glass');
      const shHead = el('div', 'gl-sheet-head');
      const shBody = el('div', 'gl-sheet-body');
      sheet.append(shHead, shBody);
      root.append(win, sheet);
      gui.append(root);

      const modOf = (n) => data.mods[st.cat].find(m => m.n === n);

      function paintSide() {
        side.querySelectorAll('.gl-cat').forEach(n => n.remove());
        data.cats.forEach((c, i) => {
          const b = el('button', 'gl-cat' + (c.id === st.cat ? ' on' : ''));
          b.type = 'button';
          b.innerHTML = SVG.cats[c.id];
          b.append(document.createTextNode(c.name));
          b.title = 'Клавиша ' + (i + 1);
          b.addEventListener('click', () => { st.cat = c.id; st.open = ''; api.setOpen(''); render(); });
          side.insertBefore(b, gear);
        });
      }

      function paintCards() {
        cards.replaceChildren();
        listMods(st).forEach((m) => {
          const card = el('div', 'gl-card' + (st.enabled.has(m.n) ? ' is-on' : '') + (st.open === m.n ? ' is-open' : ''));
          card.dataset.mod = m.n;
          const ct = el('div', 'gl-card-top');
          ct.append(el('span', 'gl-name trunc', m.n), sw('sm', st.enabled.has(m.n), (v) => {
            if (v) st.enabled.add(m.n); else st.enabled.delete(m.n);
            card.classList.toggle('is-on', v);
            const swEl = shHead.querySelector('.sw');
            if (swEl && st.open === m.n) { swEl.classList.toggle('on', v); swEl.setAttribute('aria-checked', String(v)); }
            api.toast(m.n + (v ? ' включён' : ' выключен'));
          }));
          card.append(ct, el('span', 'gl-desc', m.d));
          const foot = el('div', 'gl-card-foot');
          if (m.b) foot.append(el('span', 'gl-key', bindName(m.b)));
          card.append(foot);
          card.addEventListener('click', (e) => { if (e.target.closest('.sw')) return; openMod(m.n); });
          cards.append(card);
        });
      }

      function paintSheet() {
        const m = st.open ? modOf(st.open) : null;
        if (!m) { sheet.hidden = true; return; }
        sheet.hidden = false;
        shHead.replaceChildren();
        const t = el('div', 'gl-sheet-top');
        t.append(el('b', 'gl-sheet-name trunc', m.n));
        t.append(sw('sm', st.enabled.has(m.n), (v) => {
          if (v) st.enabled.add(m.n); else st.enabled.delete(m.n);
          paintCards();
          api.toast(m.n + (v ? ' включён' : ' выключен'));
        }));
        const x = el('button', 'gl-x');
        x.type = 'button';
        x.innerHTML = SVG.x;
        x.setAttribute('aria-label', 'Закрыть');
        x.addEventListener('click', () => { st.open = ''; api.setOpen(''); render(); });
        t.append(x);
        const sub = el('div', 'gl-sheet-sub');
        sub.append(el('span', '', m.b ? bindName(m.b) : 'без бинда'));
        shHead.append(t, sub);
        shBody.replaceChildren();
        shBody.append(meters(m, api, { onChange: () => {} }));
        shBody.scrollTop = 0;
      }

      function paint() {
        if (st.open && !modOf(st.open)) st.open = '';
        paintSide(); paintCards(); paintSheet();
      }
      function openMod(n) { st.open = st.open === n ? '' : n; api.setOpen(st.open); paint(); }
      function render() { paint(); }

      input.addEventListener('input', () => {
        st.q = input.value;
        const low = st.q.trim().toLowerCase();
        const hitC = (c) => data.mods[c.id].some(m => m.n.toLowerCase().includes(low) || m.d.toLowerCase().includes(low) || m.s.some(x => x.n.toLowerCase().includes(low)));
        if (low && !hitC(data.cats.find(c => c.id === st.cat))) {
          const other = data.cats.find(hitC);
          if (other) st.cat = other.id;
        }
        paint();
      });
      document.addEventListener('keydown', onKey);
      function onKey(e) {
        if (e.ctrlKey || e.metaKey || e.altKey) return;
        const tag = (e.target && e.target.tagName) || '';
        if (tag === 'INPUT' || tag === 'TEXTAREA') return;
        if (e.key === '/') { e.preventDefault(); input.focus(); input.select(); return; }
        const n = Number(e.key);
        if (n >= 1 && n <= data.cats.length) { st.cat = data.cats[n - 1].id; st.open = ''; render(); return; }
        if (e.key === 'Escape' && st.open) { st.open = ''; api.setOpen(''); render(); }
      }
      render();
      return () => document.removeEventListener('keydown', onKey);
    },
  });

  // ===================================================================== 6 · ПРОТОКОЛ
  D.push({
    id: 'protocol', name: 'Протокол',
    about: 'Протокол: терминал нового поколения — моно-шрифт, типизированные строки «ключ ··· значение», список модулей и отдельная лента вывода настроек справа. Зелёный сигнал вместо красного.',
    mount(gui, api) {
      const st = api.state;
      const root = el('div', 'pc');
      const top = el('div', 'pc-top');
      const brand = el('span', 'pc-brand', 'zombie');
      const tabs = el('div', 'pc-tabs');
      const search = el('label', 'pc-search');
      search.innerHTML = SVG.search;
      const input = el('input');
      input.type = 'search';
      input.placeholder = 'Поиск...';
      input.setAttribute('aria-label', 'Поиск');
      search.append(input);
      input.value = st.q;
      const gear = el('button', 'pc-gear');
      gear.type = 'button';
      gear.innerHTML = SVG.gear;
      gear.setAttribute('aria-label', 'Настройки');
      top.append(brand, tabs, search, gear);
      const body = el('div', 'pc-body');
      const list = el('div', 'pc-list');
      const out = el('aside', 'pc-out');
      const outHead = el('div', 'pc-out-head');
      const outBody = el('div', 'pc-out-body');
      out.append(outHead, outBody);
      body.append(list, out);
      root.append(top, body);
      gui.append(root);

      const modOf = (n) => data.mods[st.cat].find(m => m.n === n);

      function paintTabs() {
        tabs.replaceChildren();
        data.cats.forEach((c, i) => {
          const t = el('button', 'pc-tab' + (c.id === st.cat ? ' on' : ''), c.name.toLowerCase());
          t.type = 'button';
          t.title = 'Клавиша ' + (i + 1);
          t.addEventListener('click', () => { st.cat = c.id; st.open = ''; api.setOpen(''); render(); });
          tabs.append(t);
        });
      }

      function paintList() {
        list.replaceChildren();
        const mods = listMods(st);
        const head = el('div', 'pc-head');
        head.append(document.createTextNode('модуль'), el('i'), document.createTextNode(mods.length + ' шт'));
        list.append(head);
        mods.forEach((m) => {
          const item = el('div', 'pc-mod' + (st.enabled.has(m.n) ? ' is-on' : '') + (st.open === m.n ? ' is-open' : ''));
          item.dataset.mod = m.n;
          const row = el('div', 'pc-mod-row');
          row.append(el('span', 'pc-mod-n trunc', m.n), el('span', 'pc-mod-d', m.d));
          if (m.b) row.append(el('span', 'pc-mod-b', '[' + bindName(m.b).toUpperCase() + ']'));
          row.append(sw('', st.enabled.has(m.n), (v) => {
            if (v) st.enabled.add(m.n); else st.enabled.delete(m.n);
            item.classList.toggle('is-on', v);
            if (st.open === m.n) paintOut();
            api.toast(m.n + (v ? ' включён' : ' выключен'));
          }));
          row.addEventListener('click', (e) => { if (e.target.closest('.sw')) return; openMod(m.n); });
          item.append(row);
          list.append(item);
        });
        if (!mods.length) list.append(el('div', 'pc-empty', '  // ничего не нашлось'));
      }

      function paintOut() {
        const m = st.open ? modOf(st.open) : null;
        outHead.replaceChildren();
        if (!m) {
          outHead.append(document.createTextNode('вывод'), el('span', ''));
          outBody.replaceChildren(el('div', 'pc-empty', '// выберите модуль — покажу его настройки'));
          return;
        }
        const label = el('span', '', 'вывод · ' + m.n);
        const x = el('button', '', 'esc');
        x.type = 'button';
        x.addEventListener('click', () => { st.open = ''; api.setOpen(''); render(); });
        outHead.append(label, x);
        outBody.replaceChildren();
        outBody.append(el('div', 'pc-empty', '// ' + m.d));
        m.s.forEach((o) => {
          const line = el('div', 'pc-line');
          line.dataset.type = o.t;
          if (o.t === 'multi') {
            const l = el('div', 'pc-line');
            l.append(el('span', 'k', o.n));
            const chips = el('div', 'pc-chips');
            const cur = new Set(o.v || []);
            o.opts.forEach((op) => {
              const c = el('button', 'pc-chip' + (cur.has(op) ? ' on' : ''), op);
              c.type = 'button';
              c.addEventListener('click', () => { if (cur.has(op)) cur.delete(op); else cur.add(op); c.classList.toggle('on', cur.has(op)); });
              chips.append(c);
            });
            const wrap = el('div', 'pc-line');
            wrap.dataset.type = 'multi';
            wrap.append(el('span', 'k', o.n), chips);
            outBody.append(wrap);
            return;
          }
          if (o.t === 'color') {
            const wrap = el('div', 'pc-line');
            wrap.dataset.type = 'color';
            wrap.append(el('span', 'k', o.n));
            const v = el('span', 'v');
            const sw2 = el('i', 'pc-color');
            sw2.style.background = o.v || '#7FD8FF';
            v.append(sw2, document.createTextNode(String(o.v || '#7FD8FF').toUpperCase()));
            wrap.append(el('span', 'dots'), v);
            outBody.append(wrap);
            return;
          }
          const k = el('span', 'k', o.n);
          const v = el('span', 'v');
          line.append(k, el('span', 'dots'), v);
          if (o.t === 'num') {
            line.classList.add('is-row');
            const paint = () => { v.textContent = fmt(o, o.v); };
            const fromX = (x) => {
              const r = line.getBoundingClientRect();
              const p = Math.max(0, Math.min(1, (x - r.left) / r.width));
              o.v = clamp(o, Math.round((o.min + p * (o.max - o.min)) * 100) / 100);
              paint();
            };
            line.addEventListener('pointerdown', (e) => { if (e.button) return; line.setPointerCapture && line.setPointerCapture(e.pointerId); fromX(e.clientX); line._d = true; });
            line.addEventListener('pointermove', (e) => { if (line._d) fromX(e.clientX); });
            line.addEventListener('pointerup', () => { line._d = false; });
            line.addEventListener('pointercancel', () => { line._d = false; });
            paint();
          } else if (o.t === 'bool') {
            line.classList.add('is-row');
            const paint = () => { line.classList.toggle('on', !!o.v); v.textContent = o.v ? 'on' : 'off'; };
            line.addEventListener('click', () => { o.v = !o.v; paint(); });
            paint();
          } else {
            line.classList.add('is-row');
            v.textContent = o.v;
            line.addEventListener('click', () => { const i = o.opts.indexOf(o.v); o.v = o.opts[(i + 1) % o.opts.length]; v.textContent = o.v; });
          }
          outBody.append(line);
        });
        outBody.scrollTop = 0;
      }

      function paint() {
        if (st.open && !modOf(st.open)) st.open = '';
        paintTabs(); paintList(); paintOut();
      }
      function openMod(n) { st.open = st.open === n ? '' : n; api.setOpen(st.open); paint(); }
      function render() { paint(); }

      input.addEventListener('input', () => {
        st.q = input.value;
        const low = st.q.trim().toLowerCase();
        const hitC = (c) => data.mods[c.id].some(m => m.n.toLowerCase().includes(low) || m.d.toLowerCase().includes(low) || m.s.some(x => x.n.toLowerCase().includes(low)));
        if (low && !hitC(data.cats.find(c => c.id === st.cat))) {
          const other = data.cats.find(hitC);
          if (other) st.cat = other.id;
        }
        paint();
      });
      document.addEventListener('keydown', onKey);
      function onKey(e) {
        if (e.ctrlKey || e.metaKey || e.altKey) return;
        const tag = (e.target && e.target.tagName) || '';
        if (tag === 'INPUT' || tag === 'TEXTAREA') return;
        if (e.key === '/') { e.preventDefault(); input.focus(); input.select(); return; }
        const n = Number(e.key);
        if (n >= 1 && n <= data.cats.length) { st.cat = data.cats[n - 1].id; st.open = ''; render(); return; }
        if (e.key === 'Escape' && st.open) { st.open = ''; api.setOpen(''); render(); }
      }
      render();
      return () => document.removeEventListener('keydown', onKey);
    },
  });

  // ===================================================================== 7 · КОНСОЛЬ
  D.push({
    id: 'console', name: 'Консоль',
    about: 'Консоль: крупные строки, категории колонками в один горизонтальный ряд, настройки — модальный лист, который выезжает снизу как в мобильном приложении. Тут «смотреть с кайфом» проще всего.',
    mount(gui, api) {
      const st = api.state;
      const root = el('div', 'cn');
      const top = el('div', 'cn-top');
      const brand = el('b', 'cn-brand', 'Zombie');
      const search = el('label', 'cn-search');
      search.innerHTML = SVG.search;
      const input = el('input');
      input.type = 'search';
      input.placeholder = 'Поиск...';
      input.setAttribute('aria-label', 'Поиск');
      search.append(input);
      input.value = st.q;
      const gear = el('button', 'cn-gear');
      gear.type = 'button';
      gear.innerHTML = SVG.gear;
      gear.setAttribute('aria-label', 'Настройки');
      top.append(brand, search, gear);
      const scroll = el('div', 'cn-scroll');
      const scrim = el('div', 'cn-scrim');
      const sheet = el('div', 'cn-sheet');
      const handle = el('div', 'cn-handle');
      handle.innerHTML = '<i></i>';
      const shHead = el('div', 'cn-sh-head');
      const shBody = el('div', 'cn-sh-body');
      sheet.append(handle, shHead, shBody);
      root.append(top, scroll, scrim, sheet);
      gui.append(root);

      const modOf = (n) => data.mods[st.cat].find(m => m.n === n);

      function paintCols() {
        scroll.replaceChildren();
        const q = st.q.trim().toLowerCase();
        data.cats.forEach((c, i) => {
          const mods = data.mods[c.id].filter(m => !q || m.n.toLowerCase().includes(q) || m.d.toLowerCase().includes(q) || m.s.some(x => x.n.toLowerCase().includes(q)));
          if (q && !mods.length) return;
          const col = el('div', 'cn-col');
          const h = el('div', 'cn-col-h');
          h.innerHTML = SVG.cats[c.id];
          h.append(document.createTextNode(c.name));
          col.append(h);
          mods.forEach((m) => {
            const it = el('div', 'cn-item' + (st.enabled.has(m.n) ? ' is-on' : '') + (st.open === m.n ? ' is-open' : ''));
            it.dataset.mod = m.n;
            it.append(el('span', 'cn-item-n', m.n));
            if (m.b) it.append(el('span', 'cn-item-b', bindName(m.b)));
            it.append(sw('', st.enabled.has(m.n), (v) => {
              if (v) st.enabled.add(m.n); else st.enabled.delete(m.n);
              it.classList.toggle('is-on', v);
              if (st.open === m.n) paintSheet();
              api.toast(m.n + (v ? ' включён' : ' выключен'));
            }));
            it.addEventListener('click', (e) => { if (e.target.closest('.sw')) return; openMod(m.n, c.id); });
            col.append(it);
          });
          scroll.append(col);
        });
      }

      function paintSheet() {
        const m = st.open ? data.mods[st.cat].find(x => x.n === st.open) || data.mods.VISUALS.find(x => x.n === st.open) : null;
        shHead.replaceChildren();
        shBody.replaceChildren();
        if (!m) { sheet.classList.remove('in'); scrim.classList.remove('in'); return; }
        sheet.classList.add('in'); scrim.classList.add('in');
        shHead.append(el('b', 'cn-sh-name trunc', m.n));
        shHead.append(sw('', st.enabled.has(m.n), (v) => {
          if (v) st.enabled.add(m.n); else st.enabled.delete(m.n);
          paintCols();
          api.toast(m.n + (v ? ' включён' : ' выключен'));
        }));
        const x = el('button', 'cn-x');
        x.type = 'button';
        x.innerHTML = SVG.x;
        x.setAttribute('aria-label', 'Закрыть');
        x.addEventListener('click', () => { st.open = ''; api.setOpen(''); paintSheet(); paintCols(); });
        shHead.append(x);
        shBody.append(meters(m, api, { onChange: () => {} }));
        shBody.scrollTop = 0;
      }

      function paint() {
        if (st.open && !data.mods[st.cat].some(m => m.n === st.open)) {
          const other = data.cats.find(c => data.mods[c.id].some(m => m.n === st.open));
          if (other) st.cat = other.id; else st.open = '';
        }
        paintCols(); paintSheet();
      }
      function openMod(n, catId) {
        if (catId) st.cat = catId;
        st.open = st.open === n ? '' : n;
        api.setOpen(st.open);
        paint();
      }
      function render() { paint(); }

      scrim.addEventListener('click', () => { st.open = ''; api.setOpen(''); paintSheet(); paintCols(); });
      input.addEventListener('input', () => {
        st.q = input.value;
        paint(); paintSheet();
      });
      document.addEventListener('keydown', onKey);
      function onKey(e) {
        if (e.ctrlKey || e.metaKey || e.altKey) return;
        const tag = (e.target && e.target.tagName) || '';
        if (tag === 'INPUT' || tag === 'TEXTAREA') return;
        if (e.key === '/') { e.preventDefault(); input.focus(); input.select(); return; }
        const n = Number(e.key);
        if (n >= 1 && n <= data.cats.length) { const col = scroll.children[n - 1]; if (col && col.scrollIntoView) col.scrollIntoView({ inline: 'center', block: 'nearest', behavior: 'smooth' }); return; }
        if (e.key === 'Escape' && st.open) { st.open = ''; api.setOpen(''); render(); }
      }
      render();
      return () => document.removeEventListener('keydown', onKey);
    },
  });

  window.DG.DESIGNS = D;
})();
