package raccoonman.reterraforged.registries;

import com.mojang.serialization.MapCodec;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import raccoonman.reterraforged.world.worldgen.biome.modifier.BiomeModifier;
import raccoonman.reterraforged.world.worldgen.feature.chance.ChanceModifier;
import raccoonman.reterraforged.world.worldgen.feature.template.decorator.TemplateDecorator;
import raccoonman.reterraforged.world.worldgen.feature.template.placement.TemplatePlacement;
import raccoonman.reterraforged.world.worldgen.noise.domain.Domain;
import raccoonman.reterraforged.world.worldgen.noise.function.CurveFunction;
import raccoonman.reterraforged.world.worldgen.noise.module.Noise;
import raccoonman.reterraforged.world.worldgen.structure.rule.StructureRule;

public class RTFBuiltInRegistries {
	public static final DeferredRegister<MapCodec<? extends Noise>> NOISE_TYPES = DeferredRegister.create(RTFRegistries.NOISE_TYPE, "reterraforged");
	public static final DeferredRegister<MapCodec<? extends Domain>> DOMAIN_TYPES = DeferredRegister.create(RTFRegistries.DOMAIN_TYPE, "reterraforged");
	public static final DeferredRegister<MapCodec<? extends CurveFunction>> CURVE_FUNCTION_TYPES = DeferredRegister.create(RTFRegistries.CURVE_FUNCTION_TYPE, "reterraforged");
	public static final DeferredRegister<MapCodec<? extends ChanceModifier>> CHANCE_MODIFIER_TYPES = DeferredRegister.create(RTFRegistries.CHANCE_MODIFIER_TYPE, "reterraforged");
	public static final DeferredRegister<MapCodec<? extends TemplatePlacement<?>>> TEMPLATE_PLACEMENT_TYPES = DeferredRegister.create(RTFRegistries.TEMPLATE_PLACEMENT_TYPE, "reterraforged");
	public static final DeferredRegister<MapCodec<? extends TemplateDecorator<?>>> TEMPLATE_DECORATOR_TYPES = DeferredRegister.create(RTFRegistries.TEMPLATE_DECORATOR_TYPE, "reterraforged");
	public static final DeferredRegister<MapCodec<? extends BiomeModifier>> BIOME_MODIFIER_TYPES = DeferredRegister.create(RTFRegistries.BIOME_MODIFIER_TYPE, "reterraforged");
	public static final DeferredRegister<MapCodec<? extends StructureRule>> STRUCTURE_RULE_TYPES = DeferredRegister.create(RTFRegistries.STRUCTURE_RULE_TYPE, "reterraforged");

	public static void bootstrap(IEventBus bus) {
		NOISE_TYPES.register(bus);
		DOMAIN_TYPES.register(bus);
		CURVE_FUNCTION_TYPES.register(bus);
		CHANCE_MODIFIER_TYPES.register(bus);
		TEMPLATE_PLACEMENT_TYPES.register(bus);
		TEMPLATE_DECORATOR_TYPES.register(bus);
		BIOME_MODIFIER_TYPES.register(bus);
		STRUCTURE_RULE_TYPES.register(bus);
	}
}