/*
 * This file is part of the Fuzz project, licensed under the
 * GNU Lesser General Public License v3.0
 *
 * Copyright (C) 2026 1024_byteeeee and contributors
 *
 * Fuzz is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Fuzz is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Fuzz. If not, see <https://www.gnu.org/licenses/>.
 */

package top.byteeeee.fuzz.mixin.rule.letFluidInteractLikeAir;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
//#if MC>=260400
import org.spongepowered.asm.mixin.gen.Invoker;
//#else
//$$ import org.spongepowered.asm.mixin.gen.Accessor;
//#endif

@Environment(EnvType.CLIENT)
@Mixin(Entity.class)
public interface EntityAccessor {
    //#if MC>=260400
    @Invoker("isInWater")
    boolean fuzz$getWasTouchingWater();
    //#else
    //$$ @Accessor("wasTouchingWater")
    //$$ boolean fuzz$getWasTouchingWater();
    //#endif
}
