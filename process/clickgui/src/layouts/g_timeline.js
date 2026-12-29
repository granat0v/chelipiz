/* G · Таймлайн — конфиги как лента по дням: дорожки конфигов, карточки раскиданы по дням, сегодня выделено.
   Interaction: click a card -> details popover (modal) with load/save/duplicate/delete. */
window.LAYOUTS.push({
  id: 'g-timeline', letter: 'G', title: 'Таймлайн',
  about: 'Слева — список ваших конфигов, справа — лента дней. Карточка конфига стоит на том дне, когда его сохраняли. Клик по конфигу или карточке открывает его действия.',
  parts: [['E', 'доска 880×500'], ['C', 'дорожки-конфиги'], ['B', 'карточки на шкале дней'], ['D', 'переключатель 7 / 14 / 30 дней'], ['D', 'карточка деталей']],
  meta: 'клик по карточке — детали и действия<br>шкала: 7, 14 или 30 дней<br>сегодняшний день подсвечен',
  mount(host) {
    const { h, D, iconEl } = window.Core;
    const { LW } = window;
    const scrim = h('div', { class: 'scrim soft' });
    host.gui.append(scrim);

    const state = { span: 7, query: '' };
    // days-ago of last save for the sample configs (matches their `when` labels)
    const AGO = { 'Основной': 0, 'Тренировка': 1, 'Рейды': 2, 'Бедварс': 3, 'Красиво снимать': 5, 'Без лишнего': 10 };
    const DAY = ['сегодня', 'вчера', '2 дня назад', '3 дня назад', '4 дня назад', '5 дней назад'];

    const board = h('div', { style: {
      position: 'absolute', left: '40px', top: '20px', width: '880px', height: '500px', display: 'flex', flexDirection: 'column',
      background: 'var(--panel)', border: '1px solid var(--line-strong)', borderRadius: '8px', overflow: 'hidden',
      boxShadow: '0 30px 80px -30px var(--shadow)', zIndex: '5',
    } });

    // header
    const seg = h('div', { style: { display: 'flex', border: '1px solid var(--line)', borderRadius: '5px', overflow: 'hidden' } });
    const segBtns = [];
    [7, 14, 30].forEach(n => {
      const b = h('button', { type: 'button', style: { height: '26px', padding: '0 10px', border: '0', background: 'transparent', color: 'var(--dim)', font: '500 11px/1 "Plex Sans", sans-serif', cursor: 'pointer' }, text: n + ' дн.' });
      b.addEventListener('click', () => { state.span = n; paint(); });
      segBtns.push([n, b]); seg.append(b);
    });
    const search = h('div', { class: 'field', style: { width: '180px', height: '28px' } }, iconEl('SEARCH', 12),
      h('input', { type: 'search', placeholder: 'Конфиг', 'aria-label': 'Поиск конфига' }));
    search.querySelector('input').addEventListener('input', (e) => { state.query = e.target.value; paint(); });
    const newBtn = h('button', { class: 'btn on', type: 'button', style: { height: '28px' } }, '+ Конфиг');
    newBtn.addEventListener('click', () => LW.newCfgModal(host, () => paint()));
    const sectionsBtn = h('button', { class: 'btn ghost', type: 'button', style: { height: '28px' }, title: 'Темы, аккаунты, настройки, бинды' }, 'Разделы');
    sectionsBtn.addEventListener('click', () => window.R.pagesModal(host, 'themes'));
    const head = h('div', { style: { display: 'flex', alignItems: 'center', gap: '12px', height: '50px', flex: '0 0 auto', padding: '0 16px', borderBottom: '1px solid var(--line)' } },
      h('div', {}, h('b', { style: { display: 'block', fontSize: '14px', fontWeight: '500', lineHeight: '1.2' }, text: 'Конфиги по дням' }),
        h('span', { style: { color: 'var(--faint)', fontSize: '11px' }, text: 'когда сохраняли последний раз' })),
      h('div', { style: { marginLeft: 'auto', display: 'flex', alignItems: 'center', gap: '10px' } }, search, seg, sectionsBtn, newBtn));

    const lanes = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto', position: 'relative' } });

    // footer legend
    const foot = h('div', { style: { height: '30px', flex: '0 0 auto', display: 'flex', alignItems: 'center', gap: '16px', padding: '0 16px', borderTop: '1px solid var(--line)', color: 'var(--faint)', font: '400 10px/1 "Plex Mono", monospace' } });
    foot.append(h('span', { text: 'активный конфиг — обводка акцентом' }), h('span', { text: 'ЛКМ — детали' }), h('span', { style: { marginLeft: 'auto' }, text: 'папки: pvp · mini · визуал' }));

    board.append(head, lanes, foot);
    host.gui.append(board);

    function dayLabel(i) {
      if (i === 0) return 'сегодня';
      const names = ['', 'вчера', '2 дн.', '3 дн.', '4 дн.', '5 дн.', '6 дн.'];
      if (i < 7) return names[i];
      return i + ' дн. назад';
    }

    function paint() {
      segBtns.forEach(([n, b]) => { const on = n === state.span; b.style.background = on ? 'var(--panel-2)' : 'transparent'; b.style.color = on ? 'var(--text)' : 'var(--dim)'; });
      const q = state.query.trim().toLowerCase();
      const list = LW.cfg.list().filter(c => !q || c.name.toLowerCase().includes(q));
      const span = state.span;
      const days = Math.max(1, Math.min(span, 10));
      const leftTpl = '212px';
      const rowTpl = leftTpl + ' 1fr';

      const inner = h('div', { style: { display: 'flex', flexDirection: 'column', minHeight: '0' } });

      // scale header
      const scale = h('div', { style: { display: 'grid', gridTemplateColumns: rowTpl, minHeight: '52px', flex: '0 0 auto', borderBottom: '1px solid var(--line-strong)', padding: '0 16px' } });
      const scaleLeft = h('div', { style: { display: 'flex', alignItems: 'flex-end', paddingBottom: '8px', color: 'var(--faint)', fontSize: '10px', fontFamily: '"Plex Mono", monospace' }, text: 'конфиг' });
      const scaleLane = h('div', { style: { display: 'grid', gridTemplateColumns: `repeat(${days}, minmax(0, 1fr))` } });
      for (let i = 0; i < days; i++) {
        const label = i === 0 ? 'сегодня' : i === 1 ? 'вчера' : i + ' дн. назад';
        scaleLane.append(h('div', { style: {
          display: 'flex', flexDirection: 'column', justifyContent: 'flex-end', alignItems: 'flex-start', padding: '0 0 8px 9px',
          borderLeft: '1px solid var(--line-strong)', fontSize: '10px', fontFamily: '"Plex Mono", monospace', color: i === 0 ? 'var(--accent)' : 'var(--faint)', whiteSpace: 'nowrap',
        } }, h('span', { text: label })));
      }
      scale.append(scaleLeft, scaleLane);
      inner.append(scale);

      // rows: left has name + meta + actions, right has the timeline lane
      list.forEach(c => {
        const ago = AGO[c.name] !== undefined ? AGO[c.name] : Math.max(0, Math.min(span - 1, 2));
        const row = h('div', { style: { display: 'grid', gridTemplateColumns: rowTpl, minHeight: '60px', alignItems: 'stretch', padding: '0 16px', borderBottom: '1px solid var(--line)' } });
        // left cell
        const left = h('div', { style: { display: 'flex', alignItems: 'center', gap: '10px', paddingRight: '12px', cursor: 'pointer' } });
        left.append(
          h('span', { class: 'ic', style: { color: LW.cfg.active === c.name ? 'var(--accent)' : 'var(--faint)' } }),
          h('div', { style: { minWidth: '0', flex: '1', display: 'flex', flexDirection: 'column', gap: '2px' } },
            h('span', { class: 'ellipsis', style: { fontWeight: '500', fontSize: '12px' }, text: c.name }),
            h('span', { class: 'ellipsis mono', style: { fontSize: '10px', color: 'var(--faint)' }, text: c.folder + ' · ' + c.on + ' мод. · ' + c.size + ' КБ' })));
        const loadBtn = h('button', { class: 'btn ghost', type: 'button', style: { height: '24px', padding: '0 8px', fontSize: '11px' }, text: 'Загрузить' });
        loadBtn.addEventListener('click', (e) => { e.stopPropagation(); LW.cfg.load(c.id, host); paint(); });
        left.append(loadBtn);
        left.addEventListener('click', () => openDetails(c));
        row.append(left);

        // timeline cells behind the card
        const lane = h('div', { style: { position: 'relative', display: 'grid', gridTemplateColumns: `repeat(${days}, minmax(0, 1fr))` } });
        for (let i = 0; i < days; i++) lane.append(h('div', { style: { borderLeft: '1px solid var(--line)', background: i === 0 ? 'color-mix(in srgb, var(--accent) 7%, transparent)' : 'transparent' } }));
        if (ago < span) {
          const col = Math.min(ago, days - 1);
          const card = h('button', { type: 'button', title: c.name + ' · ' + c.when, style: {
            position: 'absolute', top: '13px', height: '34px', left: `calc(${(col / days) * 100}% + 6px)`,
            width: `calc(${100 / days}% - 12px)`, display: 'flex', alignItems: 'center', gap: '5px', padding: '0 6px', borderRadius: '6px', overflow: 'hidden',
            cursor: 'pointer', textAlign: 'left', border: '1px solid ' + (LW.cfg.active === c.name ? 'var(--accent)' : 'var(--line-strong)'),
            background: 'var(--panel-2)', color: 'var(--text)', fontSize: '11px', fontWeight: '500', transition: 'border-color .14s, background .14s',
          } }, h('span', { class: 'ellipsis', style: { flex: '1', minWidth: '0' }, text: c.name }));
          card.addEventListener('mouseenter', () => { card.style.background = 'var(--well)'; });
          card.addEventListener('mouseleave', () => { card.style.background = 'var(--panel-2)'; });
          card.addEventListener('click', (e) => { e.stopPropagation(); openDetails(c); });
          lane.append(card);
        }
        row.append(lane);
        inner.append(row);
      });

      if (!list.length) inner.append(h('div', { style: { padding: '26px 16px', color: 'var(--faint)', fontSize: '12px' }, text: 'Конфигов с таким названием нет.' }));
      if (list.length && list.every(c => (AGO[c.name] || 0) >= span)) {
        inner.append(h('div', { style: { padding: '14px 16px', color: 'var(--faint)', fontSize: '11px' }, text: 'Самый свежий конфиг старше выбранного отрезка — открой 30 дней.' }));
      }
      lanes.replaceChildren(inner);
    }

    function openDetails(c) {
      const ago = AGO[c.name];
      const body = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '10px', fontSize: '12px' } });
      const meta = h('div', { style: { display: 'grid', gridTemplateColumns: 'auto 1fr', columnGap: '14px', rowGap: '6px', color: 'var(--dim)' } });
      const put = (k, v) => { meta.append(h('span', { style: { color: 'var(--faint)', fontSize: '11px' }, text: k }), h('span', { text: v })); };
      put('Папка', c.folder === '—' ? 'без папки' : c.folder);
      put('Модулей включено', String(c.on));
      put('Размер', c.size + ' КБ');
      put('Последнее сохранение', ago === undefined ? c.when : (ago === 0 ? 'сегодня' : ago + ' дн. назад'));
      body.append(meta, LW.hint('«Загрузить» применяет снимок модулей и настроек. «Сохранить сюда» перезаписывает конфиг текущим состоянием.'));
      const close = host.modal({
        title: c.name, width: 340, body,
        actions: [
          { label: 'Удалить', action: () => { LW.cfg.remove(c.id); close(); paint(); host.notify('Конфиг «' + c.name + '» удалён'); } },
          { label: 'Дублировать', action: () => { LW.cfg.duplicate(c.id); close(); paint(); host.notify('Конфиг продублирован'); } },
          { label: 'Сохранить сюда', action: () => { LW.cfg.save(c.id); close(); paint(); host.notify('Конфиг «' + c.name + '» обновлён'); } },
          { label: 'Загрузить', primary: true, action: () => { LW.cfg.load(c.id, host); close(); paint(); } },
        ],
      });
    }

    paint();
    host.reload = paint;
  },
});
