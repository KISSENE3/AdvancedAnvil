package com.kissene3.advancedanvil.block;

import com.kissene3.advancedanvil.init.ModMain;
import com.kissene3.advancedanvil.menu.AdvancedAnvilMenu;
import com.mojang.serialization.MapCodec;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLEnvironment;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class AdvancedAnvilBlock extends FallingBlock {
	public static final MapCodec<AdvancedAnvilBlock> CODEC = simpleCodec(AdvancedAnvilBlock::new);
	public static final DirectionProperty FACING;
	private static final VoxelShape BASE;
	private static final VoxelShape X_LEG1;
	private static final VoxelShape X_LEG2;
	private static final VoxelShape X_TOP;
	private static final VoxelShape Z_LEG1;
	private static final VoxelShape Z_LEG2;
	private static final VoxelShape Z_TOP;
	private static final VoxelShape X_AXIS_AABB;
	private static final VoxelShape Z_AXIS_AABB;
	private static final Component CONTAINER_TITLE;
	private static final float FALL_DAMAGE_PER_DISTANCE = 5.0F;
	private static final int FALL_DAMAGE_MAX = 200;
	public static final String id = "advanced_anvil";
	
	@Override
	protected @NotNull MapCodec<? extends FallingBlock> codec() {
		return CODEC;
	}
	
	public AdvancedAnvilBlock(@NotNull Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}
	
	@Override
	public @NotNull BlockState getStateForPlacement(@NotNull BlockPlaceContext context) {
		return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getClockWise());
	}
	
	@Override
	protected @NotNull InteractionResult useWithoutItem(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, @NotNull Player player, @NotNull BlockHitResult hitResult) {
		if (level.isClientSide) {
			return InteractionResult.SUCCESS;
		} else {
			player.openMenu(state.getMenuProvider(level, pos));
			return InteractionResult.CONSUME;
		}
	}
	
	@Override
	public @NotNull MenuProvider getMenuProvider(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos) {
		return new SimpleMenuProvider((containerId, playerInventory, player) ->
				new AdvancedAnvilMenu(containerId, playerInventory, ContainerLevelAccess.create(level, pos)), CONTAINER_TITLE);
	}
	
	@Override
	protected @NotNull VoxelShape getShape(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull CollisionContext context) {
		Direction direction = state.getValue(FACING);
		return direction.getAxis() == Direction.Axis.X ? X_AXIS_AABB : Z_AXIS_AABB;
	}
	
	protected void falling(@NotNull FallingBlockEntity fallingEntity) {
		fallingEntity.setHurtsEntities(FALL_DAMAGE_PER_DISTANCE, FALL_DAMAGE_MAX);
	}
	
	@Override
	public void onLand(@NotNull Level level, @NotNull BlockPos pos, @NotNull BlockState movedState, @NotNull BlockState targetState, @NotNull FallingBlockEntity fallingBlockEntity) {
		if (!fallingBlockEntity.isSilent()) {
			level.levelEvent(1031, pos, 0);
		}
	}
	
	public @NotNull DamageSource getFallDamageSource(@NotNull Entity entity) {
		return entity.damageSources().anvil(entity);
	}
	
	@Override
	protected @NotNull BlockState rotate(@NotNull BlockState state, @NotNull Rotation rot) {
		return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
	}
	
	@Override
	protected void createBlockStateDefinition(StateDefinition.@NotNull Builder<Block, BlockState> builder) {
		builder.add(FACING);
	}
	
	@Override
	protected boolean isPathfindable(@NotNull BlockState state, @NotNull PathComputationType pathComputationType) {
		return false;
	}
	
	@Override
	public int getDustColor(@NotNull BlockState state, @NotNull BlockGetter reader, @NotNull BlockPos pos) {
		return state.getMapColor(reader, pos).col;
	}
	
	@Override
	protected boolean useShapeForLightOcclusion(@NotNull BlockState state) {
		return false;
	}
	
	@Override
	protected int getLightBlock(@NotNull BlockState state, @NotNull net.minecraft.world.level.BlockGetter level, @NotNull BlockPos pos) {
		return 0;
	}
	
	@Override
	public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
		//noinspection SpellCheckingInspection
		if (ModList.get().isLoaded("jei")
				|| ModList.get().isLoaded("roughlyenoughitems")
				|| ModList.get().isLoaded("emi")
		) {
			super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
			return;
		}
		
		boolean isShiftPressed = FMLEnvironment.dist.isClient()
				&& Screen.hasShiftDown();
		if (isShiftPressed) {
			tooltipComponents.add(
				Component.translatable("tooltip." + ModMain.MOD_ID + "." + id + ".details")
					.withStyle(ChatFormatting.GOLD)
					.withStyle(ChatFormatting.ITALIC)
			);
		} else {
			tooltipComponents
					.add(Component.translatable("tooltip." + ModMain.MOD_ID + "." + id + ".press_shift")
					.withStyle(ChatFormatting.GRAY));
		}
		
		super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
	}
	
	static {
		FACING = HorizontalDirectionalBlock.FACING;
		BASE = Block.box(2.0F, 0.0F, 2.0F, 14.0F, 4.0F, 14.0F);
		X_LEG1 = Block.box(3.0F, 4.0F, 4.0F, 13.0F, 5.0F, 12.0F);
		X_LEG2 = Block.box(4.0F, 5.0F, 6.0F, 12.0F, 10.0F, 10.0F);
		X_TOP = Block.box(0.0F, 10.0F, 3.0F, 16.0F, 16.0F, 13.0F);
		Z_LEG1 = Block.box(4.0F, 4.0F, 3.0F, 12.0F, 5.0F, 13.0F);
		Z_LEG2 = Block.box(6.0F, 5.0F, 4.0F, 10.0F, 10.0F, 12.0F);
		Z_TOP = Block.box(3.0F, 10.0F, 0.0F, 13.0F, 16.0F, 16.0F);
		X_AXIS_AABB = Shapes.or(BASE, X_LEG1, X_LEG2, X_TOP);
		Z_AXIS_AABB = Shapes.or(BASE, Z_LEG1, Z_LEG2, Z_TOP);
		CONTAINER_TITLE = Component.translatable("container." + ModMain.MOD_ID + "." + id);
	}
}
