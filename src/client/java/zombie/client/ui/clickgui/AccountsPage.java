package zombie.client.ui.clickgui;

import zombie.client.account.AccountManager;
import zombie.client.render.Canvas;
import zombie.client.render.font.Icons;
import zombie.client.ui.menu.AccountsView;

/** ClickGui dock page wrapping {@link AccountsView} (AltManager backed by {@link AccountManager}). */
final class AccountsPage extends Page {
    private final AccountsView view = new AccountsView(false);

    @Override
    String title() {
        return "Аккаунты";
    }

    @Override
    int icon() {
        return Icons.KEY;
    }

    @Override
    String counter() {
        return String.valueOf(AccountManager.INSTANCE.accounts().size());
    }

    @Override
    float render(Canvas c, float x, float y, float w, float viewH, float mx, float my, float dt, boolean live) {
        return view.render(c, x, y, w, viewH, mx, my, dt);
    }

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        return view.mouseClicked(mx, my, button);
    }

    @Override
    boolean keyPressed(int key, boolean ctrl) {
        return view.keyPressed(key, ctrl);
    }

    @Override
    boolean charTyped(String text) {
        return view.charTyped(text);
    }

    @Override
    boolean capturesKeys() {
        return view.capturesKeys();
    }

    @Override
    boolean wantsPointer(float mx, float my) {
        return view.wantsPointer(mx, my);
    }

    @Override
    void hidden() {
        view.hidden();
    }
}
