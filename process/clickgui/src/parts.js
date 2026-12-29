/* Zombie ClickGUI lab — parts shared by several layouts: module rows, config store, account store,
   search field, stats. Keeps page state real: configs snapshot the actual module state. */
(() => {
  const { h, W, S, D, iconEl } = window.Core;
  window.Core.hostHooks = window.Core.hostHooks || {};
  const LW = (window.LW = {});

  // ------------------------------------------------------------------ module rows
  LW.moduleRow = (host, m, opts = {}) => {
    const row = h('div', { class: 'mrow' + (window.Core.isOn(m) ? ' on' : '') + (opts.cls ? ' ' + opts.cls : ''), style: {
      display: 'flex', alignItems: 'center', gap: '10px', minHeight: opts.tall ? '46px' : '34px',
      padding: opts.dense ? '4px 8px' : '6px 10px', borderRadius: '5px', cursor: 'pointer',
      transition: 'background .14s', background: 'transparent',
    } });
    row.addEventListener('mouseenter', () => row.style.background = 'var(--panel-2)');
    row.addEventListener('mouseleave', () => row.style.background = 'transparent');
    row.append(h('div', { class: 'ellipsis', style: { flex: '1', minWidth: '0', display: 'flex', flexDirection: 'column', gap: '1px' } },
      h('span', { class: 'ellipsis', style: { fontWeight: '500', color: window.Core.isOn(m) ? 'var(--text)' : 'var(--dim)' }, text: m.name }),
      opts.desc ? h('span', { class: 'ellipsis', style: { color: 'var(--faint)', fontSize: '11px' }, text: m.desc }) : ''));
    const bind = window.Core.getBind(m);
    if (bind && opts.binds) row.append(W.keycap(bind));
    const sw = W.switchEl(window.Core.isOn(m), (v) => { window.Core.toggle(m, host, v); paintRow(); opts.onChange && opts.onChange(); });
    row.append(sw);
    function paintRow() {
      const on = window.Core.isOn(m);
      row.classList.toggle('on', on);
      row.querySelector(':scope > div > span').style.color = on ? 'var(--text)' : 'var(--dim)';
    }
    row.addEventListener('click', (e) => { if (e.target.closest('.sw')) return; window.Core.toggle(m, host); paintRow(); opts.onChange && opts.onChange(); });
    row.addEventListener('contextmenu', (e) => {
      e.preventDefault(); e.stopPropagation();
      LW.moduleMenu(host, m, e, () => { paintRow(); opts.onChange && opts.onChange(); });
    });
    return row;
  };

  /** Right-click menu: settings / bind / hide-from-list. */
  LW.moduleMenu = (host, m, e, onDone) => {
    const r = host.gui.getBoundingClientRect();
    const k = window.Core.scale || 1;
    const items = [
      { label: 'Настроить', right: String(m.settings.length), disabled: !m.settings.length, action: () => host.openModule && host.openModule(m, onDone) },
      { label: 'Назначить бинд', right: window.Core.getBind(m) || '', action: () => window.Core.captureBind(m, host, onDone) },
      '-',
      { label: 'Скрыть из списка', action: () => { window.Core.setShowInList(m, false); onDone && onDone(); host.notify(m.name + ' скрыт из списка'); } },
      { label: 'Копировать название', action: () => { try { navigator.clipboard && navigator.clipboard.writeText(m.name); } catch (err) {} host.notify('Название скопировано'); } },
    ];
    if (window.Core.isOn(m)) items.splice(1, 0, { label: 'Выключить', action: () => { window.Core.toggle(m, host, false); onDone && onDone(); } });
    host.menu((e.clientX - r.left) / k, (e.clientY - r.top) / k, items);
  };

  // ------------------------------------------------------------------ search field
  LW.search = (host, placeholder, onInput, opts = {}) => {
    const wrap = h('div', { class: 'field', style: Object.assign({ flex: '1', minWidth: '0' }, opts.style || {}) },
      iconEl('SEARCH', 12), h('input', { type: 'search', placeholder, autocomplete: 'off', spellcheck: 'false' }));
    const input = wrap.querySelector('input');
    input.addEventListener('input', () => onInput(input.value));
    input.addEventListener('keydown', e => { if (e.key === 'Escape') input.value = '', onInput(''); e.stopPropagation(); });
    host.focusSearch = () => { input.focus(); input.select(); };
    return wrap;
  };

  // ------------------------------------------------------------------ stats
  LW.stats = () => ({
    on: D.modules.filter(m => window.Core.isOn(m)).length,
    total: D.modules.length,
    binds: Object.values(S.bind).filter(Boolean).length,
  });

  // ------------------------------------------------------------------ configs (real snapshot / restore)
  const snapshot = () => JSON.parse(JSON.stringify({ on: S.on, value: S.value, bind: S.bind }));
  const restore = (snap) => {
    Object.assign(S.on, snap.on);
    Object.assign(S.value, snap.value);
    Object.assign(S.bind, snap.bind);
  };
  let cfgSeq = 100;
  const configs = [
    { id: 1, name: 'Основной', folder: 'pvp', on: 6, size: '2.4', when: 'сегодня, 19:04' },
    { id: 2, name: 'Тренировка', folder: 'pvp', on: 4, size: '1.9', when: 'вчера, 23:10' },
    { id: 3, name: 'Рейды', folder: 'pvp', on: 9, size: '3.1', when: '27 дек' },
    { id: 4, name: 'Бедварс', folder: 'mini', on: 7, size: '2.2', when: '26 дек' },
    { id: 5, name: 'Красиво снимать', folder: 'визуал', on: 14, size: '4.0', when: '24 дек' },
    { id: 6, name: 'Без лишнего', folder: '—', on: 2, size: '0.8', when: '19 дек' },
  ];
  const folders = ['pvp', 'mini', 'визуал'];
  const Store = LW.cfg = {
    list: () => configs.slice(),
    folders: () => folders.slice(),
    active: 'Основной',
    counts: () => { const o = {}; configs.forEach(c => o[c.folder] = (o[c.folder] || 0) + 1); return o; },
    save: (id) => {
      const c = configs.find(x => x.id === id);
      if (!c) return;
      c.snap = snapshot();
      c.on = Object.values(S.on).filter(Boolean).length;
      c.when = 'только что';
      Store.active = c.name;
    },
    load: (id, host) => {
      const c = configs.find(x => x.id === id);
      if (!c) return;
      if (c.snap) restore(JSON.parse(JSON.stringify(c.snap)));
      Store.active = c.name;
      if (host) { host.reload ? host.reload() : null; }
      if (host) host.notify('Загружен конфиг «' + c.name + '»');
    },
    create: (name, folder) => {
      const c = { id: ++cfgSeq, name: name || 'Новый конфиг', folder: folder || '—', on: Object.values(S.on).filter(Boolean).length,
        size: '0.4', when: 'только что', snap: snapshot() };
      configs.unshift(c);
      return c;
    },
    remove: (id) => { const i = configs.findIndex(x => x.id === id); if (i >= 0) configs.splice(i, 1); },
    rename: (id, name) => { const c = configs.find(x => x.id === id); if (c) c.name = name; },
    move: (id, folder) => { const c = configs.find(x => x.id === id); if (c) c.folder = folder; },
    duplicate: (id) => {
      const src = configs.find(x => x.id === id);
      if (!src) return null;
      const copy = Object.assign({}, src, { id: ++cfgSeq, name: src.name + ' (копия)', when: 'только что' });
      configs.splice(configs.indexOf(src) + 1, 0, copy);
      return copy;
    },
  };

  /** A reusable configs panel body (list, no chrome). opts: {compact, onChanged, folderFilter:'ALL'|'NONE'|name} */
  LW.cfgList = (host, opts = {}) => {
    const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '4px' } });
    const paint = () => {
      box.replaceChildren();
      let list = Store.list();
      if (opts.folderFilter && opts.folderFilter !== 'ALL') {
        list = list.filter(c => opts.folderFilter === 'NONE' ? c.folder === '—' : c.folder === opts.folderFilter);
      }
      if (!list.length) {
        box.append(h('div', { style: { padding: '18px 6px', color: 'var(--faint)', fontSize: '12px' }, text: 'В этой папке пока пусто' }));
      }
      list.forEach(c => box.append(cfgRow(c, () => { paint(); opts.onChanged && opts.onChanged(); })));
    };
    const cfgRow = (c, refresh) => {
      const row = h('div', { class: 'cfgrow' + (Store.active === c.name ? ' on' : ''), style: {
        display: 'flex', alignItems: 'center', gap: '10px', minHeight: '40px', padding: '6px 10px', borderRadius: '5px', cursor: 'pointer',
        background: Store.active === c.name ? 'var(--panel-2)' : 'transparent', transition: 'background .14s',
      } });
      const meta = h('div', { style: { flex: '1', minWidth: '0', display: 'flex', flexDirection: 'column', gap: '2px' } },
        h('span', { class: 'ellipsis', style: { fontWeight: '500' }, text: c.name }),
        h('span', { class: 'ellipsis mono', style: { color: 'var(--faint)', fontSize: '10px' }, text: c.folder + ' · ' + c.on + ' мод. · ' + c.size + ' КБ · ' + c.when }));
      const more = h('button', { class: 'btn ghost', type: 'button', style: { height: '24px', width: '24px', padding: '0', color: 'var(--faint)' }, title: 'Действия с конфигом' }, iconEl('MORE', 16));
      more.addEventListener('click', (e) => {
        e.stopPropagation();
        const r = host.gui.getBoundingClientRect(); const k = window.Core.scale || 1;
        host.menu((e.clientX - r.left) / k, (e.clientY - r.top) / k, [
          { label: 'Загрузить', action: () => Store.load(c.id, host) },
          { label: 'Сохранить сюда', action: () => { Store.save(c.id); refresh(); host.notify('Конфиг «' + c.name + '» обновлён'); } },
          { label: 'Переименовать', action: () => { const inp = h('input', { class: 'field', style: { width: '100%', padding: '0 10px' }, value: c.name });
            const close = host.modal({ title: 'Переименовать конфиг', width: 300, body: inp, actions: [
              { label: 'Отмена', action: () => close() },
              { label: 'Сохранить', primary: true, action: () => { const v = inp.value.trim(); if (v) Store.rename(c.id, v); close(); refresh(); } } ] });
            setTimeout(() => { inp.focus(); inp.select(); }, 30); } },
          { label: 'Дублировать', action: () => { Store.duplicate(c.id); refresh(); } },
          '-',
          { label: 'Удалить', danger: true, action: () => { Store.remove(c.id); refresh(); host.notify('Конфиг «' + c.name + '» удалён'); } },
        ]);
      });
      row.append(meta, more);
      row.addEventListener('click', () => Store.load(c.id, host));
      row.addEventListener('mouseenter', () => { if (Store.active !== c.name) row.style.background = 'var(--panel-2)'; });
      row.addEventListener('mouseleave', () => { if (Store.active !== c.name) row.style.background = 'transparent'; });
      return row;
    };
    paint();
    box.refresh = paint;
    return box;
  };

  /** New-config modal. */
  LW.newCfgModal = (host, onCreated) => {
    const name = h('input', { class: 'field', style: { width: '100%', padding: '0 10px' }, placeholder: 'Название конфига', value: 'Новый конфиг' });
    const folder = h('select', { class: 'field', style: { width: '100%', padding: '0 8px' } });
    ['—'].concat(Store.folders()).forEach(f => folder.append(h('option', { value: f, text: f === '—' ? 'Без папки' : f })));
    const body = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '10px' } },
      h('label', { style: { color: 'var(--dim)', fontSize: '11px' } }, 'Название'), name,
      h('label', { style: { color: 'var(--dim)', fontSize: '11px' } }, 'Папка'), folder);
    const close = host.modal({ title: 'Новый конфиг', width: 320, body, actions: [
      { label: 'Отмена', action: () => close() },
      { label: 'Создать', primary: true, action: () => {
        const c = Store.create(name.value.trim() || 'Новый конфиг', folder.value);
        close(); onCreated && onCreated(c); host.notify('Конфиг «' + c.name + '» создан');
      } } ] });
    setTimeout(() => { name.focus(); name.select(); }, 30);
  };

  // ------------------------------------------------------------------ accounts
  let accSeq = 10;
  let accounts = [
    { id: 1, name: 'zombie_main', kind: 'Майкрософт', note: 'основной', when: 'сейчас' },
    { id: 2, name: 'DeadInside_', kind: 'Майкрософт', note: 'альт', when: 'вчера' },
    { id: 3, name: 'KartoshkaPvP', kind: 'Пират', note: '', when: '27 дек' },
    { id: 4, name: 'Nox_LP', kind: 'Пират', note: '', when: '27 дек' },
    { id: 5, name: 'milkdrop', kind: 'Майкрософт', note: 'альт', when: '19 дек' },
  ];
  LW.acc = {
    list: () => accounts.slice(),
    active: 'zombie_main',
    add: (name, kind) => { const a = { id: ++accSeq, name: name || 'Новый аккаунт', kind: kind || 'Пират', note: '', when: 'только что' }; accounts.unshift(a); return a; },
    remove: (id) => { const i = accounts.findIndex(a => a.id === id); if (i >= 0) accounts.splice(i, 1); },
    use: (id) => { const a = accounts.find(x => x.id === id); if (a) { LW.acc.active = a.name; a.when = 'сейчас'; } return a; },
  };
  LW.accRow = (host, a, onChange, opts = {}) => {
    const row = h('div', { style: { display: 'flex', alignItems: 'center', gap: '10px', minHeight: '42px', padding: '6px 10px', borderRadius: '5px', cursor: 'pointer', transition: 'background .14s' } });
    const active = LW.acc.active === a.name;
    const av = h('span', { class: 'ic', style: { borderRadius: '50%' } });
    const meta = h('div', { style: { flex: '1', minWidth: '0', display: 'flex', flexDirection: 'column', gap: '2px' } },
      h('span', { class: 'ellipsis', style: { fontWeight: '500' }, text: a.name }),
      h('span', { class: 'ellipsis mono', style: { color: 'var(--faint)', fontSize: '10px' }, text: a.kind + (a.note ? ' · ' + a.note : '') + ' · ' + a.when }));
    row.append(av, meta);
    if (opts.right) row.append(opts.right);
    const badge = active ? h('span', { class: 'count', style: { color: 'var(--accent)' }, text: active ? 'активен' : '' }) : h('span', { class: 'count', text: '' });
    row.append(badge);
    row.addEventListener('click', () => { LW.acc.use(a.id); onChange && onChange(); host.notify('Аккаунт: ' + a.name); });
    row.addEventListener('contextmenu', (e) => {
      e.preventDefault();
      const r = host.gui.getBoundingClientRect(); const k = window.Core.scale || 1;
      host.menu((e.clientX - r.left) / k, (e.clientY - r.top) / k, [
        { label: 'Сделать активным', action: () => { LW.acc.use(a.id); onChange && onChange(); } },
        { label: 'Удалить', danger: true, action: () => { LW.acc.remove(a.id); onChange && onChange(); host.notify('Аккаунт «' + a.name + '» удалён'); } },
      ]);
    });
    row.addEventListener('mouseenter', () => row.style.background = 'var(--panel-2)');
    row.addEventListener('mouseleave', () => row.style.background = 'transparent');
    return row;
  };
  LW.newAccModal = (host, onCreated) => {
    const name = h('input', { class: 'field', style: { width: '100%', padding: '0 10px' }, placeholder: 'Ник', value: '' });
    const kind = h('select', { class: 'field', style: { width: '100%', padding: '0 8px' } });
    ['Майкрософт', 'Пират'].forEach(k => kind.append(h('option', { value: k, text: k })));
    const body = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '10px' } },
      h('label', { style: { color: 'var(--dim)', fontSize: '11px' } }, 'Ник'), name,
      h('label', { style: { color: 'var(--dim)', fontSize: '11px' } }, 'Тип входа'), kind);
    const close = host.modal({ title: 'Добавить аккаунт', width: 320, body, actions: [
      { label: 'Отмена', action: () => close() },
      { label: 'Добавить', primary: true, action: () => { const a = LW.acc.add(name.value.trim(), kind.value); close(); onCreated && onCreated(a); host.notify('Аккаунт «' + a.name + '» добавлен'); } } ] });
    setTimeout(() => name.focus(), 30);
  };

  // ------------------------------------------------------------------ client (Interface) settings block
  LW.clientModule = () => window.Core.mod('Interface');
  LW.clientSettings = (host, opts = {}) => {
    const m = LW.clientModule();
    const box = h('div', { class: 'settings' });
    if (!m) return box;
    (opts.limit ? m.settings.slice(0, opts.limit) : m.settings).forEach(s => box.append(W.settingRow(m, s, opts)));
    return box;
  };

  // ------------------------------------------------------------------ toast helper for page-level notices
  LW.hint = (text) => h('div', { style: { color: 'var(--faint)', fontSize: '11px', lineHeight: '1.5' }, text });
})();
