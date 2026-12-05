package net.minecraft.client.realms;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.dto.RealmsNews;
import net.minecraft.client.realms.util.RealmsPersistence;

public class RealmsNewsUpdater {
	private RealmsPersistence persistence;
	private boolean hasUnreadNews;
	private String newsLink;
	public RealmsNewsUpdater(RealmsPersistence persistence) { throw new UnsupportedOperationException(); }
	public boolean hasUnreadNews() { throw new UnsupportedOperationException(); }
	public String getNewsLink() { throw new UnsupportedOperationException(); }
	public void updateNews(RealmsNews news) { throw new UnsupportedOperationException(); }
	private RealmsPersistence.RealmsPersistenceData checkLinkUpdated(RealmsNews news) { throw new UnsupportedOperationException(); }
	public RealmsNewsUpdater() {}
}
