
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.projectnindo.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.projectnindo.ProjectnindoMod;

public class ProjectnindoModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, ProjectnindoMod.MODID);
	public static final RegistryObject<SoundEvent> RINNESHARINGAN = REGISTRY.register("rinnesharingan", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("projectnindo", "rinnesharingan")));
	public static final RegistryObject<SoundEvent> INTRO = REGISTRY.register("intro", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("projectnindo", "intro")));
	public static final RegistryObject<SoundEvent> BLOOD = REGISTRY.register("blood", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("projectnindo", "blood")));
	public static final RegistryObject<SoundEvent> SHARINGAN = REGISTRY.register("sharingan", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("projectnindo", "sharingan")));
	public static final RegistryObject<SoundEvent> ZEHAHAHA = REGISTRY.register("zehahaha", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("projectnindo", "zehahaha")));
	public static final RegistryObject<SoundEvent> ZEITFLAMMEN = REGISTRY.register("zeitflammen", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("projectnindo", "zeitflammen")));
	public static final RegistryObject<SoundEvent> ZEITFLAMMENSOUND = REGISTRY.register("zeitflammensound", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("projectnindo", "zeitflammensound")));
}
