package net.minecraft.client.option;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public enum Perspective {
	FIRST_PERSON, THIRD_PERSON_BACK, THIRD_PERSON_FRONT;
	Perspective() {}
	private static Perspective[] VALUES;
	private boolean firstPerson;
	private boolean frontView;
	Perspective(boolean firstPerson, boolean frontView) { throw new UnsupportedOperationException(); }
	public boolean isFirstPerson() { throw new UnsupportedOperationException(); }
	public boolean isFrontView() { throw new UnsupportedOperationException(); }
	public Perspective next() { throw new UnsupportedOperationException(); }
}
