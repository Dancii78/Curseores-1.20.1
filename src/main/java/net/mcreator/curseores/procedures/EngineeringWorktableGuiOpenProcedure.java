package net.mcreator.curseores.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.curseores.init.CurseoresModMenus;
import net.mcreator.curseores.init.CurseoresModItems;

public class EngineeringWorktableGuiOpenProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		double outputSlot = 0;
		outputSlot = 12;
		if (BehavioralSystemComponentCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.BEHAVIORAL_SYSTEM_COMPONENT.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (BasicCircuitStubCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.BASIC_CIRCUIT_SLUB.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (AdvancedCircuitStubCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.ENCRYPTED_CIRCUIT_SLUB.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (QuantumCircuitStubCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.QUANTUM_CIRCUIT_SLUB.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (CerborionControlUnitCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.CERBORION_CONTROL_UNIT.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (RefinedCerborionControlUnitCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.REFINED_CERBORION_CONTROL_UNIT.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (SynthelionControlUnitCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.SYNTHELION_CONTROL_UNIT.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (CerborionCoreCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.CERBORION_CORE.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (RefinedCerborionCoreCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.REFINED_CERBORION_CORE.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (SynthelionCoreCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.SYNTHELION_CORE.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (VoxcellCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.VOXCELL.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (VoxcellPrimeCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.VOXCELL_PRIME.get()).copy();
				_setstack.setCount(2);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (VoxcellFocalCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.VOXCELL_FOCAL.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (VoxcellFocalPrimeCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.VOXCELL_FOCAL_PRIME.get()).copy();
				_setstack.setCount(2);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (AdvancedCircuitStubBMCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.ENCRYPTED_CIRCUIT_SLUB.get()).copy();
				_setstack.setCount(3);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (BasicCircuitStubBMCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.BASIC_CIRCUIT_SLUB.get()).copy();
				_setstack.setCount(4);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (BehavioralSystemComponentBMCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.BEHAVIORAL_SYSTEM_COMPONENT.get()).copy();
				_setstack.setCount(2);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (QuantumCircuitStubBMCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.QUANTUM_CIRCUIT_SLUB.get()).copy();
				_setstack.setCount(2);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (QuantumCircuitStubBMCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.CERBORION_CORE.get()).copy();
				_setstack.setCount(4);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (QuantumCircuitStubBMCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.REFINED_CERBORION_CORE.get()).copy();
				_setstack.setCount(3);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (QuantumCircuitStubBMCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.SYNTHELION_CORE.get()).copy();
				_setstack.setCount(2);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (QuantumCircuitStubBMCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.REFINED_CERBORION_CONTROL_UNIT.get()).copy();
				_setstack.setCount(2);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (QuantumCircuitStubBMCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.SYNTHELION_CONTROL_UNIT.get()).copy();
				_setstack.setCount(2);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else if (QuantumCircuitStubBMCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.CERBORION_CONTROL_UNIT.get()).copy();
				_setstack.setCount(3);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				_menu.getSlots().get((int) outputSlot).set(ItemStack.EMPTY);
				_player.containerMenu.broadcastChanges();
			}
		}
	}
}